package com.ss.android.ugc.aweme.qrcode.handler;

import X.InterfaceC2360521HLr;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.qrcode.presenter.IScanView;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class ScanResult {
    public final String LIZ;
    public final int LIZIZ;
    public final ScanFrom LIZJ;
    public final int LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public InterfaceC2360521HLr LJIIIIZZ;
    public IScanView LJIIIZ;
    public Map<String, Object> LJIIJ;
    public final Bundle LJIIJJI;
    public final Map<String, String> LJIIL;
    public String LJIILIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScanResult)) {
            return false;
        }
        ScanResult scanResult = (ScanResult) obj;
        return Intrinsics.areEqual(this.LIZ, scanResult.LIZ) && this.LIZIZ == scanResult.LIZIZ && this.LIZJ == scanResult.LIZJ && this.LIZLLL == scanResult.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScanResult(result=");
        sb.append(this.LIZ);
        sb.append(", qrType=");
        sb.append(this.LIZIZ);
        sb.append(", scanFrom=");
        sb.append(this.LIZJ);
        sb.append(", pageFrom=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getPageFrom() {
        return this.LIZLLL;
    }

    public final String getResult() {
        return this.LIZ;
    }

    public ScanResult(String str, int i, ScanFrom scanFrom, int i2) {
        Intrinsics.checkNotNullParameter(scanFrom, "scanFrom");
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = scanFrom;
        this.LIZLLL = i2;
        this.LJ = "";
        this.LJFF = "";
        this.LJI = "";
        this.LJII = "scan";
        this.LJIIJ = new LinkedHashMap();
        this.LJIIJJI = new Bundle();
        this.LJIIL = new LinkedHashMap();
    }
}
