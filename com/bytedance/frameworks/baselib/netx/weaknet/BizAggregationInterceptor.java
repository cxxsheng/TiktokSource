package com.bytedance.frameworks.baselib.netx.weaknet;

import com.bytedance.frameworks.baselib.netx.NetX;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public abstract class BizAggregationInterceptor implements Interceptor {
    public final String a = "biz_tag";
    public final String b = "scene_tag";
    public final String c = "activity_name";

    public abstract String LIZ();

    public abstract String LIZIZ();

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        Intrinsics.checkNotNullExpressionValue(request, "chain.request()");
        Map<String, Object> bizExtraInfo = request.getMetrics().bizExtraInfo;
        Intrinsics.checkNotNullExpressionValue(bizExtraInfo, "bizExtraInfo");
        bizExtraInfo.put(this.a, LIZ());
        bizExtraInfo.put(this.b, LIZIZ());
        bizExtraInfo.put(this.c, NetX.INSTANCE.getNetXConfig().LIZJ());
        SsResponse<?> ssResponseProceed = chain.proceed(chain.request());
        Intrinsics.checkNotNullExpressionValue(ssResponseProceed, "chain.proceed(chain.request())");
        return ssResponseProceed;
    }
}
