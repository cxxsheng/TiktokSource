package com.ss.android.ugc.aweme.ml.video.channel.network.interceptor;

import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.ugc.aweme.commercialize.service.FeedAdServiceImpl;
import com.ss.android.ugc.aweme.ml.video.channel.network.response.MLViewChannelResponse;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;

/* loaded from: classes21.dex */
public final class AdFeedAwemeReceiveProcessInterceptor implements Interceptor {
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) throws NumberFormatException {
        int i;
        String strQueryParameter;
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        SsResponse<?> ssResponseProceed = chain.proceed(request);
        if (ssResponseProceed != null) {
            try {
                Object objBody = ssResponseProceed.body();
                if (objBody instanceof MLViewChannelResponse) {
                    HttpUrl httpUrl = HttpUrl.parse(request.getUrl());
                    if (httpUrl != null && (strQueryParameter = httpUrl.queryParameter("pull_type")) != null) {
                        i = Integer.parseInt(strQueryParameter);
                    } else {
                        i = 0;
                    }
                    FeedAdServiceImpl.LIZLLL().LIZJ(Integer.valueOf(i), ((MLViewChannelResponse) objBody).getFeedList());
                    return ssResponseProceed;
                }
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.n.int2.AdFeedAwemeReceiveProcessInterceptor", "int", "java/lang/NumberFormatException", ProfileManager.VERSION);
                Log.e("AdFeedAwemeReceiveProcessInterceptor", "pull_type is not int");
            }
        }
        return ssResponseProceed;
    }
}
