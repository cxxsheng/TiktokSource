package com.bytedance.caijing.sdk.infra.base.api.push;

/* loaded from: classes35.dex */
public final class WsStatus {
    public static final Companion Companion = new Companion();
    public int status = 1;

    public static final class Companion {
    }

    public final int getStatus() {
        return this.status;
    }

    public final void setStatus(int i) {
        this.status = i;
    }
}
