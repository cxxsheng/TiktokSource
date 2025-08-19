package com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.customview;

import X.C1690660tzJ;
import X.InterfaceC1653590t1W;
import X.InterfaceC1659530tB6;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class CustomViewVideoViewHolder extends DynamicVideoViewHolder {
    public final VideoViewHolderProducerParams o4;
    public InterfaceC1653590t1W p4;

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onDestroyView() {
        super.onDestroyView();
        InterfaceC1653590t1W interfaceC1653590t1W = this.p4;
        if (interfaceC1653590t1W != null) {
            interfaceC1653590t1W.onDestroyView();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderUnSelected() {
        super.onViewHolderUnSelected();
        InterfaceC1653590t1W interfaceC1653590t1W = this.p4;
        if (interfaceC1653590t1W != null) {
            interfaceC1653590t1W.LIZIZ(this.o4.LIZLLL);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void unBind() {
        super.unBind();
        InterfaceC1653590t1W interfaceC1653590t1W = this.p4;
        if (interfaceC1653590t1W != null) {
            interfaceC1653590t1W.unBind();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomViewVideoViewHolder(VideoViewHolderProducerParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.o4 = params;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void handlePauseP(C1690660tzJ c1690660tzJ) {
        super.handlePauseP(c1690660tzJ);
        InterfaceC1653590t1W interfaceC1653590t1W = this.p4;
        if (interfaceC1653590t1W != null) {
            interfaceC1653590t1W.LIZLLL(this.o4.LIZLLL, c1690660tzJ);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void handleResumeP(C1690660tzJ c1690660tzJ) {
        super.handleResumeP(c1690660tzJ);
        InterfaceC1653590t1W interfaceC1653590t1W = this.p4;
        if (interfaceC1653590t1W != null) {
            interfaceC1653590t1W.LJ(this.o4.LIZLLL, c1690660tzJ);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderSelected(int i) {
        super.onViewHolderSelected(i);
        InterfaceC1653590t1W interfaceC1653590t1W = this.p4;
        if (interfaceC1653590t1W != null) {
            interfaceC1653590t1W.LIZ(this.o4.LIZLLL);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme) {
        InterfaceC1653590t1W interfaceC1653590t1W;
        FrameLayout frameLayout;
        View view;
        super.bind(aweme);
        if (this.p4 != null && (frameLayout = this.k4) != null) {
            if (frameLayout.getChildCount() > 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
            }
            InterfaceC1653590t1W interfaceC1653590t1W2 = this.p4;
            if (interfaceC1653590t1W2 != null && (view = interfaceC1653590t1W2.getView()) != null) {
                frameLayout.addView(view);
            }
        }
        if (aweme != null && (interfaceC1653590t1W = this.p4) != null) {
            InterfaceC1659530tB6 interfaceC1659530tB6 = this.o4.LIZLLL;
            VideoItemParams mVideoItemParams = this.H2;
            Intrinsics.checkNotNullExpressionValue(mVideoItemParams, "mVideoItemParams");
            interfaceC1653590t1W.LIZJ(interfaceC1659530tB6, aweme, mVideoItemParams);
        }
    }
}
