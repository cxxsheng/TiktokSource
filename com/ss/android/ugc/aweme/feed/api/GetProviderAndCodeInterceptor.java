package com.ss.android.ugc.aweme.feed.api;

import X.C01EK;
import X.C1290650ja8;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class GetProviderAndCodeInterceptor implements Interceptor {
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) {
        SsResponse<?> ssResponseProceed;
        Header header;
        Intrinsics.checkNotNullParameter(chain, "chain");
        try {
            if (C01EK.LIZ()) {
                ssResponseProceed = chain.proceedWithoutHook(chain.request());
            } else {
                ssResponseProceed = chain.proceed(chain.request());
            }
            String value = "";
            Iterator<Header> it = ssResponseProceed.headers().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Header next = it.next();
                if (!(next instanceof Header) || (header = next) == null) {
                    break;
                }
                if (Intrinsics.areEqual(header.getName(), "provider")) {
                    value = header.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    break;
                }
            }
            Object objBody = ssResponseProceed.body();
            if (objBody instanceof FeedItemList) {
                ((FeedItemList) objBody).setProvider(value);
            } else if (objBody instanceof C1290650ja8) {
                ((C1290650ja8) objBody).LIZIZ(value);
            }
            Intrinsics.checkNotNull(ssResponseProceed);
            return ssResponseProceed;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.api.get112", "int", "java/lang/Throwable", ProfileManager.VERSION);
            throw th;
        }
    }
}
