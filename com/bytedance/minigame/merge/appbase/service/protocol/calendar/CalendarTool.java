package com.bytedance.minigame.merge.appbase.service.protocol.calendar;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/* loaded from: classes40.dex */
public class CalendarTool {
    public Long endTime;
    public Long startTime;

    public String GetEndDayForWeek() {
        Calendar.getInstance().setTime(new Date(Long.parseLong(String.valueOf(this.endTime))));
        return new String[]{"SU", "MO", "TU", "WE", "TU", "FR", "SA"}[r3.get(7) - 1];
    }

    public int getEndDay() {
        return Integer.valueOf(Integer.parseInt(new SimpleDateFormat("dd").format(new Date(Long.parseLong(String.valueOf(this.endTime)))))).intValue();
    }

    public int getEndHour() {
        return Integer.valueOf(Integer.parseInt(new SimpleDateFormat("HH").format(new Date(Long.parseLong(String.valueOf(this.endTime)))))).intValue();
    }

    public int getEndMin() {
        return Integer.valueOf(Integer.parseInt(new SimpleDateFormat("mm").format(new Date(Long.parseLong(String.valueOf(this.endTime)))))).intValue();
    }

    public int getEndMonth() {
        return Integer.valueOf(Integer.parseInt(new SimpleDateFormat("MM").format(new Date(Long.parseLong(String.valueOf(this.endTime)))))).intValue();
    }

    public int getEndSec() {
        return Integer.valueOf(Integer.parseInt(new SimpleDateFormat("ss").format(new Date(Long.parseLong(String.valueOf(this.endTime)))))).intValue();
    }

    public int getEndYear() {
        return Integer.valueOf(Integer.parseInt(new SimpleDateFormat("yyyy").format(new Date(Long.parseLong(String.valueOf(this.endTime)))))).intValue();
    }

    public int getStartDay() {
        return Integer.valueOf(Integer.parseInt(new SimpleDateFormat("dd").format(new Date(Long.parseLong(String.valueOf(this.startTime)))))).intValue();
    }

    public String getStartDayForWeek() {
        Calendar.getInstance().setTime(new Date(Long.parseLong(String.valueOf(this.startTime))));
        return new String[]{"SU", "MO", "TU", "WE", "TU", "FR", "SA"}[r3.get(7) - 1];
    }

    public int getStartHour() {
        return Integer.valueOf(Integer.parseInt(new SimpleDateFormat("HH").format(new Date(Long.parseLong(String.valueOf(this.startTime)))))).intValue();
    }

    public int getStartMin() {
        return Integer.valueOf(Integer.parseInt(new SimpleDateFormat("mm").format(new Date(Long.parseLong(String.valueOf(this.startTime)))))).intValue();
    }

    public int getStartMonth() {
        return Integer.valueOf(Integer.parseInt(new SimpleDateFormat("MM").format(new Date(Long.parseLong(String.valueOf(this.startTime)))))).intValue();
    }

    public int getStartSec() {
        return Integer.valueOf(Integer.parseInt(new SimpleDateFormat("ss").format(new Date(Long.parseLong(String.valueOf(this.startTime)))))).intValue();
    }

    public int getStartYear() {
        return Integer.valueOf(Integer.parseInt(new SimpleDateFormat("yyyy").format(new Date(Long.parseLong(String.valueOf(this.startTime)))))).intValue();
    }

    public CalendarTool(Long l, Long l2) {
        this.startTime = l;
        this.endTime = l2;
    }
}
