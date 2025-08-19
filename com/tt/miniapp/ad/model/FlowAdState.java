package com.tt.miniapp.ad.model;

/* loaded from: classes36.dex */
public enum FlowAdState {
    CountDownEnd("countDownEnd"),
    Error("error");

    public final String value;

    public final String getValue() {
        return this.value;
    }

    FlowAdState(String str) {
        this.value = str;
    }
}
