package com.ss.android.ugc.aweme.net.partner;

import X.AnonymousClass0170;
import X.C02HD;
import X.C03S9;
import X.C0UQ0;
import X.C1288920jXL;
import X.C8288035n;
import X.C894903Uy;
import X.InterfaceC1291470jbS;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.netx.partner.NetworkChain;
import com.bytedance.frameworks.baselib.netx.partner.mutable.MutableRequest;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.settings.RequestTagAutoCallersSettings;
import com.ss.android.ugc.aweme.settings.RequestTagSettingsV3CallerSettings;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* loaded from: classes21.dex */
public final class RequestTagHandler implements InterfaceC1291470jbS {
    public static final RequestTagHandler LIZ = new RequestTagHandler();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1312));

    @Override // X.InterfaceC1292220jcf
    public final String LJIIIIZZ() {
        return C894903Uy.LIZ(this);
    }

    public static void LJIIJJI(MutableRequest mutableRequest) {
        if (!RequestTagSettingsV3CallerSettings.LIZJ) {
            return;
        }
        String strLIZJ = mutableRequest.LIZIZ.LJI.LIZJ("caller_name");
        if (!TextUtils.isEmpty(strLIZJ)) {
            Lazy lazy = RequestTagSettingsV3CallerSettings.LIZIZ;
            if (((C8288035n) lazy.getValue()).LIZ().contains("all") || CollectionsKt___CollectionsKt.contains(((C8288035n) lazy.getValue()).LIZ(), strLIZJ)) {
                Pair<String, String> pairBuildBDNetworkTag = BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.net.partner.RequestTagHandler$interceptSettingV3$requestTag$1
                    @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                    public final int triggerType() {
                        return 0;
                    }
                });
                C1288920jXL c1288920jXL = mutableRequest.LIZJ;
                Object first = pairBuildBDNetworkTag.first;
                Intrinsics.checkNotNullExpressionValue(first, "first");
                Object second = pairBuildBDNetworkTag.second;
                Intrinsics.checkNotNullExpressionValue(second, "second");
                c1288920jXL.LIZ((String) first, (String) second);
            }
        }
    }

    public static void LJIIJ(MutableRequest mutableRequest, String str) {
        Object objCreateFailure;
        boolean z;
        Lazy lazy = RequestTagAutoCallersSettings.LIZJ;
        if (((C0UQ0) lazy.getValue()).LIZIZ()) {
            try {
                if (!TextUtils.isEmpty(str) && CollectionsKt___CollectionsKt.contains(((C0UQ0) lazy.getValue()).LIZ(), str)) {
                    z = true;
                } else {
                    z = false;
                }
                objCreateFailure = Boolean.valueOf(z);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set1.req15", "con11", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Boolean bool = Boolean.FALSE;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = bool;
            }
            if (((Boolean) objCreateFailure).booleanValue()) {
                String strLIZJ = mutableRequest.LIZJ.LIZJ("x-tt-request-tag");
                if (strLIZJ == null || strLIZJ.length() == 0) {
                    C1288920jXL c1288920jXL = mutableRequest.LIZJ;
                    Lazy lazy2 = LIZIZ;
                    Object first = ((Pair) lazy2.getValue()).first;
                    Intrinsics.checkNotNullExpressionValue(first, "first");
                    Object second = ((Pair) lazy2.getValue()).second;
                    Intrinsics.checkNotNullExpressionValue(second, "second");
                    c1288920jXL.LIZ((String) first, (String) second);
                }
            }
        }
    }

    @Override // X.InterfaceC1291470jbS
    public final void LJI(MutableRequest request, NetworkChain chain) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(chain, "chain");
        try {
            String strLIZ = C03S9.LIZ(request);
            if (TextUtils.equals(strLIZ, "/service/2/app_log/")) {
                boolean z = C02HD.LIZ;
                Lazy lazy = AnonymousClass0170.LIZ;
                if (((Number) lazy.getValue()).intValue() == 1 || ((Number) lazy.getValue()).intValue() == 2) {
                    C02HD.LJ = System.currentTimeMillis();
                }
            }
            if (Intrinsics.areEqual(strLIZ, "/service/settings/v3/")) {
                LJIIJJI(request);
                return;
            }
            if (Intrinsics.areEqual(strLIZ, "/video/live/qos/v2/ipSettings")) {
                String strLIZJ = request.LIZJ.LIZJ("x-tt-request-tag");
                if (strLIZJ != null) {
                    request.LIZJ.LJFF("x-tt-request-tag", new Regex("^;|;$").replace(new Regex("s=[0-9];?|p=[0-9];?").replace(strLIZJ, ""), ""));
                    return;
                }
                return;
            }
            LJIIJ(request, strLIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ne.par7.req18", "hre", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
