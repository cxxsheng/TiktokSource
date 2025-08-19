package com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay;

import X.C0G0B;
import X.C1280830jKI;
import X.C1676500tcT;
import Y.AConsumerS120S0100000_33;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.ugc.aweme.network.ext.RetrofitFactoryExtKt;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.ss.android.ugc.aweme.feed.alien_card.frequency_control.FeedAlienCardControlDeleteCardOpt;
import com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardClickEventType;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedDirectPlayCardViewModel extends ViewModel {
    public final QLiveData<Boolean> a = new QLiveData<>();
    public final QLiveData<AlienCardClickEventType> b = new QLiveData<>();
    public final QLiveData<FeedInnerLandscapeAnimEvent> c = new QLiveData<>();
    public final Lazy d;
    public final QLiveData<Pair<Integer, Integer>> e;
    public final QLiveData<Integer> f;
    public final QLiveData<Pair<String, Boolean>> g;
    public final QLiveData<Boolean> h;
    public final QLiveData<Bundle> i;
    public final Lazy j;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Disposable disposable = ((C1676500tcT) this.j.getValue()).LIZ;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public FeedDirectPlayCardViewModel() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.d = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS300S0000000_4.get$arr$(755));
        this.e = new QLiveData<>();
        this.f = new QLiveData<>();
        this.g = new QLiveData<>();
        this.h = new QLiveData<>();
        this.i = new QLiveData<>();
        this.j = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS331S0000000_33.get$arr$(494));
    }

    public final void Yk1(FeedDirectPlayCardInfo feedDirectPlayCardInfo, FeedGameEvent feedGameEvent) {
        String appId;
        Integer gameScene;
        Intrinsics.checkNotNullParameter(feedGameEvent, "feedGameEvent");
        C1676500tcT c1676500tcT = (C1676500tcT) this.j.getValue();
        c1676500tcT.getClass();
        if (!Intrinsics.areEqual(FeedDirectPlayGameConfig.LIZ().LIZLLL(), Boolean.FALSE) && FeedAlienCardControlDeleteCardOpt.LIZ()) {
            String appId2 = HostAppInfoUtil.getHostInfo().getAppId();
            String deviceId = HostAppInfoUtil.getHostInfo().getDeviceId(appId2);
            FeedDirectPlayCardApi.LIZ.getClass();
            Object objCreate = RetrofitFactoryExtKt.createRetrofit("https://minigame.zijieapi.com/mgplatform").create(FeedDirectPlayCardApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            FeedDirectPlayCardApi feedDirectPlayCardApi = (FeedDirectPlayCardApi) objCreate;
            Intrinsics.checkNotNull(appId2);
            Intrinsics.checkNotNull(deviceId);
            String strLIZLLL = C1280830jKI.LIZLLL();
            if (strLIZLLL == null) {
                strLIZLLL = "";
            }
            Long feedGameId = null;
            if (feedDirectPlayCardInfo != null) {
                feedGameId = feedDirectPlayCardInfo.getFeedGameId();
                appId = feedDirectPlayCardInfo.getAppId();
                gameScene = feedDirectPlayCardInfo.getGameScene();
            } else {
                appId = null;
                gameScene = null;
            }
            c1676500tcT.LIZ = C0G0B.LIZ(feedDirectPlayCardApi.syncFeedGameStatus(appId2, deviceId, strLIZLLL, feedGameId, appId, gameScene, feedGameEvent.getEvent())).subscribe(new AConsumerS120S0100000_33((Function1) AFLambdaS391S0000000_33.get$arr$(169), 54), new AConsumerS120S0100000_33((Function1) AFLambdaS378S0000000_20.get$arr$(165), 54), new Action() { // from class: X.0tcV
                @Override // io.reactivex.functions.Action
                public final void run() {
                }
            });
        }
    }
}
