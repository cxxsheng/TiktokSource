package com.ss.android.ugc.aweme.utils;

import X.C1271880j5r;
import X.C1289040jXX;
import X.C894903Uy;
import X.InterfaceC1291470jbS;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.netx.partner.NetworkChain;
import com.bytedance.frameworks.baselib.netx.partner.mutable.MutableRequest;
import com.bytedance.frameworks.baselib.netx.partner.mutable.MutableUrl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class SecUidHandler implements InterfaceC1291470jbS {
    public static final SecUidHandler LIZ = new SecUidHandler();

    @Override // X.InterfaceC1292220jcf
    public final String LJIIIIZZ() {
        return C894903Uy.LIZ(this);
    }

    @Override // X.InterfaceC1291470jbS
    public final void LJI(MutableRequest request, NetworkChain chain) {
        String strLIZJ;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(chain, "chain");
        C1271880j5r c1271880j5rLIZIZ = C1271880j5r.LIZIZ();
        MutableUrl mutableUrl = request.LIZIZ;
        c1271880j5rLIZIZ.getClass();
        try {
            C1271880j5r.LIZLLL(mutableUrl.LJIIIIZZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.sec3", "mo", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C1289040jXX c1289040jXX = request.LIZIZ.LJI;
        Intrinsics.checkNotNullExpressionValue(c1289040jXX, "getQuery(...)");
        Iterator it = ArrayIteratorKt.iterator(C1271880j5r.LIZIZ);
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            String str = (String) next;
            String strLIZJ2 = c1289040jXX.LIZJ(str);
            if (strLIZJ2 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sec_");
                sb.append(str);
                if (!StringUtilsKt.isNonNullOrEmpty(c1289040jXX.LIZJ(StringBuilderCache.release(sb))) && (strLIZJ = C1271880j5r.LIZIZ().LIZJ(strLIZJ2)) != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("sec_");
                    sb2.append(str);
                    c1289040jXX.LJ(StringBuilderCache.release(sb2), strLIZJ);
                }
            }
        }
    }
}
