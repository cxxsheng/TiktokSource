package com.ss.android.ugc.aweme.watchlater.component;

import X.AbstractC1397200mLz;
import X.C21629419e5;
import X.C564870Lys;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedPausePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.watchlater.experiment.WatchLaterProgressExp;
import com.ss.ugc.aweme.PlayProgressStruct;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes6.dex */
public final class WatchLaterFeedComponent extends AbsFeedComponent {
    public final IDetailFeedContext<FeedParam> j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Map<String, Long> f13698m;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "WatchLaterFeedComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent
    public void onInternalEvent(C21629419e5 c21629419e5) {
        super.onInternalEvent(c21629419e5);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent, X.InterfaceC2238708j8
    public /* bridge */ /* synthetic */ void onInternalEvent(Object obj) {
        onInternalEvent((C21629419e5) obj);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        Aweme aweme;
        String aid;
        IFeedViewHolder currentViewHolderP;
        super.onPageSelected(i);
        InterfaceC1659530tB6 feedContextNullable = this.j.getFeedContextNullable();
        String aid2 = null;
        if (feedContextNullable != null && (currentViewHolderP = feedContextNullable.getCurrentViewHolderP()) != null) {
            aweme = currentViewHolderP.getAweme();
        } else {
            aweme = null;
        }
        ((C564870Lys) this.k.getValue()).e.setValue(aweme);
        if (aweme != null) {
            aid2 = aweme.getAid();
        }
        if (Intrinsics.areEqual(aid2, this.j.LJJIL().getAid())) {
            Aweme value = ((C564870Lys) this.k.getValue()).c.getValue();
            if (value != null && (aid = value.getAid()) != null && aid.length() != 0) {
                ((C564870Lys) this.k.getValue()).c.setValue(aweme);
                return;
            }
            return;
        }
        ((C564870Lys) this.k.getValue()).c.setValue(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        FeedPlayerContext feedPlayerContext;
        InterfaceC1659530tB6 feedContextNullable = this.j.getFeedContextNullable();
        if (feedContextNullable != null && (feedPlayerContext = feedContextNullable.feedPlayerContext()) != null) {
            feedPlayerContext.observer(this.j.getActivity(), new AbstractC1397200mLz() { // from class: X.0M3u
                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
                public final long getFeedPlayerContextFlags() {
                    if (((Boolean) WatchLaterProgressExp.LIZ.getValue()).booleanValue()) {
                        return FeedPlayContextObserver.F0;
                    }
                    return FeedPlayContextObserver.F0 | FeedPlayContextObserver.FLAG_PausePlay | FeedPlayContextObserver.D0;
                }

                @Override // X.AbstractC1397200mLz, com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void LI(FeedPausePlayParam param) {
                    Aweme awemeById;
                    PlayProgressStruct playProgressStruct;
                    Intrinsics.checkNotNullParameter(param, "param");
                    Long l = (Long) ((LinkedHashMap) this.a.f13698m).get(param.getId());
                    if (l != null && (awemeById = AwemeService.LJIJI().getAwemeById(param.getId())) != null && (playProgressStruct = awemeById.playProgress) != null) {
                        playProgressStruct.playProgress = l.longValue();
                    }
                }

                @Override // X.AbstractC1397200mLz, com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void ip(FeedPlayCompletedParam param) {
                    String aid;
                    PlayProgressStruct playProgressStruct;
                    PlayProgressStruct playProgressStruct2;
                    Intrinsics.checkNotNullParameter(param, "param");
                    Aweme awemeById = AwemeService.LJIJI().getAwemeById(param.getId());
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onPlayCompleted, aid = ");
                    String aid2 = null;
                    if (awemeById != null) {
                        aid = awemeById.getAid();
                    } else {
                        aid = null;
                    }
                    sb.append(aid);
                    StringBuilderCache.release(sb);
                    if (awemeById != null && (playProgressStruct2 = awemeById.playProgress) != null) {
                        playProgressStruct2.watchTimes = param.LJII();
                    }
                    Map<String, Long> map = this.a.f13698m;
                    if (awemeById != null) {
                        aid2 = awemeById.getAid();
                    }
                    TypeIntrinsics.asMutableMap(map).remove(aid2);
                    if (awemeById != null && (playProgressStruct = awemeById.playProgress) != null) {
                        playProgressStruct.playProgress = 0L;
                    }
                }

                @Override // X.AbstractC1397200mLz, com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void VC(FeedPlayProgressParam param, String str) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (!((Boolean) WatchLaterProgressExp.LIZ.getValue()).booleanValue() && str != null) {
                        this.a.f13698m.put(str, Long.valueOf(param.LJ()));
                    }
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WatchLaterFeedComponent(InterfaceC1659530tB6 feedContext, IDetailFeedContext<FeedParam> detailFeedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        this.j = detailFeedContext;
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 715));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 716));
        this.f13698m = new LinkedHashMap();
    }
}
