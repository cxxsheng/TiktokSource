package com.ss.android.ugc.aweme.collect.opt;

import X.C1914680zod;
import Y.AConsumerS124S0100000_37;
import Y.AFunctionS469S0100000_37;
import com.bytedance.ies.ugc.aweme.dito.DitoCommonApi;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import io.reactivex.ObservableEmitter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PreReqSubTabHelper {
    public final DitoViewModel LIZ;
    public final String LIZIZ;
    public ObservableEmitter<C1914680zod> LIZJ;
    public C1914680zod LIZLLL;
    public Throwable LJ;

    public PreReqSubTabHelper(DitoViewModel viewModel, String requestKey) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(requestKey, "requestKey");
        this.LIZ = viewModel;
        this.LIZIZ = requestKey;
    }

    public final void LIZ(String cachePath, Map<String, ? extends Object> cacheParams) {
        Intrinsics.checkNotNullParameter(cachePath, "cachePath");
        Intrinsics.checkNotNullParameter(cacheParams, "cacheParams");
        ((DitoCommonApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(DitoCommonApi.class)).getDitoData(cachePath, cacheParams).map(new AFunctionS469S0100000_37((Function1) AFLambdaS395S0000000_37.get$arr$(50), 7)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS124S0100000_37((Function1) new ALambdaS921S0100000_37(this, 327), 32), new AConsumerS124S0100000_37((Function1) new ALambdaS921S0100000_37(this, 328), 32));
    }
}
