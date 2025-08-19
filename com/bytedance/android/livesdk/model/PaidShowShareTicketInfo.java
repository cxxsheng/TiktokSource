package com.bytedance.android.livesdk.model;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class PaidShowShareTicketInfo {
    public final String LIZ;
    public final boolean LIZIZ;

    public final String getPanelUrl() {
        return this.LIZ;
    }

    public final boolean getShow() {
        return this.LIZIZ;
    }

    public PaidShowShareTicketInfo() {
        this("", false);
    }

    public PaidShowShareTicketInfo(String panelUrl, boolean z) {
        Intrinsics.checkNotNullParameter(panelUrl, "panelUrl");
        this.LIZ = panelUrl;
        this.LIZIZ = z;
    }
}
