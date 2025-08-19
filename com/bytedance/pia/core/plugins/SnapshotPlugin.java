package com.bytedance.pia.core.plugins;

import X.AbstractC2332661GCn;
import X.C1GBZ;
import X.C2332321GBf;
import X.C2332381GBl;
import X.C2332391GBm;
import com.GlobalProxyLancet;
import com.bytedance.pia.core.utils.ThreadUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class SnapshotPlugin extends AbstractC2332661GCn {
    @Override // X.AbstractC2332661GCn
    public final String LIZ() {
        return "snapshot";
    }

    @Override // X.AbstractC2332661GCn
    public final void LIZIZ() {
        C1GBZ c1gbz = C1GBZ.LIZ;
        Intrinsics.checkNotNullExpressionValue(C2332381GBl.LJIJJLI, "getApplicationContext()");
        c1gbz.getClass();
        ThreadUtil.LIZ().post(new Runnable() { // from class: X.1GBd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (C1GBZ.LIZIZ.compareAndSet(false, true)) {
                    Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("<meta name=\"pia-snapshot\" content=\"(.*?)\">", 0), "compile(...)");
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnapshotPlugin(C2332391GBm runtime, C2332321GBf manifest) {
        super(runtime);
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        Intrinsics.checkNotNullParameter(manifest, "manifest");
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:132:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0067 A[PHI: r10
      0x0067: PHI (r10v1 X.0WAR) = (r10v0 X.0WAR), (r10v0 X.0WAR), (r10v0 X.0WAR), (r10v0 X.0WAR), (r10v3 X.0WAR), (r10v0 X.0WAR) binds: [B:9:0x0033, B:11:0x0041, B:13:0x0045, B:34:0x00b2, B:41:0x00de, B:16:0x0060] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x025d  */
    @Override // X.AbstractC2332661GCn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C0WAR LIZJ(X.InterfaceC1526160phz r29, X.C0WAR r30) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 745
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.pia.core.plugins.SnapshotPlugin.LIZJ(X.0phz, X.0WAR):X.0WAR");
    }
}
