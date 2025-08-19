package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.component;

import X.AbstractC21647719h2;
import X.C0XNL;
import X.C1093440eS3;
import X.C1122540fCz;
import X.C1318380kIr;
import X.C1656390t62;
import X.C1657820t8L;
import X.C1668800tQ3;
import X.C1668840tQ7;
import X.C1668880tQB;
import X.C1668890tQC;
import X.C1668920tQF;
import X.C1668940tQH;
import X.C1668950tQI;
import X.C1668970tQK;
import X.C1669160tQd;
import X.C1670590tSw;
import X.C1670810tTI;
import X.C1679660thZ;
import X.C1683230tnK;
import X.C1690660tzJ;
import X.C19591011e5;
import X.C20057313Tc;
import X.C20091913cg;
import X.C21621719cq;
import X.C21629519e6;
import X.C2165608Tr;
import X.C2227308hI;
import X.C813980Vph;
import X.C871930Y2i;
import X.HandlerC1668850tQ8;
import X.InterfaceC1025030cfi;
import X.InterfaceC1122000fC7;
import X.InterfaceC1659530tB6;
import X.InterfaceC1669060tQT;
import X.InterfaceC1690590tzC;
import X.InterfaceC791210Uu4;
import X.InterpolatorC836940Wld;
import Y.ACListenerS36S0200000_23;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS45S0200000_33;
import Y.ACListenerS57S0100000_20;
import Y.ACListenerS70S0100000_33;
import Y.AConsumerS120S0100000_33;
import Y.AOSubscribeS763S0100000_12;
import Y.AObserverS255S0100000_25;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.core.view.KeyEventDispatcher;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.horizon.HorizonView;
import com.bytedance.android.horizon.api.IHorizonView;
import com.bytedance.android.horizon.base.IPlayController;
import com.bytedance.android.horizon.base.model.HorizonScaleType;
import com.bytedance.android.horizon.progress.IProgressCallback;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.dialog.base.AbstractDialog;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgAudioPlayAutoPlayConfig;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgPIPPlayOptConfig;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgPlayOptConfig;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.experiments.PortraitSupportTimingCloseExp;
import com.ss.android.ugc.aweme.compliance.api.model.TimingCloseType;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService;
import com.ss.android.ugc.aweme.familiar.feed.api.model.PlayMobType;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.experiment.FollowUpPlaybackSequenceSwitchExperiment;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autonext.AutoNextViewModel;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.AutoPlayViewModel;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.component.PadPIPComponent;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.experiment.PIPDisableLongPressEntranceExperiment;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.experiment.PIPEnablePhotoExperiment;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.experiment.PIPFirstFrameRenderErrorExperiment;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.experiment.PadFixPIPExperiment;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.experiment.PadPIPExperiment;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.experiment.PadPIPOptExperiment;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.experiment.PhonePIPExperiment;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.helper.PadPIPHelper;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.keva.PadPIPKeva;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.service.VideoSpeedService;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.android.ugc.aweme.feed.vm.RevisitAutoPlayViewModel;
import com.ss.android.ugc.aweme.floatwindow.FloatWinMgr;
import com.ss.android.ugc.aweme.floatwindow.NoTouchSeekBar;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.horizon.CommonHorizonView;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonConfig;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonModel;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.model.HorizonEnterFrom;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.metrics.VideoPlayPauseEvent;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.views.RoundedFrameLayout;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.ImageUrlStruct;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.ALambdaS209S1100000_33;
import kotlin.jvm.internal.ALambdaS558S0200000_33;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class PadPIPComponent extends AbsFeedComponent implements ByteXGenericLifecycleObserver {
    public static final /* synthetic */ int V2 = 0;
    public FloatWinMgr A;
    public boolean B;
    public Triple<String, String, Float> C;
    public SmartImageView C1;
    public final ACListenerS57S0100000_20 C2;
    public boolean D;
    public boolean E;
    public boolean F;
    public final String G;
    public final ACListenerS45S0200000_33 G2;
    public boolean H;
    public boolean H0;
    public ViewGroup H1;
    public final ACListenerS70S0100000_33 H2;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f9968J;
    public boolean K;
    public boolean L;
    public PopupWindow L0;
    public WeakReference<View> L1;
    public boolean M;
    public String N;

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f9969O;
    public AbstractDialog P;
    public final C1668840tQ7 P0;
    public WeakReference<View> P1;
    public Integer P2;
    public final Lazy Q;
    public final Lazy R;
    public final Lazy S;
    public final Lazy T;
    public WeakReference<Surface> T1;
    public final C1122540fCz T2;
    public final Lazy U;
    public final Lazy V;
    public Pair<Integer, Integer> V0;
    public WeakReference<NoTouchSeekBar> V1;
    public RevisitAutoPlayViewModel W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f9970X;

    /* renamed from: Y, reason: collision with root package name */
    public C1668890tQC f9971Y;
    public final C1668880tQB Z;
    public RoundedFrameLayout b1;
    public WeakReference<View> b2;
    public KeepSurfaceTextureView g1;
    public WeakReference<ViewGroup> g2;
    public final HandlerC1668850tQ8 j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9972m;
    public final Lazy n;
    public final PadPIPComponent$fakeQuitHandles$1 o;
    public final C1668920tQF p;
    public NoTouchSeekBar p1;
    public WeakReference<ICommonHorizonView> p2;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f9973t;
    public final Lazy u;
    public View u1;
    public WeakReference<SmartImageView> u2;
    public final Lazy v;
    public ViewGroup v1;
    public ValueAnimator v2;
    public final Lazy w;
    public final Lazy x;
    public ICommonHorizonView x1;
    public final ACListenerS57S0100000_20 x2;
    public final Lazy y;
    public View y1;
    public final PadPIPComponent$backAction$1 y2;
    public final Lazy z;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "PadPIPComponent";
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            activityOnResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            activityOnPause();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJIIIZ() {
        LLILZLL("onCurrentPageDataChange");
    }

    public final int LJLLJ() {
        return ((Number) this.f9968J.getValue()).intValue();
    }

    public final boolean LLIIII() {
        return C21629519e6.LJJJIL(getCurrentAweme());
    }

    public final AbstractC21647719h2 getScrollStateManager() {
        return (AbstractC21647719h2) this.f9969O.getValue();
    }

    public final boolean LLIFFJFJJ() {
        FloatWinMgr floatWinMgr = this.A;
        if (floatWinMgr == null || !floatWinMgr.LJ()) {
            PadPIPHelper.LIZ.getClass();
            if (PadPIPHelper.LJIIL <= 0) {
                return false;
            }
        }
        return true;
    }

    public final boolean LLII() {
        String strBl1;
        AbstractC21647719h2 scrollStateManager = getScrollStateManager();
        if (scrollStateManager != null) {
            strBl1 = scrollStateManager.bl1();
        } else {
            strBl1 = null;
        }
        if (!Intrinsics.areEqual(strBl1, "IFeedListType.RECOMMEND") && !Intrinsics.areEqual(strBl1, "homepage_hot")) {
            return false;
        }
        return true;
    }

    public final boolean LLIIIL() {
        IPlayerManager iPlayerManagerLJIIJ = this.a.feedPlayerContext().LJIIJ();
        if (iPlayerManagerLJIIJ != null) {
            return iPlayerManagerLJIIJ.isPlaying();
        }
        return false;
    }

    public final void LLILZIL() {
        if (!LLIFFJFJJ() || LLIIIL()) {
            return;
        }
        post(new Runnable() { // from class: X.0t5t
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                WeakReference<ICommonHorizonView> weakReference;
                ICommonHorizonView iCommonHorizonView;
                Surface surface;
                if (!this.a.LLIFFJFJJ()) {
                    return;
                }
                WeakReference<Surface> weakReference2 = this.a.T1;
                if (weakReference2 != null && (surface = weakReference2.get()) != null) {
                    PadPIPComponent padPIPComponent = this.a;
                    ALog.i("PadPIPComponent", "really resume play");
                    IPlayerManager iPlayerManagerLJIIJ = padPIPComponent.a.feedPlayerContext().LJIIJ();
                    if (iPlayerManagerLJIIJ != null) {
                        iPlayerManagerLJIIJ.resumePlay();
                    }
                    IPlayerManager iPlayerManagerLJIIJ2 = padPIPComponent.a.feedPlayerContext().LJIIJ();
                    if (iPlayerManagerLJIIJ2 != null) {
                        iPlayerManagerLJIIJ2.LJIIJ(surface);
                    }
                }
                if (this.a.LLIIII() && (weakReference = this.a.p2) != null && (iCommonHorizonView = weakReference.get()) != null) {
                    iCommonHorizonView.resumeLoop();
                }
            }
        });
    }

    public final void LLJI() {
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2 = this.v2;
        if (valueAnimator2 != null && valueAnimator2.isRunning() && (valueAnimator = this.v2) != null) {
            valueAnimator.cancel();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void activityOnPause() {
        Lazy lazy = PadPIPKeva.LIZ;
        PadPIPKeva.LIZIZ().storeLong("feed_pause", SystemClock.elapsedRealtime());
        this.B = LLIIIL();
    }

    public final void showCover() {
        WeakReference<View> weakReference;
        View view;
        if (LLIFFJFJJ() && (weakReference = this.P1) != null && (view = weakReference.get()) != null) {
            view.setAlpha(0.0f);
        }
    }

    public final void LJLJJLL() {
        String aid;
        View view;
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        } else {
            aid = null;
        }
        EventBusWrapper.post(new C1668800tQ3(aid));
        LLJI();
        QmiHandler.removeMessages2(this.j, 10);
        sendEmptyMessageDelayed(10, PageSessionHandleDelay.DEFAULT);
        WeakReference<View> weakReference = this.b2;
        if (weakReference != null && (view = weakReference.get()) != null) {
            view.setAlpha(1.0f);
        }
    }

    /* JADX WARN: Type inference failed for: r8v0, types: [X.0Uu4, X.0tQA] */
    public final void LJLL() {
        final String aid;
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final C813980Vph<C20057313Tc> c813980Vph = C20091913cg.LJIJI.LIZJ;
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null && (aid = currentAweme.getAid()) != null) {
            final ?? r8 = new InterfaceC791210Uu4<C20057313Tc>() { // from class: X.0tQA
                @Override // X.InterfaceC791210Uu4
                public final void accept(C20057313Tc c20057313Tc) {
                    this.a.LJZL();
                    c813980Vph.LIZLLL(aid, this);
                    booleanRef.element = true;
                }
            };
            c813980Vph.LIZJ(aid, r8);
            postDelayed(new Runnable() { // from class: X.0tQ9
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (booleanRef.element) {
                        return;
                    }
                    this.LJZL();
                    c813980Vph.LIZLLL(aid, r8);
                }
            }, 5000L);
        }
    }

    public final float LJLLI() {
        int width;
        int height;
        Video video;
        Video video2;
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null && (video2 = currentAweme.getVideo()) != null) {
            width = video2.getWidth();
        } else {
            width = 9;
        }
        Aweme currentAweme2 = getCurrentAweme();
        if (currentAweme2 != null && (video = currentAweme2.getVideo()) != null) {
            height = video.getHeight();
        } else {
            height = 16;
        }
        return width / height;
    }

    public final boolean LLIIIILZ() {
        String aid;
        Aweme currentAweme = getCurrentAweme();
        if (!C21629519e6.LJJJIL(currentAweme)) {
            return false;
        }
        Lazy lazy = PIPEnablePhotoExperiment.LIZ;
        if (!((Boolean) PIPEnablePhotoExperiment.LIZJ.getValue()).booleanValue()) {
            return false;
        }
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        } else {
            aid = null;
        }
        if (TextUtils.equals(aid, this.N)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        CrashlyticsWrapper.log(6, "PadPIPComponent", "onDestroyView");
        try {
            FloatWinMgr floatWinMgr = this.A;
            if (floatWinMgr != null && floatWinMgr.LJ()) {
                Bundle bundle = new Bundle();
                bundle.putString("close_type", "destroy_view");
                LJLJL(bundle);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.con6.pip.com3.pad12", "odesv", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "onDestroyView, dismiss pip error");
        }
    }

    public final void LJZ() {
        if (this.H0) {
            return;
        }
        Keva kevaLIZIZ = PadPIPKeva.LIZIZ();
        String str = PadPIPKeva.LIZJ;
        if ((!TextUtils.isEmpty(kevaLIZIZ.getString(str, ""))) && (LJJLIIJ() instanceof IMainActivity)) {
            PadPIPKeva.LIZIZ().erase(str);
            C1668970tQK.LIZ("kill", "switch_to_background");
            C1668970tQK.LIZLLL(Long.valueOf(PadPIPKeva.LIZIZ().getLong("showing_duration", 0L)), "switch_to_background");
            PadPIPKeva.LIZIZ().storeLong("showing_duration", 0L);
        }
        this.H0 = true;
    }

    public final void LJZI() {
        if (BgPlayOptConfig.LIZ()) {
            ((CompositeDisposable) this.Q.getValue()).add(Observable.create(new AOSubscribeS763S0100000_12(this, 9)).subscribeOn(Schedulers.io()).subscribe(new AConsumerS120S0100000_33((Function1) AFLambdaS391S0000000_33.get$arr$(129), 43), new AConsumerS120S0100000_33((Function1) AFLambdaS356S0000000_4.get$arr$(307), 43)));
        } else {
            LJZ();
        }
    }

    public final void LJZL() {
        WeakReference<SmartImageView> weakReference;
        SmartImageView smartImageView;
        if (!LLIFFJFJJ()) {
            return;
        }
        if (BgPlayOptConfig.LIZ() && (weakReference = this.u2) != null && (smartImageView = weakReference.get()) != null) {
            smartImageView.setAlpha(0.0f);
        }
        if (PhonePIPExperiment.LIZ()) {
            ThreadUtilsKt.runOnMainThread(new ALambdaS835S0100000_4(this, 257));
            return;
        }
        final Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = 300L;
        postDelayed(new Runnable() { // from class: X.08Er
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View view;
                WeakReference<View> weakReference2 = this.a.P1;
                if (weakReference2 != null && (view = weakReference2.get()) != null) {
                    Ref.LongRef longRef2 = longRef;
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    valueAnimatorOfFloat.setDuration(longRef2.element);
                    valueAnimatorOfFloat.setInterpolator(new InterpolatorC836940Wld(4));
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.07nz
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }
                    });
                    valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(view, 134));
                    valueAnimatorOfFloat.start();
                }
            }
        }, 300L);
    }

    public final void LLD() {
        WeakReference<ViewGroup> weakReference;
        ViewGroup viewGroup;
        ICommonHorizonView iCommonHorizonView;
        if (!PIPEnablePhotoExperiment.LIZ() || (weakReference = this.g2) == null || (viewGroup = weakReference.get()) == null || viewGroup.getVisibility() != 0) {
            return;
        }
        ALog.d("testForPhoto", "hidePhotoAndReset");
        ViewExtensionsKt.makeGone(viewGroup);
        WeakReference<ICommonHorizonView> weakReference2 = this.p2;
        if (weakReference2 != null && (iCommonHorizonView = weakReference2.get()) != null) {
            iCommonHorizonView.setIsSelected(false);
            iCommonHorizonView.removeProgressCallback(this.P0);
            IPlayController.DefaultImpls.reset$default(iCommonHorizonView, 0, 0L, 2, null);
            iCommonHorizonView.unbind();
        }
    }

    public final boolean LLIIIZ() {
        String str;
        boolean zIsCurrentPager;
        AbstractC21647719h2 scrollStateManager = getScrollStateManager();
        if (scrollStateManager != null) {
            str = scrollStateManager.j;
        } else {
            str = null;
        }
        boolean zLLII = LLII();
        AbstractC21647719h2 scrollStateManager2 = getScrollStateManager();
        if (scrollStateManager2 != null) {
            zIsCurrentPager = scrollStateManager2.isCurrentPager("page_feed");
        } else {
            zIsCurrentPager = false;
        }
        Activity activityLIZJ = ActivityUtil.INSTANCE.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("check recommend tab is on resume, bottomTabName: ");
        sb.append(str);
        sb.append(", isInRecommend: ");
        sb.append(zLLII);
        sb.append(", isCurFeed: ");
        sb.append(zIsCurrentPager);
        sb.append(", curIsTopActivity: ");
        sb.append(Intrinsics.areEqual(activityLIZJ, LJJLIIJ()));
        ALog.i("PadPIPComponent", StringBuilderCache.release(sb));
        if (!Intrinsics.areEqual(str, "HOME") || !zLLII || !zIsCurrentPager || !Intrinsics.areEqual(activityLIZJ, LJJLIIJ())) {
            return false;
        }
        return true;
    }

    public final View LLIILZL() {
        String aid;
        IFeedSlidesPhotosVM feedSlidesPhotosVM;
        C1657820t8L c1657820t8LBh0;
        IHorizonView iHorizonView;
        int currentPosition = 0;
        PhotosService.LIZIZ.LJJLIIIJILLIZJL("focus", false);
        ViewGroup viewGroup = this.v1;
        if (viewGroup == null) {
            final FragmentActivity fragmentActivityLJJLIIJ = LJJLIIJ();
            viewGroup = new FrameLayout(fragmentActivityLJJLIIJ) { // from class: X.03vz
                @Override // android.view.ViewGroup, android.view.View
                public final boolean dispatchTouchEvent(MotionEvent ev) {
                    Intrinsics.checkNotNullParameter(ev, "ev");
                    return false;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(fragmentActivityLJJLIIJ, null, 0);
                    Intrinsics.checkNotNullParameter(fragmentActivityLJJLIIJ, "context");
                }

                @Override // android.view.View
                public final boolean onTouchEvent(MotionEvent motionEvent) {
                    Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                    if (boolValueOf != null) {
                        boolean zBooleanValue = boolValueOf.booleanValue();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                v2.LIZJ(zBooleanValue, motionEvent, this);
                                return zBooleanValue;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.con6.pip.v.NoTouchFrameLayout", "com_ss_android_ugc_aweme_feed_plato_business_contentconsumption_pip_view_NoTouchFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            };
            viewGroup.setBackground(new ColorDrawable(ViewCompat.MEASURED_STATE_MASK));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, new FrameLayout.LayoutParams(-1, -1, 17));
            viewGroup.setEnabled(false);
            viewGroup.setVisibility(8);
        }
        this.g2 = new WeakReference<>(viewGroup);
        if (BgPlayOptConfig.LIZIZ() && this.v1 == null) {
            this.v1 = viewGroup;
        }
        if (LLIIII()) {
            Aweme currentAweme = getCurrentAweme();
            IFeedViewHolder currentViewHolder = getCurrentViewHolder();
            if (currentViewHolder != null && (feedSlidesPhotosVM = currentViewHolder.getFeedSlidesPhotosVM()) != null && (c1657820t8LBh0 = feedSlidesPhotosVM.bh0()) != null && (iHorizonView = (IHorizonView) c1657820t8LBh0.getValue()) != null) {
                currentPosition = iHorizonView.getCurrentPosition();
            }
            LLJ(currentPosition, currentAweme);
            if (currentAweme != null) {
                aid = currentAweme.getAid();
            } else {
                aid = null;
            }
            this.N = aid;
        }
        return viewGroup;
    }

    public final void LLILLL() {
        WeakReference<View> weakReference;
        final View view;
        View view2;
        WeakReference<View> weakReference2 = this.b2;
        if ((weakReference2 == null || (view2 = weakReference2.get()) == null || view2.getVisibility() != 8) && (weakReference = this.b2) != null && (view = weakReference.get()) != null) {
            LLJI();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat.setDuration(320L);
            valueAnimatorOfFloat.setInterpolator(new InterpolatorC836940Wld(4));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.03b5
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    view.setVisibility(8);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation);
                    view.setVisibility(0);
                }
            });
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(view, 135));
            valueAnimatorOfFloat.start();
            this.v2 = valueAnimatorOfFloat;
        }
    }

    public final void LLILZ() {
        WeakReference<ICommonHorizonView> weakReference;
        ICommonHorizonView iCommonHorizonView;
        IFeedSlidesPhotosVM feedSlidesPhotosVM;
        C1657820t8L c1657820t8LBh0;
        ICommonHorizonView iCommonHorizonView2;
        try {
            if (LLIIII() && !LJJLIIJ().isFinishing() && !LJJLIIJ().isDestroyed() && (weakReference = this.p2) != null && (iCommonHorizonView = weakReference.get()) != null) {
                int currentPosition = iCommonHorizonView.getCurrentPosition();
                IFeedViewHolder currentViewHolder = getCurrentViewHolder();
                if (currentViewHolder != null && (feedSlidesPhotosVM = currentViewHolder.getFeedSlidesPhotosVM()) != null && (c1657820t8LBh0 = feedSlidesPhotosVM.bh0()) != null && (iCommonHorizonView2 = (ICommonHorizonView) c1657820t8LBh0.getValue()) != null) {
                    iCommonHorizonView2.setCurrentPosition(currentPosition, false, 0L);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.con6.pip.com3.pad12", "chaoriphvind", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
        LLD();
        this.g2 = null;
        this.p2 = null;
        this.N = null;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        FragmentActivity activity;
        Lifecycle lifecycle;
        PadPIPHelper.LIZ.getClass();
        PadPIPHelper.LJIILL.setValue(null);
        EventBusWrapper.unregister(this);
        Fragment fragment = getFragment();
        if (fragment != null && (activity = fragment.getActivity()) != null && (lifecycle = activity.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
        ((CompositeDisposable) this.Q.getValue()).clear();
        SmartRouter.removeInterceptor((C1670590tSw) this.R.getValue());
        ComplianceServiceProvider.teenModeService().removeTeenModeStatusListener((C1668950tQI) this.S.getValue());
        QmiHandler.removeCallbacksAndMessages2(this.j, null);
        if (BgPIPPlayOptConfig.LIZ()) {
            Looper.myQueue().removeIdleHandler(this.o);
        }
        if (BgPlayOptConfig.LIZIZ()) {
            Looper.myQueue().removeIdleHandler(this.p);
        }
    }

    public final Pair<Integer, Integer> LJLLLL() {
        Integer numValueOf;
        new Pair(0, 0);
        PadPIPHelper.LIZ.getClass();
        Integer value = PadPIPHelper.LJIILLIIL.getValue();
        if (value != null) {
            numValueOf = Integer.valueOf(value.intValue() % 3);
        } else {
            numValueOf = null;
        }
        if (PhonePIPExperiment.LIZ()) {
            if (LLFZ(null)) {
                if (numValueOf != null) {
                    if (numValueOf.intValue() == 0) {
                        return this.V0;
                    }
                    if (numValueOf.intValue() == 1) {
                        return new Pair<>(Integer.valueOf((int) (this.V0.getFirst().doubleValue() * 1.1d)), Integer.valueOf((int) (this.V0.getSecond().doubleValue() * 1.1d)));
                    }
                    if (numValueOf.intValue() == 2) {
                        return new Pair<>(Integer.valueOf((int) (this.V0.getFirst().doubleValue() * 1.35d)), Integer.valueOf((int) (this.V0.getSecond().doubleValue() * 1.35d)));
                    }
                }
                return new Pair<>(0, 0);
            }
            if (numValueOf != null) {
                if (numValueOf.intValue() == 0) {
                    return this.V0;
                }
                if (numValueOf.intValue() == 1) {
                    return new Pair<>(Integer.valueOf((int) (this.V0.getFirst().doubleValue() * 1.1d)), Integer.valueOf((int) (this.V0.getSecond().doubleValue() * 1.1d)));
                }
                if (numValueOf.intValue() == 2) {
                    int iMin = Math.min(UIUtils.getScreenWidth(getContext()), UIUtils.getScreenHeight(getContext()));
                    float fFloatValue = ((Number) ((Pair) this.r.getValue()).getSecond()).floatValue();
                    int iLJLLJ = iMin - (LJLLJ() * 2);
                    return new Pair<>(Integer.valueOf(iLJLLJ), Integer.valueOf(Math.min((int) (iLJLLJ / fFloatValue), iMin - (LJLLJ() * 2))));
                }
            }
            return new Pair<>(0, 0);
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == 0) {
                return this.V0;
            }
            if (numValueOf.intValue() == 1) {
                return new Pair<>(Integer.valueOf((int) (this.V0.getFirst().doubleValue() * 1.1d)), Integer.valueOf((int) (this.V0.getSecond().doubleValue() * 1.1d)));
            }
            if (numValueOf.intValue() == 2) {
                return new Pair<>(Integer.valueOf((int) (this.V0.getFirst().doubleValue() * 1.2d)), Integer.valueOf((int) (this.V0.getSecond().doubleValue() * 1.2d)));
            }
        }
        return new Pair<>(0, 0);
    }

    public final View LLIIJLIL() {
        int iMin;
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        ViewGroup frameLayout = this.H1;
        if (frameLayout == null) {
            frameLayout = new FrameLayout(applicationContext);
            frameLayout.setBackground(new ColorDrawable(ViewCompat.MEASURED_STATE_MASK));
        }
        float fLJLLI = LJLLI();
        this.V0 = LJLIL(this);
        Pair<Integer, Integer> pairLJLLLL = LJLLLL();
        int iMin2 = -1;
        if (fLJLLI > 1.0f) {
            iMin = Math.min((int) (pairLJLLLL.getSecond().floatValue() * fLJLLI), pairLJLLLL.getFirst().intValue());
        } else {
            iMin2 = Math.min((int) (pairLJLLLL.getFirst().floatValue() / fLJLLI), pairLJLLLL.getSecond().intValue());
            iMin = -1;
        }
        if (this.H1 != null && this.g1 != null && this.C1 != null) {
            KeepSurfaceTextureView keepSurfaceTextureView = this.g1;
            if (keepSurfaceTextureView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(keepSurfaceTextureView, new FrameLayout.LayoutParams(iMin, iMin2, 17));
                this.P1 = new WeakReference<>(keepSurfaceTextureView);
            }
            SmartImageView smartImageView = this.C1;
            if (smartImageView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, new FrameLayout.LayoutParams(iMin, iMin2, 17));
                smartImageView.setId(R.id.sw2);
                SceneContextHookUtil.setViewInvokePoint(smartImageView, "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.component.PadPIPComponent.makeNewPlayerView()");
                smartImageView.setAlpha(0.0f);
                this.u2 = new WeakReference<>(smartImageView);
            }
            return frameLayout;
        }
        final KeepSurfaceTextureView keepSurfaceTextureView2 = new KeepSurfaceTextureView(applicationContext, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(keepSurfaceTextureView2, new FrameLayout.LayoutParams(iMin, iMin2, 17));
        keepSurfaceTextureView2.setId(R.id.sw3);
        SceneContextHookUtil.setViewInvokePoint(keepSurfaceTextureView2, "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.component.PadPIPComponent.makeNewPlayerView()");
        frameLayout.addView(keepSurfaceTextureView2);
        this.P1 = new WeakReference<>(keepSurfaceTextureView2);
        if (BgPlayOptConfig.LIZIZ() && this.g1 == null) {
            this.g1 = keepSurfaceTextureView2;
        }
        keepSurfaceTextureView2.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: X.0tOy
            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureUpdated(SurfaceTexture surface) {
                Intrinsics.checkNotNullParameter(surface, "surface");
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                ALog.i("PadPIPComponent", "onSurfaceTextureDestroyed");
                return true;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i, int i2) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onSurfaceTextureSizeChanged, width: ");
                sb.append(i);
                sb.append(", height: ");
                sb.append(i2);
                ALog.i("PadPIPComponent", StringBuilderCache.release(sb));
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureAvailable(SurfaceTexture surface, int i, int i2) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                this.a.T1 = new WeakReference<>(keepSurfaceTextureView2.getSurface());
                IPlayerManager iPlayerManagerLJIIJ = this.a.a.feedPlayerContext().LJIIJ();
                if (iPlayerManagerLJIIJ != null) {
                    iPlayerManagerLJIIJ.LJIIJ(keepSurfaceTextureView2.getSurface());
                }
                PadPIPComponent padPIPComponent = this.a;
                if (padPIPComponent.l) {
                    padPIPComponent.l = false;
                    EventMapBuilder eventMapBuilder = new EventMapBuilder();
                    eventMapBuilder.appendParam("start_up_duration", SystemClock.elapsedRealtime() - PadPIPKeva.LIZIZ().getLong("feed_pause", 0L));
                    eventMapBuilder.appendParam("create_duration", SystemClock.elapsedRealtime() - PadPIPKeva.LIZIZ().getLong("feed_pip_create", 0L));
                    eventMapBuilder.appendParam("small_window_type", "portrait");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("small_window_behavior_data", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.mob.PadPIPMobHelper", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.mob.PadPIPMobHelper", "mobSmallWindowBehavior", "()V", "0");
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onSurfaceTextureAvailable, width: ");
                sb.append(i);
                sb.append(", height: ");
                sb.append(i2);
                ALog.i("PadPIPComponent", StringBuilderCache.release(sb));
            }
        });
        if (BgPlayOptConfig.LIZ()) {
            SmartImageView smartImageView2 = new SmartImageView(applicationContext);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView2, new FrameLayout.LayoutParams(iMin, iMin2, 17));
            smartImageView2.setId(R.id.sw2);
            SceneContextHookUtil.setViewInvokePoint(smartImageView2, "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.component.PadPIPComponent.makeNewPlayerView()");
            smartImageView2.setAlpha(0.0f);
            frameLayout.addView(smartImageView2);
            this.u2 = new WeakReference<>(smartImageView2);
            if (BgPlayOptConfig.LIZIZ() && this.C1 == null) {
                this.C1 = smartImageView2;
            }
        }
        if (BgPlayOptConfig.LIZIZ() && this.H1 == null) {
            this.H1 = frameLayout;
        }
        return frameLayout;
    }

    public final void LLILL() {
        WeakReference<Surface> weakReference;
        Surface surface;
        NoTouchSeekBar noTouchSeekBar;
        FloatWinMgr floatWinMgr;
        if (LLIFFJFJJ() && (weakReference = this.T1) != null && (surface = weakReference.get()) != null && this.a.feedViewPagerContext().LJIILL(false)) {
            PadPIPHelper padPIPHelper = PadPIPHelper.LIZ;
            Aweme currentAweme = getCurrentAweme();
            padPIPHelper.getClass();
            Integer numValueOf = null;
            if (PadPIPHelper.LIZLLL(currentAweme) && !C21621719cq.LJJ(getCurrentViewHolder()) && !LLIIIILZ()) {
                LLD();
                showCover();
                this.V0 = LJLIL(this);
                Pair<Integer, Integer> pairLJLLLL = LJLLLL();
                FloatWinMgr floatWinMgr2 = this.A;
                if (floatWinMgr2 != null) {
                    floatWinMgr2.LJIIJJI(pairLJLLLL.getFirst().intValue(), pairLJLLLL.getSecond().intValue());
                }
                FloatWinMgr floatWinMgr3 = this.A;
                if (floatWinMgr3 != null) {
                    floatWinMgr3.LJIIJ(LJLLI(), R.id.sw3);
                }
                if (BgPlayOptConfig.LIZ()) {
                    FloatWinMgr floatWinMgr4 = this.A;
                    if (floatWinMgr4 != null) {
                        floatWinMgr4.LJIIJ(LJLLI(), R.id.sw2);
                    }
                    this.k = true;
                    Aweme currentAweme2 = getCurrentAweme();
                    if (currentAweme2 != null) {
                        LJJZ(currentAweme2, false);
                    }
                }
                C1668890tQC c1668890tQC = this.f9971Y;
                if (c1668890tQC != null && c1668890tQC.LIZJ && (floatWinMgr = this.A) != null) {
                    floatWinMgr.LJI(c1668890tQC.LJ);
                }
                FloatWinMgr floatWinMgr5 = this.A;
                if (floatWinMgr5 != null) {
                    floatWinMgr5.LIZ();
                }
                if (LLIIII()) {
                    LLJ(0, getCurrentAweme());
                } else {
                    WeakReference<NoTouchSeekBar> weakReference2 = this.V1;
                    if (weakReference2 != null && (noTouchSeekBar = weakReference2.get()) != null && noTouchSeekBar.getVisibility() != 0) {
                        ViewExtensionsKt.LJIIIIZZ(noTouchSeekBar);
                        noTouchSeekBar.setProgress(0);
                    }
                }
                LJLL();
                String strLJJIJL = this.a.feedPlayerContext().LJJIJL(getCurrentAweme(), true, getCurrentViewHolder());
                this.a.feedPlayerContext().LJIIJ().LJIIJ(surface);
                Aweme currentAweme3 = getCurrentAweme();
                MutableLiveData<String> mutableLiveData = PadPIPHelper.LJIILL;
                C1668970tQK.LJIIJJI(currentAweme3, mutableLiveData.getValue(), getEventType());
                C1668970tQK.LJIIIIZZ(getCurrentAweme(), mutableLiveData.getValue(), getEventType());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("move to pre finish, tryPlayResult: ");
                sb.append(strLJJIJL);
                CrashlyticsWrapper.log(6, "PadPIPComponent", StringBuilderCache.release(sb));
                return;
            }
            LLILL();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("current awemeType: ");
            Aweme currentAweme4 = getCurrentAweme();
            if (currentAweme4 != null) {
                numValueOf = Integer.valueOf(currentAweme4.getAwemeType());
            }
            sb2.append(numValueOf);
            sb2.append(" is not supportor is the daily aweme, auto move to Pre");
            ALog.i("PadPIPComponent", StringBuilderCache.release(sb2));
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void activityOnResume() {
        String eventType;
        this.f9972m = false;
        int i = PadPIPKeva.LIZIZ().getInt("pad_pip_permissions_status", -1);
        boolean zLIZIZ = C1669160tQd.LIZIZ();
        Bundle bundle = null;
        String string = PadPIPKeva.LIZIZ().getString("pad_last_jump_to_setting_from", null);
        if (string != null && zLIZIZ) {
            PadPIPKeva.LIZIZ().storeString("pad_last_jump_to_setting_from", null);
            PadPIPKeva.LIZLLL();
            if (!Intrinsics.areEqual(string, "long_press") && !Intrinsics.areEqual(string, "bg_play_settings")) {
                eventType = "";
            } else {
                eventType = getEventType();
            }
            C1668970tQK.LJIIL(string, eventType, null, true);
        }
        if (PadPIPKeva.LIZIZ().getString("msg_pip_last_jump_to_setting_from", null) != null && zLIZIZ) {
            PadPIPKeva.LIZIZ().storeString("msg_pip_last_jump_to_setting_from", null);
            C1668970tQK.LJIILIIL(true);
        }
        PadPIPHelper.LIZ.getClass();
        if (PadPIPHelper.LJIIIZ && PhonePIPExperiment.LIZ()) {
            if ((Intrinsics.areEqual(string, "long_press") || Intrinsics.areEqual(string, "bg_play_settings")) && i == 0) {
                if (zLIZIZ) {
                    if (BgPIPPlayOptConfig.LIZ()) {
                        C1668970tQK.LJ("switch_on_success_setting", getEventType(), "long_press");
                        DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), "后台小窗播放已开启");
                        PadPIPKeva.LJ("pip_key_switch", true);
                    } else {
                        DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), "已开启，退出抖音时小窗播放");
                    }
                } else if (!zLIZIZ) {
                    if (BgPIPPlayOptConfig.LIZ()) {
                        C1668970tQK.LJ("switch_on_fail", getEventType(), "long_press");
                        DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), "后台小窗播放开启失败");
                        PadPIPKeva.LJ("pip_key_switch", false);
                    } else {
                        DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), "小窗播放开启失败");
                    }
                }
            }
            PadPIPHelper.LJIIIZ = false;
        }
        if (i == -1) {
            PadPIPKeva.LIZIZ().storeInt("pad_pip_permissions_status", zLIZIZ ? 1 : 0);
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("status", zLIZIZ ? 1 : 0);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("small_window_permissions_init_status", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.mob.PadPIPMobHelper", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.mob.PadPIPMobHelper", "mobFloatWinInitPermissions", "(I)V", "0");
        } else if (i != zLIZIZ) {
            PadPIPKeva.LIZIZ().storeInt("pad_pip_permissions_status", zLIZIZ ? 1 : 0);
            EventMapBuilder eventMapBuilder2 = new EventMapBuilder();
            eventMapBuilder2.appendParam("to_status", zLIZIZ ? 1 : 0);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("small_window_permissions_switch", eventMapBuilder2.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.mob.PadPIPMobHelper", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.mob.PadPIPMobHelper", "switchFloatWinPermissions", "(I)V", "0");
        }
        if (this.K) {
            this.K = false;
            if (this.L) {
                this.L = false;
                bundle = new Bundle();
                bundle.putString("close_type", "click_in");
            }
            LJLJL(bundle);
            post(new Runnable() { // from class: X.0t5l
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    IPlayerManager iPlayerManagerLJIIJ = this.a.a.feedPlayerContext().LJIIJ();
                    if (iPlayerManagerLJIIJ != null) {
                        iPlayerManagerLJIIJ.resumePlay();
                    }
                }
            });
            ALog.i("PadPIPComponent", "activityOnResume, back to app, dismissFloatWin and resumePlay");
        }
    }

    public final void LJLJL(Bundle bundle) {
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS558S0200000_33(this, bundle, 31));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        super.onPageSelected(i);
        LLILZLL("onPageSelected");
    }

    public final void LLILIL(boolean z) {
        if (BgAudioPlayAutoPlayConfig.LIZIZ()) {
            LLIL(this.a.feedViewPagerContext().LJIIIIZZ(), z);
        } else {
            LLILII(z);
        }
    }

    public final void LLILZLL(String str) {
        String aid;
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        } else {
            aid = null;
        }
        PadPIPHelper.LIZ.getClass();
        PadPIPHelper.LJII = aid;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Intrinsics.areEqual(getEventType(), "homepage_hot")) {
            PadPIPHelper.LIZ.getClass();
            PadPIPHelper.LJIIIIZZ = true;
        }
    }

    public final void LJLJI(boolean z) {
        int i;
        View view;
        if (z) {
            postDelayed(new Runnable() { // from class: X.0WD5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJLJI(false);
                }
            }, 100L);
            return;
        }
        if (LLIIIL()) {
            i = R.drawable.__res_0x7f084b53;
        } else {
            i = R.drawable.__res_0x7f084b54;
        }
        WeakReference<View> weakReference = this.b2;
        ImageView imageView = null;
        if (weakReference != null && (view = weakReference.get()) != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ep);
        }
        if (!(imageView instanceof ImageView) || imageView == null) {
            return;
        }
        imageView.setImageResource(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0026 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x002c A[PHI: r1
      0x002c: PHI (r1v1 int) = (r1v0 int), (r1v3 int) binds: [B:18:0x0029, B:12:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LLFZ(com.ss.android.ugc.aweme.feed.model.Aweme r4) {
        /*
            r3 = this;
            if (r4 != 0) goto L6
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r3.getCurrentAweme()
        L6:
            boolean r0 = X.C21629519e6.LJJJIL(r4)
            r2 = 1
            if (r0 == 0) goto Le
            return r2
        Le:
            if (r4 == 0) goto L27
            com.ss.android.ugc.aweme.feed.model.Video r0 = r4.getVideo()
            if (r0 == 0) goto L28
            int r1 = r0.getWidth()
        L1a:
            com.ss.android.ugc.aweme.feed.model.Video r0 = r4.getVideo()
            if (r0 == 0) goto L2c
            int r0 = r0.getHeight()
        L24:
            if (r0 >= r1) goto L27
            r2 = 0
        L27:
            return r2
        L28:
            r1 = 1
            if (r4 == 0) goto L2c
            goto L1a
        L2c:
            r0 = 1
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.component.PadPIPComponent.LLFZ(com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }

    public final void LLIZ(Aweme aweme) {
        Triple<String, String, Float> triple;
        if (aweme != null && (triple = this.C) != null) {
            float fFloatValue = triple.getThird().floatValue();
            if (VideoSpeedService.LJIIL().LJII(aweme)) {
                IPlayerManager iPlayerManagerLJIIJ = this.a.feedPlayerContext().LJIIJ();
                if (iPlayerManagerLJIIJ != null) {
                    iPlayerManagerLJIIJ.setSpeed(fFloatValue);
                    return;
                }
                return;
            }
            IPlayerManager iPlayerManagerLJIIJ2 = this.a.feedPlayerContext().LJIIJ();
            if (iPlayerManagerLJIIJ2 != null) {
                iPlayerManagerLJIIJ2.setSpeed(1.0f);
            }
            this.C = null;
        }
    }

    @Subscribe
    public final void onFullFeedFragmentLifeCycleEvent(C1679660thZ event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!Intrinsics.areEqual(getEventType(), "homepage_hot")) {
            return;
        }
        int i = event.LIZ;
        if (i != 1) {
            if (i == 2) {
                LLIIIL();
                PadPIPHelper.LIZ.getClass();
                PadPIPHelper.LJIIIIZZ = false;
                return;
            }
            return;
        }
        PadPIPHelper.LIZ.getClass();
        PadPIPHelper.LJIIIIZZ = true;
        LJLJL(null);
    }

    public final boolean LLI(String str) {
        if (Intrinsics.areEqual(str, "FAMILIAR") && (LJJLIIJ() instanceof IMainActivity)) {
            KeyEventDispatcher.Component componentLJJLIIJ = LJJLIIJ();
            Intrinsics.checkNotNull(componentLJJLIIJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.main.IMainActivity");
            Fragment curFragment = ((IMainActivity) componentLJJLIIJ).getCurFragment();
            if (curFragment != null && curFragment.isAdded()) {
                List<Fragment> fragments = curFragment.getChildFragmentManager().getFragments();
                Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
                for (Fragment fragment : fragments) {
                    if (fragment.getUserVisibleHint()) {
                        return fragment instanceof InterfaceC1025030cfi;
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final void LLJILJIL(boolean z) {
        WeakReference<NoTouchSeekBar> weakReference;
        NoTouchSeekBar noTouchSeekBar;
        long currentPosition;
        int duration;
        Video video;
        FloatWinMgr floatWinMgr = this.A;
        if (floatWinMgr != null && floatWinMgr.LJ() && (weakReference = this.V1) != null && (noTouchSeekBar = weakReference.get()) != null) {
            if (z) {
                noTouchSeekBar.setProgress(100);
                return;
            }
            Integer num = this.P2;
            int iIntValue = UserPublishActiveness.INVALID_VALUE;
            if (num == null) {
                Aweme currentAweme = getCurrentAweme();
                if (currentAweme != null && (video = currentAweme.getVideo()) != null) {
                    duration = video.getDuration();
                } else {
                    duration = UserPublishActiveness.INVALID_VALUE;
                }
                this.P2 = Integer.valueOf(duration);
            }
            IPlayerManager iPlayerManagerLJIIJ = this.a.feedPlayerContext().LJIIJ();
            if (iPlayerManagerLJIIJ != null) {
                currentPosition = iPlayerManagerLJIIJ.getCurrentPosition();
            } else {
                currentPosition = 0;
            }
            Integer num2 = this.P2;
            if (num2 != null) {
                iIntValue = num2.intValue();
            }
            noTouchSeekBar.setProgress((int) ((currentPosition * 100.0f) / iIntValue));
            QmiHandler.removeMessages2(this.j, 30);
            sendEmptyMessageDelayed(30, 200L);
        }
    }

    public static Pair LJLIL(PadPIPComponent padPIPComponent) {
        float fFloatValue;
        float fFloatValue2;
        int iMin = Math.min(UIUtils.getScreenWidth(padPIPComponent.getContext()), UIUtils.getScreenHeight(padPIPComponent.getContext()));
        if (padPIPComponent.LLFZ(null)) {
            fFloatValue = ((Number) ((Pair) padPIPComponent.q.getValue()).getFirst()).floatValue();
            fFloatValue2 = ((Number) ((Pair) padPIPComponent.r.getValue()).getFirst()).floatValue();
        } else {
            fFloatValue = ((Number) ((Pair) padPIPComponent.q.getValue()).getSecond()).floatValue();
            fFloatValue2 = ((Number) ((Pair) padPIPComponent.r.getValue()).getSecond()).floatValue();
        }
        int iMin2 = Math.min((int) (fFloatValue * iMin), iMin - (padPIPComponent.LJLLJ() * 2));
        return new Pair(Integer.valueOf(iMin2), Integer.valueOf(Math.min((int) (iMin2 / fFloatValue2), iMin - (padPIPComponent.LJLLJ() * 2))));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.View] */
    public final View LLIIJI(boolean z) {
        ImageView imageView;
        NoTouchSeekBar noTouchSeekBar;
        ImageView imageView2;
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        ViewGroup viewGroup = null;
        if (this.u1 == null) {
            View viewInflate = LayoutInflater.from(applicationContext).inflate(R.layout.__res_0x7f0d277f, (ViewGroup) null);
            this.b2 = new WeakReference<>(viewInflate);
            if (BgPlayOptConfig.LIZIZ()) {
                this.u1 = viewInflate;
            }
            NoTouchSeekBar noTouchSeekBar2 = (NoTouchSeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tav);
            this.V1 = new WeakReference<>(noTouchSeekBar2);
            if (BgPlayOptConfig.LIZIZ() && this.p1 == null) {
                this.p1 = noTouchSeekBar2;
            }
            if (LLIIII() && noTouchSeekBar2 != null) {
                ViewExtensionsKt.makeGone(noTouchSeekBar2);
            }
            if (viewInflate instanceof ViewGroup) {
                viewGroup = (ViewGroup) viewInflate;
            }
            LJL(viewGroup, R.id.qj7, this.H2);
            LJL(viewGroup, R.id.olz, this.G2);
            LJL(viewGroup, R.id.ep, this.C2);
            LJL(viewGroup, R.id.close, this.x2);
            LJL(viewGroup, R.id.anp, this.y2);
            if (z && viewGroup != null && (imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.anp)) != null) {
                imageView2.setVisibility(8);
            }
            Intrinsics.checkNotNull(viewInflate);
            return viewInflate;
        }
        View view = this.u1;
        Intrinsics.checkNotNull(view);
        this.b2 = new WeakReference<>(view);
        if (LLIIII() && (noTouchSeekBar = this.p1) != null) {
            ViewExtensionsKt.makeGone(noTouchSeekBar);
        }
        ?? r1 = this.u1;
        if (r1 instanceof ViewGroup) {
            viewGroup = r1;
        }
        if (z && viewGroup != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.anp)) != null) {
            imageView.setVisibility(8);
        }
        return view;
    }

    public final View LLIILII(boolean z) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        CrashlyticsWrapper.log(6, "PadPIPComponent", "makePIPContentView");
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        RoundedFrameLayout roundedFrameLayout = this.b1;
        if (roundedFrameLayout == null) {
            RoundedFrameLayout roundedFrameLayout2 = new RoundedFrameLayout(applicationContext, null);
            float fDip2Px = UIUtils.dip2Px(LJJLIIJ(), 12.0f);
            roundedFrameLayout2.setAlpha(0.0f);
            roundedFrameLayout2.setRadius((int) fDip2Px);
            roundedFrameLayout2.addView(LLIIJLIL());
            if (PIPEnablePhotoExperiment.LIZ()) {
                roundedFrameLayout2.addView(LLIILZL());
            }
            roundedFrameLayout2.addView(LLIIJI(z));
            this.L1 = new WeakReference<>(roundedFrameLayout2);
            if (BgPlayOptConfig.LIZIZ() && this.b1 == null) {
                this.b1 = roundedFrameLayout2;
            }
            return roundedFrameLayout2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(roundedFrameLayout);
        WeakReference<View> weakReference = new WeakReference<>(this.b1);
        this.L1 = weakReference;
        View view = weakReference.get();
        if (view != null) {
            view.setVisibility(0);
            view.setAlpha(0.0f);
            boolean z2 = view instanceof FrameLayout;
            if (z2 && (viewGroup2 = (ViewGroup) view) != null) {
                viewGroup2.addView(LLIIJLIL());
            }
            if (PIPEnablePhotoExperiment.LIZ()) {
                if (z2) {
                    ViewGroup viewGroup3 = (ViewGroup) view;
                    if (viewGroup3 != null) {
                        viewGroup3.addView(LLIILZL());
                    }
                    if (z2) {
                        viewGroup.addView(LLIIJI(z));
                    }
                }
            } else if (z2 && (viewGroup = (ViewGroup) view) != null) {
                viewGroup.addView(LLIIJI(z));
            }
        }
        RoundedFrameLayout roundedFrameLayout3 = this.b1;
        Intrinsics.checkNotNull(roundedFrameLayout3);
        return roundedFrameLayout3;
    }

    public final void LLILII(boolean z) {
        Surface surface;
        Integer numValueOf;
        if (!LLIFFJFJJ()) {
            return;
        }
        C1318380kIr c1318380kIrLJIJI = ComplianceServiceProvider.antiAddictionService().LJIJI();
        if (PortraitSupportTimingCloseExp.LIZ() && z && c1318380kIrLJIJI.LIZJ && c1318380kIrLJIJI.LIZLLL == TimingCloseType.PLAY_OVER) {
            LLILLJJLI(this, false, false, 7);
            return;
        }
        WeakReference<Surface> weakReference = this.T1;
        if (weakReference != null && (surface = weakReference.get()) != null && this.a.feedViewPagerContext().moveViewPagerToNext(false)) {
            PadPIPHelper padPIPHelper = PadPIPHelper.LIZ;
            Aweme currentAweme = getCurrentAweme();
            padPIPHelper.getClass();
            if (PadPIPHelper.LIZLLL(currentAweme) && !C21621719cq.LJJ(getCurrentViewHolder()) && !LLIIIILZ()) {
                if (BgPlayOptConfig.LIZ()) {
                    this.k = false;
                    Aweme currentAweme2 = getCurrentAweme();
                    if (currentAweme2 != null) {
                        LJJZ(currentAweme2, true);
                    }
                }
                if (!BgPlayOptConfig.LIZ()) {
                    LLIIZ(surface);
                    return;
                }
                return;
            }
            LLILII(z);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("current awemeType: ");
            Aweme currentAweme3 = getCurrentAweme();
            if (currentAweme3 != null) {
                numValueOf = Integer.valueOf(currentAweme3.getAwemeType());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(" is not support or is the daily aweme, auto move to next");
            ALog.i("PadPIPComponent", StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.component.PadPIPComponent$fakeQuitHandles$1] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0tQF] */
    /* JADX WARN: Type inference failed for: r0v68, types: [X.0tQB] */
    /* JADX WARN: Type inference failed for: r0v69, types: [X.0tQ7] */
    /* JADX WARN: Type inference failed for: r0v73, types: [com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.component.PadPIPComponent$backAction$1] */
    /* JADX WARN: Type inference failed for: r0v77, types: [X.0fCz] */
    public PadPIPComponent(InterfaceC1659530tB6 feedContext) {
        LazyThreadSafetyMode lazyThreadSafetyMode;
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) { // from class: X.0tQ8
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:45:0x0134  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJI(android.os.Message r14) {
                /*
                    Method dump skipped, instructions count: 492
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.HandlerC1668850tQ8.LJI(android.os.Message):void");
            }
        };
        QmiHandler.setName2(transmitHandler, "PadPIPComponent_<init>_H");
        this.j = (HandlerC1668850tQ8) transmitHandler;
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 372));
        this.o = new MessageQueue.IdleHandler() { // from class: com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.component.PadPIPComponent$fakeQuitHandles$1
            @Override // android.os.MessageQueue.IdleHandler
            public final boolean queueIdle() {
                LifecycleCoroutineScope lifecycleScope;
                Fragment fragment = this.LIZ.getFragment();
                if (fragment != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(fragment)) != null) {
                    lifecycleScope.launchWhenResumed(new PadPIPComponent$fakeQuitHandles$1$1$1(this.LIZ, null));
                    return false;
                }
                return false;
            }
        };
        this.p = new MessageQueue.IdleHandler() { // from class: X.0tQF
            @Override // android.os.MessageQueue.IdleHandler
            public final boolean queueIdle() {
                WeakReference<View> weakReference = this.LIZ.L1;
                if (weakReference != null && weakReference.get() != null) {
                    return true;
                }
                this.LIZ.LLIILII(false);
                this.LIZ.LLILZ();
                return false;
            }
        };
        this.q = FeedDescExternalKt.LIZLLL(AFLambdaS331S0000000_33.get$arr$(362));
        this.r = FeedDescExternalKt.LIZLLL((PadPIPComponent$sizeRatioOfWin$2) new Function0<Pair<? extends Float, ? extends Float>>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.component.PadPIPComponent$sizeRatioOfWin$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Pair<? extends Float, ? extends Float> invoke() {
                return new Pair<>(Float.valueOf(0.5625f), Float.valueOf(1.7777778f));
            }
        });
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 381));
        this.f9973t = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(361));
        this.u = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(313));
        this.v = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(314));
        this.w = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(885));
        this.x = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(86));
        this.y = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(360));
        this.z = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(224));
        this.G = "IFeedListType.RECOMMEND";
        this.H = true;
        this.f9968J = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 258));
        this.f9969O = LazyKt__LazyJVMKt.lazy(new ALambdaS558S0200000_33(feedContext, this, 32));
        this.Q = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(359));
        this.R = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 382));
        this.S = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 385));
        this.T = FeedDescExternalKt.LIZLLL(new ALambdaS851S0100000_20(this, 397));
        if (((Boolean) PadFixPIPExperiment.LIZ.getValue()).booleanValue()) {
            lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        } else {
            lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        }
        this.U = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS851S0100000_20(this, 398));
        this.V = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 378));
        this.Z = new InterfaceC1669060tQT() { // from class: X.0tQB
            @Override // X.InterfaceC1669060tQT
            public final void onHide() {
                FloatWinMgr floatWinMgr = this.LIZ.A;
                if (floatWinMgr != null) {
                    Pair<Integer, Integer> pair = floatWinMgr.LJII;
                    if (pair != null) {
                        if (!floatWinMgr.LJIIIIZZ) {
                            floatWinMgr.LJIIIZ(pair.getFirst(), pair.getSecond());
                            floatWinMgr.LIZ();
                        }
                    } else {
                        floatWinMgr.LIZ();
                    }
                    floatWinMgr.LJII = null;
                }
            }

            @Override // X.InterfaceC1669060tQT
            public final void onShow(int i) {
                FloatWinMgr floatWinMgr;
                if (this.LIZ.LLIFFJFJJ() && (floatWinMgr = this.LIZ.A) != null) {
                    floatWinMgr.LJI(i);
                }
            }
        };
        this.P0 = new IProgressCallback() { // from class: X.0tQ7
            @Override // com.bytedance.android.horizon.progress.IProgressCallback
            public final void onProgressChanged(int i, float f, float f2, long j, boolean z, long j2) {
            }

            @Override // com.bytedance.android.horizon.progress.IProgressCallback
            public final void onPlayCompleted(int i) {
                FragmentActivity fragmentActivityLJJLIIJ;
                int size;
                WeakReference<SmartImageView> weakReference;
                SmartImageView smartImageView;
                List<ImageUrlStruct> list;
                Aweme currentAweme = this.a.getCurrentAweme();
                if (this.a.LLIFFJFJJ() && C21629519e6.LJJJIL(currentAweme)) {
                    try {
                        FragmentActivity fragmentActivityLJJLIIJ2 = this.a.LJJLIIJ();
                        if ((fragmentActivityLJJLIIJ2 == null || !fragmentActivityLJJLIIJ2.isFinishing()) && ((fragmentActivityLJJLIIJ = this.a.LJJLIIJ()) == null || !fragmentActivityLJJLIIJ.isDestroyed())) {
                            if (currentAweme != null && (list = currentAweme.images) != null) {
                                size = list.size();
                            } else {
                                size = 0;
                            }
                            if (i >= size - 1) {
                                if (BgPIPPlayOptConfig.LIZ() && (this.a.f9970X || BgPIPPlayOptConfig.LIZIZ() == 2)) {
                                    PadPIPComponent.LLILLJJLI(this.a, true, true, 4);
                                    return;
                                }
                                C1668970tQK.LJIIJ(false);
                                if (BgPlayOptConfig.LIZ() && (weakReference = this.a.u2) != null && (smartImageView = weakReference.get()) != null) {
                                    smartImageView.setAlpha(0.0f);
                                }
                                this.a.LLILIL(true);
                                return;
                            }
                            return;
                        }
                        ALog.i("PadPIPComponent", "progressCallback, activity finished");
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.con6.pip.com3.PadPIPComponent$progressCallback$1", "onPlayCompleted", "java/lang/Exception", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(e, "feed 画中画图文进度异常 onPlayCompleted");
                    }
                }
            }
        };
        this.V0 = new Pair<>(0, 0);
        this.x2 = new ACListenerS57S0100000_20(this, 101);
        this.y2 = new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.component.PadPIPComponent$backAction$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, PadPIPComponent$backAction$1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(PadPIPComponent$backAction$1 padPIPComponent$backAction$1, View view) {
                String simpleName;
                padPIPComponent$backAction$1.a.LJLJJLL();
                if (AppMonitor.INSTANCE.isAppBackground()) {
                    if (!BgPlayOptConfig.LIZ()) {
                        PadPIPComponent.LLILLJJLI(padPIPComponent$backAction$1.a, false, false, 7);
                    }
                    if (C19591011e5.LJ(AppContextManager.INSTANCE.getApplicationContext(), new ALambdaS864S0100000_33(padPIPComponent$backAction$1.a, 379))) {
                        PadPIPHelper.LIZ.getClass();
                        C1668970tQK.LIZIZ(PadPIPHelper.LJIILL.getValue());
                        padPIPComponent$backAction$1.a.L = true;
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(padPIPComponent$backAction$1.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.con6.pip.com3.PadPIPComponent$backAction$1", "com_ss_android_ugc_aweme_feed_plato_business_contentconsumption_pip_component_PadPIPComponent$backAction$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
        this.C2 = new ACListenerS57S0100000_20(this, 102);
        this.G2 = new ACListenerS45S0200000_33(this, feedContext, 2);
        this.H2 = new ACListenerS70S0100000_33(this, 5);
        this.T2 = new InterfaceC1122000fC7() { // from class: X.0fCz
            @Override // X.InterfaceC1122000fC7
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC1122000fC7
            public final void LIZ() {
                if (AppMonitor.INSTANCE.isAppBackground()) {
                    ALog.i("PadPIPComponent", "lossAudioFocus at background, try to pause play");
                    PadPIPComponent.LLILLJJLI(this.LIZ, true, true, 4);
                }
            }

            @Override // X.InterfaceC1122000fC7
            public final void LIZJ() {
                C1121980fC5.LIZJ(this);
                C1121980fC5.LIZ();
                C1121980fC5.LIZIZ(this.LIZ.getContext());
                C1121980fC5.LIZLLL.add(new WeakReference<>(this));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("registerAudioFocusListener ");
                sb.append(this);
                StringBuilderCache.release(sb);
            }
        };
    }

    public final void LLIIZ(Surface surface) {
        NoTouchSeekBar noTouchSeekBar;
        FloatWinMgr floatWinMgr;
        FloatWinMgr floatWinMgr2;
        if (surface == null) {
            return;
        }
        try {
            if (!LLIFFJFJJ()) {
                return;
            }
            LLD();
            showCover();
            this.V0 = LJLIL(this);
            Pair<Integer, Integer> pairLJLLLL = LJLLLL();
            FloatWinMgr floatWinMgr3 = this.A;
            if (floatWinMgr3 != null) {
                floatWinMgr3.LJIIJJI(pairLJLLLL.getFirst().intValue(), pairLJLLLL.getSecond().intValue());
            }
            FloatWinMgr floatWinMgr4 = this.A;
            if (floatWinMgr4 != null) {
                floatWinMgr4.LJIIJ(LJLLI(), R.id.sw3);
            }
            if (BgPlayOptConfig.LIZ() && (floatWinMgr2 = this.A) != null) {
                floatWinMgr2.LJIIJ(LJLLI(), R.id.sw2);
            }
            C1668890tQC c1668890tQC = this.f9971Y;
            if (c1668890tQC != null && c1668890tQC.LIZJ && (floatWinMgr = this.A) != null) {
                floatWinMgr.LJI(c1668890tQC.LJ);
            }
            FloatWinMgr floatWinMgr5 = this.A;
            if (floatWinMgr5 != null) {
                floatWinMgr5.LIZ();
            }
            if (LLIIII()) {
                LLJ(0, getCurrentAweme());
            } else {
                WeakReference<NoTouchSeekBar> weakReference = this.V1;
                if (weakReference != null && (noTouchSeekBar = weakReference.get()) != null && noTouchSeekBar.getVisibility() != 0) {
                    ViewExtensionsKt.LJIIIIZZ(noTouchSeekBar);
                    noTouchSeekBar.setProgress(0);
                }
            }
            LJLL();
            if (!this.I && ((Boolean) PIPFirstFrameRenderErrorExperiment.LIZ.getValue()).booleanValue()) {
                this.I = true;
                this.a.feedPlayerContext().LJIIJ().release();
            }
            String strLJJIJL = this.a.feedPlayerContext().LJJIJL(getCurrentAweme(), true, getCurrentViewHolder());
            this.a.feedPlayerContext().LJIIJ().LJIIJ(surface);
            Aweme currentAweme = getCurrentAweme();
            PadPIPHelper.LIZ.getClass();
            MutableLiveData<String> mutableLiveData = PadPIPHelper.LJIILL;
            C1668970tQK.LJIIJJI(currentAweme, mutableLiveData.getValue(), getEventType());
            C1668970tQK.LJIIIIZZ(getCurrentAweme(), mutableLiveData.getValue(), getEventType());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("move to next finish, tryPlayResult: ");
            sb.append(strLJJIJL);
            CrashlyticsWrapper.log(6, "PadPIPComponent", StringBuilderCache.release(sb));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla1.bu.con6.pip.com3.pad12", "movnexvi", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void LLILLIZIL(int i) {
        WeakReference<Surface> weakReference;
        Surface surface;
        int iLJI;
        int i2;
        NoTouchSeekBar noTouchSeekBar;
        FloatWinMgr floatWinMgr;
        if (LLIFFJFJJ() && (weakReference = this.T1) != null && (surface = weakReference.get()) != null && i < (iLJI = this.a.feedViewPagerContext().LJI()) && (i2 = i - 1) >= 0 && i2 < iLJI) {
            Aweme awemeLJII = this.a.feedViewPagerContext().LJII(i2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("moveToPre = ");
            sb.append(i2);
            sb.append(", aweme = ");
            sb.append(awemeLJII);
            CrashlyticsWrapper.log(6, "PadPIPComponent", StringBuilderCache.release(sb));
            PadPIPHelper.LIZ.getClass();
            boolean zLIZLLL = PadPIPHelper.LIZLLL(awemeLJII);
            Integer numValueOf = null;
            if (zLIZLLL && this.a.feedViewPagerContext().LJIILJJIL(i2) && !C21621719cq.LJJ(getCurrentViewHolder()) && !LLIIIILZ()) {
                LLD();
                showCover();
                this.V0 = LJLIL(this);
                Pair<Integer, Integer> pairLJLLLL = LJLLLL();
                FloatWinMgr floatWinMgr2 = this.A;
                if (floatWinMgr2 != null) {
                    floatWinMgr2.LJIIJJI(pairLJLLLL.getFirst().intValue(), pairLJLLLL.getSecond().intValue());
                }
                FloatWinMgr floatWinMgr3 = this.A;
                if (floatWinMgr3 != null) {
                    floatWinMgr3.LJIIJ(LJLLI(), R.id.sw3);
                }
                if (BgPlayOptConfig.LIZ()) {
                    FloatWinMgr floatWinMgr4 = this.A;
                    if (floatWinMgr4 != null) {
                        floatWinMgr4.LJIIJ(LJLLI(), R.id.sw2);
                    }
                    this.k = true;
                    Aweme currentAweme = getCurrentAweme();
                    if (currentAweme != null) {
                        LJJZ(currentAweme, false);
                    }
                }
                C1668890tQC c1668890tQC = this.f9971Y;
                if (c1668890tQC != null && c1668890tQC.LIZJ && (floatWinMgr = this.A) != null) {
                    floatWinMgr.LJI(c1668890tQC.LJ);
                }
                FloatWinMgr floatWinMgr5 = this.A;
                if (floatWinMgr5 != null) {
                    floatWinMgr5.LIZ();
                }
                if (LLIIII()) {
                    LLJ(0, getCurrentAweme());
                } else {
                    WeakReference<NoTouchSeekBar> weakReference2 = this.V1;
                    if (weakReference2 != null && (noTouchSeekBar = weakReference2.get()) != null && noTouchSeekBar.getVisibility() != 0) {
                        ViewExtensionsKt.LJIIIIZZ(noTouchSeekBar);
                        noTouchSeekBar.setProgress(0);
                    }
                }
                LJLL();
                String strLJJIJL = this.a.feedPlayerContext().LJJIJL(getCurrentAweme(), true, getCurrentViewHolder());
                this.a.feedPlayerContext().LJIIJ().LJIIJ(surface);
                Aweme currentAweme2 = getCurrentAweme();
                MutableLiveData<String> mutableLiveData = PadPIPHelper.LJIILL;
                C1668970tQK.LJIIJJI(currentAweme2, mutableLiveData.getValue(), getEventType());
                C1668970tQK.LJIIIIZZ(getCurrentAweme(), mutableLiveData.getValue(), getEventType());
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("move to pre finish, tryPlayResult: ");
                sb2.append(strLJJIJL);
                CrashlyticsWrapper.log(6, "PadPIPComponent", StringBuilderCache.release(sb2));
                return;
            }
            LLILLIZIL(i2);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("current awemeType: ");
            Aweme currentAweme3 = getCurrentAweme();
            if (currentAweme3 != null) {
                numValueOf = Integer.valueOf(currentAweme3.getAwemeType());
            }
            sb3.append(numValueOf);
            sb3.append(" is not supportor is the daily aweme, auto move to Pre");
            ALog.i("PadPIPComponent", StringBuilderCache.release(sb3));
        }
    }

    public final void LLJIJIL(String str) {
        boolean z;
        String first;
        String second;
        int iIntValue;
        if (LLIFFJFJJ()) {
            CrashlyticsWrapper.log(6, "PadPIPComponent", "isFloatWinShowing = true, return");
            return;
        }
        Lazy lazy = PadPIPKeva.LIZ;
        PadPIPKeva.LIZIZ().storeLong("feed_pip_create", SystemClock.elapsedRealtime());
        this.l = true;
        C2165608Tr c2165608Tr = new C2165608Tr();
        if (((Number) PadPIPExperiment.LIZ.getValue()).intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        c2165608Tr.LJIIJJI = z;
        Pair<Integer, Integer> pairLJLIL = LJLIL(this);
        this.V0 = pairLJLIL;
        Float third = null;
        c2165608Tr.LJI = new Triple<>(pairLJLIL.getFirst(), pairLJLIL.getSecond(), null);
        c2165608Tr.LIZ = new ALambdaS209S1100000_33(this, str, 10);
        c2165608Tr.LJII = 16;
        c2165608Tr.LJIIJ = true;
        c2165608Tr.LJII = LJLLJ();
        if (PhonePIPExperiment.LIZ()) {
            c2165608Tr.LJIIIIZZ = Integer.valueOf((UIUtils.getScreenWidth(getContext()) - pairLJLIL.getFirst().intValue()) - LJLLJ());
            c2165608Tr.LJIIIZ = Integer.valueOf(LJLLJ());
        } else {
            c2165608Tr.LJIIIIZZ = Integer.valueOf((UIUtils.getScreenWidth(getContext()) - pairLJLIL.getFirst().intValue()) - LJLLJ());
            c2165608Tr.LJIIIZ = Integer.valueOf(((UIUtils.getScreenHeight(getContext()) - pairLJLIL.getSecond().intValue()) - LJLLJ()) - UIUtils.getStatusBarHeight(getContext()));
        }
        c2165608Tr.LJIILIIL = new ALambdaS917S0100000_33(this, 283);
        c2165608Tr.LIZLLL = new ACListenerS70S0100000_33(this, 6);
        c2165608Tr.LIZIZ = new ALambdaS209S1100000_33(this, str, 11);
        c2165608Tr.LIZJ = new ALambdaS917S0100000_33(this, 284);
        FloatWinMgr floatWinMgr = new FloatWinMgr(c2165608Tr);
        this.A = floatWinMgr;
        Pair<Boolean, Integer> pairLJIIIIZZ = floatWinMgr.LJIIIIZZ();
        IPadMultiScreenDelegate.INSTANCE.LIZJ(LJJLIIJ(), false, "small_window", null);
        if (!pairLJIIIIZZ.getFirst().booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("show small window failed, errorCode: ");
            sb.append(pairLJIIIIZZ.getSecond());
            ALog.i("ErrorPadPIPComponent", StringBuilderCache.release(sb));
            Integer second2 = pairLJIIIIZZ.getSecond();
            if (second2 != null) {
                iIntValue = second2.intValue();
            } else {
                iIntValue = -1;
            }
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("small_window_enter_method", str);
            eventMapBuilder.appendParam("error_code", iIntValue);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("show_small_window_fail", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.mob.PadPIPMobHelper", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.mob.PadPIPMobHelper", "mobShowSmallWindowFail", "(Ljava/lang/String;I)V", "0");
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("tryShowFloatWindow result = ");
        sb2.append(pairLJIIIIZZ.getFirst());
        sb2.append(", by ");
        sb2.append(pairLJIIIIZZ.getSecond());
        CrashlyticsWrapper.log(6, "PadPIPComponent", StringBuilderCache.release(sb2));
        this.C = ((C1656390t62) ViewModelProviders.of(LJJLIIJ()).get(C1656390t62.class)).a.getValue();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("playSpeed currentAid =  ");
        Triple<String, String, Float> triple = this.C;
        if (triple != null) {
            first = triple.getFirst();
        } else {
            first = null;
        }
        sb3.append(first);
        sb3.append(", evenType =  ");
        Triple<String, String, Float> triple2 = this.C;
        if (triple2 != null) {
            second = triple2.getSecond();
        } else {
            second = null;
        }
        sb3.append(second);
        sb3.append(", speed = ");
        Triple<String, String, Float> triple3 = this.C;
        if (triple3 != null) {
            third = triple3.getThird();
        }
        sb3.append(third);
        CrashlyticsWrapper.log(6, "PadPIPComponent", StringBuilderCache.release(sb3));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Integer num;
        int iIntValue;
        View viewInflate;
        int iDip2Px;
        TextView textView;
        TextView textView2;
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        LLILZLL("handleResumeP");
        if (this.D) {
            this.D = false;
            if (!PhonePIPExperiment.LIZ() && !((Boolean) PIPDisableLongPressEntranceExperiment.LIZ.getValue()).booleanValue() && (num = C1668940tQH.LIZIZ) != null) {
                if (PadPIPKeva.LIZIZ().getInt("fast_close", 0) >= num.intValue()) {
                    Integer num2 = C1668940tQH.LIZJ;
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    } else {
                        iIntValue = 1;
                    }
                    if (PadPIPKeva.LIZIZ().getInt("guide_close", 0) < iIntValue) {
                        PadPIPKeva.LIZIZ().storeInt("guide_close", PadPIPKeva.LIZIZ().getInt("guide_close", 0) + 1);
                        PadPIPKeva.LIZ(Boolean.FALSE);
                        EventMapBuilder eventMapBuilder = new EventMapBuilder();
                        eventMapBuilder.appendParam("toast_detail", "长按屏幕可关闭小窗播放");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("small_window_toast_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.mob.PadPIPMobHelper", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.mob.PadPIPMobHelper", "floatWinToastShow", "()V", "0");
                        PopupWindow popupWindow = new PopupWindow(LJJLIIJ());
                        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
                        if (layoutInflaterFrom != null && (viewInflate = layoutInflaterFrom.inflate(R.layout.__res_0x7f0d277e, (ViewGroup) null)) != null) {
                            ViewGroup.LayoutParams layoutParams = viewInflate.getLayoutParams();
                            if (layoutParams != null) {
                                layoutParams.height = (int) UIUtils.dip2Px(getContext(), 56.0f);
                            }
                            popupWindow.setContentView(viewInflate);
                            if (PhonePIPExperiment.LIZ()) {
                                iDip2Px = UIUtils.getScreenWidth(getContext()) - ((int) UIUtils.dip2Px(getContext(), 16.0f));
                            } else {
                                iDip2Px = (int) UIUtils.dip2Px(getContext(), 556.0f);
                            }
                            popupWindow.setWidth(iDip2Px);
                            popupWindow.setHeight((int) UIUtils.dip2Px(getContext(), 56.0f));
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._3og_res_0x7f0ac0a3);
                            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof View) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof TextView) && (textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
                                textView2.setText("长按屏幕可关闭小窗播放");
                            }
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._3n0_res_0x7f0ac08f);
                            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof View) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof TextView) && (textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2) != null) {
                                    textView.setText("去设置");
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS36S0200000_23(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 9));
                            }
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.li4);
                            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 instanceof View) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS40S0100000_2(viewInflate, 2098));
                            }
                        }
                        popupWindow.setBackgroundDrawable(new ColorDrawable(0));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(popupWindow, LJJLIIJ().findViewById(android.R.id.content), 8388691, (int) ((ScreenUtils.getScreenWidth(getContext()) - UIUtils.dip2Px(getContext(), 556.0f)) / 2), (int) UIUtils.dip2Px(getContext(), 62.0f));
                        sendEmptyMessageDelayed(20, PageSessionHandleDelay.DEFAULT);
                        this.L0 = popupWindow;
                    }
                }
            }
        }
    }

    @Subscribe
    public final void onVideoPlayerEvent(C871930Y2i status) {
        WeakReference<SmartImageView> weakReference;
        SmartImageView smartImageView;
        String aid;
        RevisitAutoPlayViewModel revisitAutoPlayViewModel;
        QLiveData<Boolean> qLiveDataYk1;
        WeakReference<SmartImageView> weakReference2;
        SmartImageView smartImageView2;
        Intrinsics.checkNotNullParameter(status, "status");
        this.E = false;
        Aweme currentAweme = getCurrentAweme();
        int i = status.LIZJ;
        if (i != 2 && i != 3) {
            if (i != 4) {
                if (i != 5) {
                    String aid2 = null;
                    if (i != 7) {
                        if (i != 8) {
                            if (i == 10) {
                                this.P2 = null;
                                return;
                            }
                            return;
                        }
                        this.E = true;
                        return;
                    }
                    LLJILJIL(true);
                    String str = status.LJFF;
                    if (!LLIFFJFJJ() || str == null) {
                        return;
                    }
                    Aweme currentAweme2 = getCurrentAweme();
                    if (currentAweme2 != null) {
                        aid = currentAweme2.getAid();
                    } else {
                        aid = null;
                    }
                    if (!Intrinsics.areEqual(str, aid) || LLIIII()) {
                        return;
                    }
                    if (!this.I && ((Boolean) PIPFirstFrameRenderErrorExperiment.LIZ.getValue()).booleanValue()) {
                        InterfaceC1690590tzC interfaceC1690590tzCFeedMobContext = this.a.feedMobContext();
                        Aweme currentAweme3 = getCurrentAweme();
                        if (currentAweme3 != null) {
                            aid2 = currentAweme3.getAid();
                        }
                        interfaceC1690590tzCFeedMobContext.LJII(aid2);
                    }
                    if (BgPlayOptConfig.LIZ() && (weakReference2 = this.u2) != null && (smartImageView2 = weakReference2.get()) != null) {
                        smartImageView2.setAlpha(0.0f);
                    }
                    if (BgPIPPlayOptConfig.LIZ()) {
                        AutoPlayViewModel autoPlayViewModel = (AutoPlayViewModel) this.V.getValue();
                        if ((autoPlayViewModel != null && autoPlayViewModel.Zk1()) || (FollowUpPlaybackSequenceSwitchExperiment.LIZ() && FollowUpPlaybackSequenceSwitchExperiment.LIZJ(getEventType(), this.a.getFeedParamP().getTabName()) && (revisitAutoPlayViewModel = this.W) != null && (qLiveDataYk1 = revisitAutoPlayViewModel.Yk1()) != null && Intrinsics.areEqual(qLiveDataYk1.getValue(), Boolean.TRUE))) {
                            C1668970tQK.LJIIJ(false);
                            LLILIL(true);
                            return;
                        } else if (BgPIPPlayOptConfig.LIZIZ() == 2) {
                            LLILLJJLI(this, false, false, 7);
                            return;
                        } else {
                            C1668970tQK.LJIIJ(false);
                            LLILIL(true);
                            return;
                        }
                    }
                    C1668970tQK.LJIIJ(false);
                    LLILIL(true);
                    return;
                }
                LJLJI(true);
                FloatWinMgr floatWinMgr = this.A;
                if (floatWinMgr == null || !floatWinMgr.LJ()) {
                    return;
                }
                if (!BgPIPPlayOptConfig.LIZ() || Intrinsics.areEqual(getEventType(), "compilation_play")) {
                    LLIZ(currentAweme);
                }
                if (!BgPlayOptConfig.LIZ() || !this.k || (weakReference = this.u2) == null || (smartImageView = weakReference.get()) == null) {
                    return;
                }
                smartImageView.setAlpha(0.0f);
                return;
            }
            if (!this.F && !AppMonitor.INSTANCE.isAppBackground()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("on Video pause play, but not cause user, resume : ");
                sb.append(status.LJFF);
                ALog.i("PadPIPComponent", StringBuilderCache.release(sb));
                LLILZIL();
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("on Video pause play: ");
            sb2.append(status.LJFF);
            ALog.i("PadPIPComponent", StringBuilderCache.release(sb2));
            LJLJI(true);
            return;
        }
        LJLJI(true);
    }

    public final void LJJZ(Aweme aweme, final boolean z) {
        UrlModel originCover;
        Video video = aweme.getVideo();
        if (video != null) {
            originCover = video.getOriginCover();
        } else {
            originCover = null;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(originCover));
        lightenImageRequestBuilderLoad.with(getContext());
        lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0tP9
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
                Surface surface;
                SmartImageView smartImageView;
                ALog.e("PadPIPComponent", "封面加载失败", th);
                WeakReference<SmartImageView> weakReference = this.a.u2;
                if (weakReference != null && (smartImageView = weakReference.get()) != null) {
                    smartImageView.setAlpha(0.0f);
                }
                if (z) {
                    PadPIPComponent padPIPComponent = this.a;
                    WeakReference<Surface> weakReference2 = padPIPComponent.T1;
                    if (weakReference2 != null) {
                        surface = weakReference2.get();
                    } else {
                        surface = null;
                    }
                    padPIPComponent.LLIIZ(surface);
                }
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                Surface surface;
                SmartImageView smartImageView;
                SmartImageView smartImageView2;
                if (bitmap != null) {
                    PadPIPComponent padPIPComponent = this.a;
                    boolean z2 = z;
                    WeakReference<SmartImageView> weakReference = padPIPComponent.u2;
                    if (weakReference != null && (smartImageView2 = weakReference.get()) != null) {
                        smartImageView2.setImageBitmap(bitmap);
                    }
                    WeakReference<SmartImageView> weakReference2 = padPIPComponent.u2;
                    if (weakReference2 != null && (smartImageView = weakReference2.get()) != null) {
                        smartImageView.setAlpha(1.0f);
                    }
                    if (z2) {
                        WeakReference<Surface> weakReference3 = padPIPComponent.T1;
                        if (weakReference3 != null) {
                            surface = weakReference3.get();
                        } else {
                            surface = null;
                        }
                        padPIPComponent.LLIIZ(surface);
                        return;
                    }
                    return;
                }
                onFailed(new RuntimeException("Lighten returned a null bitmap"));
            }
        });
    }

    public final void LLIL(int i, boolean z) {
        Surface surface;
        int iLJI;
        int i2;
        Integer numValueOf;
        if (!LLIFFJFJJ()) {
            return;
        }
        C1318380kIr c1318380kIrLJIJI = ComplianceServiceProvider.antiAddictionService().LJIJI();
        if (PortraitSupportTimingCloseExp.LIZ() && z && c1318380kIrLJIJI.LIZJ && c1318380kIrLJIJI.LIZLLL == TimingCloseType.PLAY_OVER) {
            LLILLJJLI(this, false, false, 7);
            return;
        }
        WeakReference<Surface> weakReference = this.T1;
        if (weakReference != null && (surface = weakReference.get()) != null && i < (iLJI = this.a.feedViewPagerContext().LJI()) && (i2 = i + 1) >= 0 && i2 < iLJI) {
            Aweme awemeLJII = this.a.feedViewPagerContext().LJII(i2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("moveToNext = ");
            sb.append(i2);
            sb.append(", aweme = ");
            sb.append(awemeLJII);
            CrashlyticsWrapper.log(6, "PadPIPComponent", StringBuilderCache.release(sb));
            PadPIPHelper.LIZ.getClass();
            if (PadPIPHelper.LIZLLL(awemeLJII) && this.a.feedViewPagerContext().LJIILJJIL(i2) && !C21621719cq.LJJ(getCurrentViewHolder()) && !LLIIIILZ()) {
                if (BgPlayOptConfig.LIZ()) {
                    this.k = false;
                    Aweme currentAweme = getCurrentAweme();
                    if (currentAweme != null) {
                        LJJZ(currentAweme, true);
                    }
                }
                if (!BgPlayOptConfig.LIZ()) {
                    LLIIZ(surface);
                    return;
                }
                return;
            }
            LLIL(i2, z);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("current awemeType: ");
            Aweme currentAweme2 = getCurrentAweme();
            if (currentAweme2 != null) {
                numValueOf = Integer.valueOf(currentAweme2.getAwemeType());
            } else {
                numValueOf = null;
            }
            sb2.append(numValueOf);
            sb2.append(" is not supportor is the daily aweme, auto move to Pre");
            ALog.i("PadPIPComponent", StringBuilderCache.release(sb2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v33, types: [T, com.ss.android.ugc.aweme.horizon.CommonHorizonView] */
    public final void LLJ(int i, Aweme aweme) {
        WeakReference<ViewGroup> weakReference;
        ViewGroup viewGroup;
        T t2;
        NoTouchSeekBar noTouchSeekBar;
        if (PhonePIPExperiment.LIZ() && (weakReference = this.g2) != null && (viewGroup = weakReference.get()) != null) {
            ViewExtensionsKt.LJIIIIZZ(viewGroup);
            CommonHorizonConfig.Builder builder = new CommonHorizonConfig.Builder();
            builder.enterFrom(HorizonEnterFrom.FEED_PIP);
            builder.autoPlay(true);
            builder.dragEnabled(false);
            builder.enableLoopPlay(true);
            builder.showInnerProgressBar(true);
            builder.scaleType(HorizonScaleType.AUTO_MODE);
            builder.initPosition(i);
            builder.playMobType(PlayMobType.ACTIVE);
            builder.observeForever(true);
            CommonHorizonConfig commonHorizonConfigBuild = builder.build();
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            WeakReference<ICommonHorizonView> weakReference2 = this.p2;
            if (weakReference2 != null) {
                t2 = weakReference2.get();
            } else {
                t2 = 0;
            }
            objectRef.element = t2;
            if (t2 == 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                CommonHorizonParams commonHorizonParams = new CommonHorizonParams();
                commonHorizonParams.setFragment(getFragment());
                commonHorizonParams.setLifecycleOwner(getFragment());
                commonHorizonParams.setEventType(getEventType());
                commonHorizonConfigBuild.configProvider(AFLambdaS391S0000000_33.get$arr$(130));
                commonHorizonParams.setConfig(commonHorizonConfigBuild);
                objectRef.element = new CommonHorizonView(viewGroup, commonHorizonParams);
                this.p2 = new WeakReference<>(objectRef.element);
                View progressBar = ((HorizonView) objectRef.element).getProgressBar();
                if (progressBar != null) {
                    new WeakReference(progressBar);
                }
                if (BgPlayOptConfig.LIZIZ()) {
                    if (this.x1 == null) {
                        this.x1 = (ICommonHorizonView) objectRef.element;
                    }
                    if (this.y1 == null) {
                        this.y1 = ((HorizonView) objectRef.element).getProgressBar();
                    }
                }
            } else {
                commonHorizonConfigBuild.configProvider(AFLambdaS391S0000000_33.get$arr$(130));
                ((ICommonHorizonView) objectRef.element).setConfig(commonHorizonConfigBuild);
            }
            ((ICommonHorizonView) objectRef.element).bind(new CommonHorizonModel(aweme, null, 6));
            ((IHorizonView) objectRef.element).setIsSelected(true);
            ((IHorizonView) objectRef.element).addProgressCallback(this.P0);
            ((IPlayController) objectRef.element).startLoop(false);
            View progressBar2 = ((ICommonHorizonView) objectRef.element).getProgressBar();
            if (progressBar2 != null) {
                TimonTransmit.android_view_View_post(progressBar2, new Runnable() { // from class: X.0tQD
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        View progressBar3 = objectRef.element.getProgressBar();
                        if (progressBar3 != null) {
                            progressBar3.requestLayout();
                        }
                    }
                });
            }
            WeakReference<NoTouchSeekBar> weakReference3 = this.V1;
            if (weakReference3 != null && (noTouchSeekBar = weakReference3.get()) != null) {
                ViewExtensionsKt.makeGone(noTouchSeekBar);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        FragmentActivity activity;
        Lifecycle lifecycle;
        EventBusWrapper.register(this);
        if (((Number) PadPIPOptExperiment.LIZ.getValue()).intValue() != 1 || !IPadCommonServiceDelegate.INSTANCE.LJII()) {
            LJZI();
        }
        if (Intrinsics.areEqual(getEventType(), "homepage_hot")) {
            AbstractC21647719h2 scrollStateManager = getScrollStateManager();
            if (scrollStateManager != null) {
                LifecycleOwner fragment = getFragment();
                if (fragment == null) {
                    fragment = LJJLIIJ();
                }
                scrollStateManager.ql1(fragment, new AObserverS255S0100000_25(this, 1));
            }
            AppMonitor appMonitor = AppMonitor.INSTANCE;
            Disposable disposableSubscribe = appMonitor.getActivityCreatedOb().subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS917S0100000_33(this, 281), 43));
            Disposable disposableSubscribe2 = appMonitor.getActivityDestoryedOb().subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS909S0100000_25(this, 79), 43));
            ((CompositeDisposable) this.Q.getValue()).add(disposableSubscribe);
            ((CompositeDisposable) this.Q.getValue()).add(disposableSubscribe2);
            ITeenModeService.DefaultImpls.addTeenModeStatusListener$default(ComplianceServiceProvider.teenModeService(), (C1668950tQI) this.S.getValue(), false, 2, null);
        }
        ((CompositeDisposable) this.Q.getValue()).add(AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS917S0100000_33(this, 282), 43), new AConsumerS120S0100000_33((Function1) AFLambdaS378S0000000_20.get$arr$(131), 43)));
        Fragment fragment2 = getFragment();
        if (fragment2 != null && (activity = fragment2.getActivity()) != null && (lifecycle = activity.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
        SmartRouter.addInterceptor((C1670590tSw) this.R.getValue());
        if (BgPIPPlayOptConfig.LIZ()) {
            Looper.myQueue().addIdleHandler(this.o);
        }
        if (BgPlayOptConfig.LIZIZ()) {
            Looper.myQueue().addIdleHandler(this.p);
        }
        if (FollowUpPlaybackSequenceSwitchExperiment.LIZ()) {
            this.W = C1093440eS3.LIZ(getNullableActivity());
        }
    }

    public final void LJL(ViewGroup viewGroup, int i, View.OnClickListener onClickListener) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (viewGroup != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, i);
        }
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof View) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, onClickListener);
        }
    }

    public static void LLILLJJLI(final PadPIPComponent padPIPComponent, boolean z, boolean z2, int i) {
        String aid;
        User author;
        String uid;
        int pageType = 0;
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        padPIPComponent.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("try pause play, checkAweme: ");
        sb.append(z);
        sb.append(", checkWinShow: ");
        sb.append(z2);
        sb.append(", progressTo100: ");
        sb.append(false);
        ALog.i("PadPIPComponent", StringBuilderCache.release(sb));
        if (z && !padPIPComponent.LLIIIL()) {
            return;
        }
        if (z2 && !padPIPComponent.LLIFFJFJJ()) {
            return;
        }
        padPIPComponent.j.post(new Runnable() { // from class: X.0t5u
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                WeakReference<ICommonHorizonView> weakReference;
                ICommonHorizonView iCommonHorizonView;
                ALog.i("PadPIPComponent", "really pause play");
                IPlayerManager iPlayerManagerLJIIJ = this.a.a.feedPlayerContext().LJIIJ();
                if (iPlayerManagerLJIIJ != null) {
                    iPlayerManagerLJIIJ.LJIIIZ();
                }
                if (this.a.LLIIII() && (weakReference = this.a.p2) != null && (iCommonHorizonView = weakReference.get()) != null) {
                    iCommonHorizonView.pauseLoop();
                }
            }
        });
        Context context = padPIPComponent.getContext();
        Aweme currentAweme = padPIPComponent.getCurrentAweme();
        FeedParam paramP = padPIPComponent.a.getParamP();
        if (paramP != null) {
            pageType = paramP.getPageType();
        }
        String eventType = padPIPComponent.getEventType();
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (BgPIPPlayOptConfig.LIZ()) {
            C1683230tnK c1683230tnK = C1683230tnK.LIZIZ;
            if (!c1683230tnK.LJIIL()) {
                return;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
            eventMapBuilderNewBuilder.appendParam("is_small_window", ProfileManager.VERSION);
            String strLJJ = c1683230tnK.LJJ();
            String str = "";
            if (strLJJ == null) {
                strLJJ = "";
            }
            eventMapBuilderNewBuilder.appendParam("small_window_enter_method", strLJJ);
            if (currentAweme == null || (aid = currentAweme.getAid()) == null) {
                aid = "";
            }
            eventMapBuilderNewBuilder.appendParam("group_id", aid);
            if (currentAweme != null && (author = currentAweme.getAuthor()) != null && (uid = author.getUid()) != null) {
                str = uid;
            }
            eventMapBuilderNewBuilder.appendParam("author_id", str);
            eventMapBuilderNewBuilder.appendParam("small_window_type", "portrait");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("video_play_pause", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.mob.PadPIPMobHelper", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.mob.PadPIPMobHelper", "mobPauseAction", "(Landroid/content/Context;Lcom/ss/android/ugc/aweme/feed/model/Aweme;ILjava/lang/String;)V", "0");
            return;
        }
        try {
            AutoNextViewModel.e.getClass();
            AutoNextViewModel autoNextViewModelLIZ = C1670810tTI.LIZ(context);
            String str2 = "0";
            if (autoNextViewModelLIZ != null && autoNextViewModelLIZ.Zk1()) {
                str2 = ProfileManager.VERSION;
            }
            C1683230tnK c1683230tnK2 = C1683230tnK.LIZIZ;
            if (!c1683230tnK2.LJIIL()) {
                return;
            }
            VideoPlayPauseEvent videoPlayPauseEvent = new VideoPlayPauseEvent();
            videoPlayPauseEvent.LJJJJIZL(pageType, currentAweme);
            videoPlayPauseEvent.LJJLI = c1683230tnK2.LJJ();
            videoPlayPauseEvent.LJJLIIIIJ = str2;
            videoPlayPauseEvent.LJJJJZI = eventType;
            videoPlayPauseEvent.post();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.con6.pip.mob.pad27", "mpauact", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
    }
}
