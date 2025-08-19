package com.ss.android.ugc.aweme.closefriends.moment3.item.quick.content;

import X.C1025120cfr;
import X.C1318760kJT;
import X.C1401650mTA;
import X.C1402540mUb;
import X.C508130JpY;
import X.InterfaceC1400690mRc;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentItemColorPresenter extends MomentSyncPresenter {
    public Integer n;

    public MomentItemColorPresenter() {
        super(0);
    }

    public final String Z() {
        String strLJIIJJI;
        IMomentPost iMomentPostLIZLLL;
        InterfaceC1400690mRc interfaceC1400690mRc = this.a.LJI;
        if (interfaceC1400690mRc == null || (iMomentPostLIZLLL = C1402540mUb.LIZLLL(interfaceC1400690mRc)) == null || (strLJIIJJI = iMomentPostLIZLLL.LJIILIIL()) == null) {
            InterfaceC1400690mRc interfaceC1400690mRc2 = this.a.LJI;
            if (interfaceC1400690mRc2 != null) {
                strLJIIJJI = interfaceC1400690mRc2.LJIIJJI();
            } else {
                strLJIIJJI = null;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ItemColorPresenter_MOMENT_ITEM_COLOR_KEY_");
        sb.append(strLJIIJJI);
        return StringBuilderCache.release(sb);
    }

    public final boolean a0() {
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
    public final void observeVM(Fragment fragment) {
        QArchLiveData<Integer> qArchLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        C1401650mTA c1401650mTA = this.a.LIZIZ;
        if (c1401650mTA != null && (qArchLiveData = c1401650mTA.e) != null) {
            qArchLiveData.observe(fragment, new C508130JpY(new ALambdaS913S0100000_29(this, 192)), true);
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void bind(VideoItemParams videoItemParams) {
        Integer num;
        C1401650mTA c1401650mTA;
        QArchLiveData<Boolean> qArchLiveData;
        QArchLiveData<Integer> qArchLiveData2;
        C1318760kJT c1318760kJT;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        VideoItemParams videoItemParams2 = this.h;
        if (videoItemParams2 != null && (c1318760kJT = videoItemParams2.mDataCenter) != null) {
            num = (Integer) c1318760kJT.get(Z(), null);
        } else {
            num = null;
        }
        this.n = num;
        C1401650mTA c1401650mTA2 = this.a.LIZIZ;
        if (c1401650mTA2 != null && (qArchLiveData2 = c1401650mTA2.e) != null) {
            qArchLiveData2.setValue(null);
        }
        super.bind(videoItemParams);
        C1025120cfr c1025120cfr = videoItemParams.feedItemFragment;
        if (c1025120cfr != null && (c1401650mTA = this.a.LIZIZ) != null && (qArchLiveData = c1401650mTA.b) != null) {
            qArchLiveData.observe(c1025120cfr, new C508130JpY(new ALambdaS913S0100000_29(this, 191)), true);
        }
    }
}
