package com.bytedance.bdp.appbase.strategy.sensitive;

/* loaded from: classes4.dex */
public enum SensitiveTextFrom {
    PAGE("page_ctx"),
    QRCODE("qrcode_ctx"),
    MODAL("modal_ctx");

    public final String textFrom;

    public final String getTextFrom() {
        return this.textFrom;
    }

    SensitiveTextFrom(String str) {
        this.textFrom = str;
    }
}
