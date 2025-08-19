package com.ss.android.excitingvideo.interstitial;

/* loaded from: classes40.dex */
public enum CloseType {
    UNKNOWN("unknown"),
    CLOSE_BUTTON("click_close_button"),
    OPEN_WEB("click_open_web"),
    CANCEL("dialog_cancel");

    public final String desc;

    public final String getDesc() {
        return this.desc;
    }

    CloseType(String str) {
        this.desc = str;
    }
}
