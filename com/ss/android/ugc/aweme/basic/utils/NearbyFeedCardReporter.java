package com.ss.android.ugc.aweme.basic.utils;

import X.C03WC;
import X.C960690azw;
import X.C972830bJW;
import Y.AConsumerS110S0100000_23;
import Y.AFunctionS456S0100000_23;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.ALambdaS496S0200000_23;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes17.dex */
public final class NearbyFeedCardReporter {
    public static final C972830bJW<NearbyFeedCardReporter> LIZJ = new C972830bJW<>(AFLambdaS381S0000000_23.get$arr$(110));
    public final NearbyPageType LIZ;
    public final NearbyFeedCardApi LIZIZ;

    public interface NearbyFeedCardApi {
        @POST("/aweme/v1/nearby/feed/report/")
        Observable<BaseResponse> reportFeedCardShow(@Body C960690azw c960690azw);
    }

    public NearbyFeedCardReporter(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
        this.LIZIZ = (NearbyFeedCardApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(NearbyFeedCardApi.class);
    }

    public final void LIZ(Aweme aweme, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        if (this.LIZ != NearbyPageType.TAB_NEARBY || aweme.isNearbyClientShow) {
            return;
        }
        Disposable disposableSubscribe = Observable.just(aweme).subscribeOn(Schedulers.io()).flatMap(new AFunctionS456S0100000_23(new ALambdaS496S0200000_23(aweme, this, 26), 5)).subscribe(new AConsumerS110S0100000_23((Function1) AFLambdaS381S0000000_23.get$arr$(111), 24), new AConsumerS110S0100000_23((Function1) AFLambdaS381S0000000_23.get$arr$(112), 24));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        C03WC.LIZIZ(disposableSubscribe, lifecycleOwner);
    }
}
