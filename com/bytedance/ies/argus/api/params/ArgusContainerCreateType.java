package com.bytedance.ies.argus.api.params;

/* loaded from: classes26.dex */
public enum ArgusContainerCreateType {
    Activity("activity"),
    View("view");

    public final String strValue;

    public final String getStrValue() {
        return this.strValue;
    }

    ArgusContainerCreateType(String str) {
        this.strValue = str;
    }
}
