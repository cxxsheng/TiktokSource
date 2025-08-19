package com.ss.android.ugc.aweme.playlet.pocket;

import X.C1689150tws;
import X.C1689160twt;
import X.C1690660tzJ;
import X.C1691500u0f;
import X.C1692490u2G;
import X.C1692520u2J;
import X.C1693080u3D;
import X.C1694520u5X;
import X.C1694940u6D;
import X.C1CZ5;
import X.C2046107tA;
import X.C2124808Dz;
import X.InterfaceC1659530tB6;
import X.InterfaceC1685090tqK;
import android.R;
import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.LuckyDogSDK;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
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
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.payment.PaymentService;
import com.ss.android.ugc.aweme.payment.api.IPaymentService;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.playlet.pocket.PlayletLuckyTaskComponent;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.ugc.aweme.PreviewConfig;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PlayletLuckyTaskComponent extends AbsFeedComponent {
    public String j;
    public List<Integer> k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11637m;
    public InterfaceC1685090tqK n;
    public boolean o;
    public boolean p;
    public boolean q;
    public final C1689150tws r;
    public final C1689160twt s;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "PlayletLuckyTaskComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onResume() {
        super.onResume();
        LJL();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPause() {
        super.onPause();
        LJLIL(true, false);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        LJLIL(true, false);
        this.l = false;
        InterfaceC1685090tqK interfaceC1685090tqK = this.n;
        if (interfaceC1685090tqK != null) {
            interfaceC1685090tqK.LJJII(this.r);
        }
        InterfaceC1685090tqK interfaceC1685090tqK2 = this.n;
        if (interfaceC1685090tqK2 != null) {
            interfaceC1685090tqK2.release();
        }
        this.n = null;
    }

    public final void LJL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("need start timer=");
        sb.append(this.l);
        sb.append(", payment dialog showing=");
        sb.append(this.o);
        sb.append(", is preview end=");
        sb.append(this.p);
        ALog.i("PlayletLuckyTaskComponent", StringBuilderCache.release(sb));
        if (this.l) {
            LuckyDogSDK.showTimerTaskPendant(this.j, LJJZ(this.a.getActivityP()), null, -1);
            if (!this.f11637m && !this.o && !this.p && this.q) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("start timer, needStartTimerComponent size: ");
                Map<String, Boolean> map = C2124808Dz.LIZ;
                sb2.append(map.size());
                ALog.i("PlayletLuckyTaskComponent", StringBuilderCache.release(sb2));
                LuckyDogSDK.startTaskTimer(this.j);
                this.f11637m = true;
                map.put(String.valueOf(hashCode()), Boolean.TRUE);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJIIIZ() {
        String strLIZIZ;
        List<Integer> listEmptyList;
        boolean z;
        Aweme currentAweme;
        SeriesStructV2 seriesStructV2;
        List<Integer> list;
        Aweme currentAweme2;
        Aweme currentAweme3;
        SeriesStructV2 seriesStructV22;
        List<Integer> list2;
        SeriesStructV2 seriesStructV23;
        int iHashCode;
        PreviewConfig previewConfigLJIJI;
        C1694520u5X c1694520u5X = C1694520u5X.LIZIZ;
        if (!c1694520u5X.LJFF(getCurrentAweme()) && !C1691500u0f.LIZIZ.LIZ(getCurrentAweme())) {
            C1692490u2G.LIZIZ.LIZJ(getCurrentAweme());
        }
        Aweme currentAweme4 = getCurrentAweme();
        if (currentAweme4 != null && (previewConfigLJIJI = C1693080u3D.LJIJI(currentAweme4)) != null) {
            Math.max(previewConfigLJIJI.startTime - 150, 0L);
        }
        Aweme currentAweme5 = getCurrentAweme();
        if (currentAweme5 != null) {
            C1693080u3D.LJIJI(currentAweme5);
        }
        this.p = false;
        this.o = false;
        this.q = false;
        C2046107tA c2046107tALIZ = C2124808Dz.LIZ(this.a.getFeedParamP().getPlayletSchemaTransferParams());
        if (c2046107tALIZ == null || (strLIZIZ = c2046107tALIZ.LIZIZ()) == null) {
            strLIZIZ = "";
        }
        this.j = strLIZIZ;
        if (c2046107tALIZ == null || (listEmptyList = c2046107tALIZ.LIZ()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        this.k = listEmptyList;
        C1692520u2J c1692520u2J = C1692520u2J.LIZIZ;
        if (c1692520u2J.LIZLLL(getCurrentAweme()) && !c1692520u2J.LJII(getCurrentAweme())) {
            IPaymentService iPaymentServiceLJIILJJIL = PaymentService.LJIILJJIL();
            InterfaceC1685090tqK interfaceC1685090tqKLJI = null;
            String aid = null;
            if (iPaymentServiceLJIILJJIL != null) {
                Aweme currentAweme6 = getCurrentAweme();
                if (currentAweme6 != null) {
                    aid = currentAweme6.getAid();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.a.getFeedParamP().getEventType());
                sb.append('_');
                Fragment fragment = getFragment();
                if (fragment != null) {
                    iHashCode = fragment.hashCode();
                } else {
                    iHashCode = 0;
                }
                sb.append(iHashCode);
                interfaceC1685090tqKLJI = iPaymentServiceLJIILJJIL.LJI(aid, StringBuilderCache.release(sb));
            }
            this.n = interfaceC1685090tqKLJI;
            if (interfaceC1685090tqKLJI != null) {
                interfaceC1685090tqKLJI.LIZLLL(this.r);
            }
        }
        if (!TextUtils.isEmpty(this.j) && this.a.getActivityP() != null) {
            Aweme currentAweme7 = getCurrentAweme();
            if (currentAweme7 != null && currentAweme7.isAd()) {
                LJLIL(true, false);
            } else if (this.k.isEmpty() || ((this.k.contains(2) && (((currentAweme2 = getCurrentAweme()) != null && (seriesStructV23 = currentAweme2.seriesInfo) != null && C1694940u6D.LJFF(seriesStructV23)) || ((currentAweme3 = getCurrentAweme()) != null && (seriesStructV22 = currentAweme3.seriesInfo) != null && (list2 = seriesStructV22.seriesPaidTypeList) != null && list2.contains(2)))) || (this.k.contains(7) && (currentAweme = getCurrentAweme()) != null && (seriesStructV2 = currentAweme.seriesInfo) != null && (list = seriesStructV2.seriesPaidTypeList) != null && list.contains(7)))) {
                z = true;
                this.l = z;
            } else {
                LJLIL(true, false);
            }
            z = false;
            this.l = z;
        }
        if ((c1694520u5X.LJ(getCurrentAweme()) || C1691500u0f.LIZIZ.LJIIIIZZ(getCurrentAweme()) || C1692490u2G.LIZIZ.LJII(getCurrentAweme())) && !c1692520u2J.LJII(getCurrentAweme())) {
            this.p = true;
            LJLIL(false, true);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("need start timer=");
        sb2.append(this.l);
        ALog.i("PlayletLuckyTaskComponent", StringBuilderCache.release(sb2));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        LJLIL(true, false);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        LJL();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0tws] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0twt] */
    public PlayletLuckyTaskComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = "";
        this.k = CollectionsKt__CollectionsKt.emptyList();
        this.r = new C1CZ5() { // from class: X.0tws
            @Override // X.C1CZ5
            public final void LJI(Long l) {
            }

            @Override // X.C1CZ5
            public final void LJIJI() {
            }

            @Override // X.C1CZ5
            public final void LJLJJI(C1670160tSF params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C1CZ5
            public final void LJFF(C1694220u53 params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C1CZ5
            public final void LJII(C960790b06 params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C1CZ5
            public final void LJIILJJIL(C1695330u6q paymentData) {
                Intrinsics.checkNotNullParameter(paymentData, "paymentData");
            }

            @Override // X.C1CZ5
            public final void LJJ(C1694230u54 params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C1CZ5
            public final void LJJI(C1694220u53 params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C1CZ5
            public final void LJJJLZIJ(C964790b6Y params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C1CZ5
            public final void LJIIJ(C960800b07 params) {
                Intrinsics.checkNotNullParameter(params, "params");
                C1692520u2J c1692520u2J = C1692520u2J.LIZIZ;
                if (c1692520u2J.LIZLLL(this.a.getCurrentAweme()) && !c1692520u2J.LJII(this.a.getCurrentAweme())) {
                    Aweme currentAweme = this.a.getCurrentAweme();
                    if (currentAweme != null && C1693080u3D.LJIIIZ(currentAweme)) {
                        return;
                    }
                    PlayletLuckyTaskComponent playletLuckyTaskComponent = this.a;
                    playletLuckyTaskComponent.p = false;
                    playletLuckyTaskComponent.LJL();
                }
            }

            @Override // X.C1CZ5
            public final void LJIILIIL(C1684710tpi params) {
                Intrinsics.checkNotNullParameter(params, "params");
                C1692520u2J c1692520u2J = C1692520u2J.LIZIZ;
                if (c1692520u2J.LIZLLL(this.a.getCurrentAweme()) && !c1692520u2J.LJII(this.a.getCurrentAweme())) {
                    Aweme currentAweme = this.a.getCurrentAweme();
                    if (currentAweme != null && C1693080u3D.LJIIIZ(currentAweme)) {
                        return;
                    }
                    PlayletLuckyTaskComponent playletLuckyTaskComponent = this.a;
                    playletLuckyTaskComponent.p = true;
                    playletLuckyTaskComponent.LJLIL(false, true);
                }
            }
        };
        this.s = new DialogShowingManager.OnGuideShowingListener() { // from class: X.0twt
            @Override // com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager.OnGuideShowingListener
            public final void onGuideHide() {
                PlayletLuckyTaskComponent playletLuckyTaskComponent = this.a;
                playletLuckyTaskComponent.o = false;
                playletLuckyTaskComponent.LJL();
            }

            @Override // com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager.OnGuideShowingListener
            public final void onGuideShow() {
                PlayletLuckyTaskComponent playletLuckyTaskComponent = this.a;
                playletLuckyTaskComponent.o = true;
                playletLuckyTaskComponent.LJLIL(false, false);
            }
        };
    }

    public final FrameLayout LJJZ(Activity activity) {
        if (activity == null) {
            return null;
        }
        try {
            return (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()), R.id.content);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.poc.pla138", "gacroo", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        LifecycleOwner viewLifecycleOwner;
        Fragment fragment = getFragment();
        if (fragment != null && (viewLifecycleOwner = fragment.getViewLifecycleOwner()) != null) {
            this.a.feedPlayerContext().observer(viewLifecycleOwner, new FeedPlayContextObserver() { // from class: X.0mNh
                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
                public final long getFeedPlayerContextFlags() {
                    return FeedPlayContextObserver.D0 | FeedPlayContextObserver.FLAG_Playing | FeedPlayContextObserver.FLAG_PausePlay | FeedPlayContextObserver.B0 | FeedPlayContextObserver.T0;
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
                public final void ip(FeedPlayCompletedParam feedPlayCompletedParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, feedPlayCompletedParam);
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
                public final void yD(FeedResumePlayParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void LI(FeedPausePlayParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    PlayletLuckyTaskComponent playletLuckyTaskComponent = this.a;
                    playletLuckyTaskComponent.q = false;
                    playletLuckyTaskComponent.LJLIL(false, false);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Na(FeedResumePlayParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    PlayletLuckyTaskComponent playletLuckyTaskComponent = this.a;
                    playletLuckyTaskComponent.q = true;
                    playletLuckyTaskComponent.LJL();
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void a4(FeedPlayStopParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    PlayletLuckyTaskComponent playletLuckyTaskComponent = this.a;
                    playletLuckyTaskComponent.q = false;
                    playletLuckyTaskComponent.LJLIL(false, false);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void eN(FeedPlayingParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    PlayletLuckyTaskComponent playletLuckyTaskComponent = this.a;
                    playletLuckyTaskComponent.q = true;
                    playletLuckyTaskComponent.LJL();
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void VC(FeedPlayProgressParam param, String str) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, param, str);
                    this.a.getClass();
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }
            });
        }
        FragmentActivity fragmentActivityLJJLIIJ = LJJLIIJ();
        if (fragmentActivityLJJLIIJ != null) {
            DialogShowingManager.Companion.getInstance(fragmentActivityLJJLIIJ).setPaymentDialogShowingListener(this.s);
        }
    }

    public final void LJLIL(boolean z, boolean z2) {
        if (!this.f11637m && PlayletPerfExp.LIZ().LJII()) {
            return;
        }
        Map<String, Boolean> map = C2124808Dz.LIZ;
        map.remove(String.valueOf(hashCode()));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stop task timer, needHide=");
        sb.append(z);
        sb.append(", needStartTimerComponent size: ");
        sb.append(map.size());
        ALog.i("PlayletLuckyTaskComponent", StringBuilderCache.release(sb));
        if (map.isEmpty()) {
            LuckyDogSDK.stopTaskTimer(this.j);
            if (z) {
                LuckyDogSDK.hideTimerTaskPendant(this.j, LJJZ(this.a.getActivityP()));
            }
        }
        this.f11637m = false;
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (z2) {
            String str = C2124808Dz.LIZIZ;
            if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(str, 1).getBoolean(curUserId, false)) {
                ToastUtil.centerToast(com.ss.android.ugc.aweme.R.string.__res_0x7f116809, 1);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(str, 1).storeBoolean(curUserId, true);
            }
        }
    }
}
