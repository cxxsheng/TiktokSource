package com.ss.android.ugc.aweme.im.sdk.feed.vh;

import X.C1671730tUm;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class IMSharedAlbumFeedViewHolder extends BaseFeedViewHolder {
    public final VideoViewHolderProducerParams h;
    public Aweme i;
    public final Context j;
    public C1671730tUm k;

    @Override // X.InterfaceC1654930t3g
    public final void doAdaptation() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final int getAwemeType() {
        return 6002;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final IFeedPlayerView getFeedPlayerView() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final int getViewHolderType() {
        return 52;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void unBind() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final Aweme getAweme() {
        return this.i;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final Context getContext() {
        Context context = this.j;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        return context;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onPause() {
        C1671730tUm c1671730tUm = this.k;
        if (c1671730tUm != null) {
            c1671730tUm.LIZJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onResume() {
        C1671730tUm c1671730tUm = this.k;
        if (c1671730tUm != null) {
            c1671730tUm.LIZLLL();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderUnSelected() {
        C1671730tUm c1671730tUm = this.k;
        if (c1671730tUm != null) {
            c1671730tUm.LJFF();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onDestroyView() {
        C1671730tUm c1671730tUm = this.k;
        if (c1671730tUm != null) {
            c1671730tUm.LIZIZ();
        }
        this.k = null;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderSelected(int i) {
        C1671730tUm c1671730tUm = this.k;
        if (c1671730tUm != null) {
            c1671730tUm.LJ();
        }
    }

    public IMSharedAlbumFeedViewHolder(VideoViewHolderProducerParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.h = params;
        this.j = params.LIZ.getContext();
        this.k = new C1671730tUm();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme) {
        this.i = aweme;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.h.LIZ, R.id.rl8);
        C1671730tUm c1671730tUm = this.k;
        if (c1671730tUm != null) {
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            Intrinsics.checkNotNull(aweme);
            c1671730tUm.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, aweme, this.h);
        }
    }
}
