package de.codebarista.gallop.model;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * E-invoice root element
 */
public class Invoice {
    /**
     * Invoice number (BT-1)
     */
    private String documentId;

    /**
     * Invoice issue date (BT-2)
     */
    private OffsetDateTime issueDate;

    /**
     * Invoice Type Code (BT-3)<br>
     * See {@linkplain InvoiceType}
     */
    private String documentTypeCode;

    /**
     * Invoice currency code (BT-5)
     */
    private String currency;

    /**
     * Buyer reference (BT-10)
     * <p>
     * An identifier assigned by the buyer used for internal routing purposes, e.g. the German "Leitweg-ID" or
     * the French service code (code service) of Chorus Pro.
     */
    private String buyerReference;

    /**
     * Value added tax point date code (BT-8)
     * <p>
     * The code of the date when the VAT becomes accountable for the seller and the buyer. Code list UNTDID 2475
     * in CII: {@code 5} (invoice date), {@code 29} (delivery date), {@code 72} (paid to date).
     * <p>
     * It is written in every VAT breakdown (BG-23). According to BR-CO-3 it must not be used together with the
     * VAT point date (BT-7).
     */
    private String vatPointDateCode;

    /**
     * Purchase order reference (BT-13), also known as buyer order reference.
     * <p>
     * An identifier of a referenced purchase order, issued by the buyer. For the French public sector this is
     * e.g. the commitment number (numéro d'engagement).
     */
    private String purchaseOrderReference;

    /**
     * Business process type (BT-23)
     * <p>
     * Identifies the business process context in which the transaction appears.
     * For example, French invoices must state the billing mode here (e.g. {@code B1}, {@code S1}, {@code M1}).
     * <p>
     * If this is null or empty, the business process URN of the {@code EInvoiceFormat} is written instead, if any.
     */
    private String businessProcessType;

    /**
     * Payment Instructions (BG-16)
     */
    private PaymentInstructions paymentInstructions;

    /**
     * Seller (BG-4)
     */
    private SellerOrBuyer seller;

    /**
     * Seller (BG-7)
     */
    private SellerOrBuyer buyer;

    /**
     * Delivery Information (BG-13)
     */
    private DeliveryInformation deliveryInfo;

    /**
     * Invoicing period (BG-14)<br>
     * The period the invoice covers, e.g. for services or subscriptions. XRechnung expects either this, the actual
     * delivery date (BT-72) or a period on every invoice line (BG-26), see BR-DE-TMP-32.
     */
    private InvoicingOrInvoiceLinePeriod invoicingPeriod;

    /**
     * Invoice Line (BG-25)<br>
     * Information about individual invoice items
     */
    private List<Item> items = new ArrayList<>();

    /**
     * VAT Breakdown (BG-23)<br>
     * VAT breakdown by different categories, tax rates, and exemption reasons
     */
    private List<Vat> vatTotals = new ArrayList<>();

    /**
     * Information about one or more preceding invoice(s) (BG-3)
     */
    private List<PrecedingInvoiceReference> precedingInvoiceReferences = new ArrayList<>();

    /**
     * Sum of Invoice line net amount (BT-106)
     */
    private BigDecimal lineTotalAmount;

    /**
     * Sum of allowances on document level (BT-107)
     */
    private BigDecimal allowanceTotalAmount;

    /**
     * Sum of charges on document level (BT-108)
     */
    private BigDecimal chargeTotalAmount;

    /**
     * Invoice total amount without VAT (BT-109)
     */
    private BigDecimal taxBasisTotalAmount;

    /**
     * Invoice total VAT amount (BT-110)
     */
    private BigDecimal taxTotalAmount;

    /**
     * Invoice total amount with VAT (BT-112)
     */
    private BigDecimal grandTotalAmount;

    /**
     * Sum of the amount that has already been paid (BT-113)
     */
    private BigDecimal paidAmount;

    /**
     * The amount by which the grand total amount was rounded (BT-114)
     */
    private BigDecimal roundingAmount;

    /**
     * Amount due for payment (BT-115)
     */
    private BigDecimal duePayableAmount;

    /**
     * Sales order reference (BT-14)
     */
    private String salesOrderReference;

    /**
     * Invoice notes (BG-1)
     */
    private List<InvoiceNote> invoiceNotes = new ArrayList<>();

    /**
     * Document level allowances (BG-20)
     */
    private List<Allowance> allowances = new ArrayList<>();

    /**
     * Document level charges (BG-21)
     */
    private List<Charge> charges = new ArrayList<>();

    /**
     * Creates a new, empty instance of this class.
     */
    public Invoice() {
    }

    /**
     * Creates a new, empty Invoice instance.
     *
     * @return a new, empty Invoice instance
     */
    public static Invoice create() {
        return new Invoice();
    }

    /**
     * Sets the {@link #documentId}
     */
    public Invoice documentId(String documentId) {
        this.documentId = documentId;
        return this;
    }

    /**
     * Sets the {@link #issueDate}
     */
    public Invoice issueDate(OffsetDateTime issueDate) {
        this.issueDate = issueDate;
        return this;
    }

    /**
     * Sets the {@link #documentTypeCode}
     */
    public Invoice documentTypeCode(String documentTypeCode) {
        this.documentTypeCode = documentTypeCode;
        return this;
    }

    /**
     * Sets the {@link #currency}
     */
    public Invoice currency(String currency) {
        this.currency = currency;
        return this;
    }

    /**
     * Sets the {@link #buyerReference}
     */
    public Invoice buyerReference(String buyerReference) {
        this.buyerReference = buyerReference;
        return this;
    }

    /**
     * Sets the {@link #buyerReference}
     *
     * @deprecated use {@link #buyerReference(String)} instead
     */
    @Deprecated
    public Invoice leitwegId(String leitwegId) {
        return buyerReference(leitwegId);
    }

    /**
     * Sets the {@link #vatPointDateCode}
     */
    public Invoice vatPointDateCode(String vatPointDateCode) {
        this.vatPointDateCode = vatPointDateCode;
        return this;
    }

    /**
     * Sets the {@link #purchaseOrderReference}
     */
    public Invoice purchaseOrderReference(String purchaseOrderReference) {
        this.purchaseOrderReference = purchaseOrderReference;
        return this;
    }

    /**
     * Sets the {@link #businessProcessType}
     */
    public Invoice businessProcessType(String businessProcessType) {
        this.businessProcessType = businessProcessType;
        return this;
    }

    /**
     * Sets the {@link #paymentInstructions}
     */
    public Invoice paymentInstructions(PaymentInstructions paymentInstructions) {
        this.paymentInstructions = paymentInstructions;
        return this;
    }

    /**
     * Sets the {@link #seller}
     */
    public Invoice seller(SellerOrBuyer seller) {
        this.seller = seller;
        return this;
    }

    /**
     * Sets the {@link #buyer}
     */
    public Invoice buyer(SellerOrBuyer buyer) {
        this.buyer = buyer;
        return this;
    }

    /**
     * Sets the {@link #deliveryInfo}
     */
    public Invoice deliveryInfo(DeliveryInformation deliveryInfo) {
        this.deliveryInfo = deliveryInfo;
        return this;
    }

    /**
     * Sets the {@link #invoicingPeriod}
     */
    public Invoice invoicingPeriod(InvoicingOrInvoiceLinePeriod invoicingPeriod) {
        this.invoicingPeriod = invoicingPeriod;
        return this;
    }

    /**
     * Adds the given object to the list of {@link #items}
     */
    public Invoice addItem(Item item) {
        this.items.add(item);
        return this;
    }

    /**
     * Replaces the current list of {@link #items} by the given one
     */
    public Invoice items(List<Item> items) {
        this.items = new ArrayList<>(items);
        return this;
    }

    /**
     * Clears the {@link #items} list
     */
    public void clearItems() {
        items.clear();
    }

    /**
     * Adds the given object to the list of {@link #vatTotals}
     */
    public Invoice addVatTotal(Vat vatTotal) {
        this.vatTotals.add(vatTotal);
        return this;
    }

    /**
     * Replaces the current list of {@link #vatTotals} by the given one
     */
    public Invoice vatTotals(List<Vat> vatTotals) {
        this.vatTotals = new ArrayList<>(vatTotals);
        return this;
    }

    /**
     * Clears the {@link #vatTotals} list
     */
    public void clearVatTotals() {
        vatTotals.clear();
    }

    /**
     * Adds the given object to the list of {@link #precedingInvoiceReferences}
     */
    public Invoice addPrecedingInvoiceReference(PrecedingInvoiceReference precedingInvoiceReference) {
        this.precedingInvoiceReferences.add(precedingInvoiceReference);
        return this;
    }

    /**
     * Replaces the current list of {@link #precedingInvoiceReferences} by the given one
     */
    public Invoice precedingInvoiceReferences(List<PrecedingInvoiceReference> precedingInvoiceReferences) {
        this.precedingInvoiceReferences = new ArrayList<>(precedingInvoiceReferences);
        return this;
    }

    /**
     * Clears the {@link #precedingInvoiceReferences} list
     */
    public void clearPrecedingInvoiceReferences() {
        precedingInvoiceReferences.clear();
    }

    /**
     * Sets the {@link #lineTotalAmount}
     */
    public Invoice lineTotalAmount(BigDecimal lineTotalAmount) {
        this.lineTotalAmount = lineTotalAmount;
        return this;
    }

    /**
     * Sets the {@link #allowanceTotalAmount}
     */
    public Invoice allowanceTotalAmount(BigDecimal allowanceTotalAmount) {
        this.allowanceTotalAmount = allowanceTotalAmount;
        return this;
    }

    /**
     * Sets the {@link #chargeTotalAmount}
     */
    public Invoice chargeTotalAmount(BigDecimal chargeTotalAmount) {
        this.chargeTotalAmount = chargeTotalAmount;
        return this;
    }

    /**
     * Sets the {@link #taxBasisTotalAmount}
     */
    public Invoice taxBasisTotalAmount(BigDecimal taxBasisTotalAmount) {
        this.taxBasisTotalAmount = taxBasisTotalAmount;
        return this;
    }

    /**
     * Sets the {@link #taxTotalAmount}
     */
    public Invoice taxTotalAmount(BigDecimal taxTotalAmount) {
        this.taxTotalAmount = taxTotalAmount;
        return this;
    }

    /**
     * Sets the {@link #grandTotalAmount}
     */
    public Invoice grandTotalAmount(BigDecimal grandTotalAmount) {
        this.grandTotalAmount = grandTotalAmount;
        return this;
    }

    /**
     * Sets the {@link #paidAmount}
     */
    public Invoice paidAmount(BigDecimal paidAmount) {
        this.paidAmount = paidAmount;
        return this;
    }

    /**
     * Sets the {@link #roundingAmount}
     */
    public Invoice roundingAmount(BigDecimal roundingAmount) {
        this.roundingAmount = roundingAmount;
        return this;
    }

    /**
     * Sets the {@link #duePayableAmount}
     */
    public Invoice duePayableAmount(BigDecimal duePayableAmount) {
        this.duePayableAmount = duePayableAmount;
        return this;
    }

    /**
     * Sets the {@link #salesOrderReference}
     */
    public Invoice salesOrderReference(String salesOrderReference) {
        this.salesOrderReference = salesOrderReference;
        return this;
    }

    /**
     * Adds the given object to the list of {@link #invoiceNotes}
     */
    public Invoice addInvoiceNote(InvoiceNote invoiceNote) {
        this.invoiceNotes.add(invoiceNote);
        return this;
    }

    /**
     * Replaces the current list of {@link #invoiceNotes} by the given one
     */
    public Invoice invoiceNotes(List<InvoiceNote> invoiceNotes) {
        this.invoiceNotes = new ArrayList<>(invoiceNotes);
        return this;
    }

    /**
     * Clears the {@link #invoiceNotes} list
     */
    public void clearInvoiceNotes() {
        invoiceNotes.clear();
    }

    /**
     * Adds the given object to the list of {@link #allowances}
     */
    public Invoice addAllowance(Allowance allowance) {
        this.allowances.add(allowance);
        return this;
    }

    /**
     * Replaces the current list of {@link #allowances} by the given one
     */
    public Invoice allowances(List<Allowance> allowances) {
        this.allowances = new ArrayList<>(allowances);
        return this;
    }

    /**
     * Clears the {@link #allowances} list
     */
    public void clearAllowances() {
        allowances.clear();
    }

    /**
     * Adds the given object to the list of {@link #charges}
     */
    public Invoice addCharge(Charge charge) {
        this.charges.add(charge);
        return this;
    }

    /**
     * Replaces the current list of {@link #charges} by the given one
     */
    public Invoice charges(List<Charge> charges) {
        this.charges = new ArrayList<>(charges);
        return this;
    }

    /**
     * Clears the {@link #charges} list
     */
    public void clearCharges() {
        charges.clear();
    }

    /**
     * Gets the {@link #documentId}.
     */
    public String getDocumentId() {
        return documentId;
    }

    /**
     * Gets the {@link #issueDate}.
     */
    public OffsetDateTime getIssueDate() {
        return issueDate;
    }

    /**
     * Gets the {@link #documentTypeCode}.
     */
    public String getDocumentTypeCode() {
        return documentTypeCode;
    }

    /**
     * Gets the {@link #currency}.
     */
    public String getCurrency() {
        return currency;
    }

    /**
     * Gets the {@link #buyerReference}.
     */
    public String getBuyerReference() {
        return buyerReference;
    }

    /**
     * Gets the {@link #buyerReference}.
     *
     * @deprecated use {@link #getBuyerReference()} instead
     */
    @Deprecated
    public String getLeitwegId() {
        return getBuyerReference();
    }

    /**
     * Gets the {@link #vatPointDateCode}.
     */
    public String getVatPointDateCode() {
        return vatPointDateCode;
    }

    /**
     * Gets the {@link #purchaseOrderReference}.
     */
    public String getPurchaseOrderReference() {
        return purchaseOrderReference;
    }

    /**
     * Gets the {@link #businessProcessType}.
     */
    public String getBusinessProcessType() {
        return businessProcessType;
    }

    /**
     * Gets the {@link #paymentInstructions}.
     */
    public PaymentInstructions getPaymentInstructions() {
        return paymentInstructions;
    }

    /**
     * Gets the {@link #seller}.
     */
    public SellerOrBuyer getSeller() {
        return seller;
    }

    /**
     * Gets the {@link #buyer}.
     */
    public SellerOrBuyer getBuyer() {
        return buyer;
    }

    /**
     * Gets the {@link #deliveryInfo}.
     */
    public DeliveryInformation getDeliveryInfo() {
        return deliveryInfo;
    }

    /**
     * Gets the {@link #invoicingPeriod}.
     */
    public InvoicingOrInvoiceLinePeriod getInvoicingPeriod() {
        return invoicingPeriod;
    }

    /**
     * Gets the {@link #items}.
     */
    public List<Item> getItems() {
        return Collections.unmodifiableList(items);
    }

    /**
     * Gets the {@link #vatTotals}.
     */
    public List<Vat> getVatTotals() {
        return Collections.unmodifiableList(vatTotals);
    }

    /**
     * Gets the {@link #precedingInvoiceReferences}.
     */
    public List<PrecedingInvoiceReference> getPrecedingInvoiceReferences() {
        return Collections.unmodifiableList(precedingInvoiceReferences);
    }

    /**
     * Gets the {@link #lineTotalAmount}.
     */
    public BigDecimal getLineTotalAmount() {
        return lineTotalAmount;
    }

    /**
     * Gets the {@link #allowanceTotalAmount}.
     */
    public BigDecimal getAllowanceTotalAmount() {
        return allowanceTotalAmount;
    }

    /**
     * Gets the {@link #chargeTotalAmount}.
     */
    public BigDecimal getChargeTotalAmount() {
        return chargeTotalAmount;
    }

    /**
     * Gets the {@link #taxBasisTotalAmount}.
     */
    public BigDecimal getTaxBasisTotalAmount() {
        return taxBasisTotalAmount;
    }

    /**
     * Gets the {@link #taxTotalAmount}.
     */
    public BigDecimal getTaxTotalAmount() {
        return taxTotalAmount;
    }

    /**
     * Gets the {@link #grandTotalAmount}.
     */
    public BigDecimal getGrandTotalAmount() {
        return grandTotalAmount;
    }

    /**
     * Gets the {@link #paidAmount}
     */
    public BigDecimal getPaidAmount() {
        return paidAmount;
    }

    /**
     * Gets the {@link #roundingAmount}.
     */
    public BigDecimal getRoundingAmount() {
        return roundingAmount;
    }

    /**
     * Gets the {@link #duePayableAmount}.
     */
    public BigDecimal getDuePayableAmount() {
        return duePayableAmount;
    }

    /**
     * Gets the {@link #salesOrderReference}.
     */
    public String getSalesOrderReference() {
        return salesOrderReference;
    }

    /**
     * Gets the {@link #invoiceNotes}.
     */
    public List<InvoiceNote> getInvoiceNotes() {
        return Collections.unmodifiableList(invoiceNotes);
    }

    /**
     * Gets the {@link #allowances}.
     */
    public List<Allowance> getAllowances() {
        return Collections.unmodifiableList(allowances);
    }

    /**
     * Gets the {@link #charges}.
     */
    public List<Charge> getCharges() {
        return Collections.unmodifiableList(charges);
    }
}
