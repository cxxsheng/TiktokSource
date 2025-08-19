package com.ss.android.ugc.aweme.ml.video.channel.newarch.repository;

import X.C2202831B3e;
import X.C2202971B3s;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.page.LayoutStrategy;
import com.ss.android.ugc.aweme.jingxuan.core.api.IAwemeJingxuanService;
import com.ss.android.ugc.aweme.ml.video.channel.network.response.MLViewChannelResponse;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.filter.MLFilterTabManager;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.OutFlowParamsManager;
import com.ss.android.ugc.aweme.ml.video.channel.repository.params.OutFlowParams;
import com.ss.android.ugc.aweme.ml.video.channel.repository.params.PullType;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class OutFlowParamsManager {
    public static final OutFlowParamsManager LIZ = new OutFlowParamsManager();
    public static final Map<String, OutFlowParams> LIZIZ;
    public static final Lazy LIZJ;

    static {
        AccountService.LIZLLL().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.1B3r
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "OutFlowParamsManager";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                if (i == 2 && z) {
                    for (Map.Entry entry : ((LinkedHashMap) OutFlowParamsManager.LIZIZ).entrySet()) {
                        ((C1B45) entry.getValue()).LIZIZ = 0;
                        ((C1B45) entry.getValue()).LIZJ = 0L;
                        ((C1B45) entry.getValue()).LIZLLL = 0L;
                    }
                    OutFlowParamsManager outFlowParamsManager = OutFlowParamsManager.LIZ;
                    ((LayoutStrategy) OutFlowParamsManager.LIZJ.getValue()).LIZIZ();
                }
            }
        });
        LIZIZ = new LinkedHashMap();
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(481));
    }

    public static OutFlowParams LIZIZ() {
        String str = MLFilterTabManager.LIZIZ;
        Map<String, OutFlowParams> map = LIZIZ;
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        if (linkedHashMap.get(str) == null) {
            OutFlowParams outFlowParams = new OutFlowParams(new OutFlowParamsManager$outFlowParams$value$flowParams$1(LIZJ.getValue()));
            map.put(str, outFlowParams);
            return outFlowParams;
        }
        OutFlowParams outFlowParams2 = (OutFlowParams) linkedHashMap.get(str);
        if (outFlowParams2 != null) {
            return outFlowParams2;
        }
        return new OutFlowParams(new OutFlowParamsManager$outFlowParams$value$1(LIZJ.getValue()));
    }

    public static C2202831B3e LIZ(PullType pullType) {
        boolean z;
        Intrinsics.checkNotNullParameter(pullType, "pullType");
        OutFlowParams outFlowParamsLIZIZ = LIZIZ();
        if (pullType == PullType.REFRESH) {
            z = true;
        } else {
            z = false;
        }
        outFlowParamsLIZIZ.LJ = z;
        LIZIZ().LJFF = pullType;
        C2202831B3e c2202831B3eLIZIZ = LIZIZ().LIZIZ();
        IAwemeJingxuanService.LIZ.getClass();
        C2202971B3s.LIZ().LJIIJJI();
        LIZIZ().LJII = c2202831B3eLIZIZ.LIZIZ.containsKey("diversion_insert");
        return c2202831B3eLIZIZ;
    }

    public static void LIZJ(MLViewChannelResponse result) {
        Intrinsics.checkNotNullParameter(result, "result");
        LIZIZ().LIZLLL = result.getMinCursor();
        LIZIZ().LIZJ = result.getMaxCursor();
        LIZIZ().LIZIZ++;
        if (LIZIZ().LJFF == PullType.LOAD_MORE_OUTER) {
            LIZIZ().LJIIIIZZ++;
        }
    }
}
