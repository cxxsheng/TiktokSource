package com.ss.android.ugc.aweme.feed.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class FeedCacheHeaderInterceptor implements Interceptor {
    public static final FeedCacheHeaderInterceptor a = new FeedCacheHeaderInterceptor();
    public static final Map<String, String> b = new ConcurrentHashMap();

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) {
        List<Header> listHeaders;
        String lowerCase;
        FeedItemList feedItemList;
        LogPbBean logPb;
        String imprId;
        if (chain == null) {
            return null;
        }
        SsResponse<?> ssResponseProceed = chain.proceed(chain.request());
        if (ssResponseProceed != null && (listHeaders = ssResponseProceed.headers()) != null) {
            for (Header header : listHeaders) {
                String name = header.getName();
                if (name != null) {
                    Locale locale = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                    lowerCase = name.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                } else {
                    lowerCase = null;
                }
                if (Intrinsics.areEqual("provider", lowerCase)) {
                    Object objBody = ssResponseProceed.body();
                    if ((objBody instanceof FeedItemList) && (feedItemList = (FeedItemList) objBody) != null && (logPb = feedItemList.getLogPb()) != null && (imprId = logPb.getImprId()) != null) {
                        ((ConcurrentHashMap) b).put(imprId, header.getValue());
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("provider: ");
                        sb.append(imprId);
                        sb.append(' ');
                        sb.append(header.getValue());
                        StringBuilderCache.release(sb);
                    }
                }
            }
        }
        return ssResponseProceed;
    }
}
