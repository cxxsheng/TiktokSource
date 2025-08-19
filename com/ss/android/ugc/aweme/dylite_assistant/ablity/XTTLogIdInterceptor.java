package com.ss.android.ugc.aweme.dylite_assistant.ablity;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.intercept.Interceptor;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes53.dex */
public final class XTTLogIdInterceptor implements Interceptor {
    public static String a = "";

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) {
        String name;
        Header header;
        Header header2;
        Intrinsics.checkNotNullParameter(chain, "chain");
        SsResponse<?> ssResponseProceed = chain.proceed(chain.request());
        try {
            List<Header> listHeaders = ssResponseProceed.headers();
            Intrinsics.checkNotNullExpressionValue(listHeaders, "headers(...)");
            for (Object obj : listHeaders) {
                String value = null;
                if ((obj instanceof Header) && (header2 = (Header) obj) != null) {
                    name = header2.getName();
                } else {
                    name = null;
                }
                if (StringsKt__StringsJVMKt.equals("X-Tt-Logid", name, true)) {
                    if ((obj instanceof Header) && (header = (Header) obj) != null) {
                        value = header.getValue();
                    }
                    a = value;
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dyl.abl.xtt", "int", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        Intrinsics.checkNotNull(ssResponseProceed);
        return ssResponseProceed;
    }
}
