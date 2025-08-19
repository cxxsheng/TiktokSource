package com.bytedance.ies.ugc.aweme.hangout.detail.component;

import X.C105Y;
import X.C14M9;
import X.C1BKR;
import X.C20293614Lz;
import X.InterfaceC1296600jjj;
import X.InterfaceC1659530tB6;
import X.InterfaceC1700900uFp;
import android.content.ComponentCallbacks2;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.hangout.bridge.HangoutPageBridge;
import com.bytedance.ies.ugc.aweme.hangout.cache.HangoutInnerCacheManager;
import com.bytedance.ies.ugc.aweme.hangout.detail.component.HangoutInnerFeedComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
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
import com.ss.android.ugc.aweme.feed.model.hangout.HangoutClientExtra;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.widget.LoadMoreFrameLayout;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.HashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class HangoutInnerFeedComponent extends AbsFeedComponent {
    public long j;
    public boolean k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f7678m;
    public int n;
    public final HashSet<String> o;
    public int p;
    public int q;
    public String r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public long f7679t;
    public long u;
    public boolean v;
    public final String w;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "HangoutInnerFeedComponent";
    }

    public final void LJJZ() {
        if (this.k) {
            return;
        }
        this.k = true;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_hangout");
        eventMapBuilderNewBuilder.appendParam("play_index", LJJLIL());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("first_video_draw_loading_show", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.hangout.detail.component.HangoutInnerFeedComponent", "com.bytedance.ies.ugc.aweme.hangout.detail.component.HangoutInnerFeedComponent", "mobFirstLoadingShow", "()V", "0");
        LJL();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        String strK0;
        FeedParam feedParamP = this.a.getFeedParamP();
        long j = this.u;
        long j2 = this.f7679t;
        long j3 = j - j2;
        if (j != -1 && j2 != -1 && j3 > 0) {
            if (this.a.getActivityP() instanceof InterfaceC1296600jjj) {
                ComponentCallbacks2 activityP = this.a.getActivityP();
                Intrinsics.checkNotNull(activityP, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.slides_back.IDetailSlideBackHelper");
                strK0 = ((InterfaceC1296600jjj) activityP).K0();
                if (Intrinsics.areEqual("system_back", strK0)) {
                    strK0 = "slide";
                }
            } else {
                strK0 = "";
            }
            C1BKR.LIZIZ.LJIILJJIL(new C20293614Lz(feedParamP.getFromAwemeType(), feedParamP.getAid(), j3, feedParamP.getEnterFrom(), strK0, feedParamP.getPreEnterMethod()));
        }
    }

    public final void LJL() {
        String aid;
        Object objCreateFailure;
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null && (aid = currentAweme.getAid()) != null && aid.length() != 0) {
            String aid2 = this.a.getFeedParamP().getAid();
            if (LJJLIL() != 0 || !TextUtils.equals(currentAweme.getAid(), aid2)) {
                HangoutInnerCacheManager hangoutInnerCacheManager = HangoutInnerCacheManager.LIZ;
                if (!HangoutInnerCacheManager.LIZJ(currentAweme)) {
                    return;
                }
            }
            if (this.o.contains(aid)) {
                return;
            }
            this.o.add(aid);
            try {
                objCreateFailure = this.a.feedDataContext().getItem(LJJLIL() + 1);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.han.de.com3.han20", "mfirxupsl", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_hangout");
            eventMapBuilderNewBuilder.appendParam("play_index", LJJLIL());
            eventMapBuilderNewBuilder.appendParam("loadmore_finish", this.l);
            eventMapBuilderNewBuilder.appendParam("from_enter_duration", SystemClock.elapsedRealtime() - this.j);
            HangoutInnerCacheManager hangoutInnerCacheManager2 = HangoutInnerCacheManager.LIZ;
            eventMapBuilderNewBuilder.appendParam("is_key_slide", !HangoutInnerCacheManager.LIZJ((Aweme) objCreateFailure) ? 1 : 0);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("first_x_video_up_slide", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.hangout.detail.component.HangoutInnerFeedComponent", "com.bytedance.ies.ugc.aweme.hangout.detail.component.HangoutInnerFeedComponent", "mobFirstXUpSlide", "()V", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageScrollStateChanged(int i) {
        this.p = i;
        if (i == 0) {
            this.r = "NONE";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HangoutInnerFeedComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = -1L;
        this.o = new HashSet<>();
        this.p = -1;
        this.q = -1;
        this.r = "NONE";
        this.s = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS338S0000000_40.get$arr$(48));
        this.f7679t = -1L;
        this.u = -1L;
        this.w = feedContext.getFeedParamP().getAid();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        HangoutPageBridge hangoutPageBridge;
        C14M9 c14m9Zk1;
        super.onPageSelected(i);
        HangoutInnerCacheManager hangoutInnerCacheManager = HangoutInnerCacheManager.LIZ;
        Aweme item = this.a.feedDataContext().getItem(i);
        if (item != null && (hangoutPageBridge = (HangoutPageBridge) this.s.getValue()) != null && (c14m9Zk1 = hangoutPageBridge.Zk1()) != null) {
            c14m9Zk1.LIZ(item.getAid());
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJJLIIIJJI(List<? extends Aweme> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.l = 1;
        this.f7678m++;
        int i = this.n;
        this.n = 0;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_hangout");
        eventMapBuilderNewBuilder.appendParam("request_times", this.f7678m);
        eventMapBuilderNewBuilder.appendParam("loading_show", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("draw_load_more_request", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.hangout.detail.component.HangoutInnerFeedComponent", "com.bytedance.ies.ugc.aweme.hangout.detail.component.HangoutInnerFeedComponent", "mobLoadMoreRequest", "()V", "0");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        LoadMoreFrameLayout loadMoreFrameLayout;
        this.j = SystemClock.elapsedRealtime();
        this.a.feedPlayerContext().observer(LJJLIIJ(), new FeedPlayContextObserver() { // from class: X.0mMs
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
            public final long getFeedPlayerContextFlags() {
                return FeedPlayContextObserver.FLAG_RenderFirstFrame | FeedPlayContextObserver.B0 | FeedPlayContextObserver.FLAG_PausePlay;
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, feedFirstFrameFromResumeParam);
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
            public final void LI(FeedPausePlayParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onPausePlay(this, param);
                Aweme currentAweme = this.a.getCurrentAweme();
                if (currentAweme == null) {
                    return;
                }
                if (Intrinsics.areEqual(this.a.w, currentAweme.getAid())) {
                    HangoutInnerFeedComponent hangoutInnerFeedComponent = this.a;
                    hangoutInnerFeedComponent.v = true;
                    hangoutInnerFeedComponent.u = System.currentTimeMillis();
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Na(FeedResumePlayParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onResumePlay(this, param);
                Aweme currentAweme = this.a.getCurrentAweme();
                if (currentAweme == null) {
                    return;
                }
                if (Intrinsics.areEqual(this.a.w, currentAweme.getAid())) {
                    HangoutInnerFeedComponent hangoutInnerFeedComponent = this.a;
                    hangoutInnerFeedComponent.v = false;
                    hangoutInnerFeedComponent.f7679t = System.currentTimeMillis();
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void j9(FeedFirstFrameParam param) {
                String aid;
                Intrinsics.checkNotNullParameter(param, "param");
                Aweme currentAweme = this.a.getCurrentAweme();
                if (currentAweme == null || (aid = currentAweme.getAid()) == null || aid.length() == 0 || !TextUtils.equals(aid, param.getId())) {
                    return;
                }
                if (Intrinsics.areEqual(this.a.w, aid)) {
                    this.a.f7679t = System.currentTimeMillis();
                    this.a.v = false;
                    return;
                }
                HangoutInnerFeedComponent hangoutInnerFeedComponent = this.a;
                if (hangoutInnerFeedComponent.v) {
                    return;
                }
                hangoutInnerFeedComponent.v = true;
                hangoutInnerFeedComponent.u = System.currentTimeMillis();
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
        if (view != null && (loadMoreFrameLayout = (LoadMoreFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.py_)) != null) {
            loadMoreFrameLayout.LIZ(new InterfaceC1700900uFp() { // from class: X.14Ll
                @Override // X.InterfaceC1700900uFp
                public final void onShow() {
                    HangoutInnerFeedComponent hangoutInnerFeedComponent = this.LIZ;
                    hangoutInnerFeedComponent.n = 1;
                    Aweme currentAweme = hangoutInnerFeedComponent.getCurrentAweme();
                    if (currentAweme == null) {
                        return;
                    }
                    String aid = this.LIZ.a.getFeedParamP().getAid();
                    if (this.LIZ.LJJLIL() == 0 && TextUtils.equals(currentAweme.getAid(), aid)) {
                        this.LIZ.LJJZ();
                        return;
                    }
                    HangoutInnerCacheManager hangoutInnerCacheManager = HangoutInnerCacheManager.LIZ;
                    if (!HangoutInnerCacheManager.LIZJ(currentAweme)) {
                        return;
                    }
                    this.LIZ.LJJZ();
                }
            });
        }
        boolean z = HangoutInnerCacheManager.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageScrolled(int i, float f, int i2) {
        String str;
        Aweme item;
        HangoutClientExtra hangoutClientExtra;
        String nickname;
        if (this.p == 1) {
            if (i == LJJLIL() && f > 0.0f) {
                this.q = i + 1;
                str = "DOWN";
                if (!Intrinsics.areEqual(this.r, "DOWN")) {
                    HangoutInnerCacheManager hangoutInnerCacheManager = HangoutInnerCacheManager.LIZ;
                    if (HangoutInnerCacheManager.LIZLLL && (item = this.a.feedDataContext().getItem(this.q)) != null && (hangoutClientExtra = item.getHangoutClientExtra()) != null && hangoutClientExtra.LIZ() == HangoutClientExtra.CacheType.INNER_CACHE_UNCONSUMED) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("tryConsumeCache: move down aweme=");
                        User author = item.getAuthor();
                        String nickname2 = null;
                        if (author != null) {
                            nickname = author.getNickname();
                        } else {
                            nickname = null;
                        }
                        sb.append(nickname);
                        C105Y.LIZ(this, StringBuilderCache.release(sb));
                        hangoutClientExtra.LJII(HangoutClientExtra.CacheType.INNER_CACHE_CONSUMED);
                        if (HangoutInnerCacheManager.LIZLLL) {
                            HangoutInnerCacheManager.LIZ().remove(item);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("remove: aweme=");
                            User author2 = item.getAuthor();
                            if (author2 != null) {
                                nickname2 = author2.getNickname();
                            }
                            sb2.append(nickname2);
                            C105Y.LIZ(hangoutInnerCacheManager, StringBuilderCache.release(sb2));
                            if (HangoutInnerCacheManager.LIZ().size() < HangoutInnerCacheManager.LIZIZ().LIZJ) {
                                C105Y.LIZ(hangoutInnerCacheManager, "remove: size smaller than threshold, start request");
                                HangoutInnerCacheManager.LIZLLL();
                            }
                        }
                    }
                    LJL();
                }
            } else if (i < LJJLIL()) {
                this.q = i;
                str = "UP";
            } else {
                this.q = -1;
                str = "NONE";
            }
            this.r = str;
        }
    }
}
