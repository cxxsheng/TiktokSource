package com.ss.android.ugc.aweme.homepage.touch.utils;

import X.AbstractC1021420cZt;
import X.AbstractC1021500ca1;
import X.C1006600cBz;
import X.C1006610cC0;
import X.C1007780cDt;
import X.C1013430cN0;
import X.C1013450cN2;
import X.C1013910cNm;
import X.C1014070cO2;
import X.C1015790cQo;
import X.C1021390cZq;
import X.C1021460cZx;
import X.C1021510ca2;
import X.C1021660caH;
import X.C1021670caI;
import X.C1021680caJ;
import X.C1021740caP;
import X.C1021770caS;
import X.C1021780caT;
import X.C1021790caU;
import X.C1021800caV;
import X.C1BTA;
import X.InterfaceC1007790cDu;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.homepage.touch.MsgReachGlobalContext;
import com.ss.android.ugc.aweme.homepage.touch.MsgReachSceneContext;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachLeftSideBarAB;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachTabType;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import java.net.ConnectException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.security.cert.CertPathValidatorException;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS493S0200000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes17.dex */
public final class CommonKt {
    public static final String LIZIZ(final AbstractC1021500ca1 abstractC1021500ca1) {
        Intrinsics.checkNotNullParameter(abstractC1021500ca1, "<this>");
        Object second = BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.homepage.touch.utils.CommonKt$generateRequestTag$provider$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                AbstractC1021500ca1 abstractC1021500ca12 = abstractC1021500ca1;
                if ((abstractC1021500ca12 instanceof C1014070cO2) || (abstractC1021500ca12 instanceof C1021780caT) || (abstractC1021500ca12 instanceof C1021660caH) || (abstractC1021500ca12 instanceof C1013430cN0) || (abstractC1021500ca12 instanceof C1021670caI) || (abstractC1021500ca12 instanceof C1021790caU) || (abstractC1021500ca12 instanceof C1013450cN2) || (abstractC1021500ca12 instanceof C1021800caV) || (abstractC1021500ca12 instanceof C1006610cC0) || (abstractC1021500ca12 instanceof C1006600cBz) || (abstractC1021500ca12 instanceof C1021770caS) || (abstractC1021500ca12 instanceof C1021680caJ) || (abstractC1021500ca12 instanceof C1015790cQo)) {
                    return 0;
                }
                if (abstractC1021500ca12 instanceof C1021740caP) {
                    return 1;
                }
                if (abstractC1021500ca12 instanceof C1013910cNm) {
                    return 0;
                }
                throw new NoWhenBranchMatchedException();
            }
        }).second;
        Intrinsics.checkNotNullExpressionValue(second, "second");
        return (String) second;
    }

    public static final C1021460cZx LIZJ(InterfaceC1007790cDu interfaceC1007790cDu) {
        Intrinsics.checkNotNullParameter(interfaceC1007790cDu, "<this>");
        MsgReachGlobalContext msgReachGlobalContextLIZ = C1007780cDt.LIZ(interfaceC1007790cDu);
        if (msgReachGlobalContextLIZ != null) {
            AbstractC1021420cZt abstractC1021420cZt = msgReachGlobalContextLIZ.LIZJ;
            if (abstractC1021420cZt instanceof C1021460cZx) {
                return (C1021460cZx) abstractC1021420cZt;
            }
        }
        return null;
    }

    public static final C1021390cZq LIZLLL(C1021510ca2 c1021510ca2) {
        MsgReachSceneContext msgReachSceneContextLIZIZ;
        Intrinsics.checkNotNullParameter(c1021510ca2, "<this>");
        MsgReachGlobalContext msgReachGlobalContextLIZ = C1007780cDt.LIZ(c1021510ca2);
        if (msgReachGlobalContextLIZ == null || (msgReachSceneContextLIZIZ = msgReachGlobalContextLIZ.LIZIZ(c1021510ca2.LIZIZ)) == null) {
            return null;
        }
        return (C1021390cZq) msgReachSceneContextLIZIZ.LIZJ.getValue();
    }

    public static final MsgReachTabType LJ(String str) {
        if (str == null) {
            return MsgReachTabType.UNKNOWN;
        }
        Lazy lazy = MsgReachLeftSideBarAB.LIZ;
        if (Intrinsics.areEqual(str, MsgReachLeftSideBarAB.LIZIZ)) {
            return MsgReachTabType.TOP_TAB;
        }
        String strLJIJJLI = C1BTA.LIZIZ.LJIJJLI(str);
        if (Intrinsics.areEqual(strLJIJJLI, "homepage_bottom")) {
            return MsgReachTabType.BOTTOM_TAB;
        }
        if (Intrinsics.areEqual(strLJIJJLI, "homepage_home")) {
            return MsgReachTabType.TOP_TAB;
        }
        return MsgReachTabType.UNKNOWN;
    }

    public static final String LJI(Throwable th) {
        boolean z;
        Intrinsics.checkNotNullParameter(th, "<this>");
        if (th instanceof IllegalArgumentException) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("request arg error ");
            sb.append(th.getMessage());
            sb.append(' ');
            sb.append(th.getClass());
            return StringBuilderCache.release(sb);
        }
        if (!(th instanceof SocketTimeoutException) && !(th instanceof UnknownHostException) && !(th instanceof ConnectException) && !(th instanceof CertPathValidatorException) && !(th instanceof SocketException)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("network error, ");
            sb2.append(th.getMessage());
            sb2.append(", ");
            sb2.append(th.getClass());
            return StringBuilderCache.release(sb2);
        }
        if (th instanceof ApiServerException) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("server business error: ");
            sb3.append(((ApiServerException) th).getErrorMsg());
            sb3.append(", ");
            sb3.append(th.getClass());
            return StringBuilderCache.release(sb3);
        }
        if (th instanceof NetworkNotAvailabeException) {
            int cronetInternalErrorCode = ((NetworkNotAvailabeException) th).getCronetInternalErrorCode();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("network not available ");
            sb4.append(cronetInternalErrorCode);
            sb4.append(' ');
            sb4.append(th.getMessage());
            sb4.append(' ');
            sb4.append(th.getClass());
            return StringBuilderCache.release(sb4);
        }
        if (th instanceof CronetIOException) {
            CronetIOException cronetIOException = (CronetIOException) th;
            if (cronetIOException.getStatusCode() == 0) {
                int cronetInternalErrorCode2 = cronetIOException.getCronetInternalErrorCode();
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("network error code=");
                sb5.append(cronetInternalErrorCode2);
                sb5.append(' ');
                sb5.append(th.getMessage());
                sb5.append(' ');
                sb5.append(th.getClass());
                return StringBuilderCache.release(sb5);
            }
            int statusCode = cronetIOException.getStatusCode();
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("server error code=");
            sb6.append(statusCode);
            sb6.append(", cronetCode=");
            sb6.append(cronetIOException.getCronetInternalErrorCode());
            sb6.append(' ');
            sb6.append(th.getMessage());
            sb6.append(' ');
            sb6.append(th.getClass());
            return StringBuilderCache.release(sb6);
        }
        if (th instanceof CancellationException) {
            return "cancelled";
        }
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("unknown error ");
        sb7.append(th.getMessage());
        sb7.append(' ');
        sb7.append(th.getClass());
        sb7.append(' ');
        sb7.append(th);
        return StringBuilderCache.release(sb7);
    }

    public static final <K, V> void LJFF(Map<K, V> map, K k, V v) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        if (v != null) {
            map.put(k, v);
        }
    }

    public static final <T> Sequence<T> LIZ(Sequence<? extends T> sequence, Function1<? super T, Unit> dropCollector, Function1<? super T, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(sequence, "<this>");
        Intrinsics.checkNotNullParameter(dropCollector, "dropCollector");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        return SequencesKt___SequencesKt.filter(sequence, new ALambdaS493S0200000_20((Function1) predicate, (Function1) dropCollector, 61));
    }
}
