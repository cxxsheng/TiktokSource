package com.ss.android.ugc.gamora.recorder.choosemusic.recommend;

import X.InterfaceC497690JWy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;

/* loaded from: classes21.dex */
public final class TeenMusicInterceptor implements Interceptor {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1428));

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) {
        String str;
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        HttpUrl httpUrl = HttpUrl.parse(request.getUrl());
        if (httpUrl != null) {
            HttpUrl.Builder builderNewBuilder = httpUrl.newBuilder();
            if (((InterfaceC497690JWy) this.a.getValue()).isTeenModeOn()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            builderNewBuilder.addQueryParameter("is_teen_mode", str);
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
