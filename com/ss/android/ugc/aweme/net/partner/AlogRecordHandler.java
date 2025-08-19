package com.ss.android.ugc.aweme.net.partner;

import X.C03S9;
import X.C1291480jbT;
import X.C894903Uy;
import X.InterfaceC1115790f26;
import X.InterfaceC1291470jbS;
import X.InterfaceC1291490jbU;
import com.bytedance.frameworks.baselib.netx.partner.NetworkChain;
import com.bytedance.frameworks.baselib.netx.partner.mutable.MutableRequest;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import java.util.HashSet;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class AlogRecordHandler implements InterfaceC1291470jbS, InterfaceC1115790f26, InterfaceC1291490jbU {
    public static final AlogRecordHandler LIZ = new AlogRecordHandler();
    public static final String LIZIZ = "Net_Diag";
    public static HashSet<String> LIZJ;

    @Override // X.InterfaceC1292220jcf
    public final String LJIIIIZZ() {
        return C894903Uy.LIZ(this);
    }

    @Override // X.InterfaceC1291470jbS
    public final void LJI(MutableRequest request, NetworkChain chain) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(chain, "chain");
        HashSet<String> hashSet = LIZJ;
        if (hashSet != null && hashSet.contains(C03S9.LIZ(request))) {
            String str = LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("send ");
            sb.append(request.LIZIZ);
            ALog.i(str, StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC1115790f26
    public final void LIZJ(C1291480jbT<?> response, NetworkChain chain) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(chain, "chain");
        HashSet<String> hashSet = LIZJ;
        if (hashSet != null && hashSet.contains(response.LIZ.LJFF.LIZ())) {
            String str = LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("receive success ");
            sb.append(response.LIZ);
            sb.append(", trace = ");
            sb.append(response.LIZLLL.LIZJ("x-tt-logid"));
            ALog.i(str, StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC1291490jbU
    public final boolean LJ(MutableRequest request, NetworkChain chain, Throwable throwable, int i, boolean z) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(chain, "chain");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        HashSet<String> hashSet = LIZJ;
        if (hashSet != null && hashSet.contains(C03S9.LIZ(request))) {
            String str = LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("receive error ");
            sb.append(request.LIZIZ);
            sb.append(", error = ");
            sb.append(throwable.getMessage());
            sb.append(", stack = ");
            sb.append(ExceptionsKt__ExceptionsKt.stackTraceToString(throwable));
            ALog.i(str, StringBuilderCache.release(sb));
        }
        return false;
    }
}
