package com.ss.android.ugc.aweme.ad.lynxprefetch;

import X.C19779812Kj;
import X.InterfaceC1572150quA;
import Y.AConsumerS118S0100000_31;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS82S1000000_31;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.GET;
import retrofit2.http.Url;

/* loaded from: classes26.dex */
public final class AdLynxPrefetchApi {
    public static Disposable LIZ;
    public static final LynxPrefetchApi LIZIZ;
    public static final AdLynxPrefetchApi$responseMap$1 LIZJ;

    public interface LynxPrefetchApi {
        @GET
        Observable<String> requestData(@Url String str);
    }

    static {
        LynxPrefetchApi lynxPrefetchApi;
        InterfaceC1572150quA interfaceC1572150quALIZ = C19779812Kj.LIZ.LIZ();
        if (interfaceC1572150quALIZ != null) {
            lynxPrefetchApi = (LynxPrefetchApi) interfaceC1572150quALIZ.LIZ(LynxPrefetchApi.class);
        } else {
            lynxPrefetchApi = null;
        }
        LIZIZ = lynxPrefetchApi;
        LIZJ = new AdLynxPrefetchApi$responseMap$1();
    }

    public static void LIZ(String jsonUrl) {
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(jsonUrl, "jsonUrl");
        LynxPrefetchApi lynxPrefetchApi = LIZIZ;
        if (lynxPrefetchApi != null) {
            disposableSubscribe = lynxPrefetchApi.requestData(jsonUrl).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS118S0100000_31((Function1) new ALambdaS82S1000000_31(jsonUrl, 7), 17), new AConsumerS118S0100000_31((Function1) AFLambdaS356S0000000_4.get$arr$(166), 17));
        } else {
            disposableSubscribe = null;
        }
        LIZ = disposableSubscribe;
    }
}
