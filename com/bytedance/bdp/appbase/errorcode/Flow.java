package com.bytedance.bdp.appbase.errorcode;

import com.bytedance.common.profilesdk.ProfileManager;

/* loaded from: classes4.dex */
public enum Flow {
    Meta(ProfileManager.VERSION),
    Download("2"),
    Main("3"),
    WebView("4"),
    JsCore("5"),
    Lynx("6");

    public String code;

    public String getCode() {
        return this.code;
    }

    Flow(String str) {
        this.code = str;
    }
}
