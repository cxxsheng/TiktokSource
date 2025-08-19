package com.bytedance.locallife.aweme.groupon.bizmodule.feed.vh;

import X.C0G0F;
import X.C0G5W;
import X.C1002310c54;
import X.C979750bUg;
import X.C979760bUh;
import Y.AConsumerS110S0100000_23;
import Y.AOSubscribeS49S0201000_19;
import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS42S0301000_23;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyDualFeedViewModel extends C979760bUh {
    public final Lazy b = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS854S0100000_23(this, 50));
    public NearbyPageType c = NearbyPageType.TAB_NEARBY;
    public final MutableLiveData<String> d = new MutableLiveData<>();
    public final MutableLiveData<String> e = new MutableLiveData<>();
    public final MutableLiveData<Aweme> f = new MutableLiveData<>();

    public final void Zk1(boolean z) {
        String str;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderNewBuilder.appendParam("result", str);
        eventMapBuilderNewBuilder.appendParam("page_type", C979750bUg.LIZLLL(this.c));
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("nearby_feed_dual_digg_monitor", mapBuilder);
    }

    public final void Yk1(Context context, Aweme aweme, int i) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        C0G5W c0g5w = (C0G5W) this.b.getValue();
        c0g5w.getClass();
        Observable observableCreate = Observable.create(new AOSubscribeS49S0201000_19(i, c0g5w, aweme, 0));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        Observable observableLIZIZ = C0G0F.LIZIZ(observableCreate);
        Intrinsics.checkNotNullParameter(observableLIZIZ, "<this>");
        Observable observableObserveOn = observableLIZIZ.observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        Disposable disposableSubscribe = observableObserveOn.subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS907S0100000_23(this, 52), 8), new AConsumerS110S0100000_23((Function1) new ALambdaS42S0301000_23(this, aweme, i, context, 0), 8));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.a.add(disposableSubscribe);
    }
}
