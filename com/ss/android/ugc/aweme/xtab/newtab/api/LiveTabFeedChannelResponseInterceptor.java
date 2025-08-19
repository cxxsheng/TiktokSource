package com.ss.android.ugc.aweme.xtab.newtab.api;

import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Response;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.ugc.aweme.xtab.newtab.response.LiveTabFeedChannelResponse;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class LiveTabFeedChannelResponseInterceptor implements Interceptor {
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) {
        String value;
        Response responseRaw;
        List<Header> listHeaders;
        Header header;
        Intrinsics.checkNotNullParameter(chain, "chain");
        SsResponse<?> ssResponseProceed = chain.proceed(chain.request());
        Object objBody = null;
        if (ssResponseProceed != null && (responseRaw = ssResponseProceed.raw()) != null && (listHeaders = responseRaw.headers("X-Tt-Logid")) != null && listHeaders.size() > 0 && (header = listHeaders.get(0)) != null) {
            value = header.getValue();
        } else {
            value = null;
        }
        if (ssResponseProceed != null) {
            objBody = ssResponseProceed.body();
        }
        if ((objBody instanceof LiveTabFeedChannelResponse) && value != null) {
            ((LiveTabFeedChannelResponse) objBody).b = value;
        }
        Intrinsics.checkNotNull(ssResponseProceed);
        return ssResponseProceed;
    }
}
