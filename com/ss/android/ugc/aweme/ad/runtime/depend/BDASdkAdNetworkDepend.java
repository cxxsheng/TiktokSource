package com.ss.android.ugc.aweme.ad.runtime.depend;

import X.C19883512kA;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class BDASdkAdNetworkDepend extends C19883512kA {
    @Override // X.C19883512kA, com.bytedance.android.ad.sdk.api.IAdNetworkDepend
    public final String LIZJ() {
        String API_URL_PREFIX_SI = CommonConstants.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX_SI, "API_URL_PREFIX_SI");
        return API_URL_PREFIX_SI;
    }

    @Override // X.C19883512kA, com.bytedance.android.ad.sdk.api.IAdNetworkDepend
    public final Object LIZIZ(Class cls, String apiPrefix) {
        Intrinsics.checkNotNullParameter(apiPrefix, "apiPrefix");
        Intrinsics.checkNotNullParameter(cls, "cls");
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        if (apiPrefix.length() == 0) {
            apiPrefix = LIZJ();
        }
        return iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.create(apiPrefix).create(cls);
    }
}
