package com.mycompany.invoiceLoader;

public class StubDataFileReader implements IDataFileReader {
    public boolean called = false;
    private final boolean shouldLoad;

    public StubDataFileReader(boolean shouldLoad) {
        this.shouldLoad = shouldLoad;
    }

    @Override
    public void readAndLoadInvoices() {
        called = shouldLoad;
    }
}
