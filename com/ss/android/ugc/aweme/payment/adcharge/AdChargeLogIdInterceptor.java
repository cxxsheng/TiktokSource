package com.ss.android.ugc.aweme.payment.adcharge;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes21.dex */
public final class AdChargeLogIdInterceptor implements Interceptor {
    public static String a = "";
    public static String b = "";

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) {
        String name;
        String value;
        Header header;
        String value2;
        Header header2;
        Header header3;
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        String url = request.getUrl();
        Intrinsics.checkNotNullExpressionValue(url, "getUrl(...)");
        boolean zContains$default = StringsKt__StringsKt.contains$default((CharSequence) url, (CharSequence) "/webcast/paid/get_send_award_config/", false, 2, (Object) null);
        String url2 = request.getUrl();
        Intrinsics.checkNotNullExpressionValue(url2, "getUrl(...)");
        boolean zContains$default2 = StringsKt__StringsKt.contains$default((CharSequence) url2, (CharSequence) "/webcast/paid/send_award/", false, 2, (Object) null);
        if (zContains$default) {
            a = null;
        }
        if (zContains$default2) {
            b = null;
        }
        SsResponse<?> ssResponseProceed = chain.proceed(request);
        if (!zContains$default && !zContains$default2) {
            Intrinsics.checkNotNull(ssResponseProceed);
            return ssResponseProceed;
        }
        try {
            List<Header> listHeaders = ssResponseProceed.headers();
            Intrinsics.checkNotNullExpressionValue(listHeaders, "headers(...)");
            for (Object obj : listHeaders) {
                if ((obj instanceof Header) && (header3 = (Header) obj) != null) {
                    name = header3.getName();
                } else {
                    name = null;
                }
                if (StringsKt__StringsJVMKt.equals("X-Tt-Logid", name, true)) {
                    String url3 = request.getUrl();
                    Intrinsics.checkNotNullExpressionValue(url3, "getUrl(...)");
                    if (StringsKt__StringsKt.contains$default((CharSequence) url3, (CharSequence) "/webcast/paid/get_send_award_config/", false, 2, (Object) null)) {
                        if ((obj instanceof Header) && (header = (Header) obj) != null) {
                            value = header.getValue();
                        } else {
                            value = null;
                        }
                        a = value;
                    } else {
                        if ((obj instanceof Header) && (header2 = (Header) obj) != null) {
                            value2 = header2.getValue();
                        } else {
                            value2 = null;
                        }
                        b = value2;
                    }
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pay.adc.adc23", "int", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        Intrinsics.checkNotNull(ssResponseProceed);
        return ssResponseProceed;
    }
}
