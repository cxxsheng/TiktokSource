package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.newcleanmode;

import X.C1659670tBK;
import X.C818150VwQ;
import X.RunnableC1659710tBO;
import Y.AObjectS170S0100000_33;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.experiment.FeedSelectLiveDataOptAB;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class NewCleanManagerPresenter extends C818150VwQ {
    public static final Lazy<Handler> c = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(405));
    public static RunnableC1659710tBO d;
    public C1659670tBK a;
    public final View b;

    @Override // X.C818150VwQ
    public final void unBindSafe() {
        super.unBindSafe();
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
        AObjectS170S0100000_33 aObjectS170S0100000_33 = new AObjectS170S0100000_33(this, 198);
        if (FeedSelectLiveDataOptAB.LIZ()) {
            feedItemFragmentVM.b.delayObserve(fragment, aObjectS170S0100000_33);
        } else {
            feedItemFragmentVM.b.observe(fragment, aObjectS170S0100000_33);
        }
        feedItemFragmentVM.N5.observe(fragment, new AObjectS170S0100000_33(this, 195));
        feedItemFragmentVM.Q5.observe(fragment, new AObjectS170S0100000_33(this, 196));
        feedItemFragmentVM.O5.observe(fragment, new AObjectS170S0100000_33(this, 197));
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        VideoItemParams videoItemParams;
        super.onBindSafe(qModel);
        if (!(qModel instanceof VideoItemParams) || (videoItemParams = this.videoItemParams) == null || !(videoItemParams.mFeedContext.getCurrentViewHolderP() instanceof VideoViewHolder)) {
            return;
        }
        C1659670tBK c1659670tBK = this.a;
        if (c1659670tBK == null) {
            View view = this.b;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
            this.a = new C1659670tBK((ViewGroup) view, videoItemParams);
        } else {
            View view2 = this.b;
            Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) view2;
            Intrinsics.checkNotNullParameter(viewGroup, "<set-?>");
            c1659670tBK.LIZ = viewGroup;
            C1659670tBK c1659670tBK2 = this.a;
            if (c1659670tBK2 != null) {
                c1659670tBK2.LIZIZ = videoItemParams;
            }
        }
        C1659670tBK c1659670tBK3 = this.a;
        if (c1659670tBK3 != null) {
            c1659670tBK3.LJ.LIZJ(c1659670tBK3.LJII);
        }
    }

    public NewCleanManagerPresenter(View rootViews, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(rootViews, "rootViews");
        this.b = rootViews;
        if (videoItemParams != null) {
            Intrinsics.checkNotNull(rootViews, "null cannot be cast to non-null type android.view.ViewGroup");
            this.a = new C1659670tBK((ViewGroup) rootViews, videoItemParams);
        }
    }
}
