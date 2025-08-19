package com.ss.android.ugc.aweme.detail.ui;

import X.C1076070e02;
import X.C1653130t0m;
import X.C1653650t1c;
import X.C1IUN;
import X.InterfaceC1655880t5D;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.feed.model.search.SearchTextCopyParams;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.video.preload.experiment.VideoCoverPreloadExp;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder;
import java.util.LinkedHashMap;

/* loaded from: classes28.dex */
public class DetailFeedVideoViewHolder extends VideoViewHolder {
    public final BaseFeedPageParams k4;
    public InterfaceC1655880t5D l4;

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void setIsPageChangeDown(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final C1653130t0m getPreparePlayConfig() {
        VideoCoverPreloadExp.LIZ.getClass();
        VideoCoverPreloadExp.LIZJ.getValue().getClass();
        return new C1653130t0m(true, (String) null, C1653650t1c.LIZ("DetailFeedVideoViewHolder"));
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderUnSelected() {
        Aweme aweme;
        SearchTextCopyParams searchTextCopyParams;
        super.onViewHolderUnSelected();
        try {
            C1IUN.LIZJ.LIZIZ().LIZ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.ui.det36", "oseadetvicha1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (this.l4 != null && (aweme = this.mAweme) != null && (searchTextCopyParams = aweme.textCopyParams) != null && searchTextCopyParams.getHasTextCopy() != null && aweme.textCopyParams.getHasTextCopy().booleanValue()) {
            this.l4.LIZ(true);
        }
        C1076070e02.LIZJ("search_chapter_style1", null);
    }

    public DetailFeedVideoViewHolder(VideoViewHolderProducerParams videoViewHolderProducerParams) {
        super(videoViewHolderProducerParams);
        this.k4 = videoViewHolderProducerParams.LJI;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderSelected(int i) {
        View view;
        super.onViewHolderSelected(i);
        Aweme aweme = this.mAweme;
        FrameLayout frameLayout = this.C;
        if (frameLayout != null && aweme != null) {
            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.w9l);
            VideoSurfaceHolder surfaceHolder = this.j.getSurfaceHolder();
            if (surfaceHolder != null) {
                view = surfaceHolder.getView();
            } else {
                view = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
            SearchTextCopyParams searchTextCopyParams = aweme.textCopyParams;
            if (searchTextCopyParams != null && searchTextCopyParams.getHasTextCopy() != null && aweme.textCopyParams.getHasTextCopy().booleanValue()) {
                C1IUN c1iun = C1IUN.LIZJ;
                if (!c1iun.G(aweme)) {
                    if (this.l4 == null) {
                        this.l4 = c1iun.LLLLLLLZIL();
                    }
                    this.l4.LIZJ(LJIILJJIL(), (LinkedHashMap) GsonUtil.fromJson(this.k4.LJ().getSearchParams(), LinkedHashMap.class));
                    this.l4.LIZIZ(viewGroup, view, aweme, LJIILJJIL(), null);
                }
            }
        }
    }
}
