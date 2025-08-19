package com.ss.android.ugc.aweme.live.vs;

import Y.AConsumerS106S0100000_19;
import com.bytedance.live.vs.VSPVApi;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.services.IRetrofitService;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.response.Response;
import com.ss.android.ugc.aweme.services.RetrofitService;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class VSLogHelper {
    public static final VSPVApi LIZLLL;
    public final HashMap<String, String> LIZ;
    public final Map<String, String> LIZIZ;
    public final HashMap<String, String> LIZJ;

    public final Map<String, String> LIZ() {
        return this.LIZJ;
    }

    static {
        IRetrofitService iRetrofitServiceCreateIRetrofitServicebyMonsterPlugin = RetrofitService.createIRetrofitServicebyMonsterPlugin(false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(Live.getLiveDomain());
        Object objCreate = iRetrofitServiceCreateIRetrofitServicebyMonsterPlugin.createNewRetrofit(StringBuilderCache.release(sb)).create(VSPVApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZLLL = (VSPVApi) objCreate;
    }

    public final void LIZIZ() {
        Observable<Response<Object>> observableSubscribeOn;
        Observable<Response<Object>> observableObserveOn;
        Observable<Response<Object>> observableReportPV = LIZLLL.reportPV(this.LIZIZ);
        if (observableReportPV != null && (observableSubscribeOn = observableReportPV.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
            observableObserveOn.subscribe(new AConsumerS106S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(397), 173), new AConsumerS106S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(398), 173));
        }
    }

    public VSLogHelper(HashMap map, Map map2) {
        this.LIZ = map;
        this.LIZIZ = map2;
        this.LIZJ = map;
    }
}
