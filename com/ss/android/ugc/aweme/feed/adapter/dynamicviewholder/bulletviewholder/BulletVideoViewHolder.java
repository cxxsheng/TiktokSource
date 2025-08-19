package com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder;

import X.C1690660tzJ;
import X.InterfaceC1653600t1X;
import X.InterfaceC1659530tB6;
import android.content.Context;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes28.dex */
public class BulletVideoViewHolder extends DynamicVideoViewHolder {
    public final VideoViewHolderProducerParams o4;
    public InterfaceC1653600t1X p4;
    public InterfaceC1653600t1X q4;
    public BulletHolderContainerView r4;

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final int getViewHolderType() {
        return 18;
    }

    public BulletHolderContainerView LJLL() {
        Context context = this.I;
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new BulletHolderContainerView(context, null, 6, 0);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onRecycle() {
        super.onRecycle();
        BulletHolderContainerView bulletHolderContainerView = this.r4;
        if (bulletHolderContainerView != null) {
            bulletHolderContainerView.LJII();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public void LJJIJIL() {
        super.LJJIJIL();
        if (this.r4 == null) {
            this.r4 = LJLL();
        }
        FrameLayout frameLayout = this.k4;
        if (frameLayout != null) {
            if (frameLayout.getChildCount() > 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
            }
            frameLayout.addView(this.r4);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void onViewHolderUnSelected() {
        super.onViewHolderUnSelected();
        InterfaceC1653600t1X interfaceC1653600t1X = this.p4;
        if (interfaceC1653600t1X != null) {
            interfaceC1653600t1X.LIZIZ(this.o4.LIZLLL);
        }
        BulletHolderContainerView bulletHolderContainerView = this.r4;
        if (bulletHolderContainerView != null) {
            bulletHolderContainerView.LJIIIZ(this.o4.LIZLLL);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void unBind() {
        super.unBind();
        InterfaceC1653600t1X interfaceC1653600t1X = this.q4;
        if (interfaceC1653600t1X != null) {
            interfaceC1653600t1X.unBind();
        }
        InterfaceC1653600t1X interfaceC1653600t1X2 = this.p4;
        if (interfaceC1653600t1X2 != null) {
            interfaceC1653600t1X2.unBind();
        }
        BulletHolderContainerView bulletHolderContainerView = this.r4;
        if (bulletHolderContainerView != null) {
            bulletHolderContainerView.LJIILL();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BulletVideoViewHolder(VideoViewHolderProducerParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.o4 = params;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void handlePauseP(C1690660tzJ c1690660tzJ) throws JSONException {
        super.handlePauseP(c1690660tzJ);
        InterfaceC1653600t1X interfaceC1653600t1X = this.p4;
        if (interfaceC1653600t1X != null) {
            interfaceC1653600t1X.LIZJ(this.o4.LIZLLL);
        }
        BulletHolderContainerView bulletHolderContainerView = this.r4;
        if (bulletHolderContainerView != null) {
            bulletHolderContainerView.LJFF(this.o4.LIZLLL, c1690660tzJ);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void handleResumeP(C1690660tzJ c1690660tzJ) throws JSONException {
        super.handleResumeP(c1690660tzJ);
        InterfaceC1653600t1X interfaceC1653600t1X = this.p4;
        if (interfaceC1653600t1X != null) {
            interfaceC1653600t1X.LJFF(this.o4.LIZLLL);
        }
        BulletHolderContainerView bulletHolderContainerView = this.r4;
        if (bulletHolderContainerView != null) {
            bulletHolderContainerView.LJI(this.o4.LIZLLL, c1690660tzJ);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void onViewHolderSelected(int i) throws JSONException {
        super.onViewHolderSelected(i);
        InterfaceC1653600t1X interfaceC1653600t1X = this.p4;
        if (interfaceC1653600t1X != null) {
            interfaceC1653600t1X.LIZ(this.o4.LIZLLL);
        }
        BulletHolderContainerView bulletHolderContainerView = this.r4;
        if (bulletHolderContainerView != null) {
            bulletHolderContainerView.LJIIIIZZ(this.o4.LIZLLL);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void bind(Aweme aweme) {
        InterfaceC1653600t1X callback;
        super.bind(aweme);
        IBulletHolderProviderFactory iBulletHolderProviderFactoryLJI = BulletHolderManager.LJI(aweme);
        this.q4 = this.p4;
        if (iBulletHolderProviderFactoryLJI != null) {
            callback = iBulletHolderProviderFactoryLJI.getCallback();
        } else {
            callback = null;
        }
        this.p4 = callback;
        if (callback != null) {
            callback.LJ(aweme, this.o4.LIZLLL);
        }
        BulletHolderContainerView bulletHolderContainerView = this.r4;
        if (bulletHolderContainerView != null) {
            InterfaceC1659530tB6 feedContext = this.o4.LIZLLL;
            InterfaceC1653600t1X interfaceC1653600t1X = this.p4;
            VideoItemParams videoItemParams = getVideoItemParams();
            Intrinsics.checkNotNullExpressionValue(videoItemParams, "getVideoItemParams(...)");
            Intrinsics.checkNotNullParameter(feedContext, "feedContext");
            bulletHolderContainerView.LIZ(feedContext, aweme, interfaceC1653600t1X, iBulletHolderProviderFactoryLJI, videoItemParams, null);
        }
    }
}
