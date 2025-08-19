package com.ss.android.ugc.aweme.ml.video.channel.network.interceptor;

import X.C1013680cNP;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLUGFeatureExp;
import com.ss.android.ugc.aweme.ml.video.channel.repository.params.PullType;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;

/* loaded from: classes42.dex */
public final class UgFeatureIndexInterceptor implements Interceptor {
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) {
        String strQueryParameter;
        String strQueryParameter2;
        Intrinsics.checkNotNullParameter(chain, "chain");
        if (MLUGFeatureExp.LIZ() && C1013680cNP.LIZ()) {
            Request request = chain.request();
            SsResponse<?> ssResponseProceed = chain.proceed(request);
            if (ssResponseProceed.isSuccessful()) {
                HttpUrl httpUrl = HttpUrl.parse(request.getUrl());
                String strQueryParameter3 = null;
                if (httpUrl != null) {
                    strQueryParameter = httpUrl.queryParameter("ug_feature_session_key");
                } else {
                    strQueryParameter = null;
                }
                if (Intrinsics.areEqual(strQueryParameter, C1013680cNP.LIZJ())) {
                    if (httpUrl != null) {
                        strQueryParameter2 = httpUrl.queryParameter("pull_type");
                        strQueryParameter3 = httpUrl.queryParameter("feed_type");
                    } else {
                        strQueryParameter2 = null;
                    }
                    if (!Intrinsics.areEqual(strQueryParameter2, PullType.PRELOAD.getValue()) && !Intrinsics.areEqual(strQueryParameter2, PullType.FIRST_PAGE_PRELOAD.getValue()) && !Intrinsics.areEqual(strQueryParameter2, PullType.NO_DID_PRELOAD.getValue())) {
                        if (Intrinsics.areEqual(strQueryParameter3, "0")) {
                            C1013680cNP.LIZ++;
                        } else {
                            C1013680cNP.LIZIZ++;
                        }
                    }
                }
            }
            Intrinsics.checkNotNull(ssResponseProceed);
            return ssResponseProceed;
        }
        SsResponse<?> ssResponseProceed2 = chain.proceed(chain.request());
        Intrinsics.checkNotNullExpressionValue(ssResponseProceed2, "proceed(...)");
        return ssResponseProceed2;
    }
}
