package SalarySystem;

public class StubDataFileReader implements IDataFileReader {
    public boolean called = false;

    public StubDataFileReader() {}

    @Override
    public void readAndProcessSalaries() {
        called = true;
    }
}
