package com.ss.android.ugc.aweme.network;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes53.dex */
public final class GetResponseHeaderInterceptor implements Interceptor {
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) {
        Header header;
        Intrinsics.checkNotNullParameter(chain, "chain");
        try {
            SsResponse<?> ssResponseProceed = chain.proceed(chain.request());
            String path = chain.request().getPath();
            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
            if (!StringsKt__StringsKt.contains$default((CharSequence) path, (CharSequence) "/aweme/v2/medium_related/feed/", false, 2, (Object) null)) {
                return ssResponseProceed;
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
            }
            return ssResponseProceed;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.n.get82", "int", "java/lang/Throwable", ProfileManager.VERSION);
            throw th;
        }
    }
}
