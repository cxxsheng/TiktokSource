package com.ss.android.ecom.pigeon.depend.http.dto;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PigeonHttpResponse {
    public final int LIZ;
    public final byte[] LIZIZ;
    public Map<String, String> LIZJ;
    public String LIZLLL = "";

    public final byte[] getBody() {
        return this.LIZIZ;
    }

    public final Map<String, String> getHeader() {
        return this.LIZJ;
    }

    public final String getLogId() {
        return this.LIZLLL;
    }

    public final int getStatus() {
        return this.LIZ;
    }

    public final void setHeader(Map<String, String> map) {
        this.LIZJ = map;
    }

    public final void setLogId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZLLL = str;
    }

    public PigeonHttpResponse(int i, byte[] bArr) {
        this.LIZ = i;
        this.LIZIZ = bArr;
    }
}
