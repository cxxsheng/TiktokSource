package com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.coinfeed.data.fetch;

import Y.AFunctionS470S0100000_38;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.coinfeed.data.api.ECMallMultiTabCoinFeedApi;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.coinfeed.data.idl.MallCoinFeedReq;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class ECMallMultiTabCoinFeedFetcher {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
    public boolean LIZIZ = true;

    public final Observable<FeedItemList> LIZ(MallCoinFeedReq mallCoinFeedReq) {
        Intrinsics.checkNotNullParameter(mallCoinFeedReq, "mallCoinFeedReq");
        Observable<FeedItemList> observableObserveOn = ((ECMallMultiTabCoinFeedApi) this.LIZ.getValue()).fetchMallCoinFeed(mallCoinFeedReq).subscribeOn(Schedulers.io()).map(new AFunctionS470S0100000_38(new ALambdaS922S0100000_38(this, 241), 8)).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }
}
