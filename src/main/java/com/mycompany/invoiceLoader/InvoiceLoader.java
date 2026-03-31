package com.mycompany.invoiceLoader;
import java.util.Calendar;
public class InvoiceLoader {
    private final IDataFileReader reader;
    private final Calendar calendar;


    public InvoiceLoader(IDataFileReader reader, Calendar calendar) {
        this.reader = reader;
        this.calendar = calendar;
    }

    public Boolean loadInvoice(String dataFile) {

        if (dataFile == null || !dataFile.endsWith(".data"))
        {
            return false;
        }
        if (calendar.get(Calendar.DAY_OF_WEEK) == Calendar.FRIDAY)
        {
            reader.readAndLoadInvoices();
            return true;
        }
        else
        {
            return false;
        }

    }
}
