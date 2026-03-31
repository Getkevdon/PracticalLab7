package SalarySystem;

import java.util.Calendar;

public class StubCalendarMgr implements CalendarMgr {
    private final int currentDay;
    private final int maxDay;

    public  StubCalendarMgr(int currentDay, int maxDay) {
        this.currentDay = currentDay;
        this.maxDay = maxDay;
    }

    @Override
    public int getActualMaximum(int field) {
        if (field == Calendar.DAY_OF_MONTH){
            return maxDay;
        }
        return 0;
    }

    @Override
    public int get(int field) {
        if (field == Calendar.DAY_OF_MONTH){
            return currentDay;
        }
        return 0;
    }


}
