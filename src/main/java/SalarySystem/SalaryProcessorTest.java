package SalarySystem;

import org.junit.Test;

import java.util.Calendar;

import static org.junit.Assert.*;

public class SalaryProcessorTest {

    @Test
    public void shouldReturnFalseForInvalidExtension() {
        StubDataFileReader stubReader = new StubDataFileReader();
        StubCalendarMgr stubCal = new StubCalendarMgr(20, 31);

        SalaryProcessor processor = new SalaryProcessor(stubCal, stubReader);
        Boolean result = processor.lodgeSalaries("salaries.txt");

        assertFalse(result);
        assertFalse(stubReader.called);
    }

    @Test
    public void shouldProcessSalariesWhen5DaysRemain() {
        StubDataFileReader stubReader = new StubDataFileReader();
        stubReader.called = false;
        StubCalendarMgr stubCal = new StubCalendarMgr(23, 31);

        System.out.println("currentDay=" + stubCal.get(Calendar.DAY_OF_MONTH));
        System.out.println("maxDay=" + stubCal.getActualMaximum(Calendar.DAY_OF_MONTH));
        System.out.println("maxDay-7=" + (stubCal.getActualMaximum(Calendar.DAY_OF_MONTH) - 7));

        SalaryProcessor processor = new SalaryProcessor(stubCal, stubReader);
        Boolean result = processor.lodgeSalaries("salaries.data");

        System.out.println("Result: " + result);
        System.out.println("Stub called: " + stubReader.called);

        assertTrue(result);
        assertTrue(stubReader.called);
    }


    @Test
    public void shouldNotProcessSalariesWhenLessThan5DaysRemain() {
        StubDataFileReader stubReader = new StubDataFileReader();
        StubCalendarMgr stubCal = new StubCalendarMgr(26, 31);

        SalaryProcessor processor = new SalaryProcessor(stubCal, stubReader);
        Boolean result = processor.lodgeSalaries("salaries.data");

        assertFalse(result);
        assertFalse(stubReader.called);
    }

}
