package com.ss.android.ugc.aweme.detail.jingxuan;

import X.C09CI;
import X.C1296840jk7;
import X.C1398090mNQ;
import X.C1679750thi;
import X.C1690660tzJ;
import X.C2034507rI;
import X.C545980LMr;
import X.C781140Udp;
import X.InterfaceC1296540jjd;
import X.InterfaceC1659530tB6;
import X.InterfaceC2354961H0h;
import Y.AObjectS141S0100000_1;
import Y.AObjectS170S0100000_33;
import Y.AObserverS235S0100000_1;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.jingxuan.JxPadCleanModeComponent;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeService;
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
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeServiceImpl;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.seekbar.CustomizedUISeekBar;
import com.ss.android.ugc.aweme.jingxuan.core.api.IAwemeJingxuanService;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JXPadCleanModeExp;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.view.swipe.SwipeDismissFrameLayout;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes28.dex */
public class JxPadCleanModeComponent extends AbsFeedComponent {
    public CountDownTimer j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f9312m;
    public C1679750thi n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final AObserverS235S0100000_1 s;

    /* renamed from: t, reason: collision with root package name */
    public final C1398090mNQ f9313t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        ((IAwemeJingxuanService) this.l.getValue()).LJFF();
        EventBusWrapper.unregister(this);
    }

    public final void LJJZ() {
        ICleanModeService iCleanModeService = (ICleanModeService) this.k.getValue();
        if (iCleanModeService != null) {
            iCleanModeService.toggleCleanModeInVH(getFragment(), getEventType(), ((CleanModeCommand) this.f9312m.getValue()).LJ());
        }
        LJLIL();
    }

    public final void LJLIL() {
        if (this.j == null) {
            C781140Udp c781140Udp = JXPadCleanModeExp.LIZ;
            this.j = new CountDownTimer(JXPadCleanModeExp.LIZLLL, 1000L, new CountDownTimer.CountDownTimerListener() { // from class: X.0thg
                @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                public final void onStart() {
                }

                @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                public final void onTick(long j) {
                }

                @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                public final void onFinish() {
                    C09CI.LIZ(true, this.a.a, "auto");
                    this.a.LJLJI();
                }
            });
        }
        if (!this.u && this.w) {
            CountDownTimer countDownTimer = this.j;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            CountDownTimer countDownTimer2 = this.j;
            if (countDownTimer2 != null) {
                countDownTimer2.start();
            }
        }
    }

    public final void LJLJI() {
        LJLJJLL((List) this.q.getValue());
        ICleanModeService iCleanModeService = (ICleanModeService) this.k.getValue();
        if (iCleanModeService != null) {
            iCleanModeService.toggleCleanModeInVH(getFragment(), getEventType(), (CleanModeCommand) this.f9312m.getValue());
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        this.w = false;
        CountDownTimer countDownTimer = this.j;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        this.w = true;
        if (!this.v) {
            LJLIL();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final boolean rq(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        C09CI.LIZ(!this.u, this.a, "click");
        if (this.u) {
            LJJZ();
            return true;
        }
        LJLJI();
        return true;
    }

    @Subscribe
    public final void onSeekBarDrag(C545980LMr event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.u) {
            if (event.LIZ) {
                View view = (View) this.p.getValue();
                if (view != null) {
                    ViewExtensionsKt.LJIIIIZZ(view);
                    return;
                }
                return;
            }
            LJJZ();
            C09CI.LIZ(false, this.a, "click_progress_bar");
            return;
        }
        C09CI.LIZ(event.LIZ, this.a, "click_progress_bar");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v24, types: [X.0mNQ] */
    public JxPadCleanModeComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(244));
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(131));
        this.f9312m = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(130));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 239));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 234));
        this.q = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(258));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 233));
        this.s = new AObserverS235S0100000_1(this, 5);
        this.f9313t = new FeedPlayContextObserver() { // from class: X.0mNQ
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
            public final long getFeedPlayerContextFlags() {
                return FeedPlayContextObserver.FLAG_RenderFirstFrame;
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
            public final void j9(FeedFirstFrameParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, param);
                C09CI.LIZ(false, this.a.a, "auto");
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
        this.v = true;
        this.w = true;
    }

    public void LJL(CleanModeCommand cleanModeCommand) {
        Intrinsics.checkNotNullParameter(cleanModeCommand, "cleanModeCommand");
        if (!Intrinsics.areEqual(cleanModeCommand.LIZIZ, "JxPadPinchComponent")) {
            return;
        }
        this.u = cleanModeCommand.LIZ;
        IAwemeJingxuanService iAwemeJingxuanService = (IAwemeJingxuanService) this.l.getValue();
        if (iAwemeJingxuanService != null) {
            iAwemeJingxuanService.LJFF();
        }
        C1679750thi c1679750thi = this.n;
        if (c1679750thi != null) {
            c1679750thi.setCleanMode(this.u);
        }
        CustomizedUISeekBar customizedUISeekBar = (CustomizedUISeekBar) this.p.getValue();
        if (customizedUISeekBar != null) {
            customizedUISeekBar.setDisableDragWhenNotShow(!this.u);
        }
        for (View view : (List) this.q.getValue()) {
            if (this.u) {
                ViewExtensionsKt.LJII(view);
            } else {
                ViewExtensionsKt.LJIIIIZZ(view);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void LJLJJLL(List<View> views) {
        View view;
        Intrinsics.checkNotNullParameter(views, "views");
        if (!(!views.isEmpty()) && (view = (View) this.o.getValue()) != null) {
            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ji__res_0x7f0a4143);
            if (viewGroup != null) {
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() == 0 && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getId() != R.id.back_btn) {
                        views.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                    }
                }
            }
            Object value = this.r.getValue();
            if (value != null) {
                views.add(value);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        FeedItemFragmentVM feedVM;
        QLiveData<Boolean> qLiveData;
        IFeedViewHolder currentViewHolder;
        FeedItemFragmentVM feedVM2;
        QLiveData<Boolean> qLiveData2;
        super.onPageSelected(i);
        if (this.v) {
            Fragment fragment = getFragment();
            if (fragment != null && (currentViewHolder = getCurrentViewHolder()) != null && (feedVM2 = currentViewHolder.getFeedVM()) != null && (qLiveData2 = feedVM2.m6) != null) {
                qLiveData2.observe(fragment, this.s);
            }
            this.v = false;
        } else {
            IFeedViewHolder currentViewHolder2 = getCurrentViewHolder();
            if (currentViewHolder2 != null && (feedVM = currentViewHolder2.getFeedVM()) != null && (qLiveData = feedVM.m6) != null) {
                qLiveData.removeObserver(this.s);
            }
            LJJZ();
        }
        ((CleanModeCommand) this.f9312m.getValue()).LJ = i;
        ((List) this.q.getValue()).clear();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final boolean qJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (this.a.feedPlayerContext().LJIJJLI(aweme)) {
            if (this.u) {
                ICleanModeService iCleanModeService = (ICleanModeService) this.k.getValue();
                if (iCleanModeService != null) {
                    iCleanModeService.toggleCleanModeInVH(getFragment(), getEventType(), ((CleanModeCommand) this.f9312m.getValue()).LJ());
                }
                C09CI.LIZ(false, this.a, "double_click");
            }
            this.x = true;
            CountDownTimer countDownTimer = this.j;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
        }
        this.a.feedPlayerContext().LJIILL(aweme, true);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        C1679750thi c1679750thi;
        FragmentActivity nullableActivity = getNullableActivity();
        if (nullableActivity != null) {
            c1679750thi = (C1679750thi) nullableActivity.findViewById(R.id.fy3);
        } else {
            c1679750thi = null;
        }
        this.n = c1679750thi;
        if (c1679750thi != null) {
            c1679750thi.setOnTouch(new JxPadCleanModeComponent$checkCleanContainerInit$1(this));
        }
        C1679750thi c1679750thi2 = this.n;
        if (c1679750thi2 != null) {
            c1679750thi2.setOnIntercept(new JxPadCleanModeComponent$checkCleanContainerInit$2(this));
        }
        C1679750thi c1679750thi3 = this.n;
        if (c1679750thi3 != null) {
            c1679750thi3.setOnEndTouch(new JxPadCleanModeComponent$checkCleanContainerInit$3(this));
        }
        Fragment fragment = getFragment();
        if (fragment != null) {
            FragmentActivity nullableActivity2 = getNullableActivity();
            if (nullableActivity2 != null) {
                C1296840jk7 c1296840jk7LIZ = C2034507rI.LIZ(nullableActivity2);
                if (c1296840jk7LIZ != null) {
                    InterfaceC1296540jjd interfaceC1296540jjd = new InterfaceC1296540jjd() { // from class: X.0thf
                        @Override // X.InterfaceC1296540jjd
                        public final String LIZ() {
                            return "JxPadPinchComponent";
                        }

                        @Override // X.InterfaceC1296540jjd
                        public final boolean onBackPress() {
                            JxPadCleanModeComponent jxPadCleanModeComponent = this.LIZ;
                            if (!jxPadCleanModeComponent.w || !jxPadCleanModeComponent.u) {
                                return false;
                            }
                            jxPadCleanModeComponent.LJJZ();
                            C09CI.LIZ(false, jxPadCleanModeComponent.a, "slide");
                            return true;
                        }
                    };
                    LifecycleOwner viewLifecycleOwner = fragment.getViewLifecycleOwner();
                    Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                    c1296840jk7LIZ.Yk1(interfaceC1296540jjd, viewLifecycleOwner);
                }
                SwipeDismissFrameLayout swipeDismissFrameLayout = (SwipeDismissFrameLayout) this.o.getValue();
                if (swipeDismissFrameLayout != null) {
                    swipeDismissFrameLayout.LIZ(new InterfaceC2354961H0h() { // from class: X.0the
                        @Override // X.InterfaceC2354961H0h
                        public final boolean LIZLLL(MotionEvent ev) {
                            Intrinsics.checkNotNullParameter(ev, "ev");
                            return false;
                        }

                        @Override // X.InterfaceC2354961H0h
                        public final void LIZ(SwipeDismissFrameLayout layout) {
                            Intrinsics.checkNotNullParameter(layout, "layout");
                            C09CI.LIZ(true, this.LIZ.a, "drag");
                        }

                        @Override // X.InterfaceC2354961H0h
                        public final void LIZIZ(SwipeDismissFrameLayout layout) {
                            Intrinsics.checkNotNullParameter(layout, "layout");
                            C09CI.LIZ(false, this.LIZ.a, "drag");
                        }

                        @Override // X.InterfaceC2354961H0h
                        public final void LIZJ(SwipeDismissFrameLayout layout, float f) {
                            Intrinsics.checkNotNullParameter(layout, "layout");
                        }

                        @Override // X.InterfaceC2354961H0h
                        public final void LJ(SwipeDismissFrameLayout layout, boolean z) {
                            Intrinsics.checkNotNullParameter(layout, "layout");
                        }
                    });
                    FeedPinchService.INSTANCE.getSpeedService().LIZIZ(nullableActivity2, getEventType(), fragment, new AObjectS170S0100000_33(this, 130));
                }
            }
            CleanModeServiceImpl.LJJIIJ().observeHolderClean(fragment, getEventType(), new AObjectS141S0100000_1(this, 18));
            this.a.feedPlayerContext().observer(fragment, this.f9313t);
        }
        EventBusWrapper.register(this);
    }
}
