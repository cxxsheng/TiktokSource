package com.ss.android.ugc.aweme.im.sdk.utils;

import X.C568800MCl;
import X.C580930Mjg;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class UnLoginRequestCheckInterceptor implements Interceptor {
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        if (!C568800MCl.LJ()) {
            final Request request = chain.request();
            C580930Mjg.LIZIZ(new Runnable() { // from class: X.14td
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Context contextLIZJ = C1740710vI2.LIZJ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(request.getPath());
                    sb.append(" 在登录之前调用，请确认是否复合，具体情况请联系huyuanpeng.mock");
                    C1745020vOz.LJIIIIZZ(contextLIZJ, StringBuilderCache.release(sb), 0, 12);
                }
            });
        }
        SsResponse<?> ssResponseProceed = chain.proceed(chain.request());
        Intrinsics.checkNotNullExpressionValue(ssResponseProceed, "proceed(...)");
        return ssResponseProceed;
    }
}
