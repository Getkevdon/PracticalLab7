package com.mycompany.invoiceLoader;

import org.junit.Test;

import java.util.Calendar;

import static org.junit.Assert.*;

public class InvoiceLoaderTest {

    @Test
    public void shouldReturnFalseForInvalidExtension() {
        StubDataFileReader stubReader = new StubDataFileReader(true);
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.DAY_OF_WEEK, Calendar.FRIDAY);


        InvoiceLoader loader = new InvoiceLoader(stubReader, cal);
        Boolean result = loader.loadInvoice("invoices.txt");

        assertFalse(result);
        assertFalse(stubReader.called);
    }

    @Test
    public void shouldLoadInvoicesOnFridayWithValidFile() {
        StubDataFileReader stubReader = new StubDataFileReader(true);
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.DAY_OF_WEEK, Calendar.FRIDAY);
        InvoiceLoader loader = new InvoiceLoader(stubReader, cal);

        Boolean result = loader.loadInvoice("invoices.data");

        assertTrue(result);
        assertTrue(stubReader.called);
    }

    @Test
    public void shouldNotLoadInvoicesOnNonFriday() {
        StubDataFileReader stubReader = new StubDataFileReader(true);
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.DAY_OF_WEEK, Calendar.MONDAY);
        InvoiceLoader loader = new InvoiceLoader(stubReader, cal);
        Boolean result = loader.loadInvoice("invoices.data");

        assertFalse(result);
        assertFalse(stubReader.called);
    }

}
