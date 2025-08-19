package com.bytedance.ug.sdk.luckydog.base.container.backtopage;

/* loaded from: classes19.dex */
public enum PageEntryType {
    HOST_TAB("hostTab"),
    SDK_PAGE("sdkPage"),
    X_TAB("xTab"),
    MULTI_TAB("multiTab");

    public final String desc;

    public final String getDesc() {
        return this.desc;
    }

    PageEntryType(String str) {
        this.desc = str;
    }
}
