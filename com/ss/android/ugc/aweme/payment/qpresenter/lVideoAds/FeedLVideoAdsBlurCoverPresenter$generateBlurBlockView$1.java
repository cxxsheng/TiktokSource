package com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds;

import android.graphics.Bitmap;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.player.base.IFeedPlayerAbility;
import com.ss.android.ugc.aweme.util.FeedVideoSnapshotUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder;
import kotlin.jvm.internal.ALambdaS6S0203000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedLVideoAdsBlurCoverPresenter$generateBlurBlockView$1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ FeedLVideoAdsBlurCoverPresenter a;
    public final /* synthetic */ int b;

    public FeedLVideoAdsBlurCoverPresenter$generateBlurBlockView$1(FeedLVideoAdsBlurCoverPresenter feedLVideoAdsBlurCoverPresenter, int i) {
        this.a = feedLVideoAdsBlurCoverPresenter;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int height;
        View view;
        IFeedPlayerAbility feedPlayerAbility;
        BaseFeedPlayerView feedPlayerView;
        VideoSurfaceHolder videoSurfaceHolderLJ;
        IFeedPlayerAbility feedPlayerAbility2;
        View videoView;
        IFeedPlayerAbility feedPlayerAbility3;
        View videoView2;
        VideoItemParams videoItemParams = this.a.g;
        int width = 0;
        if (videoItemParams != null && (feedPlayerAbility3 = videoItemParams.getFeedPlayerAbility()) != null && (videoView2 = feedPlayerAbility3.getVideoView()) != null) {
            height = videoView2.getHeight();
        } else {
            height = 0;
        }
        VideoItemParams videoItemParams2 = this.a.g;
        if (videoItemParams2 != null && (feedPlayerAbility2 = videoItemParams2.getFeedPlayerAbility()) != null && (videoView = feedPlayerAbility2.getVideoView()) != null) {
            width = videoView.getWidth();
        }
        if (height > 0 && width > 0) {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(width, height, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            VideoItemParams videoItemParams3 = this.a.g;
            if (videoItemParams3 != null && (feedPlayerAbility = videoItemParams3.getFeedPlayerAbility()) != null && (feedPlayerView = feedPlayerAbility.getFeedPlayerView()) != null && (videoSurfaceHolderLJ = feedPlayerView.LJ()) != null) {
                view = videoSurfaceHolderLJ.getView();
            } else {
                view = null;
            }
            FeedVideoSnapshotUtils.LIZ(view, "lvideo_iaa_feed", "lvideo_iaa_block", false, Integer.valueOf(width), Integer.valueOf(height), new ALambdaS6S0203000_33(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, this.a, width, height, this.b, 1));
        }
    }
}
