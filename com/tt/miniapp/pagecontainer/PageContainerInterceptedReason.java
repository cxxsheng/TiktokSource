package com.tt.miniapp.pagecontainer;

/* loaded from: classes4.dex */
public enum PageContainerInterceptedReason {
    BACK_CLICK("backClick"),
    BACK_GESTURE("gesture"),
    API_NAVIGATE_BACK("navigateBack"),
    UNKNOWN("unknown");

    public final String value;

    public final String getValue() {
        return this.value;
    }

    PageContainerInterceptedReason(String str) {
        this.value = str;
    }
}
