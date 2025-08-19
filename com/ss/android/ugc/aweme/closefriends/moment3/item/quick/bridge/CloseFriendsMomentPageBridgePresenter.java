package com.ss.android.ugc.aweme.closefriends.moment3.item.quick.bridge;

import X.C1401650mTA;
import X.C1402880mV9;
import X.C508100JpV;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class CloseFriendsMomentPageBridgePresenter extends MomentSyncPresenter {
    public Boolean n;

    public CloseFriendsMomentPageBridgePresenter() {
        super(0);
    }

    public final boolean Z() {
        Aweme wrappedOriginalAweme;
        if (!this.d.LJJJLIIL()) {
            return true;
        }
        IFeedViewHolder currentViewHolderP = this.d.mFeedContext.getCurrentViewHolderP();
        if (currentViewHolderP != null) {
            wrappedOriginalAweme = currentViewHolderP.getWrappedOriginalAweme();
        } else {
            wrappedOriginalAweme = null;
        }
        return Intrinsics.areEqual(wrappedOriginalAweme, this.d.LJJJJI());
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void T(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.T(videoItemParams);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void bind(VideoItemParams videoItemParams) {
        C1401650mTA c1401650mTA;
        QArchLiveData<Boolean> qArchLiveData;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        this.n = null;
        C1401650mTA c1401650mTA2 = this.a.LIZIZ;
        if (c1401650mTA2 != null) {
            c1401650mTA2.bl1(false);
        }
        super.bind(videoItemParams);
        if (videoItemParams.LJIJ() == 0 && Z() && videoItemParams.mFeedContext.feedViewPagerContext().LJIIIIZZ() == 0) {
            C1402880mV9 c1402880mV9 = this.a.LIZ;
            if ((c1402880mV9 == null || (qArchLiveData = c1402880mV9.b) == null || !Intrinsics.areEqual(qArchLiveData.getValue(), Boolean.TRUE)) && (c1401650mTA = this.a.LIZIZ) != null) {
                c1401650mTA.Yk1(true, true, videoItemParams.LJJJLIIL());
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void observeVM(Fragment fragment) {
        QArchLiveData<Boolean> qArchLiveData;
        QArchLiveData<Boolean> qArchLiveData2;
        QArchLiveData<Boolean> qArchLiveData3;
        QArchLiveData<Boolean> qArchLiveData4;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        C1402880mV9 c1402880mV9 = this.a.LIZ;
        if (c1402880mV9 != null && (qArchLiveData4 = c1402880mV9.b) != null) {
            qArchLiveData4.observe(fragment, new C508100JpV(new ALambdaS913S0100000_29(this, 186)));
        }
        FeedItemFragmentVM feedItemFragmentVM = this.i;
        if (feedItemFragmentVM != null && (qArchLiveData3 = feedItemFragmentVM.C3) != null) {
            qArchLiveData3.observe(fragment, new C508100JpV(new ALambdaS913S0100000_29(this, 187)));
        }
        C1401650mTA c1401650mTA = this.a.LIZIZ;
        if (c1401650mTA != null && (qArchLiveData2 = c1401650mTA.b) != null) {
            qArchLiveData2.observe(fragment, new C508100JpV(new ALambdaS913S0100000_29(this, 188)));
        }
        C1401650mTA c1401650mTA2 = this.a.LIZIZ;
        if (c1401650mTA2 != null && (qArchLiveData = c1401650mTA2.a) != null) {
            qArchLiveData.observe(fragment, new C508100JpV(new ALambdaS913S0100000_29(this, 189)));
        }
    }
}
