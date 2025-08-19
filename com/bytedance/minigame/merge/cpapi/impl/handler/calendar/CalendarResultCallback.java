package com.bytedance.minigame.merge.cpapi.impl.handler.calendar;

/* loaded from: classes30.dex */
public interface CalendarResultCallback {
    void onFail(CalendarError calendarError);

    void onSuccess();

    public enum CalendarError {
        AUTH_DENY("auth deny"),
        SYSTEM_AUTH_DENY("system auth deny"),
        CREATE_ACCOUNT_FAIL("create calendar account fail"),
        GET_APPLICATION_FAIL("get context fail"),
        ADD_EVENT_FAIL("add event fail"),
        ADD_REMIND_FAIL("add reminder fail");

        public String value;

        CalendarError(String str) {
            this.value = str;
        }
    }
}
