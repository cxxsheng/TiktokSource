package com.ss.android.ugc.aweme.ml.video.channel.inner.horizontal;

import X.C09EG;
import X.C1688520tvr;
import X.C1688800twJ;
import X.C1690690tzM;
import X.C21331418Td;
import X.InterfaceC1659530tB6;
import X.InterfaceC1688750twE;
import X.InterfaceC2264641Ddj;
import X.InterfaceC2373109Bm;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.result.ActivityResultCaller;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameFromResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameParam;
import com.ss.android.ugc.aweme.feed.model.FeedPausePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBaseParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBufferingParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayFailedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayPrepareParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayReadyParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayStopParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayingParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekEndParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekStartParam;
import com.ss.android.ugc.aweme.feed.model.FeedSpeedChangedParam;
import com.ss.android.ugc.aweme.feed.model.FeedSubtitleInfoParam;
import com.ss.android.ugc.aweme.feed.model.FeedTryPreRenderParam;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.ContentConsumptionViewHolderDelegate;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.component.LandscapeBaseComponent;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import com.ss.android.ugc.aweme.kiwi.viewpager.QDataChangeType;
import com.ss.android.ugc.aweme.kiwi.viewpager.QLoadingType;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.service.LandscapeListData;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.HorizontalInnerFlowLoadMore;
import com.ss.android.ugc.aweme.ml.video.channel.inner.manager.CacheType;
import com.ss.android.ugc.aweme.ml.video.channel.inner.manager.InnerCacheManager;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class MLVideoChannelFeedComponent extends LandscapeBaseComponent {

    /* renamed from: t, reason: collision with root package name */
    public int f11341t;
    public String u;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "MLVideoChannelFeedComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MLVideoChannelFeedComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.f11341t = -1;
        this.u = "";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.component.LandscapeBaseComponent
    public final C09EG LJLJL(C09EG defaultPara, Aweme aweme) {
        Intrinsics.checkNotNullParameter(defaultPara, "defaultPara");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MLVideoChannelFeedComponent  aid ");
        sb.append(aweme.getAid());
        C21331418Td.LIZIZ(StringBuilderCache.release(sb));
        LandscapeInnerFlowDataSource landscapeInnerFlowDataSource = new LandscapeInnerFlowDataSource(aweme);
        C1688800twJ c1688800twJ = new C1688800twJ(defaultPara);
        c1688800twJ.LIZLLL = landscapeInnerFlowDataSource;
        c1688800twJ.LIZIZ("enter_from", "homepage_mediumvideo_landscape_mode");
        c1688800twJ.LIZIZ("landscape_enter_type", "click");
        c1688800twJ.LIZIZ("landscape_source_page", "homepage_mediumvideo");
        c1688800twJ.LIZIZ("ancestor_page", "homepage_mediumvideo");
        String aid = aweme.getAid();
        String str = "";
        if (aid == null) {
            aid = "";
        }
        c1688800twJ.LIZIZ("entrance_aweme_id", aid);
        if (((Boolean) HorizontalInnerFlowLoadMore.LIZ.getValue()).booleanValue()) {
            c1688800twJ.LIZJ("can_scroll", true);
        }
        c1688800twJ.LIZ(0);
        c1688800twJ.LJ = new InterfaceC2373109Bm() { // from class: X.0uG4
            @Override // X.InterfaceC2373109Bm
            public final void LIZ(QLoadingType type) {
                Intrinsics.checkNotNullParameter(type, "type");
            }

            @Override // X.InterfaceC2373109Bm
            public final void LIZLLL(QLoadingType type) {
                Intrinsics.checkNotNullParameter(type, "type");
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC2373109Bm
            public final List<C0YX2> LIZJ(QDataChangeType type, List<? extends C0YX2> newList, List<? extends C0YX2> oldList) {
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(newList, "newList");
                Intrinsics.checkNotNullParameter(oldList, "oldList");
                return newList;
            }

            @Override // X.InterfaceC2373109Bm
            public final void LIZIZ(LandscapeFeedItem from, LandscapeFeedItem to, Bundle extra) {
                Intrinsics.checkNotNullParameter(from, "from");
                Intrinsics.checkNotNullParameter(to, "to");
                Intrinsics.checkNotNullParameter(extra, "extra");
                Aweme landscapeAweme = to.getLandscapeAweme();
                if (landscapeAweme != null) {
                    List<? extends Aweme> list = InnerCacheManager.LIZ;
                    InnerCacheManager.LIZJ(CacheType.Horizontal, landscapeAweme);
                }
            }
        };
        this.f11341t = LJJLIL();
        String aid2 = aweme.getAid();
        if (aid2 != null) {
            str = aid2;
        }
        this.u = str;
        boolean zLJIJI = this.a.feedPlayerContext().LJIJI(aweme);
        List<? extends Aweme> list = InnerCacheManager.LIZ;
        return c1688800twJ.LIZLLL(new LandscapeListData(zLJIJI, false, 0, InnerCacheManager.LJ(CacheType.Horizontal, aweme), 24));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.component.LandscapeBaseComponent
    public final void LJLL(LandscapeListData listData, Intent intent) {
        final String aid;
        long currentPosition;
        FeedPlayerContext feedPlayerContext;
        IPlayerManager iPlayerManagerLJIIJ;
        FeedPlayerContext feedPlayerContext2;
        IPlayerManager iPlayerManagerLJIIJ2;
        InterfaceC2264641Ddj interfaceC2264641Ddj;
        InterfaceC1688750twE interfaceC1688750twE;
        Intrinsics.checkNotNullParameter(listData, "listData");
        super.LJLL(listData, intent);
        C1690690tzM.LIZJ().getClass();
        DPlayerFeedUtilsKt.LJI().setLoop(true);
        Aweme awemeLIZ = listData.LIZ();
        if (awemeLIZ == null || (aid = awemeLIZ.getAid()) == null) {
            aid = "";
        }
        int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends Aweme>) listData.LIZ, listData.LIZ());
        if (iIndexOf == -1 || Intrinsics.areEqual(this.u, aid)) {
            return;
        }
        List listLIZLLL = C1688520tvr.LIZLLL(iIndexOf, listData.LIZIZ + 1, listData.LIZ);
        ActivityResultCaller fragment = getFragment();
        IBaseListFragmentPanel iBaseListFragmentPanelR2 = null;
        if ((fragment instanceof InterfaceC1688750twE) && (interfaceC1688750twE = (InterfaceC1688750twE) fragment) != null) {
            iBaseListFragmentPanelR2 = interfaceC1688750twE.r2();
        }
        if ((iBaseListFragmentPanelR2 instanceof InterfaceC2264641Ddj) && (interfaceC2264641Ddj = (InterfaceC2264641Ddj) iBaseListFragmentPanelR2) != null) {
            interfaceC2264641Ddj.gA(this.f11341t + 1, listLIZLLL);
        }
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.a;
        long duration = 1;
        if (interfaceC1659530tB6 != null && (feedPlayerContext2 = interfaceC1659530tB6.feedPlayerContext()) != null && (iPlayerManagerLJIIJ2 = feedPlayerContext2.LJIIJ()) != null) {
            currentPosition = iPlayerManagerLJIIJ2.getCurrentPosition();
        } else {
            currentPosition = 1;
        }
        InterfaceC1659530tB6 interfaceC1659530tB62 = this.a;
        if (interfaceC1659530tB62 != null && (feedPlayerContext = interfaceC1659530tB62.feedPlayerContext()) != null && (iPlayerManagerLJIIJ = feedPlayerContext.LJIIJ()) != null) {
            duration = iPlayerManagerLJIIJ.getDuration();
        }
        final float f = (currentPosition * 100.0f) / duration;
        this.a.feedViewPagerContext().LJIILJJIL(this.a.feedDataContext().getAwemePosition(aid));
        this.a.feedPlayerContext().LJJIIJZLJL(aid);
        this.a.feedPlayerContext().observerForever(new FeedPlayContextObserver() { // from class: X.0mNw
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
            public final long getFeedPlayerContextFlags() {
                return FeedPlayContextObserver.B0 | FeedPlayContextObserver.FLAG_RenderFirstFrame;
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, feedFirstFrameFromResumeParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void LI(FeedPausePlayParam feedPausePlayParam) {
                FeedPlayContextObserver.DefaultImpls.onPausePlay(this, feedPausePlayParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void LLLJ(FeedPlayReadyParam feedPlayReadyParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderReady(this, feedPlayReadyParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Pz(FeedPlayProgressParam feedPlayProgressParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void cI(FeedPlayFailedParam feedPlayFailedParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayFailed(this, feedPlayFailedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void eN(FeedPlayingParam feedPlayingParam) {
                FeedPlayContextObserver.DefaultImpls.onPlaying(this, feedPlayingParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void ip(FeedPlayCompletedParam feedPlayCompletedParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, feedPlayCompletedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void k4(FeedPlayBaseParam feedPlayBaseParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayRelease(this, feedPlayBaseParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void nj(FeedPlayBufferingParam feedPlayBufferingParam) {
                FeedPlayContextObserver.DefaultImpls.onBuffering(this, feedPlayBufferingParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void nm(FeedPlayCompletedParam feedPlayCompletedParam) {
                FeedPlayContextObserver.DefaultImpls.beforeNotifyCompletedPlay(this, feedPlayCompletedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onSpeedChanged(FeedSpeedChangedParam feedSpeedChangedParam) {
                FeedPlayContextObserver.DefaultImpls.onSpeedChanged(this, feedSpeedChangedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void pz(FeedPlayCompletedParam feedPlayCompletedParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayCompletedFirst(this, feedPlayCompletedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void qe(FeedPlayPrepareParam feedPlayPrepareParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayPrepare(this, feedPlayPrepareParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void wm(FeedResumeParam feedResumeParam) {
                FeedPlayContextObserver.DefaultImpls.onResumeByUser(this, feedResumeParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void yF(boolean z) {
                FeedPlayContextObserver.DefaultImpls.onHandlePlay(this, z);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void I1(FeedTryPreRenderParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void In(FeedPlayReadyParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Ks(FeedSeekStartParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void OG(FeedPlayReadyParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void PJ(FeedSeekEndParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void SL(FeedSubtitleInfoParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void a4(FeedPlayStopParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void yD(FeedResumePlayParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Na(FeedResumePlayParam param) {
                ContentConsumptionViewHolderDelegate contentConsumptionViewHolderDelegate;
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onResumePlay(this, param);
                if (Intrinsics.areEqual(param.getId(), aid)) {
                    IFeedViewHolder currentViewHolder = this.getCurrentViewHolder();
                    if (currentViewHolder != null && (contentConsumptionViewHolderDelegate = (ContentConsumptionViewHolderDelegate) currentViewHolder.getDelegateP(ContentConsumptionViewHolderDelegate.class)) != null) {
                        contentConsumptionViewHolderDelegate.hideCover("bg_play");
                    }
                    this.a.feedPlayerContext().removeObserverForever(this);
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void j9(FeedFirstFrameParam param) {
                ContentConsumptionViewHolderDelegate contentConsumptionViewHolderDelegate;
                FeedPlayerContext feedPlayerContext3;
                IPlayerManager iPlayerManagerLJIIJ3;
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, param);
                if (Intrinsics.areEqual(param.getId(), aid)) {
                    InterfaceC1659530tB6 interfaceC1659530tB63 = this.a;
                    if (interfaceC1659530tB63 != null && (feedPlayerContext3 = interfaceC1659530tB63.feedPlayerContext()) != null && (iPlayerManagerLJIIJ3 = feedPlayerContext3.LJIIJ()) != null) {
                        iPlayerManagerLJIIJ3.seek(f);
                    }
                    IFeedViewHolder currentViewHolder = this.getCurrentViewHolder();
                    if (currentViewHolder != null && (contentConsumptionViewHolderDelegate = (ContentConsumptionViewHolderDelegate) currentViewHolder.getDelegateP(ContentConsumptionViewHolderDelegate.class)) != null) {
                        contentConsumptionViewHolderDelegate.hideCover("bg_play");
                    }
                    this.a.feedPlayerContext().removeObserverForever(this);
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
                Intrinsics.checkNotNullParameter(param, "param");
            }
        });
    }
}
