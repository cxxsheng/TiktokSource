package com.ss.android.ugc.aweme.closefriends.moment3.item.holder;

import X.C21629519e6;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.player.base.BasicPlayerViewHolder;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class MomentFamiliarFeedViewHolder extends BasicPlayerViewHolder {
    @Override // com.ss.android.ugc.aweme.player.base.BasicPlayerViewHolder
    public final void LJJIIJZLJL() {
    }

    @Override // com.ss.android.ugc.aweme.player.base.BasicPlayerViewHolder
    public final void LJJIIZI() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final int getViewHolderType() {
        return 28;
    }

    @Override // com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder
    public final View LJJ() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q.LIZ, R.id.vac);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.InterfaceC20091213cZ
    public final FrameLayout getPlayViewContainer() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q.LIZ, R.id.pr2);
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        frameLayout.setScaleX(0.0f);
        frameLayout.setScaleY(0.0f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "also(...)");
        return frameLayout;
    }

    @Override // com.ss.android.ugc.aweme.player.base.BasicPlayerViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme) {
        QLiveData<Boolean> qLiveData;
        super.bind(aweme);
        FeedItemFragmentVM feedItemFragmentVM = this.s;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.i5) != null) {
            qLiveData.postValue(Boolean.FALSE);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void handleDoubleClick(Aweme aweme) {
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<Aweme> qLiveData;
        if (!C21629519e6.LJJJJLL(aweme) && (feedItemFragmentVM = this.s) != null && (qLiveData = feedItemFragmentVM.B) != null) {
            qLiveData.setValue(aweme);
        }
    }
}
