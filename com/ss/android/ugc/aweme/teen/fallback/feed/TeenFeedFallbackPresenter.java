package com.ss.android.ugc.aweme.teen.fallback.feed;

import X.C1300330jpk;
import Y.AConsumerS115S0100000_28;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.teen.fallback.feed.api.TeenFallbackFeedApi;
import com.ss.android.ugc.aweme.teen.fallback.fragments.TeenRecommendFallbackFragment;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenFeedFallbackPresenter {
    public final Lazy LIZ;
    public Disposable LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;

    public final C1300330jpk LIZ() {
        return (C1300330jpk) this.LIZ.getValue();
    }

    public final void LIZIZ() {
        if (!this.LIZLLL && !this.LIZJ) {
            this.LIZLLL = true;
            Pair pair = new Pair(1, ProfileManager.VERSION);
            TeenFallbackFeedApi.FallbackRetrofitApi fallbackRetrofitApi = TeenFallbackFeedApi.LIZ;
            int iIntValue = ((Number) pair.getFirst()).intValue();
            String birthday = (String) pair.getSecond();
            Intrinsics.checkNotNullParameter(birthday, "birthday");
            this.LIZIZ = TeenFallbackFeedApi.LIZ.fetchRecommendFeed(0, 2, Integer.valueOf(iIntValue), birthday, "").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 468), 111), new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 469), 111));
        }
    }

    public final void LIZJ() {
        if (this.LIZJ) {
            return;
        }
        this.LIZJ = true;
        Pair pair = new Pair(1, ProfileManager.VERSION);
        TeenFallbackFeedApi.FallbackRetrofitApi fallbackRetrofitApi = TeenFallbackFeedApi.LIZ;
        int iIntValue = ((Number) pair.getFirst()).intValue();
        String birthday = (String) pair.getSecond();
        Intrinsics.checkNotNullParameter(birthday, "birthday");
        this.LIZIZ = TeenFallbackFeedApi.LIZ.fetchRecommendFeed(0, 1, Integer.valueOf(iIntValue), birthday, "").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 470), 111), new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 471), 111));
    }

    public TeenFeedFallbackPresenter(TeenRecommendFallbackFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(fragment, 795));
    }
}
