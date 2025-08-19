package com.bytedance.bdp.app.miniapp.se.cpapi.handler.calendar;

/* loaded from: classes30.dex */
public interface CalendarResultCallback {
    void LIZ(String str);

    void LIZIZ(Boolean bool, Boolean bool2);

    void LIZJ(CalendarError calendarError);

    public enum CalendarError {
        AUTH_DENY("auth deny"),
        SYSTEM_AUTH_DENY("system auth deny"),
        CREATE_ACCOUNT_FAIL("create calendar account fail"),
        GET_APPLICATION_FAIL("get context fail"),
        PERMISSION_2_DENY("second pop-up window authorization failed"),
        REMOVE_REPEATED_EVENT_FAIL("remove repeated event fail"),
        ADD_EVENT_FAIL("add event fail"),
        ADD_REMIND_FAIL("add reminder fail"),
        NOTHING_CAN_DELETE("have no target event"),
        DELETE_EVENT_FAIL("delete event fail"),
        INVOKE_FREQUENTLY("invoke is too frequently"),
        PRIVACY_SCOPE_BEYOND("api scope is not declared in the privacy agreement"),
        PRIVACY_AUTH_DENY("privacy permission is not authorized");

        public String value;

        CalendarError(String str) {
            this.value = str;
        }
    }
}
