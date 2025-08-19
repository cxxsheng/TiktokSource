package com.ss.android.ugc.aweme.pinch.bgplay;

import X.AnonymousClass1454;
import X.AnonymousClass1463;
import X.BinderC1668260tPB;
import X.C0LPM;
import X.C1072610duS;
import X.C1075890dzk;
import X.C1122510fCw;
import X.C1655810t56;
import X.C1656390t62;
import X.C1659190tAY;
import X.C1659760tBT;
import X.C1664550tJC;
import X.C1664560tJD;
import X.C1668100tOv;
import X.C1668170tP2;
import X.C1669160tQd;
import X.C1670310tSU;
import X.C1671290tU4;
import X.C1680020ti9;
import X.C1685790trS;
import X.C1690660tzJ;
import X.C23685099s;
import X.C871930Y2i;
import X.InterfaceC1122530fCy;
import X.InterfaceC1658420t9J;
import X.InterfaceC1659530tB6;
import X.InterfaceC1668180tP3;
import X.InterfaceC1668210tP6;
import Y.AConsumerS120S0100000_33;
import Y.AObjectS170S0100000_33;
import android.R;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.back_ground_play.helper.BgPlaybackModeHelper;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgAudioPlaybackModeConfig;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgPlayOptConfig;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgPlayWithHaveCopyrightConfig;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.play.QPlayVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.mute.api.IMuteModeService;
import com.ss.android.ugc.aweme.mute.mutebusiness.serviceimpl.MuteModeServiceImpl;
import com.ss.android.ugc.aweme.pinch.bgplay.PinchBgPlayComponent;
import com.ss.android.ugc.aweme.pinch.independency.ui.PinchDetailActivity;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.common.WeakHandler;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes28.dex */
public final class PinchBgPlayComponent extends AbsFeedComponent implements WeakHandler.IHandler, InterfaceC1658420t9J, InterfaceC1668210tP6 {
    public final C1659190tAY A;
    public final AObjectS170S0100000_33 B;
    public final AObjectS170S0100000_33 C;
    public IPinchViewModel j;
    public C1670310tSU k;
    public final boolean l;

    /* renamed from: m, reason: collision with root package name */
    public String f11556m;
    public final Keva n;
    public final WeakHandler o;
    public WeakReference<Surface> p;
    public final CompositeDisposable q;
    public KeepSurfaceTextureView r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f11557t;
    public long u;
    public boolean v;
    public Boolean w;
    public QPlayVM x;
    public final AObjectS170S0100000_33 y;
    public final C1668170tP2 z;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "PinchBgPlayComponent";
    }

    @Override // X.InterfaceC1658420t9J
    public final void LJJLIIIJ() {
        LJLJI();
    }

    public final void LJLJL() {
        C1670310tSU c1670310tSU = this.k;
        if (c1670310tSU != null) {
            c1670310tSU.LIZJ();
        }
    }

    public final void LJLLI() {
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (applicationContext instanceof Application) {
            this.f11557t = false;
            ((Application) applicationContext).unregisterActivityLifecycleCallbacks(this.z);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final void handleSingleClick() {
        if (this.l) {
            C1664560tJD.LIZ.LIZ = !this.a.feedPlayerContext().LJIJJLI(getCurrentAweme()) ? 1 : 0;
        }
    }

    public final void LJL() {
        IPinchViewModel iPinchViewModel = this.j;
        if (iPinchViewModel != null && iPinchViewModel.Eg1() && this.l) {
            C1670310tSU c1670310tSU = this.k;
            if (c1670310tSU != null) {
                InterfaceC1659530tB6 feedContext = this.a;
                Intrinsics.checkNotNullParameter(feedContext, "feedContext");
                BinderC1668260tPB binderC1668260tPB = c1670310tSU.LIZJ;
                if (binderC1668260tPB != null) {
                    binderC1668260tPB.LIZ(feedContext);
                }
            }
            C1670310tSU c1670310tSU2 = this.k;
            if (c1670310tSU2 != null) {
                c1670310tSU2.LIZIZ();
            }
        }
    }

    public final void LJLJJLL() {
        KeepSurfaceTextureView keepSurfaceTextureView = this.r;
        if (keepSurfaceTextureView != null) {
            ViewParent parent = null;
            if (keepSurfaceTextureView.getParent() instanceof ViewGroup) {
                KeepSurfaceTextureView keepSurfaceTextureView2 = this.r;
                if (keepSurfaceTextureView2 != null) {
                    parent = keepSurfaceTextureView2.getParent();
                }
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, this.r);
            }
        }
        KeepSurfaceTextureView keepSurfaceTextureView3 = this.r;
        if (keepSurfaceTextureView3 != null) {
            keepSurfaceTextureView3.setVisibility(8);
        }
    }

    public final boolean LJLL() {
        if (BgPlayWithHaveCopyrightConfig.LIZ()) {
            if (FeedPinchService.INSTANCE.getPinchBgSwitch() && C1671290tU4.LJIIIIZZ(getCurrentAweme())) {
                return true;
            }
            return false;
        }
        return FeedPinchService.INSTANCE.getPinchBgSwitch();
    }

    public final void LJJZ() {
        ViewGroup viewGroup;
        ViewParent parent;
        Context context = getContext();
        if (context != null && (viewGroup = (ViewGroup) LJJLIIJ().findViewById(R.id.content)) != null) {
            ViewParent parent2 = null;
            if (this.r == null) {
                KeepSurfaceTextureView keepSurfaceTextureView = new KeepSurfaceTextureView(context, null);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(keepSurfaceTextureView, new ViewGroup.LayoutParams(1, 1));
                this.r = keepSurfaceTextureView;
            }
            KeepSurfaceTextureView keepSurfaceTextureView2 = this.r;
            if (keepSurfaceTextureView2 != null && keepSurfaceTextureView2.getParent() != null) {
                KeepSurfaceTextureView keepSurfaceTextureView3 = this.r;
                if (keepSurfaceTextureView3 != null) {
                    parent = keepSurfaceTextureView3.getParent();
                } else {
                    parent = null;
                }
                if (parent instanceof ViewGroup) {
                    KeepSurfaceTextureView keepSurfaceTextureView4 = this.r;
                    if (keepSurfaceTextureView4 != null) {
                        parent2 = keepSurfaceTextureView4.getParent();
                    }
                    Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.ViewGroup");
                    ViewGroup viewGroup2 = (ViewGroup) parent2;
                    if (viewGroup2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, this.r);
                    }
                }
            }
            viewGroup.addView(this.r, 0);
            KeepSurfaceTextureView keepSurfaceTextureView5 = this.r;
            if (keepSurfaceTextureView5 != null) {
                keepSurfaceTextureView5.setVisibility(0);
            }
            KeepSurfaceTextureView keepSurfaceTextureView6 = this.r;
            if (keepSurfaceTextureView6 != null) {
                keepSurfaceTextureView6.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: X.0tP1
                    @Override // android.view.TextureView.SurfaceTextureListener
                    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
                        Intrinsics.checkNotNullParameter(surface, "surface");
                        return false;
                    }

                    @Override // android.view.TextureView.SurfaceTextureListener
                    public final void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i, int i2) {
                        Intrinsics.checkNotNullParameter(surface, "surface");
                    }

                    @Override // android.view.TextureView.SurfaceTextureListener
                    public final void onSurfaceTextureUpdated(SurfaceTexture surface) {
                        Intrinsics.checkNotNullParameter(surface, "surface");
                    }

                    @Override // android.view.TextureView.SurfaceTextureListener
                    public final void onSurfaceTextureAvailable(SurfaceTexture surface, int i, int i2) {
                        Surface surface2;
                        Intrinsics.checkNotNullParameter(surface, "surface");
                        PinchBgPlayComponent pinchBgPlayComponent = this.a;
                        KeepSurfaceTextureView keepSurfaceTextureView7 = this.a.r;
                        if (keepSurfaceTextureView7 != null) {
                            surface2 = keepSurfaceTextureView7.getSurface();
                        } else {
                            surface2 = null;
                        }
                        pinchBgPlayComponent.p = new WeakReference<>(surface2);
                    }
                });
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        C1680020ti9 c1680020ti9;
        super.onDestroyView();
        LJLJL();
        LJLJJLL();
        LJLIL();
        C1670310tSU c1670310tSU = this.k;
        if (c1670310tSU != null) {
            c1670310tSU.LIZLLL();
        }
        this.q.dispose();
        QPlayVM qPlayVM = this.x;
        if (qPlayVM != null && (c1680020ti9 = qPlayVM.B) != null) {
            c1680020ti9.removeObserver(this.C);
        }
        LJLLI();
        PinchBgPlayAudioManager pinchBgPlayAudioManager = C1664560tJD.LIZ;
        InterfaceC1659530tB6 outFeedContext = this.a;
        pinchBgPlayAudioManager.getClass();
        Intrinsics.checkNotNullParameter(outFeedContext, "outFeedContext");
        pinchBgPlayAudioManager.LJI.clear();
        if (Intrinsics.areEqual(outFeedContext, pinchBgPlayAudioManager.LIZIZ)) {
            pinchBgPlayAudioManager.LIZIZ = null;
        }
        IPinchViewModel iPinchViewModel = this.j;
        if (iPinchViewModel != null) {
            iPinchViewModel.T81();
        }
        QmiHandler.removeCallbacksAndMessages2(this.o, null);
    }

    public final void LJLIL() {
        C1655810t56 feedFamiliarVM;
        QArchLiveData<C1075890dzk> qArchLiveData;
        IPinchViewModel iPinchViewModel;
        boolean zBooleanValue;
        if (BgPlayOptConfig.LIZ()) {
            if (!(this.a.getActivityP() instanceof PinchDetailActivity)) {
                ISimPlayer iSimPlayerLLIIJLIL = this.a.feedPlayerContext().LJIIJ().LLIIJLIL();
                Boolean bool = this.w;
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = true;
                }
                iSimPlayerLLIIJLIL.execCommand(new C1685790trS(zBooleanValue));
            }
            if ((!C1668100tOv.LIZIZ() || !C1669160tQd.LIZIZ()) && (iPinchViewModel = this.j) != null && iPinchViewModel.Eg1()) {
                IPinchViewModel iPinchViewModel2 = this.j;
                if (iPinchViewModel2 != null) {
                    iPinchViewModel2.N01(true);
                }
                this.a.feedMobContext().LJIIJJI(getCurrentAweme());
            }
        }
        IPinchViewModel iPinchViewModel3 = this.j;
        if (iPinchViewModel3 != null) {
            iPinchViewModel3.UW(false);
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PinchBgPlayComponent_exitBackgroundPlayMode");
        transmitHandler.post(new Runnable() { // from class: X.0tAZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IPinchViewModel iPinchViewModel4 = this.a.j;
                if (iPinchViewModel4 != null) {
                    iPinchViewModel4.N01(false);
                }
            }
        });
        IFeedViewHolder currentViewHolder = getCurrentViewHolder();
        if (currentViewHolder != null && (feedFamiliarVM = currentViewHolder.getFeedFamiliarVM()) != null && (qArchLiveData = feedFamiliarVM.s) != null) {
            qArchLiveData.removeObserver(this.y);
        }
        C1122510fCw.LIZLLL(this.A);
        C1122510fCw.LIZ();
        QmiHandler.removeCallbacksAndMessages2(this.o, null);
    }

    public final void LJLJI() {
        String aid;
        Aweme currentAweme;
        Video video;
        float speed;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        ISimPlayer iSimPlayerLJIIJJI;
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        ISimPlayer.IVideoInfoProvider videoInfoProvider2;
        Aweme currentAweme2 = getCurrentAweme();
        String eventType = null;
        if (currentAweme2 != null && (aid = currentAweme2.getAid()) != null && aid.length() != 0 && (currentAweme = getCurrentAweme()) != null && (video = currentAweme.getVideo()) != null && Integer.valueOf(video.getDuration()) != null) {
            ISimPlayer iSimPlayerLLIIJLIL = this.a.feedPlayerContext().LJIIJ().LLIIJLIL();
            if (iSimPlayerLLIIJLIL != null && (videoInfoProvider2 = iSimPlayerLLIIJLIL.getVideoInfoProvider()) != null) {
                speed = videoInfoProvider2.getSpeed();
            } else {
                speed = 1.0f;
            }
            C1664560tJD.LIZ.LJIJ(speed, 3);
            AnonymousClass1454 anonymousClass1454 = AnonymousClass1454.LIZIZ;
            FeedParam feedParamP = this.a.getFeedParamP();
            if (feedParamP != null) {
                eventType = feedParamP.getEventType();
            }
            if (anonymousClass1454.LJIIJJI(getCurrentAweme(), eventType) && (interfaceC1659530tB6 = this.a) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null && (iSimPlayerLJIIJJI = feedPlayerContext.LJIIJJI()) != null && (videoInfoProvider = iSimPlayerLJIIJJI.getVideoInfoProvider()) != null) {
                long duration = videoInfoProvider.getDuration();
                if (duration > 0) {
                    long j = this.u;
                    if (j > 0 && duration != j) {
                        this.u = duration;
                        LJL();
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        if (params.LIZ != 1) {
            this.s = false;
            LJLJL();
        }
    }

    @Override // X.InterfaceC1668210tP6
    public final void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if ((activity instanceof IMainActivity) || (activity instanceof AnonymousClass1463) || (activity instanceof PinchDetailActivity)) {
            LJLLI();
        }
    }

    @Override // com.ss.android.ugc.effectmanager.common.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        Integer numValueOf;
        if (message != null && (numValueOf = Integer.valueOf(message.what)) != null && numValueOf.intValue() == 1) {
            this.n.storeLong("pinch_background_play_exit_time", SystemClock.elapsedRealtime());
            this.o.sendEmptyMessageDelayed(1, 300L);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        C1664560tJD.LIZ.LJIILL(this.a);
        this.s = true;
        if (params.LIZ != 1) {
            LJL();
        }
        IPinchViewModel iPinchViewModel = this.j;
        if (iPinchViewModel != null) {
            iPinchViewModel.T81();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
    @Override // X.InterfaceC1668210tP6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onActivityResumed(android.app.Activity r3) {
        /*
            r2 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            boolean r1 = r3 instanceof com.ss.android.ugc.aweme.main.IMainActivity
            if (r1 != 0) goto Ld
            boolean r0 = r3 instanceof X.AnonymousClass1463
            if (r0 == 0) goto L1a
        Ld:
            androidx.fragment.app.FragmentActivity r0 = r2.LJJLIIJ()
            boolean r0 = r0 instanceof com.ss.android.ugc.aweme.pinch.independency.ui.PinchDetailActivity
            if (r0 == 0) goto L18
            r2.onDestroyView()
        L18:
            if (r1 != 0) goto L26
        L1a:
            boolean r0 = r3 instanceof X.AnonymousClass1463
            if (r0 != 0) goto L26
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.pinch.independency.ui.PinchDetailActivity
            if (r0 != 0) goto L26
            r2.LJLJL()
            return
        L26:
            r2.LJL()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pinch.bgplay.PinchBgPlayComponent.onActivityResumed(android.app.Activity):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        Video video;
        super.onPageSelected(i);
        C1664560tJD.LIZ.LJIILL(this.a);
        C1670310tSU c1670310tSU = this.k;
        if (c1670310tSU != null && c1670310tSU.LJ) {
            IPinchViewModel iPinchViewModel = this.j;
            if (iPinchViewModel != null) {
                iPinchViewModel.ft0();
            }
            C1670310tSU c1670310tSU2 = this.k;
            if (c1670310tSU2 != null) {
                c1670310tSU2.LIZLLL();
            }
        }
        Aweme currentAweme = getCurrentAweme();
        long jCoerceAtLeast = 0;
        if (currentAweme != null && (video = currentAweme.getVideo()) != null) {
            jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(video.getDuration(), 0L);
        }
        this.u = jCoerceAtLeast;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0tAY] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0tP2] */
    public PinchBgPlayComponent(InterfaceC1659530tB6 context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.l = FeedPinchService.INSTANCE.getPinchBgSwitch();
        Keva repo = Keva.getRepo("pinch_background_play_record");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        this.n = repo;
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "PinchBgPlayComponent_<init>_weakHandler");
        this.o = weakHandler;
        this.q = new CompositeDisposable();
        this.y = new AObjectS170S0100000_33(this, 325);
        this.z = new Application.ActivityLifecycleCallbacks(this) { // from class: X.0tP2
            public final WeakReference<InterfaceC1668210tP6> a;

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(outState, "outState");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            {
                Intrinsics.checkNotNullParameter(this, "component");
                this.a = new WeakReference<>(this);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                InterfaceC1668210tP6 interfaceC1668210tP6 = this.a.get();
                if (interfaceC1668210tP6 != null) {
                    interfaceC1668210tP6.onActivityDestroyed(activity);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                InterfaceC1668210tP6 interfaceC1668210tP6 = this.a.get();
                if (interfaceC1668210tP6 != null) {
                    interfaceC1668210tP6.onActivityResumed(activity);
                }
            }
        };
        this.A = new InterfaceC1122530fCy() { // from class: X.0tAY
            @Override // X.InterfaceC1122530fCy
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC1122530fCy
            public final void LIZ() {
                FeedPlayerContext feedPlayerContext;
                IPlayerManager iPlayerManagerLJIIJ;
                IPinchViewModel iPinchViewModel = this.LIZ.j;
                if (iPinchViewModel != null && iPinchViewModel.HU0() && this.LIZ.a.feedPlayerContext().LJIJJLI(this.LIZ.getCurrentAweme())) {
                    List<Integer> list = C1659760tBT.g;
                    if (!C1072610duS.LIZIZ(this.LIZ.LJJLIIJ())) {
                        InterfaceC1659530tB6 interfaceC1659530tB6 = this.LIZ.a;
                        if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null && (iPlayerManagerLJIIJ = feedPlayerContext.LJIIJ()) != null) {
                            iPlayerManagerLJIIJ.LJIIIZ();
                        }
                        BinderC1668260tPB binderC1668260tPB = C1664560tJD.LIZ.LJ;
                        if (binderC1668260tPB != null) {
                            binderC1668260tPB.LIZIZ(false);
                        }
                    }
                }
            }
        };
        this.B = new AObjectS170S0100000_33(this, 323);
        this.C = new AObjectS170S0100000_33(this, 324);
    }

    @Subscribe
    public final void onVideoPlayerEvent(C871930Y2i status) {
        InterfaceC1659530tB6 interfaceC1659530tB6;
        Fragment fragmentP;
        InterfaceC1659530tB6 interfaceC1659530tB62;
        Fragment fragmentP2;
        InterfaceC1659530tB6 interfaceC1659530tB63;
        Fragment fragmentP3;
        FragmentActivity activity;
        Triple<String, String, Float> value;
        InterfaceC1659530tB6 interfaceC1659530tB64;
        FeedPlayerContext feedPlayerContext;
        IPlayerManager iPlayerManagerLJIIJ;
        BinderC1668260tPB binderC1668260tPB;
        IPlayerManager iPlayerManagerLJIIJ2;
        FeedPlayerContext feedPlayerContext2;
        IPinchViewModel iPinchViewModelLIZJ;
        Integer numValueOf;
        FeedPlayerContext feedPlayerContext3;
        Integer numValueOf2;
        FeedPlayerContext feedPlayerContext4;
        Intrinsics.checkNotNullParameter(status, "status");
        IPinchViewModel iPinchViewModel = this.j;
        if (iPinchViewModel != null && iPinchViewModel.Eg1()) {
            PinchBgPlayAudioManager pinchBgPlayAudioManager = C1664560tJD.LIZ;
            pinchBgPlayAudioManager.LJIILL(this.a);
            int i = status.LIZJ;
            if (i != 3) {
                int i2 = 2;
                if (i != 4) {
                    Integer numValueOf3 = null;
                    if (i != 5) {
                        if (i == 7 && (iPinchViewModelLIZJ = pinchBgPlayAudioManager.LIZJ()) != null && iPinchViewModelLIZJ.HU0() && !pinchBgPlayAudioManager.LJII()) {
                            if (!pinchBgPlayAudioManager.LJIIIZ() && !C0LPM.LIZIZ(pinchBgPlayAudioManager.LIZ())) {
                                if (BgAudioPlaybackModeConfig.LIZLLL()) {
                                    int i3 = C23685099s.LIZ[BgPlaybackModeHelper.LIZIZ().ordinal()];
                                    if (i3 != 1) {
                                        if (i3 != 2 && i3 != 3) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                    } else {
                                        InterfaceC1659530tB6 interfaceC1659530tB65 = pinchBgPlayAudioManager.LIZIZ;
                                        if (interfaceC1659530tB65 != null && (feedPlayerContext4 = interfaceC1659530tB65.feedPlayerContext()) != null) {
                                            feedPlayerContext4.LJJIII();
                                        }
                                    }
                                    if (pinchBgPlayAudioManager.LIZ == 1) {
                                        i2 = 3;
                                    }
                                    pinchBgPlayAudioManager.LJIJ(pinchBgPlayAudioManager.LIZLLL(), i2);
                                }
                            } else if (BgAudioPlaybackModeConfig.LIZLLL()) {
                                int i4 = C23685099s.LIZ[BgPlaybackModeHelper.LIZIZ().ordinal()];
                                if (i4 != 1) {
                                    if (i4 != 2) {
                                        if (i4 != 3) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                    } else {
                                        List<Aweme> listLJFF = pinchBgPlayAudioManager.LJFF();
                                        if (listLJFF != null) {
                                            numValueOf2 = Integer.valueOf(CollectionsKt___CollectionsKt.indexOf((List<? extends Aweme>) listLJFF, pinchBgPlayAudioManager.LIZ()));
                                        } else {
                                            numValueOf2 = null;
                                        }
                                        List<Aweme> listLJFF2 = pinchBgPlayAudioManager.LJFF();
                                        if (listLJFF2 != null) {
                                            numValueOf3 = Integer.valueOf(listLJFF2.size() - 1);
                                        }
                                        if (Intrinsics.areEqual(numValueOf2, numValueOf3)) {
                                            pinchBgPlayAudioManager.LJIILJJIL();
                                        } else {
                                            pinchBgPlayAudioManager.LJIILJJIL();
                                        }
                                    }
                                } else {
                                    InterfaceC1659530tB6 interfaceC1659530tB66 = pinchBgPlayAudioManager.LIZIZ;
                                    if (interfaceC1659530tB66 != null && (feedPlayerContext3 = interfaceC1659530tB66.feedPlayerContext()) != null) {
                                        feedPlayerContext3.LJJIII();
                                    }
                                }
                                if (pinchBgPlayAudioManager.LIZ == 1) {
                                    i2 = 3;
                                }
                                pinchBgPlayAudioManager.LJIJ(pinchBgPlayAudioManager.LIZLLL(), i2);
                            } else {
                                List<Aweme> listLJFF3 = pinchBgPlayAudioManager.LJFF();
                                if (listLJFF3 != null) {
                                    numValueOf = Integer.valueOf(CollectionsKt___CollectionsKt.indexOf((List<? extends Aweme>) listLJFF3, pinchBgPlayAudioManager.LIZ()));
                                } else {
                                    numValueOf = null;
                                }
                                List<Aweme> listLJFF4 = pinchBgPlayAudioManager.LJFF();
                                if (listLJFF4 != null) {
                                    numValueOf3 = Integer.valueOf(listLJFF4.size() - 1);
                                }
                                if (Intrinsics.areEqual(numValueOf, numValueOf3)) {
                                    pinchBgPlayAudioManager.LJIILJJIL();
                                } else {
                                    pinchBgPlayAudioManager.LJIILJJIL();
                                }
                            }
                        }
                    } else {
                        Integer num = pinchBgPlayAudioManager.LIZLLL;
                        if (num != null) {
                            int iIntValue = num.intValue();
                            int iLIZ = C1664550tJC.LIZ(pinchBgPlayAudioManager.LIZ(), pinchBgPlayAudioManager.LIZIZ);
                            InterfaceC1659530tB6 interfaceC1659530tB67 = pinchBgPlayAudioManager.LIZIZ;
                            if (interfaceC1659530tB67 != null && (feedPlayerContext2 = interfaceC1659530tB67.feedPlayerContext()) != null) {
                                iPlayerManagerLJIIJ2 = feedPlayerContext2.LJIIJ();
                            } else {
                                iPlayerManagerLJIIJ2 = null;
                            }
                            if (iIntValue >= iLIZ) {
                                iIntValue = iLIZ;
                            } else if (iIntValue <= 0) {
                                iIntValue = Math.max(0, iIntValue + iLIZ);
                            }
                            if (iPlayerManagerLJIIJ2 != null) {
                                iPlayerManagerLJIIJ2.seek((iIntValue * 100.0f) / iLIZ);
                            }
                            pinchBgPlayAudioManager.LIZLLL = null;
                        }
                        InterfaceC1659530tB6 interfaceC1659530tB68 = pinchBgPlayAudioManager.LIZIZ;
                        if (interfaceC1659530tB68 != null && (binderC1668260tPB = pinchBgPlayAudioManager.LJ) != null) {
                            binderC1668260tPB.LIZ(interfaceC1659530tB68);
                        }
                        IPinchViewModel iPinchViewModelLIZJ2 = pinchBgPlayAudioManager.LIZJ();
                        if (iPinchViewModelLIZJ2 != null && iPinchViewModelLIZJ2.HU0() && FamiliarFeedService.INSTANCE.getFeedMixService().isSpeedContinuationEnabled(pinchBgPlayAudioManager.LJFF, pinchBgPlayAudioManager.LIZ()) && (interfaceC1659530tB63 = pinchBgPlayAudioManager.LIZIZ) != null && (fragmentP3 = interfaceC1659530tB63.getFragmentP()) != null && (activity = fragmentP3.getActivity()) != null && (value = ((C1656390t62) ViewModelProviders.of(activity).get(C1656390t62.class)).a.getValue()) != null) {
                            float fFloatValue = value.getThird().floatValue();
                            if (TextUtils.equals(value.getSecond(), pinchBgPlayAudioManager.LJFF) && fFloatValue != 1.0f && (interfaceC1659530tB64 = pinchBgPlayAudioManager.LIZIZ) != null && (feedPlayerContext = interfaceC1659530tB64.feedPlayerContext()) != null && (iPlayerManagerLJIIJ = feedPlayerContext.LJIIJ()) != null) {
                                iPlayerManagerLJIIJ.setSpeed(fFloatValue);
                            }
                        }
                        BinderC1668260tPB binderC1668260tPB2 = pinchBgPlayAudioManager.LJ;
                        if (binderC1668260tPB2 != null) {
                            binderC1668260tPB2.LIZIZ(true);
                        }
                        pinchBgPlayAudioManager.LIZ = 1;
                        pinchBgPlayAudioManager.LJIJ(pinchBgPlayAudioManager.LIZLLL(), 3);
                    }
                } else {
                    BinderC1668260tPB binderC1668260tPB3 = pinchBgPlayAudioManager.LJ;
                    if (binderC1668260tPB3 != null && (((interfaceC1659530tB6 = pinchBgPlayAudioManager.LIZIZ) != null && (fragmentP = interfaceC1659530tB6.getFragmentP()) != null && fragmentP.getUserVisibleHint() && (interfaceC1659530tB62 = pinchBgPlayAudioManager.LIZIZ) != null && (fragmentP2 = interfaceC1659530tB62.getFragmentP()) != null && fragmentP2.isResumed()) || pinchBgPlayAudioManager.LJII())) {
                        binderC1668260tPB3.LIZIZ(false);
                    }
                    pinchBgPlayAudioManager.LJIJ(pinchBgPlayAudioManager.LIZLLL(), 2);
                }
            } else {
                BinderC1668260tPB binderC1668260tPB4 = pinchBgPlayAudioManager.LJ;
                if (binderC1668260tPB4 != null) {
                    binderC1668260tPB4.LIZIZ(true);
                }
                pinchBgPlayAudioManager.LIZ = 1;
                pinchBgPlayAudioManager.LJIJ(pinchBgPlayAudioManager.LIZLLL(), 3);
            }
            IPinchViewModel iPinchViewModel2 = this.j;
            if (iPinchViewModel2 != null && iPinchViewModel2.HU0() && AppMonitor.INSTANCE.isAppBackground() && !pinchBgPlayAudioManager.LJII()) {
                int i5 = status.LIZJ;
                if (i5 == 5 || i5 == 3) {
                    IMuteModeService iMuteModeServiceLJJ = MuteModeServiceImpl.LJJ();
                    Intrinsics.checkNotNull(iMuteModeServiceLJJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.mute.api.IMuteModeService");
                    if (iMuteModeServiceLJJ.isMuteExperimentOpen()) {
                        IMuteModeService iMuteModeServiceLJJ2 = MuteModeServiceImpl.LJJ();
                        Intrinsics.checkNotNull(iMuteModeServiceLJJ2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.mute.api.IMuteModeService");
                        if (iMuteModeServiceLJJ2.LJIJJLI()) {
                            return;
                        }
                    }
                    C1122510fCw.LIZJ(getContext());
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        FragmentActivity activity;
        C1680020ti9 c1680020ti9;
        C1680020ti9 c1680020ti92;
        this.f11556m = getEventType();
        FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
        Fragment fragmentP = this.a.getFragmentP();
        String eventType = null;
        if (fragmentP != null) {
            activity = fragmentP.getActivity();
        } else {
            activity = null;
        }
        this.j = feedPinchService.getPinchViewModel(activity, this.f11556m);
        PinchBgPlayAudioManager pinchBgPlayAudioManager = C1664560tJD.LIZ;
        InterfaceC1659530tB6 feedContext = this.a;
        pinchBgPlayAudioManager.getClass();
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        pinchBgPlayAudioManager.LIZIZ = feedContext;
        FeedParam paramP = feedContext.getParamP();
        if (paramP != null) {
            eventType = paramP.getEventType();
        }
        pinchBgPlayAudioManager.LJFF = eventType;
        IPinchViewModel iPinchViewModel = this.j;
        if (iPinchViewModel != null) {
            iPinchViewModel.V30(getFragment(), new AObjectS170S0100000_33(this, 326));
        }
        Fragment fragment = getFragment();
        if (fragment != null) {
            QPlayVM qPlayVM = (QPlayVM) ViewModelProviders.of(fragment).get(QPlayVM.class);
            this.x = qPlayVM;
            if (qPlayVM != null && (c1680020ti92 = qPlayVM.g) != null) {
                c1680020ti92.observe(fragment, this.B);
            }
            QPlayVM qPlayVM2 = this.x;
            if (qPlayVM2 != null && (c1680020ti9 = qPlayVM2.B) != null) {
                c1680020ti9.observeForever(this.C);
            }
        }
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        Disposable disposableSubscribe = appMonitor.getAppEnterBackgroundOb().subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS917S0100000_33(this, 528), 67), new AConsumerS120S0100000_33((Function1) AFLambdaS356S0000000_4.get$arr$(494), 67));
        if (BgPlayOptConfig.LIZ()) {
            this.q.add(appMonitor.getActivityStartedOb().subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS917S0100000_33(this, 527), 67), new AConsumerS120S0100000_33((Function1) AFLambdaS356S0000000_4.get$arr$(493), 67)));
        }
        this.q.add(disposableSubscribe);
        EventBusWrapper.register(this);
        InterfaceC1668180tP3 mobPinchBgHelper = feedPinchService.getMobPinchBgHelper();
        List<Integer> list = C1659760tBT.g;
        mobPinchBgHelper.LIZIZ(C1072610duS.LIZIZ(LJJLIIJ()));
        mobPinchBgHelper.LJFF(false);
    }
}
