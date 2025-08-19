package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.playlet;

import X.C1289590jYQ;
import X.C1690660tzJ;
import X.C1693080u3D;
import X.C1694500u5V;
import X.C1694550u5a;
import X.C1694560u5b;
import X.C1697090u9g;
import X.InterfaceC1659530tB6;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.entertainment.basement.apm.ApmOpState;
import com.ss.android.ugc.aweme.entertainment.basement.apm.EntertainmentPerformanceImpl;
import com.ss.android.ugc.aweme.exp.PlayletPerfExp;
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
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.playlet.PlayletVideoComponent;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.payment.api.IAdsPaymentStatusUtilsService;
import com.ss.android.ugc.aweme.payment.api.IPaidContentStatusMapService;
import com.ss.android.ugc.aweme.payment.service.AdsPaymentStatusUtilsService;
import com.ss.android.ugc.aweme.payment.service.PaidContentStatusMapService;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes28.dex */
public final class PlayletVideoComponent extends AbsFeedComponent {
    public Aweme j;
    public Long k;
    public Long l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9974m;
    public boolean n;
    public final C1694500u5V o;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "PlayletVideoComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPause() {
        super.onPause();
        LJL("onPause");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        this.a.feedPlayerContext().removeObserverForever(this.o);
        EventBusWrapper.unregister(this);
        this.n = false;
        LJL("onDestroyView");
        super.onDestroyView();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onResume() {
        String previousPage;
        super.onResume();
        IPlayletHelperService playletHelper = PlayletServiceProvider.INSTANCE.getPlayletHelper();
        FeedParam feedParamP = this.a.getFeedParamP();
        if (feedParamP != null) {
            previousPage = feedParamP.getPreviousPage();
        } else {
            previousPage = null;
        }
        playletHelper.setPreviousPage(previousPage);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJIIIZ() {
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null && C1697090u9g.LJIIJJI(currentAweme)) {
            EntertainmentPerformanceImpl.LJFF().LJ(getEventType(), ApmOpState.PLAY_VIDEO, new ALambdaS864S0100000_33(this, 386));
        }
    }

    public final void LJLIL() {
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null && C1697090u9g.LJIIJJI(currentAweme)) {
            EntertainmentPerformanceImpl.LJFF().LJ(getEventType(), ApmOpState.SLIDE, new ALambdaS864S0100000_33(this, 387));
        }
    }

    public final Map<String, String> LJJZ() {
        String string;
        String string2;
        IPaidContentStatusMapService iPaidContentStatusMapServiceLJIIJJI;
        String string3;
        Pair[] pairArr = new Pair[6];
        String strLJIIJ = C1697090u9g.LJIIJ(getEventType(), "play_video_method");
        if (strLJIIJ == null) {
            strLJIIJ = "slide";
        }
        pairArr[0] = TuplesKt.to("play_video_method", strLJIIJ);
        boolean z = true;
        pairArr[1] = TuplesKt.to("current_video", C1289590jYQ.LJFF(getCurrentAweme()));
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme == null || currentAweme.chargeInfo == null) {
            z = false;
        }
        pairArr[2] = TuplesKt.to("is_charge", String.valueOf(z));
        IAdsPaymentStatusUtilsService iAdsPaymentStatusUtilsServiceLIZ = AdsPaymentStatusUtilsService.LIZ();
        String str = "";
        if (iAdsPaymentStatusUtilsServiceLIZ == null || (string = Boolean.valueOf(iAdsPaymentStatusUtilsServiceLIZ.LJIIJJI(getCurrentAweme())).toString()) == null) {
            string = "";
        }
        pairArr[3] = TuplesKt.to("is_iaa", string);
        IAdsPaymentStatusUtilsService iAdsPaymentStatusUtilsServiceLIZ2 = AdsPaymentStatusUtilsService.LIZ();
        if (iAdsPaymentStatusUtilsServiceLIZ2 == null || (string2 = Boolean.valueOf(iAdsPaymentStatusUtilsServiceLIZ2.LJIIJ(getCurrentAweme())).toString()) == null) {
            string2 = "";
        }
        pairArr[4] = TuplesKt.to("is_new_iaa", string2);
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPaidContentStatusMapService.class, false);
        if (serviceFromMap != null) {
            iPaidContentStatusMapServiceLJIIJJI = (IPaidContentStatusMapService) serviceFromMap;
        } else {
            iPaidContentStatusMapServiceLJIIJJI = PaidContentStatusMapService.LJIIJJI();
        }
        if (iPaidContentStatusMapServiceLJIIJJI != null && (string3 = Boolean.valueOf(iPaidContentStatusMapServiceLJIIJJI.LIZ(LJJLIIJ())).toString()) != null) {
            str = string3;
        }
        pairArr[5] = TuplesKt.to("is_from_complete_slide", str);
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0u5V] */
    public PlayletVideoComponent(final InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.o = new FeedPlayContextObserver() { // from class: X.0u5V
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
            public final long getFeedPlayerContextFlags() {
                return FeedPlayContextObserver.z0 | FeedPlayContextObserver.C0 | FeedPlayContextObserver.F0;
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
            public final void Na(FeedResumePlayParam feedResumePlayParam) {
                FeedPlayContextObserver.DefaultImpls.onResumePlay(this, feedResumePlayParam);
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
            public final void LLLJ(FeedPlayReadyParam param) {
                Aweme currentAweme;
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onRenderReady(this, param);
                if (this.a.getCurrentAweme() != null && (currentAweme = this.a.getCurrentAweme()) != null && C1693080u3D.LJIIZILJ(currentAweme)) {
                    PlayletServiceProvider.INSTANCE.getPlayletHelper().LJIIJ();
                    this.a.l = Long.valueOf(System.currentTimeMillis());
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void j9(FeedFirstFrameParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, param);
                Aweme currentAweme = this.a.getCurrentAweme();
                if (currentAweme != null && C1697090u9g.LJIIJJI(currentAweme)) {
                    EntertainmentPerformanceImpl.LJFF().LIZJ(ApmOpState.PLAY_VIDEO, null);
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void ip(FeedPlayCompletedParam param) {
                Aweme currentAweme;
                Long lValueOf;
                Video video;
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, param);
                if (this.a.getCurrentAweme() != null && (currentAweme = this.a.getCurrentAweme()) != null && C1693080u3D.LJIIZILJ(currentAweme)) {
                    PlayletVideoComponent playletVideoComponent = this.a;
                    playletVideoComponent.j = playletVideoComponent.getCurrentAweme();
                    PlayletVideoComponent playletVideoComponent2 = this.a;
                    Aweme currentAweme2 = playletVideoComponent2.getCurrentAweme();
                    if (currentAweme2 != null && (video = currentAweme2.getVideo()) != null) {
                        lValueOf = Long.valueOf(RangesKt___RangesKt.coerceAtLeast(video.getDuration(), 0L));
                    } else {
                        lValueOf = Long.valueOf(RangesKt___RangesKt.coerceAtLeast(feedContext.feedPlayerContext().LJIIJ().getDuration(), 0L));
                    }
                    playletVideoComponent2.k = lValueOf;
                    this.a.LJL("onPlayCompleted");
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:38:0x012b  */
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void Pz(com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam r18) {
                /*
                    Method dump skipped, instructions count: 503
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1694500u5V.Pz(com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam):void");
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
    public final void handlePauseP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        LJL("handlePauseP");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        String previousPage;
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        IPlayletHelperService playletHelper = PlayletServiceProvider.INSTANCE.getPlayletHelper();
        FeedParam feedParamP = this.a.getFeedParamP();
        if (feedParamP != null) {
            previousPage = feedParamP.getPreviousPage();
        } else {
            previousPage = null;
        }
        playletHelper.setPreviousPage(previousPage);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageScrollStateChanged(int i) {
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null && C1697090u9g.LJIIJJI(currentAweme)) {
            if (i != 0) {
                if (i != 1) {
                    LJLIL();
                } else {
                    LJLIL();
                }
            } else {
                EntertainmentPerformanceImpl.LJFF().LIZJ(ApmOpState.SLIDE, null);
            }
            PlayletServiceProvider.INSTANCE.getPlayletHelper().LJJ(i);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void tryFeedPause(C1694550u5a event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.a.feedPlayerContext().LJIIJ().isPlaying()) {
            return;
        }
        this.a.feedPlayerContext().LJIIJ().LJIIIZ();
        StringBuilderCache.get().append("try pause feed play due to ");
        throw null;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void tryFeedPlay(C1694560u5b event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.a.feedPlayerContext().LJIIJ().isPlaying()) {
            return;
        }
        this.a.feedPlayerContext().LJIIJ().resumePlay();
        StringBuilderCache.get().append("try resume feed play due to ");
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        IPaidContentStatusMapService iPaidContentStatusMapServiceLJIIJJI;
        super.onPageSelected(i);
        if (this.n) {
            this.a.feedPlayerContext().removeObserverForever(this.o);
            this.n = false;
            this.f9974m = false;
        }
        LJL("onPageSelected");
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null && C1693080u3D.LJIIZILJ(currentAweme)) {
            this.j = getCurrentAweme();
            this.a.feedPlayerContext().observerForever(this.o);
            EventBusWrapper.register(this);
            this.n = true;
        }
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPaidContentStatusMapService.class, false);
        if (serviceFromMap != null) {
            iPaidContentStatusMapServiceLJIIJJI = (IPaidContentStatusMapService) serviceFromMap;
        } else {
            iPaidContentStatusMapServiceLJIIJJI = PaidContentStatusMapService.LJIIJJI();
        }
        if (iPaidContentStatusMapServiceLJIIJJI != null) {
            iPaidContentStatusMapServiceLJIIJJI.LJII(LJJLIIJ());
        }
    }

    public final void LJL(String str) {
        String aid;
        Aweme aweme = this.j;
        boolean z = false;
        if (aweme != null && C1693080u3D.LJIIZILJ(aweme) && this.k != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reportWatchHistory, enter_method: ");
            sb.append(str);
            sb.append(", aweme_id: ");
            Aweme aweme2 = this.j;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            sb.append(aid);
            sb.append(", currentPosition: ");
            sb.append(this.k);
            ALog.i("PlayletVideoComponent", StringBuilderCache.release(sb));
            PlayletServiceProvider playletServiceProvider = PlayletServiceProvider.INSTANCE;
            playletServiceProvider.getPlayletHelper().LIZ(this.k, this.j);
            if (PlayletPerfExp.LIZ().LIZLLL()) {
                if (Intrinsics.areEqual(str, "handlePauseP") || Intrinsics.areEqual(str, "onDestroyView")) {
                    z = true;
                }
                playletServiceProvider.getPlayletHelper().LJIJJ(this.j, this.k, z);
            } else {
                playletServiceProvider.getPlayletHelper().LJIJJ(this.j, this.k, true);
            }
            this.j = null;
            this.k = null;
        }
    }
}
