package com.bytedance.android.shopping.model;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class AlbumQrCodeScanResult {
    public final AlbumQrCodeStatus LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final String getErrorMsg() {
        return this.LIZJ;
    }

    public final String getResult() {
        return this.LIZIZ;
    }

    public final AlbumQrCodeStatus getStatus() {
        return this.LIZ;
    }

    public AlbumQrCodeScanResult(AlbumQrCodeStatus status, String str, String str2) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.LIZ = status;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
