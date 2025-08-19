package com.bytedance.bdp.app.miniapp.business.route;

/* loaded from: classes4.dex */
public enum NavigationBarButtonClickedType {
    BACK("back"),
    HOME("home"),
    CANCEL("cancel");

    public final String action;

    public final String getAction() {
        return this.action;
    }

    NavigationBarButtonClickedType(String str) {
        this.action = str;
    }
}
