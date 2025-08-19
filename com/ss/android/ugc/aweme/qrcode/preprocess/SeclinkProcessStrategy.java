package com.ss.android.ugc.aweme.qrcode.preprocess;

import X.AbstractC2360531HLs;
import X.C2360451HLk;
import X.C2360501HLp;
import X.InterfaceC2360561HLv;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.qrcode.secure.ScanSeclinkSettings;
import com.ss.android.ugc.aweme.qrcode.utils.ScanLoggerImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class SeclinkProcessStrategy extends AbstractC2360531HLs {
    public final InterfaceC2360561HLv LIZ;
    public final String LIZIZ;
    public final C2360501HLp LIZJ;

    @Override // X.C1HM1
    public final String LIZ() {
        return this.LIZIZ;
    }

    public static void LIZJ(String str) {
        C2360451HLk.LIZIZ.getClass();
        ScanLoggerImpl scanLoggerImpl = C2360451HLk.LJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scan_secure, ");
        sb.append(str);
        scanLoggerImpl.LIZ(StringBuilderCache.release(sb));
    }

    public SeclinkProcessStrategy(InterfaceC2360561HLv presenter) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        this.LIZ = presenter;
        this.LIZIZ = "SeclinkProcessStrategy";
        C2360501HLp c2360501HLp = (C2360501HLp) ScanSeclinkSettings.LIZIZ.getValue();
        this.LIZJ = c2360501HLp == null ? (C2360501HLp) ScanSeclinkSettings.LIZ.getValue() : c2360501HLp;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0103  */
    @Override // X.AbstractC2360531HLs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.C20714915uy r15) {
        /*
            Method dump skipped, instructions count: 574
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.qrcode.preprocess.SeclinkProcessStrategy.LIZIZ(X.15uy):void");
    }
}
