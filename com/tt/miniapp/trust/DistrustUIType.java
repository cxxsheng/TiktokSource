package com.tt.miniapp.trust;

/* loaded from: classes4.dex */
public enum DistrustUIType {
    FULL_SCREEN_H5("fullScreenPage"),
    NAVIGATION_TOAST("navigationBarToast"),
    ENTER_TOAST("enterToast"),
    WEEK_BOTTOM_TOAST("weekBottomToast"),
    STRONG_BOTTOM_TOAST("strongBottomToast"),
    MORE_DIALOG("moreDialog"),
    ABOUT_VIEW("aboutView"),
    PLATFORM_IM("platformIM"),
    BULLET_UI("bulletUI");

    public final String type;

    public final String getType() {
        return this.type;
    }

    DistrustUIType(String str) {
        this.type = str;
    }
}
