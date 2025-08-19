package com.ss.android.ugc.aweme.virgo.biz.platform;

import Y.AConsumerS97S0100000_9;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class PlatformManager {
    public static void LIZ(String baseUrl, String path) {
        Observable<String> observableObserveOn;
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(path, "path");
        Observable<String> observableSubscribeOn = ((PlatformApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(baseUrl).build().create(PlatformApi.class)).getOptiDataConfig(path).subscribeOn(Schedulers.io());
        if (observableSubscribeOn != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
            observableObserveOn.subscribe(new AConsumerS97S0100000_9((Function1) AFLambdaS362S0000000_9.get$arr$(570), 99), new AConsumerS97S0100000_9((Function1) AFLambdaS362S0000000_9.get$arr$(571), 99), new Action() { // from class: X.0GAb
                @Override // io.reactivex.functions.Action
                public final void run() {
                }
            });
        }
    }
}
