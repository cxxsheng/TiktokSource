package com.bytedance.ies.argus.api.params;

/* loaded from: classes13.dex */
public enum SignBlockVersion {
    OLD("old"),
    NEW("new");

    public final String strValue;

    public final String getStrValue() {
        return this.strValue;
    }

    SignBlockVersion(String str) {
        this.strValue = str;
    }
}
