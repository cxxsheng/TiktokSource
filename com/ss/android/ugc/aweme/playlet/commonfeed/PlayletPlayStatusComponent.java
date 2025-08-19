package com.ss.android.ugc.aweme.playlet.commonfeed;

import X.C1398160mNX;
import X.C1398170mNY;
import X.C1694610u5g;
import X.C1697990uB8;
import X.InterfaceC1398180mNZ;
import X.InterfaceC1659530tB6;
import android.net.Uri;
import com.bytedance.ies.bullet.service.router.RouterServiceKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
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
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.playlet.api.CampaignAdExtra;
import com.ss.android.ugc.aweme.playlet.exp.PlayletAdPrefetch;
import com.ss.android.ugc.aweme.playlet.preload.SeriesDataPrefetchManager;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes24.dex */
public final class PlayletPlayStatusComponent extends AbsFeedComponent {
    public boolean j;
    public String k;
    public final C1398160mNX l;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "PlayletPlayStatusComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        this.a.feedPlayerContext().removeObserverForever(this.l);
        this.j = false;
        super.onDestroyView();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0mNX] */
    public PlayletPlayStatusComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.l = new FeedPlayContextObserver() { // from class: X.0mNX
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
            public final long getFeedPlayerContextFlags() {
                return FeedPlayContextObserver.FLAG_Playing | FeedPlayContextObserver.F0;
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
            public final void Na(FeedResumePlayParam feedResumePlayParam) {
                FeedPlayContextObserver.DefaultImpls.onResumePlay(this, feedResumePlayParam);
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
            public final void j9(FeedFirstFrameParam feedFirstFrameParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, feedFirstFrameParam);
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
            public final void eN(FeedPlayingParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onPlaying(this, param);
                Aweme currentAweme = this.a.getCurrentAweme();
                if (currentAweme != null && currentAweme.isSeriesAweme()) {
                    CopyOnWriteArrayList<InterfaceC1398180mNZ> copyOnWriteArrayList = C1398170mNY.LIZ;
                    Aweme currentAweme2 = this.a.getCurrentAweme();
                    if (currentAweme2 != null) {
                        currentAweme2.getAid();
                    }
                    Iterator<InterfaceC1398180mNZ> it = C1398170mNY.LIZ.iterator();
                    while (it.hasNext()) {
                        it.next().LJ();
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void ip(FeedPlayCompletedParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, param);
                Aweme currentAweme = this.a.getCurrentAweme();
                if (currentAweme != null && currentAweme.isSeriesAweme()) {
                    CopyOnWriteArrayList<InterfaceC1398180mNZ> copyOnWriteArrayList = C1398170mNY.LIZ;
                    Aweme currentAweme2 = this.a.getCurrentAweme();
                    if (currentAweme2 != null) {
                        currentAweme2.getAid();
                    }
                    Iterator<InterfaceC1398180mNZ> it = C1398170mNY.LIZ.iterator();
                    while (it.hasNext()) {
                        it.next().onPlayComplete();
                    }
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
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        String openUrl;
        AwemeRawAd awemeRawAdLIZIZ;
        String openUrl2;
        long jLongValue;
        CampaignAdExtra campaignAdExtraLJIIJJI;
        String eventType;
        String previousPage;
        Long longOrNull;
        String aid;
        String aid2;
        super.onPageSelected(i);
        if (this.j) {
            this.a.feedPlayerContext().removeObserverForever(this.l);
            this.j = false;
        }
        String previousPage2 = null;
        if (StringExtKt.isNotNullOrEmpty(this.k)) {
            String str = this.k;
            Aweme currentAweme = getCurrentAweme();
            if (currentAweme != null) {
                aid2 = currentAweme.getAid();
            } else {
                aid2 = null;
            }
            if (!Intrinsics.areEqual(str, aid2)) {
                CopyOnWriteArrayList<InterfaceC1398180mNZ> copyOnWriteArrayList = C1398170mNY.LIZ;
                Iterator<InterfaceC1398180mNZ> it = C1398170mNY.LIZ.iterator();
                while (it.hasNext()) {
                    it.next().LIZ();
                }
            }
        }
        Aweme currentAweme2 = getCurrentAweme();
        if (currentAweme2 != null && currentAweme2.isSeriesAweme()) {
            Aweme currentAweme3 = getCurrentAweme();
            if (currentAweme3 != null) {
                aid = currentAweme3.getAid();
            } else {
                aid = null;
            }
            this.k = aid;
            this.a.feedPlayerContext().observerForever(this.l);
            this.j = true;
        } else {
            this.k = null;
        }
        Aweme currentAweme4 = getCurrentAweme();
        if (currentAweme4 != null && ((Boolean) PlayletAdPrefetch.LIZ.getValue()).booleanValue() && currentAweme4.isAd()) {
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(currentAweme4);
            if (awemeRawAdLIZIZ2 != null) {
                openUrl = awemeRawAdLIZIZ2.getOpenUrl();
            } else {
                openUrl = null;
            }
            if (C1697990uB8.LIZ(openUrl) && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(currentAweme4)) != null && (openUrl2 = awemeRawAdLIZIZ.getOpenUrl()) != null) {
                Uri uri = Uri.parse(openUrl2);
                Intrinsics.checkNotNull(uri);
                String queryParameterSafely = RouterServiceKt.getQueryParameterSafely(uri, "playlet_id");
                String queryParameterSafely2 = RouterServiceKt.getQueryParameterSafely(uri, "from_order");
                if (queryParameterSafely2 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(queryParameterSafely2)) != null) {
                    jLongValue = longOrNull.longValue();
                } else {
                    jLongValue = 1;
                }
                String queryParameterSafely3 = RouterServiceKt.getQueryParameterSafely(uri, "log_extra");
                if (StringExtKt.isNotNullOrEmpty(queryParameterSafely3)) {
                    campaignAdExtraLJIIJJI = C1694610u5g.LIZIZ.LJIIJJI(queryParameterSafely3);
                } else {
                    campaignAdExtraLJIIJJI = null;
                }
                String queryParameterSafely4 = RouterServiceKt.getQueryParameterSafely(uri, "advertise_param");
                FeedParam feedParamP = this.a.getFeedParamP();
                if (feedParamP != null && (previousPage = feedParamP.getPreviousPage()) != null && previousPage.length() > 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(getEventType());
                    sb.append('_');
                    FeedParam feedParamP2 = this.a.getFeedParamP();
                    if (feedParamP2 != null) {
                        previousPage2 = feedParamP2.getPreviousPage();
                    }
                    sb.append(previousPage2);
                    eventType = StringBuilderCache.release(sb);
                } else {
                    eventType = getEventType();
                }
                SeriesDataPrefetchManager.LIZ(queryParameterSafely, jLongValue, eventType, false, queryParameterSafely4, campaignAdExtraLJIIJJI);
            }
        }
    }
}
