package com.ss.android.ugc.aweme.aigc.net.base;

import bytekn.foundation.logger.Log;
import com.bytedance.frameworks.baselib.network.http.BaseRequestContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.ttnet.http.RequestContext;
import com.ss.android.ugc.aweme.property.ToolsAigcLoraP2PTimeOutTime;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes21.dex */
public final class AIGCCommonTimeOutInterceptor implements Interceptor {
    public final Long a;

    public AIGCCommonTimeOutInterceptor() {
        this(null);
    }

    public AIGCCommonTimeOutInterceptor(Long l) {
        this.a = l;
    }

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) {
        long jLIZ;
        BaseRequestContext baseRequestContext;
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request host ");
        sb.append(request.getHost());
        log.d("aigc_sync", StringBuilderCache.release(sb));
        String host = request.getHost();
        Intrinsics.checkNotNullExpressionValue(host, "getHost(...)");
        if (StringsKt__StringsKt.contains$default((CharSequence) "https://aweme-aigc.zijieapi.com", (CharSequence) host, false, 2, (Object) null)) {
            Object extraInfo = request.getExtraInfo();
            if (extraInfo == null) {
                extraInfo = new RequestContext();
                request.setExtraInfo(extraInfo);
            }
            Long l = this.a;
            if (l != null) {
                jLIZ = l.longValue();
            } else {
                jLIZ = ToolsAigcLoraP2PTimeOutTime.LIZ() * 1000;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("aigc_core request host:");
            sb2.append(request.getHost());
            sb2.append(" timeOut:");
            sb2.append(jLIZ);
            log.d("aigc_sync", StringBuilderCache.release(sb2));
            if ((extraInfo instanceof BaseRequestContext) && (baseRequestContext = (BaseRequestContext) extraInfo) != null) {
                baseRequestContext.protect_timeout = jLIZ;
                baseRequestContext.socket_connect_timeout = jLIZ;
                baseRequestContext.socket_read_timeout = jLIZ;
                baseRequestContext.socket_write_timeout = jLIZ;
            }
        }
        SsResponse<?> ssResponseProceed = chain.proceed(request);
        Intrinsics.checkNotNullExpressionValue(ssResponseProceed, "proceed(...)");
        return ssResponseProceed;
    }
}
