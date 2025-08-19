package com.ss.android.ugc.aweme.infoSticker.customsticker.api;

import X.C1GAI;
import X.C20786516Fo;
import X.C2268221DjV;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;

/* loaded from: classes47.dex */
public final class CustomStickerNetInterceptor implements Interceptor {
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        HttpUrl httpUrl = HttpUrl.parse(request.getUrl());
        if (httpUrl != null) {
            HttpUrl.Builder builderNewBuilder = httpUrl.newBuilder();
            builderNewBuilder.addQueryParameter("access_key", C2268221DjV.LIZ().LJJZZIII().LIZIZ());
            builderNewBuilder.addQueryParameter(Constants.EXTRA_KEY_APP_VERSION, ((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZIZ());
            builderNewBuilder.addQueryParameter("app_language", "zh-Hans");
            builderNewBuilder.addQueryParameter("region", C1GAI.LJ(12));
            String string = builderNewBuilder.build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            Request.Builder builderNewBuilder2 = request.newBuilder();
            builderNewBuilder2.url(string);
            request = builderNewBuilder2.build();
        }
        SsResponse<?> ssResponseProceed = chain.proceed(request);
        Intrinsics.checkNotNullExpressionValue(ssResponseProceed, "proceed(...)");
        return ssResponseProceed;
    }
}
