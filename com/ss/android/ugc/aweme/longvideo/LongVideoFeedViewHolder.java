package com.ss.android.ugc.aweme.longvideo;

import X.C1690660tzJ;
import X.C20279914Gs;
import X.C20280014Gt;
import X.C2326808xL;
import X.InterfaceC1659530tB6;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes45.dex */
public final class LongVideoFeedViewHolder extends DynamicVideoViewHolder {
    public final VideoViewHolderProducerParams o4;
    public final C2326808xL p4;

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final C20279914Gs LJJLIIIJILLIZJL() {
        return new C20280014Gt();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderUnSelected() {
        super.onViewHolderUnSelected();
        C2326808xL c2326808xL = this.p4;
        if (c2326808xL != null) {
            c2326808xL.LIZIZ(this.o4.LIZLLL);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void unBind() throws JSONException {
        super.unBind();
        C2326808xL c2326808xL = this.p4;
        if (c2326808xL != null) {
            c2326808xL.unBind();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void handlePauseP(C1690660tzJ c1690660tzJ) {
        super.handlePauseP(c1690660tzJ);
        C2326808xL c2326808xL = this.p4;
        if (c2326808xL != null) {
            c2326808xL.LIZLLL(this.o4.LIZLLL, c1690660tzJ);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void handleResumeP(C1690660tzJ c1690660tzJ) {
        super.handleResumeP(c1690660tzJ);
        C2326808xL c2326808xL = this.p4;
        if (c2326808xL != null) {
            c2326808xL.LJ(this.o4.LIZLLL, c1690660tzJ);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderSelected(int i) {
        super.onViewHolderSelected(i);
        C2326808xL c2326808xL = this.p4;
        if (c2326808xL != null) {
            c2326808xL.LIZ(this.o4.LIZLLL);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LongVideoFeedViewHolder(VideoViewHolderProducerParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.o4 = params;
        this.p4 = new C2326808xL(params, this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme) {
        C2326808xL c2326808xL;
        FrameLayout frameLayout;
        View view;
        super.bind(aweme);
        if (this.p4 != null && (frameLayout = this.k4) != null) {
            if (frameLayout.getChildCount() > 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
            }
            C2326808xL c2326808xL2 = this.p4;
            if (c2326808xL2 != null && (view = c2326808xL2.getView()) != null) {
                frameLayout.addView(view);
            }
        }
        if (aweme != null && (c2326808xL = this.p4) != null) {
            InterfaceC1659530tB6 interfaceC1659530tB6 = this.o4.LIZLLL;
            VideoItemParams mVideoItemParams = this.H2;
            Intrinsics.checkNotNullExpressionValue(mVideoItemParams, "mVideoItemParams");
            c2326808xL.LIZJ(interfaceC1659530tB6, aweme, mVideoItemParams);
        }
    }
}
