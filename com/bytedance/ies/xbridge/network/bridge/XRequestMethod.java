package com.bytedance.ies.xbridge.network.bridge;

import X.C0KRP;
import X.C0KRZ;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostLogDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime;
import com.bytedance.ies.xbridge.network.bridge.XRequestMethod;
import com.bytedance.ies.xbridge.network.model.XRequestMethodParamModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class XRequestMethod extends C0KRP {

    public interface IRequestInterceptor {
        void intercept(XRequestMethodParamModel xRequestMethodParamModel);
    }

    public enum RequestMethodType {
        GET(FetchV3Method.METHOD_GET),
        POST("post"),
        PUT("put"),
        DELETE("delete"),
        UNSUPPORTED("unsupported");

        public static final C0KRZ Companion = new Object() { // from class: X.0KRZ
        };
        public final String method;

        public final String getMethod() {
            return this.method;
        }

        RequestMethodType(String str) {
            this.method = str;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x010c  */
    @Override // X.C0KRP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(final com.bytedance.ies.xbridge.network.model.XRequestMethodParamModel r24, final X.C0KRO r25, final com.bytedance.ies.xbridge.XBridgePlatformType r26) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xbridge.network.bridge.XRequestMethod.LIZ(com.bytedance.ies.xbridge.network.model.XRequestMethodParamModel, X.0KRO, com.bytedance.ies.xbridge.XBridgePlatformType):void");
    }

    public final void LIZJ(final String str, final int i, final String str2, final String str3, final String str4, final Integer num) {
        provideContext(XBaseRuntime.class);
        XBaseRuntime.Companion.getINSTANCE();
        ExecutorService normalExecutor = TTExecutors.getNormalExecutor();
        Intrinsics.checkNotNullExpressionValue(normalExecutor, "getNormalExecutor()");
        normalExecutor.execute(new Runnable() { // from class: X.0KPQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int iIntValue;
                XBaseRuntime instance;
                IHostLogDepend iHostLogDepend;
                String str5 = str;
                String str6 = str2;
                Integer num2 = num;
                int i2 = i;
                String str7 = str3;
                String str8 = str4;
                XRequestMethod xRequestMethod = this;
                try {
                    Pair[] pairArr = new Pair[6];
                    pairArr[0] = TuplesKt.to("method", str5);
                    pairArr[1] = TuplesKt.to("url", str6);
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    } else {
                        iIntValue = -1;
                    }
                    pairArr[2] = TuplesKt.to("statusCode", Integer.valueOf(iIntValue));
                    pairArr[3] = TuplesKt.to("requestErrorCode", Integer.valueOf(i2));
                    pairArr[4] = TuplesKt.to("requestErrorMsg", str7);
                    pairArr[5] = TuplesKt.to("platform", str8);
                    Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                    xRequestMethod.getClass();
                    XBaseRuntime xBaseRuntime = (XBaseRuntime) xRequestMethod.provideContext(XBaseRuntime.class);
                    Unit unitReportJSBFetchError = null;
                    if ((xBaseRuntime != null && (iHostLogDepend = xBaseRuntime.LIZIZ) != null) || ((instance = XBaseRuntime.Companion.getINSTANCE()) != null && (iHostLogDepend = instance.LIZIZ) != null)) {
                        unitReportJSBFetchError = iHostLogDepend.reportJSBFetchError(xRequestMethod.getContextProviderFactory(), mapMutableMapOf);
                    }
                    Result.m1866constructorimpl(unitReportJSBFetchError);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.xb.n.br.XRequestMethod$reportJSBFetchError$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        });
    }
}
