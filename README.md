# Gallop 🐎 E-Invoice Library

[![Tests](https://github.com/codebarista-de/gallop/actions/workflows/test.yml/badge.svg)](https://github.com/codebarista-de/gallop/actions/workflows/test.yml)

Gallop is a Java library for creating electronic invoices (E-Invoices) in the Cross Industry Invoice (CII) syntax:
[XRechnung](https://xeinkauf.de/dokumente/), ZUGFeRD and Factur-X.

    Specification: Standard XRechnung
    Version: XRechnung 3.0.2
    Release Date: June 20, 2024

It does not yet implement the whole specification. Contributions are welcome!

## Why another e-invoice library?

Despite the existence of several mature Java libraries for electronic invoice creation, none provided what we needed: a
permissive license combined with complete control over the output. Gallop was built to fill this gap.

### Gallop does not impose

Gallop does not manipulate your data. It writes the exact values you provide into the XML, with no
calculations or transformations (aside from necessary XML escaping).

This preservation of your original values eliminates rounding discrepancies between source data and the final invoice.
This is ideal, when creating an e-invoice that must match an existing PDF invoice.

### Gallop does not judge

Gallop does not validate the e-invoices it generates. It will happily accept any input and do its best to create a valid
e-invoice, but will not notice or complain when the result does not meet all the rules specified in the
choosen e-invoice format.

There are other tools like the [KOSIT Validator](https://github.com/itplr-kosit/validator)
which verify that the generated XML is a valid X-Rechnung.

## Supported formats

`EInvoiceWriter` writes XRechnung 3.0 as well as the EN16931 ("COMFORT") conformance level of ZUGFeRD (Germany)
and Factur-X (France). There is a convenience method for each format:

```java
byte[] xRechnung = EInvoiceWriter.generateXRechnungCIIXML(invoice);
byte[] zugferd = EInvoiceWriter.generateZugferdXML(invoice);
byte[] facturX = EInvoiceWriter.generateFacturXXML(invoice);
```

They are shortcuts for `generateCIIXML`, where the `EInvoiceFormat` you pass decides which format you get:

```java
byte[] xml = EInvoiceWriter.generateCIIXML(invoice, EInvoiceFormat.EN16931_CORE);
```

XRechnung, ZUGFeRD and Factur-X all share the same Cross Industry Invoice (CII) syntax and the same EN16931 semantic
data model, so the same `Invoice` object works for all three. Only the document context identifiers differ, and Gallop
takes care of that based on the `EInvoiceFormat`.

ZUGFeRD and Factur-X aligned their specifications at the EN16931 level, so a single format,
`EInvoiceFormat.EN16931_CORE`, covers both. The XML Gallop writes is the same document.
The constants `ZUGFERD_EN16931` and `FACTURX_EN16931` are aliases of `EN16931_CORE`.

Note that ZUGFeRD and Factur-X are hybrid formats combining a PDF/A-3 document with embedded XML; Gallop only produces
the XML part, embedding it into a PDF/A-3 document is up to you.

Also note that unit codes conventionally differ by format: XRechnung examples use `XPP` for "piece",
while ZUGFeRD examples use `H87` (see `UnitCode.java`). Pick the unit code your target format/validator expects.

## Usage

Add Gallop to your project via [Maven Central](https://central.sonatype.com/artifact/de.codebarista/gallop):

**Gradle (Groovy DSL):**

```groovy
dependencies {
    implementation 'de.codebarista:gallop:3.0.0'
}
```

**Maven:**

```xml

<dependency>
    <groupId>de.codebarista</groupId>
    <artifactId>gallop</artifactId>
    <version>3.0.0</version>
</dependency>
```

### Code example

You find this code in the `BuildInvoiceTest` class.

```java
public class InvoiceGenerator {

    public String generateInvoice() throws EInvoiceWriterException {
        Invoice invoice = Invoice.create()
                .documentTypeCode(InvoiceType.COMMERCIAL_INVOICE.getValue()) // Define invoice type
                .documentId("INV-2025-1001") // Unique invoice identifier
                .buyerReference("N/A") // Buyer reference (BT-10)
                .currency("EUR") // Currency used for the invoice

                // Payment details including method and terms
                .paymentInstructions(PaymentInstructions.create()
                        .meansType(PaymentCode.CASH)
                        .meansText("Cash on delivery")
                        .paymentTerms("The goods remain our property until full payment is received."
                                + "\nDate of service corresponds to invoice date."))

                .issueDate(OffsetDateTime.now()) // Invoice issue date

                // Seller details
                .seller(SellerOrBuyer.create()
                        .name("TechNova Solutions GmbH")
                        .address(PostalAddress.create()
                                .addressLineOne("Innovationsstraße 15")
                                .city("Berlin")
                                .zipCode("10115")
                                .countryIsoCode("DE"))
                        .vatId("DE298765432") // Seller VAT ID
                        .electronicAddress("billing@technova.com") // Electronic address for invoicing
                        .contact(Contact.create()
                                .name("Dr. Stefan Wagner")
                                .phone("+49 (0) 30 987654321")
                                .email("stefan.wagner@technova.com")))

                // Buyer details
                .buyer(SellerOrBuyer.create()
                        .name("Greenline Retail AG")
                        .address(PostalAddress.create()
                                .addressLineOne("Einkaufsstraße 78")
                                .city("Hamburg")
                                .zipCode("20095")
                                .countryIsoCode("DE"))
                        .electronicAddress("finance@greenlineretail.com")) // Electronic address for buyer

                // Delivery information
                .deliveryInfo(DeliveryInformation.create()
                        .name("Greenline Retail AG - Warehouse")
                        .deliveryAddress(PostalAddress.create()
                                .addressLineOne("Lagerstraße 5")
                                .city("Hamburg")
                                .zipCode("21079")
                                .countryIsoCode("DE")))

                // Invoice items
                .items(List.of(
                        Item.create()
                                .id(1L)
                                .name("Ergonomic Office Chair")
                                .sellerAssignedId("CHAIR-ERG-2025") // Seller's internal product ID
                                .quantity(2L) // Quantity purchased
                                .unitPrice(new BigDecimal("199.99")) // Price per unit
                                .itemTotalNetAmount(new BigDecimal("399.98")) // Total price without VAT
                                .unitCode(UnitCode.PIECE) // Unit of measurement
                                .vat(Vat.create()
                                        .rate(BigDecimal.valueOf(19)) // VAT rate (19%)
                                        .category(TaxCategory.STANDARD_RATE)),
                        Item.create()
                                .id(2L)
                                .name("Wireless Mechanical Keyboard")
                                .sellerAssignedId("KEY-MECH-WL")
                                .quantity(1L)
                                .unitPrice(new BigDecimal("129.50"))
                                .itemTotalNetAmount(new BigDecimal("129.50"))
                                .unitCode(UnitCode.PIECE)
                                .vat(Vat.create()
                                        .rate(BigDecimal.valueOf(19))
                                        .category(TaxCategory.STANDARD_RATE))))

                // VAT breakdown
                .vatTotals(List.of(
                        Vat.create()
                                .rate(BigDecimal.valueOf(19))
                                .category(TaxCategory.STANDARD_RATE)
                                .taxableAmount(BigDecimal.valueOf(529.48)) // Taxable amount
                                .taxAmount(BigDecimal.valueOf(100.60)) // VAT amount
                ))

                // Invoice totals
                .lineTotalAmount(new BigDecimal("529.48")) // Total of all line items
                .taxBasisTotalAmount(new BigDecimal("529.48")) // Tax basis total
                .taxTotalAmount(new BigDecimal("100.60")) // Total VAT amount
                .grandTotalAmount(new BigDecimal("630.08")) // Invoice total with VAT
                .paidAmount(new BigDecimal("100.00")) // Already paid amount
                .roundingAmount(new BigDecimal("0.02")) // Rounding amount
                .duePayableAmount(new BigDecimal("530.10")) // Amount due for payment

                // Sales order reference
                .salesOrderReference("SO-98765");

        // Generate the XRechnung XML from the invoice
        byte[] xRechnungXML = EInvoiceWriter.generateXRechnungCIIXML(invoice);
        return new String(xRechnungXML);
    }
}
```

### Changelog

- UNRELEASED: Optional elements are only written when they have a value: the seller contact (BG-6) and each of its
  details, and the seller/buyer electronic address (BT-34/BT-49). The electronic address is now written with its
  scheme (`SellerOrBuyer.electronicAddressScheme`, falling back to `EM`) instead of always `EM`. Add the invoicing
  period (`Invoice.invoicingPeriod`, BG-14 with BT-73/BT-74) and the invoice line period (`Item.invoiceLinePeriod`,
  BG-26 with BT-134/BT-135), both set via the new  `InvoicingOrInvoiceLinePeriod` (thanks to Alex Babintsev).
  Add purchase order reference (`Invoice.purchaseOrderReference`, BT-13) and VAT point date code
  (`Invoice.vatPointDateCode`, BT-8, written as `ram:DueDateTypeCode` in every VAT breakdown, e.g. `5` for VAT on
  debits). `Invoice.leitwegId` was renamed to `buyerReference` (BT-10); `leitwegId(...)`/`getLeitwegId()` are
  deprecated.
  The buyer contact (`SellerOrBuyer.contact`, BG-9 with BT-56/BT-57/BT-58) is now written.
  The seller and buyer trading name (`SellerOrBuyer.tradingName`, BT-28/BT-45) are now
  written as `ram:SpecifiedLegalOrganization/ram:TradingBusinessName`. **Behavior change:** `BuyerReference` (BT-10) is
  only written if it's set; Gallop no longer writes `N/A` without it.
  XRechnung requires BT-10 (BR-DE-15), so set e.g. `N/A` yourself if there is no reference. **Fix:** the VAT exemption
  reason code (BT-121) is now written after `ram:CategoryCode` as required by
  the CII schema; before, invoices with BT-121 were schema-invalid.
- 3.1.0: Add the fields required by the French rules for Factur-X: invoice
  note subject code (`InvoiceNote.subjectCode`, BT-21), business process type (`Invoice.businessProcessType`,
  BT-23, overrides the format's default) and seller/buyer identifier with scheme (`SellerOrBuyer.identifier`/
  `identifierScheme`, BT-29/BT-46, written as `ram:GlobalID` with a scheme and as
  `ram:ID` without).
- 3.0.0: Add ZUGFeRD and Factur-X (both covered by the single shared format `EN16931_CORE`) support alongside
  XRechnung. The new entry point `de.codebarista.gallop.EInvoiceWriter` offers convenience methods. **Breaking:**
  `de.codebarista.gallop.xrechnung.XRechnungWriter` was removed, use
  `EInvoiceWriter.generateXRechnungCIIXML` instead. The packages were reorganized: the model classes moved from
  `de.codebarista.gallop.xrechnung.model` to `de.codebarista.gallop.model`, and
  `XRechnungWriterException` became `de.codebarista.gallop.EInvoiceWriterException`;
  `XRechnungUtils` moved to `de.codebarista.gallop.internal.GallopUtils` and
  `XmlDocumentBuilder` to `de.codebarista.gallop.internal.XmlDocumentBuilder`. Classes in the `internal` package
  are not part of the public API.
- 2.2.0: Add BT-114 (Rounding amount)
- 2.1.0: Add BT-30/BT-47 (Seller/Buyer legal registration identifier), BT-32 (Seller tax registration identifier), BT-33
  (Seller additional legal information), BT-113 (Paid amount)
  and `NetAmount#getVatCategory`
- 2.0.0: Gallop no longer relies on lombok, introduce fluent api
- 1.0.1: Add action to publish to maven central
- 1.0.0: Initial version

## Contributing

Contributions welcome! Please submit a Pull Request.

### Contributors

- [Alex Babintsev](https://github.com/alexbabintsev): invoicing period (BG-14) and invoice line period (BG-26)

## Support

[GitHub Issues](https://github.com/codebarista-de/gallop/issues)
