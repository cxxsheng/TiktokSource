package com.ss.android.ugc.aweme.face2face.v2.api;

import X.C2331208y3;
import X.C2331308y4;
import X.C2331608y7;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.services.RetrofitService;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes45.dex */
public final class InstantShareRepo {
    public static final InstantShareRepo LIZ = new InstantShareRepo();
    public static final IInstantShareApi LIZIZ = (IInstantShareApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(IInstantShareApi.class);

    public static void LIZ(BaseResponse baseResponse) {
        if (baseResponse.status_code == 0) {
            return;
        }
        ApiServerException apiServerException = new ApiServerException(baseResponse.status_code);
        apiServerException.setErrorMsg(baseResponse.message);
        apiServerException.setResponse(baseResponse);
        throw apiServerException;
    }

    public static Flow LIZIZ(C2331308y4 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return FlowKt.flowOn(FlowKt.flow(new InstantShareRepo$apply$1(params, null)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());
    }

    public static Flow LIZJ(C2331608y7 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return FlowKt.flowOn(FlowKt.flow(new InstantShareRepo$cancel$1(params, null)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());
    }

    public static Flow LIZLLL(C2331208y3 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return FlowKt.flowOn(FlowKt.flow(new InstantShareRepo$reply$1(params, null)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());
    }
}
