package SalarySystem;

import java.util.Calendar;

public class SalaryProcessor {
    private final CalendarMgr calendarMgr;
    private final IDataFileReader reader;

    public SalaryProcessor(CalendarMgr calendarMgr, IDataFileReader reader) {
        this.calendarMgr = calendarMgr;
        this.reader = reader;
    }

    public Boolean lodgeSalaries(String dataFile){
        if (dataFile == null || !dataFile.endsWith(".data")){
            return false;
        }

        int maxDay = calendarMgr.getActualMaximum(Calendar.DAY_OF_MONTH);
        int currentDay = calendarMgr.get(Calendar.DAY_OF_MONTH);

        System.out.println("INSIDE SalaryProcessor - currentDay=" + currentDay);
        System.out.println("INSIDE SalaryProcessor - maxDay=" + maxDay);
        System.out.println("INSIDE SalaryProcessor - condition=" + (currentDay < maxDay - 7));

        if (currentDay < maxDay - 7){
            reader.readAndProcessSalaries();
            return true;
        }
        return false;

    }

}
