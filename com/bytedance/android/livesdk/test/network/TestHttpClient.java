package com.bytedance.android.livesdk.test.network;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Retrofit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class TestHttpClient {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(93));
    public static final String LIZIZ = "https://livelab.web.bytedance.net";
    public static final Lazy LIZJ;
    public static final IHttpApi LIZLLL;

    static {
        IHttpApi iHttpApi;
        Retrofit retrofit;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(467));
        LIZJ = lazy;
        try {
            retrofit = (Retrofit) lazy.getValue();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.tes.n.TestHttpClient", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.e("HttpClient", "create retrofit error", th);
        }
        if (retrofit != null) {
            iHttpApi = (IHttpApi) retrofit.create(IHttpApi.class);
            if (iHttpApi == null) {
                Object service = LiveClient.get().getService(IHttpApi.class);
                Intrinsics.checkNotNullExpressionValue(service, "getService(...)");
                iHttpApi = (IHttpApi) service;
            }
        } else {
            Object service2 = LiveClient.get().getService(IHttpApi.class);
            Intrinsics.checkNotNullExpressionValue(service2, "getService(...)");
            iHttpApi = (IHttpApi) service2;
        }
        LIZLLL = iHttpApi;
    }
}
