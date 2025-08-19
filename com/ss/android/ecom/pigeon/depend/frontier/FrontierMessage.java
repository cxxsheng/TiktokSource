package com.ss.android.ecom.pigeon.depend.frontier;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class FrontierMessage {
    public int LIZ = -1;
    public int LIZIZ = -1;
    public String LIZJ = "";
    public byte[] LIZLLL;

    public final int getMethod() {
        return this.LIZIZ;
    }

    public final byte[] getPayload() {
        return this.LIZLLL;
    }

    public final String getPayloadEncoding() {
        return this.LIZJ;
    }

    public final int getService() {
        return this.LIZ;
    }

    public final void setMethod(int i) {
        this.LIZIZ = i;
    }

    public final void setPayload(byte[] bArr) {
        this.LIZLLL = bArr;
    }

    public final void setService(int i) {
        this.LIZ = i;
    }

    public final void setPayloadEncoding(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZJ = str;
    }
}
