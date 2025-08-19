package com.tt.miniapphost.entity;

/* loaded from: classes4.dex */
public class DisableStateEntity {
    public final String mDisableHintMessage;
    public final String mDisableHintUrl;

    public String getHintMessage() {
        return this.mDisableHintMessage;
    }

    public String getHintUrl() {
        return this.mDisableHintUrl;
    }

    public DisableStateEntity(String str, String str2) {
        this.mDisableHintMessage = str;
        this.mDisableHintUrl = str2;
    }
}
