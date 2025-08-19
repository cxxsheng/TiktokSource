package com.ss.android.ugc.aweme.aggregation.presenter.widget;

import X.C1655440t4V;
import X.C1658250t92;
import X.InterfaceC1384330m1E;
import X.InterfaceC1655340t4L;
import X.InterfaceC1658600t9b;
import Y.AConsumerS120S0100000_33;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aggregation.presenter.widget.AggregatedDataPresenter;
import com.ss.android.ugc.aweme.aggregation.vm.StoryFeedViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.StoryGroupStruct;
import com.ss.android.ugc.aweme.feed.model.StoryStruct;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Action;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class AggregatedDataPresenter extends BaseAggregatedPresenter {
    public final CompositeDisposable LJIIIZ;
    public final C1655440t4V LJIIJ;

    @Override // com.ss.android.ugc.aweme.aggregation.presenter.widget.BaseAggregatedPresenter
    public final void LJIIJ() {
        String aid;
        StoryFeedViewModel storyFeedViewModelLJII = LJII();
        Aweme awemeLJIIIIZZ = LJIIIIZZ();
        if (awemeLJIIIIZZ != null) {
            aid = awemeLJIIIIZZ.getAid();
        } else {
            aid = null;
        }
        C1655440t4V callback = this.LJIIJ;
        storyFeedViewModelLJII.getClass();
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (aid != null) {
            storyFeedViewModelLJII.p.put(aid, callback);
            storyFeedViewModelLJII.j.get(aid);
        }
    }

    @Override // com.ss.android.ugc.aweme.aggregation.presenter.widget.BaseAggregatedPresenter
    public final void LJIIJJI() {
        String aid;
        StoryFeedViewModel storyFeedViewModelLJII = LJII();
        Aweme awemeLJIIIIZZ = LJIIIIZZ();
        if (awemeLJIIIIZZ != null) {
            aid = awemeLJIIIIZZ.getAid();
        } else {
            aid = null;
        }
        C1655440t4V callback = this.LJIIJ;
        storyFeedViewModelLJII.getClass();
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (aid != null) {
            storyFeedViewModelLJII.p.remove(aid);
        }
        this.LJIIIZ.dispose();
    }

    public final void LJIIL() {
        this.LJIIIZ.add(LJII().kl1(LJIIIIZZ()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS917S0100000_33(this, 133), 21), new AConsumerS120S0100000_33((Function1) AFLambdaS391S0000000_33.get$arr$(39), 21)));
    }

    @Override // com.ss.android.ugc.aweme.aggregation.presenter.widget.BaseAggregatedPresenter, X.InterfaceC1655650t4q
    public final void notifyDataSetChanged() {
        String aid;
        StoryGroupStruct storyGroup;
        List<StoryStruct> storyList;
        StoryStruct storyStruct;
        Aweme story;
        InterfaceC1384330m1E interfaceC1384330m1ELLJ;
        if (!LJII().il1(LJIIIIZZ(), LJI())) {
            Aweme awemeLJIIIIZZ = LJIIIIZZ();
            if (awemeLJIIIIZZ != null && (storyGroup = awemeLJIIIIZZ.getStoryGroup()) != null && (storyList = storyGroup.getStoryList()) != null && (storyStruct = (StoryStruct) CollectionsKt___CollectionsKt.firstOrNull((List) storyList)) != null && (story = storyStruct.getStory()) != null && (interfaceC1384330m1ELLJ = this.LIZ.LLJ()) != null) {
                interfaceC1384330m1ELLJ.LIZ(story);
            }
            LJII().jl1(LJIIIIZZ()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS917S0100000_33(this, 132), 21), new AConsumerS120S0100000_33((Function1) AFLambdaS391S0000000_33.get$arr$(38), 21), new Action() { // from class: X.0t4Y
                @Override // io.reactivex.functions.Action
                public final void run() {
                    C1658250t92.LIZ.log("AggregatedPlayerView", "loadProfileStoryList complete");
                }
            });
            return;
        }
        int iVq = LJII().Vq(LJIIIIZZ());
        List<Aweme> listMG = LJII().MG(LJIIIIZZ());
        C1658250t92 c1658250t92 = C1658250t92.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bind  wrappedAweme ");
        Aweme awemeLJIIIIZZ2 = LJIIIIZZ();
        if (awemeLJIIIIZZ2 != null) {
            aid = awemeLJIIIIZZ2.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(" currentPosition ");
        sb.append(iVq);
        sb.append(" count ");
        sb.append(listMG.size());
        c1658250t92.log("AggregatedPlayerView", StringBuilderCache.release(sb));
        this.LIZ.LLIZLLLIL(listMG);
        this.LIZ.LLIZ(listMG.size(), iVq, true);
        this.LIZ.LLILLJJLI(iVq);
        LJIIL();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0t4V] */
    public AggregatedDataPresenter(final InterfaceC1655340t4L aggregationContext) {
        super(aggregationContext);
        Intrinsics.checkNotNullParameter(aggregationContext, "aggregationContext");
        this.LJIIIZ = new CompositeDisposable();
        this.LJIIJ = new InterfaceC1658600t9b() { // from class: X.0t4V
            @Override // X.InterfaceC1658600t9b
            public final void LIZJ() {
                aggregationContext.LLILZIL(this.LIZ.LJII().Vq(this.LIZ.LJIIIIZZ()), false);
            }

            @Override // X.InterfaceC1658600t9b
            public final void LIZ(int i) {
                aggregationContext.LLIZLLLIL(this.LIZ.LJII().MG(this.LIZ.LJIIIIZZ()));
                EventBusWrapper.post(new C985903mY());
                this.LIZ.LJII().hk(i, this.LIZ.LJIIIIZZ());
                aggregationContext.LLIZ(this.LIZ.LJII().MG(this.LIZ.LJIIIIZZ()).size(), this.LIZ.LJFF(), false);
            }

            @Override // X.InterfaceC1658600t9b
            public final void LIZIZ(String str) {
                String aid;
                int iLJFF;
                AggregatedDataPresenter aggregatedDataPresenter = this.LIZ;
                Aweme awemeLJIIIIZZ = aggregatedDataPresenter.LJIIIIZZ();
                if (awemeLJIIIIZZ != null) {
                    aid = awemeLJIIIIZZ.getAid();
                } else {
                    aid = null;
                }
                if (TextUtils.equals(str, aid)) {
                    if (aggregatedDataPresenter.LJFF() >= 0 && aggregatedDataPresenter.LJFF() < aggregatedDataPresenter.LJII().o90(aggregatedDataPresenter.LJIIIIZZ())) {
                        iLJFF = aggregatedDataPresenter.LJFF();
                    } else {
                        iLJFF = 0;
                    }
                    aggregatedDataPresenter.LJII().XV0(iLJFF, aggregatedDataPresenter.LJIIIIZZ());
                    aggregatedDataPresenter.LIZ.LLIZLLLIL(aggregatedDataPresenter.LJII().MG(aggregatedDataPresenter.LJIIIIZZ()));
                    aggregatedDataPresenter.LIZ.LLILLJJLI(aggregatedDataPresenter.LJFF());
                }
            }
        };
    }
}
