package com.bytedance.android.push.permission.boot.model;

/* loaded from: classes3.dex */
public enum GoogleDialogPredictResult {
    CANT_SHOW(""),
    FIRST_SHOW("first_show"),
    SECOND_SHOW("second_show"),
    UNKNOWN("");

    public String showType;

    public boolean canShow() {
        if (this != FIRST_SHOW && this != SECOND_SHOW) {
            return false;
        }
        return true;
    }

    GoogleDialogPredictResult(String str) {
        this.showType = str;
    }
}
