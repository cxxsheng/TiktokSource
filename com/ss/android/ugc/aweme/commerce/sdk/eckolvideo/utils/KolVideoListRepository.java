package com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.utils;

import X.C1046970dF6;
import X.C1046980dF7;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.jedi.model.repository.Repository;
import com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.api.ECKolVideoApi;
import com.ss.android.ugc.aweme.commerce.sdk.feed.kolvideo.ECKolVideoListApi;
import com.ss.android.ugc.aweme.commerce.sdk.feed.kolvideo.ECKolVideoListResponse;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;

/* loaded from: classes18.dex */
public final class KolVideoListRepository extends Repository {
    public static final KolVideoListRepository a = new KolVideoListRepository();
    public static final ECKolVideoListApi b;
    public static final ECKolVideoApi c;

    static {
        ECKolVideoListApi.LIZ.getClass();
        b = C1046980dF7.LIZ();
        ECKolVideoApi.LIZ.getClass();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://aweme.snssdk.com").build().create(ECKolVideoApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        c = (ECKolVideoApi) objCreate;
    }

    public static Observable LJJI(C1046970dF6 requestParams) {
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        Observable<ECKolVideoListResponse> observableSubscribeOn = b.queryVideos(requestParams.LIZ, requestParams.LIZIZ, requestParams.LIZJ, requestParams.LIZLLL, requestParams.LJ, requestParams.LJFF).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }

    public static Object LJJ(C1046970dF6 c1046970dF6, Continuation continuation) {
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new KolVideoListRepository$loadMoreVideos$2(c1046970dF6, null), continuation);
    }
}
