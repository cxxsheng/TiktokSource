package com.ss.android.ugc.aweme.qrcode.presenter;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class PerceptionScanResult {
    public final String LIZ;

    public final String getText() {
        return this.LIZ;
    }

    public PerceptionScanResult(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = text;
    }
}
