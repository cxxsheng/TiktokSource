package com.ss.android.ugc.aweme.goldbooster.api;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradeFeedTaskGuideService;
import com.ss.android.ugc.aweme.goldbooster.commontaskcard.FeedTaskCardModel;
import com.ss.android.ugc.aweme.goldbooster.taskguidecard.FeedTaskGuideCardManager;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes19.dex */
public final class XTTLogIdInterceptor implements Interceptor {
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) {
        String name;
        Header header;
        Header header2;
        Header header3;
        Intrinsics.checkNotNullParameter(chain, "chain");
        SsResponse<?> ssResponseProceed = chain.proceed(chain.request());
        try {
            List<Header> listHeaders = ssResponseProceed.headers();
            Intrinsics.checkNotNullExpressionValue(listHeaders, "headers(...)");
            for (Object obj : listHeaders) {
                String value = null;
                if ((obj instanceof Header) && (header3 = (Header) obj) != null) {
                    name = header3.getName();
                } else {
                    name = null;
                }
                if (StringsKt__StringsJVMKt.equals("X-Tt-Logid", name, true)) {
                    if (DowngradeFeedTaskGuideService.LIZ().isUseNewFeedCardFrame()) {
                        boolean z = FeedTaskCardModel.LJFF;
                        if ((obj instanceof Header) && (header = (Header) obj) != null) {
                            value = header.getValue();
                        }
                        FeedTaskCardModel.LJII = value;
                    } else {
                        String str = FeedTaskGuideCardManager.LIZ;
                        if ((obj instanceof Header) && (header2 = (Header) obj) != null) {
                            value = header2.getValue();
                        }
                        FeedTaskGuideCardManager.LJ = value;
                    }
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.go.api.xtt", "int", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        Intrinsics.checkNotNull(ssResponseProceed);
        return ssResponseProceed;
    }
}
