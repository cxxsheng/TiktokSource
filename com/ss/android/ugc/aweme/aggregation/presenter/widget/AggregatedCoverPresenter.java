package com.ss.android.ugc.aweme.aggregation.presenter.widget;

import X.C1167204ah;
import X.C1655810t56;
import X.InterfaceC1655340t4L;
import Y.AObserverS236S0100000_2;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class AggregatedCoverPresenter extends BaseAggregatedPresenter {
    public final Lazy LJIIIZ;
    public IPinchViewModel LJIIJ;

    /* JADX WARN: Removed duplicated region for block: B:30:0x0061  */
    @Override // com.ss.android.ugc.aweme.aggregation.presenter.widget.BaseAggregatedPresenter, X.InterfaceC1655650t4q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void notifyDataSetChanged() {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel r0 = r5.LJIIJ
            r3 = 0
            if (r0 == 0) goto L61
            boolean r1 = r0.qr()
            r0 = 1
            if (r1 != r0) goto L61
        Lc:
            r4 = 0
            if (r0 != 0) goto L28
            com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel r0 = r5.LJIIJ
            if (r0 == 0) goto L28
            android.graphics.Bitmap r0 = r0.We0()
            if (r0 == 0) goto L28
            kotlin.Lazy r0 = r5.LJIIIZ
            java.lang.Object r1 = r0.getValue()
            android.widget.ImageView r1 = (android.widget.ImageView) r1
            if (r1 == 0) goto L28
            r0 = 8
            r1.setVisibility(r0)
        L28:
            com.ss.android.ugc.aweme.aggregation.vm.StoryFeedViewModel r2 = r5.LJII()
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r5.LJIIIIZZ()
            java.lang.String r0 = r5.LJI()
            boolean r0 = r2.il1(r1, r0)
            if (r0 != 0) goto Lbf
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.LJIIIIZZ()
            if (r0 == 0) goto L5a
            com.ss.android.ugc.aweme.feed.model.StoryGroupStruct r0 = r0.getStoryGroup()
            if (r0 == 0) goto L5a
            java.util.List r0 = r0.getStoryList()
            if (r0 == 0) goto L5a
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.ss.android.ugc.aweme.feed.model.StoryStruct r0 = (com.ss.android.ugc.aweme.feed.model.StoryStruct) r0
            if (r0 == 0) goto L5a
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r0.getStory()
            if (r2 != 0) goto L63
        L5a:
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r5.LJIIIIZZ()
            if (r2 != 0) goto L63
            return
        L61:
            r0 = 0
            goto Lc
        L63:
            kotlin.Lazy r0 = r5.LJIIIZ
            java.lang.Object r0 = r0.getValue()
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            if (r0 == 0) goto L70
            r0.setVisibility(r3)
        L70:
            com.ss.android.ugc.aweme.feed.model.Video r0 = r2.getVideo()
            if (r0 != 0) goto L8c
            boolean r0 = r2.isForwardAweme()
            if (r0 == 0) goto Lc0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.getForwardItem()
            if (r0 == 0) goto Lc0
            com.ss.android.ugc.aweme.feed.model.Video r0 = r0.getVideo()
            if (r0 == 0) goto Lc0
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r2.getForwardItem()
        L8c:
            kotlin.Lazy r0 = r5.LJIIIZ
            java.lang.Object r1 = r0.getValue()
            com.bytedance.lighten.loader.SmartImageView r1 = (com.bytedance.lighten.loader.SmartImageView) r1
            X.0t4L r0 = r5.LIZ
            android.view.View r0 = r0.getRootView()
            X.C1659560tB9.LIZJ(r2, r1, r0)
            if (r2 == 0) goto La9
            com.ss.android.ugc.aweme.feed.model.Video r0 = r2.getVideo()
            if (r0 == 0) goto La9
            com.ss.android.ugc.aweme.base.model.UrlModel r4 = r0.getOriginCover()
        La9:
            X.08hE r0 = X.C2227308hI.LIZ(r4)
            com.bytedance.lighten.core.LightenImageRequestBuilder r1 = com.bytedance.lighten.core.Lighten.load(r0)
            kotlin.Lazy r0 = r5.LJIIIZ
            java.lang.Object r0 = r0.getValue()
            com.bytedance.lighten.loader.SmartImageView r0 = (com.bytedance.lighten.loader.SmartImageView) r0
            r1.into(r0)
            r1.display()
        Lbf:
            return
        Lc0:
            r2 = r4
            goto L8c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aggregation.presenter.widget.AggregatedCoverPresenter.notifyDataSetChanged():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AggregatedCoverPresenter(InterfaceC1655340t4L aggregationContext) {
        super(aggregationContext);
        Intrinsics.checkNotNullParameter(aggregationContext, "aggregationContext");
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(aggregationContext, 141));
    }

    @Override // com.ss.android.ugc.aweme.aggregation.presenter.widget.BaseAggregatedPresenter
    public final void LJIIIZ(Fragment wrappedHolderFragment) {
        QArchLiveData<Unit> qArchLiveData;
        QLiveData<String> qLiveData;
        QLiveData<String> qLiveData2;
        Intrinsics.checkNotNullParameter(wrappedHolderFragment, "wrappedHolderFragment");
        super.LJIIIZ(wrappedHolderFragment);
        this.LJIIJ = FeedPinchService.INSTANCE.getPinchViewModel(LIZJ(), LJI());
        FeedItemFragmentVM feedItemFragmentVM = this.LJI;
        if (feedItemFragmentVM != null && (qLiveData2 = feedItemFragmentVM.k) != null) {
            qLiveData2.observe(wrappedHolderFragment, new AObserverS236S0100000_2(this, 35));
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.LJI;
        if (feedItemFragmentVM2 != null && (qLiveData = feedItemFragmentVM2.h) != null) {
            qLiveData.observe(wrappedHolderFragment, new AObserverS236S0100000_2(this, 36));
        }
        C1655810t56 c1655810t56 = this.LJII;
        if (c1655810t56 != null && (qArchLiveData = c1655810t56.r) != null) {
            qArchLiveData.observe(wrappedHolderFragment, new C1167204ah(new ALambdaS886S0100000_2(this, 170)));
        }
    }
}
