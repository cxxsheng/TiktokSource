package com.ss.android.ugc.aweme.ml.video.channel.network.interceptor;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.ugc.aweme.ml.video.channel.network.response.MLViewChannelResponse;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes3.dex */
public final class MLResponseHeaderInterceptor implements Interceptor {
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) {
        Header header;
        String lowerCase;
        Intrinsics.checkNotNullParameter(chain, "chain");
        try {
            SsResponse<?> ssResponseProceed = chain.proceed(chain.request());
            String path = chain.request().getPath();
            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
            if (!StringsKt__StringsKt.contains$default((CharSequence) path, (CharSequence) "/aweme/v2/medium/channel/feed/", false, 2, (Object) null)) {
                String path2 = chain.request().getPath();
                Intrinsics.checkNotNullExpressionValue(path2, "getPath(...)");
                if (!StringsKt__StringsKt.contains$default((CharSequence) path2, (CharSequence) "/aweme/v2/medium/channel/light/feed/", false, 2, (Object) null)) {
                    return ssResponseProceed;
                }
            }
            Object objBody = ssResponseProceed.body();
            if (objBody instanceof MLViewChannelResponse) {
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
                    String name = header.getName();
                    if (name != null) {
                        lowerCase = name.toLowerCase();
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    } else {
                        lowerCase = null;
                    }
                    if (Intrinsics.areEqual(lowerCase, "provider")) {
                        value = header.getValue();
                        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                        break;
                    }
                }
                ((MLViewChannelResponse) objBody).LJJLIIJ(value);
                return ssResponseProceed;
            }
            return ssResponseProceed;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.n.int2.mlr3", "int", "java/lang/Throwable", ProfileManager.VERSION);
            throw th;
        }
    }
}
