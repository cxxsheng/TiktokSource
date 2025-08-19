package com.ss.android.ugc.aweme.ml.video.channel.network.interceptor;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.ugc.aweme.ml.video.channel.network.api.MLVideoChannelApi;
import com.ss.android.ugc.aweme.ml.video.channel.network.response.MLViewChannelResponse;
import com.ss.ugc.aweme.DouyinSelectAbConf;
import com.ss.ugc.aweme.RelatedFeedExtraStruct;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes42.dex */
public final class FeedDiggRecallInterceptor implements Interceptor {
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) throws Exception {
        long j;
        DouyinSelectAbConf douyinSelectAbConf;
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        try {
            SsResponse<?> ssResponseProceed = chain.proceed(request);
            MLVideoChannelApi.Companion companion = MLVideoChannelApi.LIZ;
            companion.getClass();
            if (MLVideoChannelApi.Companion.LIZLLL) {
                Intrinsics.checkNotNull(ssResponseProceed);
                return ssResponseProceed;
            }
            String path = request.getPath();
            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
            if (!StringsKt__StringsKt.contains$default((CharSequence) path, (CharSequence) "/aweme/v2/medium/channel/feed/", false, 2, (Object) null)) {
                String path2 = request.getPath();
                Intrinsics.checkNotNullExpressionValue(path2, "getPath(...)");
                if (!StringsKt__StringsKt.contains$default((CharSequence) path2, (CharSequence) "/aweme/v2/medium/channel/light/feed/", false, 2, (Object) null)) {
                    Intrinsics.checkNotNull(ssResponseProceed);
                    return ssResponseProceed;
                }
            }
            Object objBody = ssResponseProceed.body();
            if (objBody instanceof MLViewChannelResponse) {
                RelatedFeedExtraStruct relatedFeedExtraStructLJJLIIIJLLLLLLLZ = ((MLViewChannelResponse) objBody).LJJLIIIJLLLLLLLZ();
                if (relatedFeedExtraStructLJJLIIIJLLLLLLLZ != null && (douyinSelectAbConf = relatedFeedExtraStructLJJLIIIJLLLLLLLZ.abConf) != null) {
                    j = douyinSelectAbConf.diggRecallBtn;
                } else {
                    j = -1;
                }
                companion.getClass();
                MLVideoChannelApi.Companion.LIZLLL = true;
                Keva.getRepo("jx_feed_digg_recall").storeInt("switch_digg", (int) j);
            }
            Intrinsics.checkNotNull(ssResponseProceed);
            return ssResponseProceed;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.n.int2.FeedDiggRecallInterceptor", "int", "java/lang/Exception", ProfileManager.VERSION);
            throw e;
        }
    }
}
