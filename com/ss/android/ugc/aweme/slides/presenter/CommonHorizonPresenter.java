package com.ss.android.ugc.aweme.slides.presenter;

import X.C1025120cfr;
import X.C1214150hak;
import X.C14HE;
import X.C1653940t25;
import X.C1653950t26;
import X.C1655750t50;
import X.C1655810t56;
import X.C1656490t6C;
import X.C1656510t6E;
import X.C1656530t6G;
import X.C1656560t6J;
import X.C1656570t6K;
import X.C1656590t6M;
import X.C1656600t6N;
import X.C1656610t6O;
import X.C1656620t6P;
import X.C1656700t6X;
import X.C1656720t6Z;
import X.C1656730t6a;
import X.C1656760t6d;
import X.C1656810t6i;
import X.C1656820t6j;
import X.C1657820t8L;
import X.C1660490tCe;
import X.C1666140tLl;
import X.C1680020ti9;
import X.C1690660tzJ;
import X.C1965607gB;
import X.C21629519e6;
import X.C2282108q8;
import X.C3254017x;
import X.C818380Vwn;
import X.C861580XkH;
import X.InterfaceC1656750t6c;
import X.InterfaceC1657260t7R;
import X.InterfaceC1657860t8P;
import X.InterfaceC1658360t9D;
import X.InterfaceC1659110tAQ;
import X.InterfaceC1659530tB6;
import X.InterfaceC1660680tCx;
import X.InterfaceC1660710tD0;
import X.RunnableC1656080t5X;
import X.RunnableC1656520t6F;
import Y.AObjectS144S0100000_4;
import Y.AObjectS170S0100000_33;
import Y.AObjectS80S0200000_24;
import Y.AObjectS87S0200000_33;
import Y.AObserverS256S0100000_26;
import Y.AObserverS263S0100000_33;
import android.R;
import android.content.Context;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ProcessLifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.horizon.progress.IProgressCallback;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aweme.photos.annotation.PhotoScaleScene;
import com.bytedance.ies.ugc.aweme.photos.event.event.PhotosPausePhotoEvent;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosScaleService;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.ugc.aweme.photos.ui.scale.assemble.AssembleScaleView;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPIPService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.familiar.feed.api.model.PlayMobType;
import com.ss.android.ugc.aweme.familiar.feed.api.ui.SimpleScrollInterceptor;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.api.FeedModuleServiceImpl;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeExecutor;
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
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.play.QPlayVM;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.horizon.CommonHorizonView;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonConfig;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonModel;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.model.MusicProgressParams;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.slides.player.AdHorizonPlayerListener;
import com.ss.android.ugc.aweme.slides.presenter.CommonHorizonPresenter;
import com.ss.android.ugc.aweme.slides.presenter.MemoriesHorizonPresenter;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public abstract class CommonHorizonPresenter extends C818380Vwn implements InterfaceC1660710tD0, InterfaceC1659110tAQ {
    public static final /* synthetic */ int u1 = 0;
    public AdHorizonPlayerListener A;
    public boolean B;
    public boolean C;
    public CommonHorizonConfig D;
    public boolean E;
    public final TransmitHandler F;
    public boolean G;
    public int H;
    public final C1656720t6Z H0;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f12691J;
    public boolean K;
    public boolean L;
    public final MutableLiveData<MusicProgressParams> L0;
    public boolean M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f12692O;
    public boolean P;
    public final C1656510t6E P0;
    public boolean Q;
    public final RunnableC1656080t5X R;
    public ViewGroup S;
    public ViewGroup T;
    public final RunnableC1656520t6F U;
    public final C1656600t6N V;
    public final AObjectS170S0100000_33 V0;
    public final C1656610t6O W;

    /* renamed from: X, reason: collision with root package name */
    public final C1656700t6X f12693X;

    /* renamed from: Y, reason: collision with root package name */
    public final C1656530t6G f12694Y;
    public final C1656810t6i Z;
    public final AObjectS170S0100000_33 b1;
    public final C1656560t6J g1;

    /* renamed from: m, reason: collision with root package name */
    public final View f12695m;
    public ICommonHorizonView n;
    public boolean o;
    public LongPressLayout p;
    public final C1655750t50 p1;
    public boolean q;
    public InterfaceC1657860t8P r;
    public IFeedSlidesPhotosVM s;

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC1658360t9D f12696t;
    public IPinchViewModel u;
    public QPlayVM v;
    public long w;
    public boolean x;
    public InterfaceC1656750t6c y;
    public boolean z;

    @Override // X.C818380Vwn
    public final boolean U() {
        return true;
    }

    public boolean Z() {
        return !(this instanceof MemoriesHorizonPresenter);
    }

    public void m0(int i, float f, long j, boolean z) {
    }

    public abstract void n0(int i);

    public abstract void o0(boolean z);

    public boolean p0() {
        return !(this instanceof C1656490t6C);
    }

    public final ICommonHorizonView a0() {
        ICommonHorizonView iCommonHorizonView = this.n;
        if (iCommonHorizonView != null) {
            return iCommonHorizonView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("commonHorizonView");
        return null;
    }

    public final int b0() {
        List<ImageUrlStruct> list;
        Aweme aweme = this.j;
        if (aweme != null && (list = aweme.images) != null) {
            return list.size();
        }
        return 0;
    }

    public final boolean e0() {
        return C1660490tCe.LJFF(this.j, this.H);
    }

    @Override // X.InterfaceC1659110tAQ
    public final void LIZIZ() {
        this.q = true;
        IFeedSlidesPhotosVM iFeedSlidesPhotosVM = this.s;
        if (iFeedSlidesPhotosVM != null) {
            iFeedSlidesPhotosVM.onScaleChangeEvent(IFeedSlidesPhotosVM.PhotoScaleMoment.BEFORE_PAUSE, false);
        }
        IFeedSlidesPhotosVM iFeedSlidesPhotosVM2 = this.s;
        if (iFeedSlidesPhotosVM2 != null) {
            iFeedSlidesPhotosVM2.onScaleChangeEvent(IFeedSlidesPhotosVM.PhotoScaleMoment.AFTER_PAUSE, false);
        }
    }

    @Override // X.InterfaceC1659110tAQ
    public final void LIZJ() {
        if (this.q) {
            this.q = false;
            IFeedSlidesPhotosVM iFeedSlidesPhotosVM = this.s;
            if (iFeedSlidesPhotosVM != null) {
                iFeedSlidesPhotosVM.onScaleChangeEvent(IFeedSlidesPhotosVM.PhotoScaleMoment.BEFORE_RESUME, false);
            }
            IFeedSlidesPhotosVM iFeedSlidesPhotosVM2 = this.s;
            if (iFeedSlidesPhotosVM2 != null) {
                iFeedSlidesPhotosVM2.onScaleChangeEvent(IFeedSlidesPhotosVM.PhotoScaleMoment.AFTER_RESUME, false);
            }
        }
    }

    public final void X() {
        a0().stopLoop();
        if (C21629519e6.LJJJLIIL(this.j)) {
            QmiHandler.removeCallbacks2(this.F, this.R);
        }
    }

    public final ViewGroup c0() {
        ViewGroup viewGroup;
        FragmentActivity activity;
        ViewGroup viewGroup2 = this.T;
        if (viewGroup2 != null) {
            return viewGroup2;
        }
        Fragment fragment = this.c;
        if (fragment != null && (activity = fragment.getActivity()) != null) {
            viewGroup = (ViewGroup) activity.findViewById(R.id.content);
        } else {
            viewGroup = null;
        }
        this.T = viewGroup;
        return viewGroup;
    }

    public final void q0() {
        ViewGroup viewGroupC0 = c0();
        if (viewGroupC0 != null) {
            TimonTransmit.android_view_View_removeCallbacks(viewGroupC0, this.U);
        }
        PhotosScaleService.INSTANCE.LJIILJJIL().LJ();
    }

    public final void x0() {
        InterfaceC1656750t6c interfaceC1656750t6c;
        if (PhotosService.LIZIZ.LJJJZ(this.j) && (interfaceC1656750t6c = this.y) != null) {
            interfaceC1656750t6c.J0();
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.slides.presenter.CommonHorizonPresenter$bind$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<Boolean> {
        public AnonymousClass2(Object obj) {
            super(0, obj, CommonHorizonPresenter.class, "canIndexViewShow", "canIndexViewShow()Z", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            CommonHorizonPresenter commonHorizonPresenter = (CommonHorizonPresenter) this.receiver;
            IPinchViewModel iPinchViewModel = commonHorizonPresenter.u;
            boolean z = true;
            if ((iPinchViewModel != null && iPinchViewModel.Eg1()) || ((C1660490tCe.LJIIJJI(commonHorizonPresenter.j) && !C3254017x.LIZ) || FeedModuleServiceImpl.LIZ().isSearchLongBarVisible(commonHorizonPresenter.c))) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    }

    public final void r0() {
        QLiveData<Integer> qLiveData;
        X();
        if (this.q) {
            LIZJ();
        }
        a0().reset(0, 300L);
        this.E = false;
        this.G = false;
        QmiHandler.removeCallbacks2(this.F, this.R);
        FeedItemFragmentVM feedItemFragmentVM = this.e;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.H3) != null) {
            qLiveData.setValue(0);
        }
        this.I = false;
        this.K = false;
        this.L = false;
        this.M = false;
        this.w = Long.MAX_VALUE;
        this.f12691J = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean u0() {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r5.videoItemParams
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r0.LJJ()
            java.lang.String r1 = r0.getPhotosKeepPlayerPauseAid()
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r5.videoItemParams
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r0.LJJ()
            java.lang.String r4 = r0.getPhotosDisableAutoPlayAid()
            r3 = 0
            if (r1 == 0) goto L5e
            boolean r0 = kotlin.text.StringsKt.isBlank(r1)
            if (r0 != 0) goto L5e
            r0 = 0
        L1e:
            r2 = 0
            if (r0 != 0) goto L5c
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.j
            if (r0 == 0) goto L5a
            java.lang.String r0 = r0.getAid()
        L29:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L5c
            r1 = 0
        L30:
            if (r4 == 0) goto L58
            boolean r0 = kotlin.text.StringsKt.isBlank(r4)
            if (r0 != 0) goto L58
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.j
            if (r0 == 0) goto L56
            java.lang.String r0 = r0.getAid()
        L40:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto L58
            r0 = 0
        L47:
            if (r1 == 0) goto L55
            if (r0 != 0) goto L55
            r3 = 1
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r5.videoItemParams
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r0.LJJ()
            r0.setPhotosDisableAutoPlayAid(r2)
        L55:
            return r3
        L56:
            r0 = r2
            goto L40
        L58:
            r0 = 1
            goto L47
        L5a:
            r0 = r2
            goto L29
        L5c:
            r1 = 1
            goto L30
        L5e:
            r0 = 1
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.slides.presenter.CommonHorizonPresenter.u0():boolean");
    }

    @Override // X.C818380Vwn
    public void unBind() {
        Lifecycle lifecycle;
        X();
        this.C = false;
        this.E = false;
        a0().unbind();
        a0().removeIPlayListener(this.A);
        InterfaceC1656750t6c interfaceC1656750t6c = this.y;
        if (interfaceC1656750t6c != null) {
            interfaceC1656750t6c.LJLLL();
        }
        ProcessLifecycleOwner.Companion.get().getLifecycle().removeObserver(this.V);
        LifecycleOwner lifeCycleOwner = this.P0.getLifeCycleOwner();
        if (lifeCycleOwner != null && (lifecycle = lifeCycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this.W);
        }
        ICommonHorizonView horizonView = a0();
        Intrinsics.checkNotNullParameter(horizonView, "horizonView");
        if (Intrinsics.areEqual(horizonView, C1656590t6M.LIZ)) {
            C1656590t6M.LIZ = null;
        }
    }

    public final void w0() {
        FragmentActivity fragmentActivityTryAsFragmentActivity;
        String aid;
        String aid2;
        boolean zAreEqual;
        C1657820t8L c1657820t8LNK0;
        FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
        IPIPService pIPService = feedPinchService.getPIPService();
        Context context = this.a;
        FragmentActivity fragmentActivityTryAsFragmentActivity2 = null;
        String aid3 = null;
        if (context != null) {
            fragmentActivityTryAsFragmentActivity = ObjectExtKt.tryAsFragmentActivity(context);
        } else {
            fragmentActivityTryAsFragmentActivity = null;
        }
        Boolean boolIsSlidesPausedFromPIP = pIPService.isSlidesPausedFromPIP(fragmentActivityTryAsFragmentActivity);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SPPresenter tryResumeLoop() isLooping():");
        sb.append(a0().isLooping());
        sb.append(" isSingleLooping():");
        sb.append(a0().isSingleLooping());
        sb.append(" isPaused():");
        sb.append(a0().isPaused());
        sb.append(" isSlidesPausedFromPIP():");
        sb.append(boolIsSlidesPausedFromPIP);
        sb.append(" mIsGotoSlidesDetail:");
        sb.append(this.I);
        sb.append(' ');
        Aweme aweme = this.j;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        ALog.i("slides_clip", StringBuilderCache.release(sb));
        if (!a0().isLooping() || !a0().isSingleLooping()) {
            if (a0().isPaused() && !Intrinsics.areEqual(boolIsSlidesPausedFromPIP, Boolean.TRUE) && (!this.I || !e0())) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("SPPresenter resumeLoop call ");
                Aweme aweme2 = this.j;
                if (aweme2 != null) {
                    aid3 = aweme2.getAid();
                }
                sb2.append(aid3);
                sb2.append(' ');
                ALog.i("slides_clip", StringBuilderCache.release(sb2));
                a0().resumeLoop();
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("SPPresenter tryResumeLoop startLoop call ");
            Aweme aweme3 = this.j;
            if (aweme3 != null) {
                aid2 = aweme3.getAid();
            } else {
                aid2 = null;
            }
            sb3.append(aid2);
            ALog.i("slides_clip", StringBuilderCache.release(sb3));
            IFeedSlidesPhotosVM iFeedSlidesPhotosVM = this.s;
            if (iFeedSlidesPhotosVM != null && (c1657820t8LNK0 = iFeedSlidesPhotosVM.NK0()) != null) {
                zAreEqual = Intrinsics.areEqual(c1657820t8LNK0.getValue(), Boolean.TRUE);
            } else {
                zAreEqual = false;
            }
            if (this.I) {
                if (e0() && zAreEqual) {
                    a0().startSingleLoop();
                } else {
                    v0(true);
                }
            } else if (this.f12691J && e0() && a0().isStoppedByDrag()) {
                a0().startSingleLoop();
            } else {
                v0(true);
            }
            IPIPService pIPService2 = feedPinchService.getPIPService();
            Context context2 = this.a;
            if (context2 != null) {
                fragmentActivityTryAsFragmentActivity2 = ObjectExtKt.tryAsFragmentActivity(context2);
            }
            pIPService2.setIsSlidesPausedFromPIP(fragmentActivityTryAsFragmentActivity2, false);
        }
    }

    public CommonHorizonConfig W(VideoItemParams videoItemParams) {
        return new CommonHorizonConfig();
    }

    public final void d0(CommonHorizonConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        PhotosService.LIZIZ.LJJJJJL(this.j, config);
    }

    @Override // X.InterfaceC1660710tD0
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        LongPressLayout longPressLayout = this.p;
        if (longPressLayout != null) {
            return longPressLayout.onTouchEvent(motionEvent);
        }
        return false;
    }

    public final void V(CommonHorizonModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        C1656730t6a c1656730t6a = new C1656730t6a();
        c1656730t6a.LIZ = this.videoItemParams;
        model.putBizData(C1656730t6a.LIZIZ, c1656730t6a);
    }

    public void k0(int i) {
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<String> qLiveData;
        String aid;
        if (i >= b0() - 1 && (feedItemFragmentVM = this.e) != null && (qLiveData = feedItemFragmentVM.P3) != null) {
            Aweme aweme = this.j;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            qLiveData.setValue(aid);
        }
    }

    public final boolean Y(String str) {
        Aweme aweme;
        if (str == null) {
            return false;
        }
        String aid = null;
        if (Intrinsics.areEqual(this.h, "chat")) {
            VideoItemParams videoItemParams = this.d;
            if (videoItemParams != null && (aweme = videoItemParams.forwardOriginAweme) != null) {
                aid = aweme.getAid();
            }
            return TextUtils.equals(aid, str);
        }
        Aweme aweme2 = this.j;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        }
        return TextUtils.equals(aid, str);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMiniDetailPlayerPositionEvent(C1656570t6K event) {
        String aid;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZIZ;
        Aweme aweme = this.j;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (TextUtils.equals(str, aid) && TextUtils.equals(event.LIZ, this.h) && (interfaceC1659530tB6 = this.videoItemParams.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            feedPlayerContext.seek(this.j, event.LIZJ);
        }
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onVideoEvent(C861580XkH event) {
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZIZ;
        Aweme aweme = this.j;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (TextUtils.equals(str, aid)) {
            a0().setCurrentPosition(event.LIZJ, false, 0L);
        }
    }

    public final void s0(CommonHorizonConfig value) {
        Intrinsics.checkNotNullParameter(value, "value");
        value.LJJJJJ = Integer.valueOf(this.videoItemParams.getPageType());
        PlayMobType playMobType = PlayMobType.ACTIVE;
        Intrinsics.checkNotNullParameter(playMobType, "<set-?>");
        value.LJJJJJL = playMobType;
        value.LJJIL = ViewLeakFixV3.LIZ();
        this.D = value;
    }

    public final void f0(long j) {
        if (j > 0) {
            this.F.postDelayed(this.R, j);
            return;
        }
        if (C21629519e6.LJJJLIIL(this.j)) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.w;
            if (1 <= jCurrentTimeMillis && jCurrentTimeMillis < 4000) {
                this.F.postDelayed(this.R, 4000 - jCurrentTimeMillis);
                return;
            }
        }
        if (this.E) {
            return;
        }
        this.E = true;
        String eventType = this.videoItemParams.getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        Aweme aweme = this.videoItemParams.getAweme();
        Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
        EventBusWrapper.post(new C1965607gB(eventType, aweme, false));
    }

    @Subscribe
    public final void onReceiveSlidesGalleryEvent(C1656620t6P event) {
        int iHashCode;
        String aid;
        Fragment fragment;
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(event, "event");
        Integer num = event.LIZJ;
        VideoItemParams videoItemParams = this.videoItemParams;
        String aid2 = null;
        if (videoItemParams != null && (fragment = videoItemParams.fragment) != null && (activity = fragment.getActivity()) != null) {
            iHashCode = activity.hashCode();
        } else {
            iHashCode = 0;
        }
        if (num != null && num.intValue() == iHashCode) {
            String str = event.LIZ;
            Aweme aweme = this.j;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (TextUtils.equals(str, aid) && TextUtils.equals(event.LIZIZ, this.h) && event.LIZLLL) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SPPresenter onReceiveSlidesGalleryEvent cancelLoop ");
                Aweme aweme2 = this.j;
                if (aweme2 != null) {
                    aid2 = aweme2.getAid();
                }
                sb.append(aid2);
                ALog.i("slides_clip", StringBuilderCache.release(sb));
                X();
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSlidesPhotosDragPhotoEvent(PhotosPausePhotoEvent event) {
        String aid;
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZIZ;
        Aweme aweme = this.j;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (TextUtils.equals(str, aid) && TextUtils.equals(event.LIZ, this.h) && (feedItemFragmentVM = this.e) != null && (qLiveData = feedItemFragmentVM.b) != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE)) {
            if (event.LIZJ) {
                w0();
            } else {
                a0().pauseLoop();
            }
        }
    }

    public void v0(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SPP startLoop() getVideoPlayState:");
        sb.append(a0().getVideoPlayState());
        ALog.i("slides_clip", StringBuilderCache.release(sb));
        if (z && (!CommonAdDataBaseUtils.LJL(this.j) || a0().getVideoPlayState() != 3)) {
            a0().startLoop(false);
        }
        if (C21629519e6.LJJJLIIL(this.j)) {
            this.w = System.currentTimeMillis();
            f0(4000L);
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0t6G] */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0t6i] */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.0t6J] */
    /* JADX WARN: Type inference failed for: r0v18, types: [X.0t50] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0t5X] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0t6F] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0t6N] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0t6O] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0t6X] */
    public CommonHorizonPresenter(View holderRootView) {
        Intrinsics.checkNotNullParameter(holderRootView, "holderRootView");
        this.f12695m = holderRootView;
        this.w = Long.MAX_VALUE;
        this.z = true;
        this.D = CommonHorizonConfig.LJJL;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CommonHorizonPresenter_<init>_mHandler");
        this.F = transmitHandler;
        this.N = true;
        this.R = new Runnable() { // from class: X.0t5X
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.f0(0L);
            }
        };
        this.U = new Runnable() { // from class: X.0t6F
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FragmentActivity activity;
                InterfaceC1656550t6I interfaceC1656550t6ILJIILJJIL = PhotosScaleService.INSTANCE.LJIILJJIL();
                Fragment fragment = this.a.c;
                if (fragment != null) {
                    activity = fragment.getActivity();
                } else {
                    activity = null;
                }
                if (interfaceC1656550t6ILJIILJJIL.LIZLLL(activity)) {
                    interfaceC1656550t6ILJIILJJIL.LJII(this.a.c0()).LJIIIZ();
                }
            }
        };
        this.V = new ByteXGenericLifecycleObserver() { // from class: X.0t6N
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_STOP) {
                    onAppBackgrounded();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
            public final void onAppBackgrounded() {
                ALog.i("slides_clip", "SPPresenter ON_STOP pauseLoop");
                if (C1079290e5E.LIZIZ.LIZJ().LJJLIIJ()) {
                    return;
                }
                this.a.a0().pauseLoop();
                this.a.q0();
            }
        };
        this.W = new ByteXGenericLifecycleObserver() { // from class: X.0t6O
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_PAUSE) {
                    onActivityPause();
                } else if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
            public final void onActivityPause() {
                this.a.q0();
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                ICommonHorizonView iCommonHorizonViewA0 = this.a.a0();
                if (iCommonHorizonViewA0 != null) {
                    iCommonHorizonViewA0.onDestroy();
                }
            }
        };
        this.f12693X = new ViewPager.OnPageChangeListener() { // from class: X.0t6X
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                boolean z;
                IFeedSlidesPhotosVM iFeedSlidesPhotosVM = this.a.s;
                if (iFeedSlidesPhotosVM != null) {
                    iFeedSlidesPhotosVM.IH(i, false);
                }
                PhotosScaleService photosScaleService = PhotosScaleService.INSTANCE;
                if (i != 0) {
                    z = true;
                } else {
                    z = false;
                }
                photosScaleService.LJII(z);
                InterfaceC1657860t8P interfaceC1657860t8P = this.a.r;
                if (interfaceC1657860t8P != null) {
                    interfaceC1657860t8P.xt(i);
                }
                if (i != 0) {
                    if (i != 1) {
                        IPinchViewModel iPinchViewModel = this.a.u;
                        if (iPinchViewModel != null) {
                            iPinchViewModel.Tx(true);
                            return;
                        }
                        return;
                    }
                    this.a.getClass();
                    IPinchViewModel iPinchViewModel2 = this.a.u;
                    if (iPinchViewModel2 == null) {
                        return;
                    }
                    iPinchViewModel2.Tx(true);
                    return;
                }
                this.a.getClass();
                IPinchViewModel iPinchViewModel3 = this.a.u;
                if (iPinchViewModel3 == null) {
                    return;
                }
                iPinchViewModel3.Tx(false);
            }

            /* JADX WARN: Removed duplicated region for block: B:38:0x00a3  */
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onPageSelected(int r4) {
                /*
                    r3 = this;
                    com.ss.android.ugc.aweme.slides.presenter.CommonHorizonPresenter r0 = r3.a
                    com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView r0 = r0.a0()
                    com.bytedance.android.horizon.adapter.HorizonPagerAdapter$Holder r0 = r0.getLastSelectedViewHolder()
                    if (r0 == 0) goto La3
                    androidx.lifecycle.ViewModelProvider r1 = new androidx.lifecycle.ViewModelProvider
                    com.bytedance.android.horizon.vm.HorizonVHOwner r0 = r0.getInnerOwner()
                    r1.<init>(r0)
                    java.lang.Class<com.ss.android.ugc.aweme.horizon.viewmodel.HolderAbilityVM> r0 = com.ss.android.ugc.aweme.horizon.viewmodel.HolderAbilityVM.class
                    androidx.lifecycle.ViewModel r1 = r1.get(r0)
                    java.lang.String r0 = "ViewModelProvider(innerOwner).get(VM::class.java)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                    com.ss.android.ugc.aweme.horizon.viewmodel.HolderAbilityVM r1 = (com.ss.android.ugc.aweme.horizon.viewmodel.HolderAbilityVM) r1
                    if (r1 == 0) goto La3
                    android.view.View r2 = r1.Yk1()
                L28:
                    boolean r0 = r2 instanceof com.bytedance.ies.ugc.aweme.photos.ui.scale.assemble.AssembleScaleView
                    if (r0 == 0) goto L58
                    r1 = r2
                    com.bytedance.ies.ugc.aweme.photos.ui.scale.assemble.AssembleScaleView r1 = (com.bytedance.ies.ugc.aweme.photos.ui.scale.assemble.AssembleScaleView) r1
                    boolean r0 = r1.LJIILIIL()
                    if (r0 == 0) goto L58
                    com.ss.android.ugc.aweme.slides.presenter.CommonHorizonPresenter r0 = r3.a
                    com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel r0 = r0.u
                    if (r0 == 0) goto L3e
                    r0.tS(r2)
                L3e:
                    com.ss.android.ugc.aweme.slides.presenter.CommonHorizonPresenter r0 = r3.a
                    com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel r2 = r0.u
                    if (r2 == 0) goto L58
                    int r0 = r1.hashCode()
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                    r0 = 6
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                    kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
                    r2.tF0(r0)
                L58:
                    com.ss.android.ugc.aweme.slides.presenter.CommonHorizonPresenter r0 = r3.a
                    r0.H = r4
                    X.0t8P r1 = r0.r
                    if (r1 == 0) goto L64
                    r0 = 0
                    r1.Xp(r0, r4)
                L64:
                    com.ss.android.ugc.aweme.slides.presenter.CommonHorizonPresenter r0 = r3.a
                    com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM r1 = r0.s
                    if (r1 == 0) goto L6e
                    r0 = 0
                    r1.RV(r4, r0)
                L6e:
                    com.ss.android.ugc.aweme.slides.presenter.CommonHorizonPresenter r0 = r3.a
                    com.ss.android.ugc.aweme.feed.model.VideoItemParams r1 = r0.videoItemParams
                    if (r1 == 0) goto L82
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1.forwardOriginAweme
                    if (r0 == 0) goto L7a
                    r0.photosCurPos = r4
                L7a:
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1.getAweme()
                    if (r0 == 0) goto L82
                    r0.photosCurPos = r4
                L82:
                    com.ss.android.ugc.aweme.slides.presenter.CommonHorizonPresenter r0 = r3.a
                    X.0t56 r0 = r0.f
                    if (r0 == 0) goto L93
                    com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<java.lang.Integer> r1 = r0.z
                    if (r1 == 0) goto L93
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
                    r1.setValue(r0)
                L93:
                    com.ss.android.ugc.aweme.slides.presenter.CommonHorizonPresenter r0 = r3.a
                    r0.n0(r4)
                    com.ss.android.ugc.aweme.slides.presenter.CommonHorizonPresenter r0 = r3.a
                    r0.getClass()
                    com.ss.android.ugc.aweme.slides.presenter.CommonHorizonPresenter r0 = r3.a
                    r0.getClass()
                    return
                La3:
                    r2 = 0
                    goto L28
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1656700t6X.onPageSelected(int):void");
            }
        };
        this.f12694Y = new IProgressCallback() { // from class: X.0t6G
            @Override // com.bytedance.android.horizon.progress.IProgressCallback
            public final void onPlayCompleted(int i) {
                this.a.k0(i);
            }

            @Override // com.bytedance.android.horizon.progress.IProgressCallback
            public final void onProgressChanged(int i, float f, float f2, long j, boolean z, long j2) {
                this.a.m0(i, f2, j, z);
                IFeedSlidesPhotosVM iFeedSlidesPhotosVM = this.a.s;
                if (iFeedSlidesPhotosVM != null) {
                    iFeedSlidesPhotosVM.b81(z, false);
                    iFeedSlidesPhotosVM.yB(z, false);
                }
            }
        };
        this.Z = new C1656820t6j() { // from class: X.0t6i
            @Override // X.C1656820t6j, com.bytedance.android.horizon.progress.IHorizonProgressEnable
            public final Boolean checkNextEnabled() {
                FragmentActivity activity;
                int iHashCode;
                Fragment fragment;
                PhotosScaleService photosScaleService = PhotosScaleService.INSTANCE;
                if (photosScaleService.LJIIIZ()) {
                    return Boolean.FALSE;
                }
                if (FeedPinchService.INSTANCE.getSpeedService().LIZ()) {
                    return Boolean.TRUE;
                }
                VideoItemParams videoItemParams = this.LIZ.videoItemParams;
                if (videoItemParams != null && (fragment = videoItemParams.fragment) != null) {
                    activity = fragment.getActivity();
                } else {
                    activity = null;
                }
                if (activity != null) {
                    iHashCode = activity.hashCode();
                } else {
                    iHashCode = 0;
                }
                if (photosScaleService.LJIIZILJ(iHashCode)) {
                    return Boolean.TRUE;
                }
                if (C1079290e5E.LIZIZ.LIZJ().LJJLI()) {
                    return Boolean.FALSE;
                }
                CommentService.LIZ.getClass();
                boolean zLLJZ = CommentServiceImpl.LLLL().LLJZ(this.LIZ.a);
                if (IPadCommonServiceDelegate.INSTANCE.LJII() || !zLLJZ || photosScaleService.LJIIJ(PhotoScaleScene.COMMENT)) {
                    return null;
                }
                return Boolean.FALSE;
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
            @Override // X.C1656820t6j, com.bytedance.android.horizon.progress.IHorizonProgressEnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean checkRepeatEnabled() {
                /*
                    r3 = this;
                    com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService r0 = com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService.INSTANCE
                    com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService r0 = r0.getFamiliarStoryService()
                    boolean r0 = r0.LJ()
                    r2 = 1
                    if (r0 != 0) goto L21
                    com.bytedance.ies.ugc.aweme.photos.service.PhotosService r0 = com.bytedance.ies.ugc.aweme.photos.service.PhotosService.LIZIZ
                    boolean r0 = r0.LJJLI()
                    if (r0 != 0) goto L21
                    com.ss.android.ugc.aweme.slides.presenter.CommonHorizonPresenter r0 = r3.LIZ
                    X.0t8P r0 = r0.r
                    if (r0 == 0) goto L36
                    boolean r0 = r0.wL()
                    if (r0 != r2) goto L36
                L21:
                    r1 = 1
                L22:
                    com.ss.android.ugc.aweme.slides.presenter.CommonHorizonPresenter r0 = r3.LIZ
                    com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r0.videoItemParams
                    boolean r0 = r0.LJJJLIIL()
                    if (r0 == 0) goto L35
                    if (r1 != 0) goto L35
                    com.ss.android.ugc.aweme.slides.presenter.CommonHorizonPresenter r0 = r3.LIZ
                    boolean r0 = r0.Q
                    if (r0 != 0) goto L35
                    r2 = 0
                L35:
                    return r2
                L36:
                    X.07hW r0 = com.ss.android.ugc.aweme.comment.services.CommentService.LIZ
                    r0.getClass()
                    com.ss.android.ugc.aweme.comment.services.CommentService r1 = com.ss.android.ugc.aweme.comment.CommentServiceImpl.LLLL()
                    com.ss.android.ugc.aweme.slides.presenter.CommonHorizonPresenter r0 = r3.LIZ
                    android.content.Context r0 = r0.a
                    boolean r0 = r1.LLJZ(r0)
                    if (r0 != 0) goto L21
                    com.ss.android.ugc.aweme.slides.presenter.CommonHorizonPresenter r0 = r3.LIZ
                    X.0t8P r1 = r0.r
                    if (r1 == 0) goto L58
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.k
                    int r0 = r1.o90(r0)
                    if (r0 != r2) goto L58
                    goto L21
                L58:
                    r1 = 0
                    goto L22
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1656810t6i.checkRepeatEnabled():boolean");
            }

            @Override // X.C1656820t6j, com.bytedance.android.horizon.progress.IHorizonProgressEnable
            public final boolean checkTaskEnable() {
                FeedItemFragmentVM feedItemFragmentVM;
                QLiveData<Boolean> qLiveData;
                if (C1079290e5E.LIZIZ.LIZJ().LJJLIIJ()) {
                    return true;
                }
                if (this.LIZ.videoItemParams.fragment.getUserVisibleHint() && this.LIZ.videoItemParams.fragment.isResumed()) {
                    CommonHorizonPresenter commonHorizonPresenter = this.LIZ;
                    if (commonHorizonPresenter.f12692O && (feedItemFragmentVM = commonHorizonPresenter.e) != null && (qLiveData = feedItemFragmentVM.b) != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
        };
        this.H0 = new C1656720t6Z(this);
        this.L0 = new MutableLiveData<>();
        this.P0 = new C1656510t6E(this);
        this.V0 = new AObjectS170S0100000_33(this, 382);
        this.b1 = new AObjectS170S0100000_33(this, 383);
        this.g1 = new InterfaceC1660680tCx() { // from class: X.0t6J
            @Override // X.InterfaceC1660680tCx
            public final void LIZ() {
            }

            @Override // X.InterfaceC1660680tCx
            public final void LIZJ() {
            }

            @Override // X.InterfaceC1660680tCx
            public final boolean LIZIZ() {
                IPinchViewModel iPinchViewModel = this.LIZ.u;
                if (iPinchViewModel == null || !iPinchViewModel.Eg1()) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1660680tCx
            public final boolean LIZLLL() {
                IPinchViewModel iPinchViewModel = this.LIZ.u;
                if (iPinchViewModel == null || !iPinchViewModel.Eg1()) {
                    return true;
                }
                return false;
            }
        };
        this.p1 = new SimpleScrollInterceptor() { // from class: X.0t50
            @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.SimpleScrollInterceptor, com.ss.android.ugc.aweme.familiar.feed.api.ui.ScrollInterceptor
            public final boolean forbidScrollHorizontally() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.SimpleScrollInterceptor, com.ss.android.ugc.aweme.familiar.feed.api.ui.ScrollInterceptor, com.bytedance.android.horizon.ui.ScrollInterceptor
            public final boolean notInterceptFromActionDown() {
                this.LIZ.getClass();
                return !(r0 instanceof MemoriesHorizonPresenter);
            }

            @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.SimpleScrollInterceptor, com.ss.android.ugc.aweme.familiar.feed.api.ui.ScrollInterceptor, com.bytedance.android.horizon.ui.ScrollInterceptor
            public final boolean interceptSlideLeft() {
                IPinchViewModel iPinchViewModel = this.LIZ.u;
                if (iPinchViewModel == null || !iPinchViewModel.Eg1() || this.LIZ.videoItemParams.LJJJLIIL()) {
                    return false;
                }
                CommonHorizonPresenter commonHorizonPresenter = this.LIZ;
                if (commonHorizonPresenter.H == commonHorizonPresenter.b0() - 1) {
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.SimpleScrollInterceptor, com.ss.android.ugc.aweme.familiar.feed.api.ui.ScrollInterceptor, com.bytedance.android.horizon.ui.ScrollInterceptor
            public final boolean interceptSlideRight() {
                IPinchViewModel iPinchViewModel = this.LIZ.u;
                if (iPinchViewModel != null && iPinchViewModel.Eg1() && !this.LIZ.videoItemParams.LJJJLIIL() && this.LIZ.H == 0) {
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.SimpleScrollInterceptor, com.ss.android.ugc.aweme.familiar.feed.api.ui.ScrollInterceptor, com.bytedance.android.horizon.ui.ScrollInterceptor
            public final void onInterceptSlideLeft() {
                IPinchViewModel iPinchViewModel;
                IPinchViewModel iPinchViewModel2;
                View pinchOriginView = this.LIZ.a0().getPinchOriginView();
                if ((!(pinchOriginView instanceof AssembleScaleView) || !((AssembleScaleView) pinchOriginView).LJIILIIL()) && (iPinchViewModel = this.LIZ.u) != null && iPinchViewModel.Eg1() && !this.LIZ.videoItemParams.LJJJLIIL() && (iPinchViewModel2 = this.LIZ.u) != null) {
                    iPinchViewModel2.iH0(new C854520XXj(Boolean.TRUE, "slide"));
                }
            }

            @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.SimpleScrollInterceptor, com.ss.android.ugc.aweme.familiar.feed.api.ui.ScrollInterceptor, com.bytedance.android.horizon.ui.ScrollInterceptor
            public final void onInterceptSlideRight() {
                IPinchViewModel iPinchViewModel;
                IPinchViewModel iPinchViewModel2;
                View pinchOriginView = this.LIZ.a0().getPinchOriginView();
                if ((!(pinchOriginView instanceof AssembleScaleView) || !((AssembleScaleView) pinchOriginView).LJIILIIL()) && (iPinchViewModel = this.LIZ.u) != null && iPinchViewModel.Eg1() && !this.LIZ.videoItemParams.LJJJLIIL() && (iPinchViewModel2 = this.LIZ.u) != null) {
                    iPinchViewModel2.iH0(new C854520XXj(Boolean.TRUE, "slide"));
                }
            }
        };
    }

    @Override // X.C818380Vwn
    public final void initView(View rootView) {
        FragmentActivity activity;
        InterfaceC1656750t6c interfaceC1656750t6cLJJJJZI;
        int statusBarHeight;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, com.ss.android.ugc.aweme.R.id.tbe);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(viewGroup, "<set-?>");
        this.S = viewGroup;
        s0(W(this.videoItemParams));
        CommonHorizonParams commonHorizonParams = new CommonHorizonParams();
        Fragment fragment = this.videoItemParams.fragment;
        ViewGroup viewGroup2 = null;
        if (fragment != null) {
            activity = fragment.getActivity();
        } else {
            activity = null;
        }
        commonHorizonParams.LIZIZ = activity;
        commonHorizonParams.setFragment(this.videoItemParams.fragment);
        C1025120cfr c1025120cfr = this.videoItemParams.feedItemFragment;
        commonHorizonParams.LJIJI = c1025120cfr;
        commonHorizonParams.setLifecycleOwner(c1025120cfr);
        commonHorizonParams.LJJIIZ = getQContext();
        commonHorizonParams.setEventType(this.h);
        commonHorizonParams.setConfig(this.D);
        ViewGroup viewGroup3 = this.S;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
            viewGroup3 = null;
        }
        this.n = new CommonHorizonView(viewGroup3, commonHorizonParams);
        this.p = (LongPressLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.f12695m, com.ss.android.ugc.aweme.R.id.p23);
        ViewGroup viewGroup4 = this.S;
        if (viewGroup4 != null) {
            viewGroup2 = viewGroup4;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("container");
        }
        if (Z() && (interfaceC1656750t6cLJJJJZI = PhotosService.LIZIZ.LJJJJZI(viewGroup2)) != null) {
            this.y = interfaceC1656750t6cLJJJJZI;
            View container = interfaceC1656750t6cLJJJJZI.getContainer();
            if (container != null) {
                if (C14HE.LJIIJJI() != 0) {
                    statusBarHeight = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 56, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                } else {
                    statusBarHeight = UIUtils.getStatusBarHeight(container.getContext()) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 56, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                C1214150hak.LJIIIIZZ(container, statusBarHeight);
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onSlidesPhotoSelectedEvent(C1656760t6d event) {
        String aid;
        String aid2;
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSlidesPhotoSelectedEvent  event.position:");
        sb.append(event.LIZJ);
        sb.append(" event.aid：");
        sb.append(event.LIZIZ);
        sb.append("  mAweme?.aid:");
        Aweme aweme = this.j;
        String aid3 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(" event.eventType:");
        sb.append(event.LIZ);
        sb.append(" mEventType:");
        sb.append(this.h);
        StringBuilderCache.release(sb);
        String str = event.LIZIZ;
        Aweme aweme2 = this.j;
        if (aweme2 != null) {
            aid2 = aweme2.getAid();
        } else {
            aid2 = null;
        }
        if (TextUtils.equals(str, aid2) && TextUtils.equals(event.LIZ, this.h)) {
            boolean z = event.LIZLLL;
            this.o = z;
            if ((z && !event.LJI) || event.LJ) {
                a0().onDragByUser();
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SPPresenter onSlidesPhotoSelectedEvent position:");
            sb2.append(event.LIZJ);
            sb2.append(' ');
            Aweme aweme3 = this.j;
            if (aweme3 != null) {
                aid3 = aweme3.getAid();
            }
            sb2.append(aid3);
            ALog.i("slides_clip", StringBuilderCache.release(sb2));
            a0().setCurrentPosition(event.LIZJ, false, 0L, event.LIZLLL, false);
        }
    }

    @Override // X.C818380Vwn
    public void bind(VideoItemParams videoItemParams) {
        QLiveData<ICommonHorizonView> qLiveData;
        Lifecycle lifecycle;
        if (videoItemParams == null) {
            return;
        }
        a0().setGestureListener(this);
        a0().setTouchInterceptor(this);
        a0().addOnPageChangeListener(this.f12693X);
        a0().addProgressCallback(this.f12694Y);
        a0().setIHorizonProgressEnable(this.Z);
        a0().setPinchCallback(this.H0);
        a0().setPlayerContext(this.P0);
        a0().setOnSwipeListener(this.g1);
        a0().setScrollInterceptor(this.p1);
        Fragment fragment = videoItemParams.fragment;
        if (fragment != null && fragment.getActivity() != null) {
            if (this.r == null) {
                this.r = FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIIL(fragment, fragment, this.h);
            }
            if (this.v == null) {
                this.v = (QPlayVM) ViewModelProviders.of(fragment).get(QPlayVM.class);
            }
        }
        s0(W(videoItemParams));
        a0().setConfig(this.D);
        Set<String> set = C1666140tLl.LIZ;
        if (C1666140tLl.LIZJ(this.j)) {
            C1656590t6M.LIZ = a0();
        }
        ProcessLifecycleOwner.Companion.get().getLifecycle().addObserver(this.V);
        LifecycleOwner lifeCycleOwner = this.P0.getLifeCycleOwner();
        if (lifeCycleOwner != null && (lifecycle = lifeCycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(this.W);
        }
        if (this.e == null) {
            QContext qContext = getQContext();
            C1025120cfr feedItemFragment = videoItemParams.feedItemFragment;
            Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
            this.f = (C1655810t56) qContext.vmOfFragment(C1655810t56.class, feedItemFragment);
        }
        InterfaceC1656750t6c interfaceC1656750t6c = this.y;
        if (interfaceC1656750t6c != null) {
            interfaceC1656750t6c.LJLIL(a0(), this.j, new AnonymousClass2(this));
        }
        if (this.f == null) {
            QContext qContext2 = getQContext();
            C1025120cfr feedItemFragment2 = videoItemParams.feedItemFragment;
            Intrinsics.checkNotNullExpressionValue(feedItemFragment2, "feedItemFragment");
            this.f = (C1655810t56) qContext2.vmOfFragment(C1655810t56.class, feedItemFragment2);
        }
        C1655810t56 c1655810t56 = this.f;
        if (c1655810t56 != null && (qLiveData = c1655810t56.K) != null) {
            qLiveData.setValue(a0());
        }
        C1655810t56 c1655810t562 = this.f;
        if (c1655810t562 != null) {
            c1655810t562.H = new ALambdaS864S0100000_33(this, 991);
        }
        C1655810t56 c1655810t563 = this.f;
        if (c1655810t563 != null) {
            c1655810t563.f3555O = new ALambdaS864S0100000_33(this, 992);
        }
        if (this.s == null) {
            this.s = PhotosService.LIZIZ.getFeedSlidesPhotosVM(videoItemParams.feedItemFragment);
        }
        IFeedSlidesPhotosVM iFeedSlidesPhotosVM = this.s;
        if (iFeedSlidesPhotosVM != null) {
            iFeedSlidesPhotosVM.N60(new ALambdaS864S0100000_33(this, 993));
        }
        IFeedSlidesPhotosVM iFeedSlidesPhotosVM2 = this.s;
        if (iFeedSlidesPhotosVM2 != null) {
            iFeedSlidesPhotosVM2.h30(new ALambdaS864S0100000_33(this, 994));
        }
    }

    @Override // X.C818380Vwn, X.C818150VwQ
    public void observeVM(Fragment fragment) {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        Fragment fragment2;
        C1680020ti9 c1680020ti9;
        FragmentActivity fragmentActivityTryAsFragmentActivity;
        FragmentActivity fragmentActivityTryAsFragmentActivity2;
        QLiveData<Integer> qLiveData;
        QLiveData<Boolean> qLiveData2;
        QLiveData<Boolean> qLiveData3;
        QLiveData<Boolean> qLiveData4;
        QLiveData<Aweme> qLiveData5;
        QLiveData<Pair<Integer, Integer>> qLiveData6;
        MutableLiveData<Boolean> mutableLiveData;
        QLiveData<Boolean> qLiveData7;
        QLiveData<Integer> qLiveData8;
        QLiveData<C1690660tzJ> qLiveData9;
        QLiveData<C1690660tzJ> qLiveData10;
        QLiveData<C1690660tzJ> qLiveData11;
        QLiveData<Integer> qLiveData12;
        QLiveData<String> qLiveData13;
        QLiveData<String> qLiveData14;
        QLiveData<Integer> qLiveData15;
        QLiveData<Integer> qLiveData16;
        QLiveData<String> qLiveData17;
        QLiveData<Boolean> qLiveData18;
        C1657820t8L c1657820t8LDO;
        C1657820t8L c1657820t8LGQ0;
        C1657820t8L c1657820t8LD31;
        C1657820t8L c1657820t8LGJ;
        C1657820t8L c1657820t8LDF0;
        C1657820t8L c1657820t8LLp0;
        C1657820t8L c1657820t8LHf0;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        IFeedSlidesPhotosVM feedSlidesPhotosVM = PhotosService.LIZIZ.getFeedSlidesPhotosVM(fragment);
        this.s = feedSlidesPhotosVM;
        if (feedSlidesPhotosVM != null && (c1657820t8LHf0 = feedSlidesPhotosVM.Hf0()) != null) {
            c1657820t8LHf0.LIZJ(fragment, new C2282108q8(new ALambdaS888S0100000_4(this, 701)));
        }
        IFeedSlidesPhotosVM iFeedSlidesPhotosVM = this.s;
        if (iFeedSlidesPhotosVM != null) {
            iFeedSlidesPhotosVM.Fe1(new InterfaceC1657260t7R() { // from class: X.0t6H
                @Override // X.InterfaceC1657260t7R
                public final void LIZ() {
                    String aid;
                    CommonHorizonPresenter commonHorizonPresenter = this.LIZ;
                    IFeedSlidesPhotosVM iFeedSlidesPhotosVM2 = commonHorizonPresenter.s;
                    if (iFeedSlidesPhotosVM2 != null) {
                        Aweme aweme = commonHorizonPresenter.j;
                        if (aweme != null) {
                            aid = aweme.getAid();
                        } else {
                            aid = null;
                        }
                        iFeedSlidesPhotosVM2.xz0(aid, false);
                    }
                }
            });
        }
        IFeedSlidesPhotosVM iFeedSlidesPhotosVM2 = this.s;
        if (iFeedSlidesPhotosVM2 != null) {
            iFeedSlidesPhotosVM2.setHolderRootView(this.f12695m);
        }
        IFeedSlidesPhotosVM iFeedSlidesPhotosVM3 = this.s;
        if (iFeedSlidesPhotosVM3 != null) {
            iFeedSlidesPhotosVM3.GC0(this.D.LJIIIIZZ, false);
        }
        IFeedSlidesPhotosVM iFeedSlidesPhotosVM4 = this.s;
        if (iFeedSlidesPhotosVM4 != null && (c1657820t8LLp0 = iFeedSlidesPhotosVM4.lp0()) != null) {
            c1657820t8LLp0.LIZJ(fragment, new AObjectS170S0100000_33(this, 404));
        }
        IFeedSlidesPhotosVM iFeedSlidesPhotosVM5 = this.s;
        if (iFeedSlidesPhotosVM5 != null) {
            iFeedSlidesPhotosVM5.N60(new ALambdaS864S0100000_33(this, 997));
        }
        IFeedSlidesPhotosVM iFeedSlidesPhotosVM6 = this.s;
        if (iFeedSlidesPhotosVM6 != null && (c1657820t8LDF0 = iFeedSlidesPhotosVM6.DF0()) != null) {
            c1657820t8LDF0.LIZ(fragment, new C2282108q8(new ALambdaS917S0100000_33(this, 607)), false, AFLambdaS377S0000000_19.get$arr$(33));
        }
        IFeedSlidesPhotosVM iFeedSlidesPhotosVM7 = this.s;
        if (iFeedSlidesPhotosVM7 != null) {
            iFeedSlidesPhotosVM7.h30(new ALambdaS864S0100000_33(this, 998));
        }
        IFeedSlidesPhotosVM iFeedSlidesPhotosVM8 = this.s;
        if (iFeedSlidesPhotosVM8 != null && (c1657820t8LGJ = iFeedSlidesPhotosVM8.GJ()) != null) {
            c1657820t8LGJ.LIZJ(fragment, new AObjectS170S0100000_33(this, 405));
        }
        IFeedSlidesPhotosVM iFeedSlidesPhotosVM9 = this.s;
        if (iFeedSlidesPhotosVM9 != null && (c1657820t8LD31 = iFeedSlidesPhotosVM9.D31()) != null) {
            c1657820t8LD31.LIZJ(fragment, new AObjectS170S0100000_33(this, 406));
        }
        IFeedSlidesPhotosVM iFeedSlidesPhotosVM10 = this.s;
        if (iFeedSlidesPhotosVM10 != null) {
            iFeedSlidesPhotosVM10.k21(a0(), false);
        }
        IFeedSlidesPhotosVM iFeedSlidesPhotosVM11 = this.s;
        if (iFeedSlidesPhotosVM11 != null && (c1657820t8LGQ0 = iFeedSlidesPhotosVM11.gQ0()) != null) {
            c1657820t8LGQ0.LIZJ(fragment, new C2282108q8(new ALambdaS917S0100000_33(this, 608)));
        }
        IFeedSlidesPhotosVM iFeedSlidesPhotosVM12 = this.s;
        if (iFeedSlidesPhotosVM12 != null && (c1657820t8LDO = iFeedSlidesPhotosVM12.dO()) != null) {
            c1657820t8LDO.LIZJ(fragment, new C2282108q8(new ALambdaS917S0100000_33(this, 606)));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SSP observeVM VH-");
        IFeedViewHolder currentViewHolderP = this.videoItemParams.mFeedContext.getCurrentViewHolderP();
        if (currentViewHolderP != null) {
            iHashCode = currentViewHolderP.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        sb.append(" mFeedItemViewModel:");
        FeedItemFragmentVM feedItemFragmentVM = this.e;
        if (feedItemFragmentVM != null) {
            iHashCode2 = feedItemFragmentVM.hashCode();
        } else {
            iHashCode2 = 0;
        }
        sb.append(iHashCode2);
        sb.append(" fragment-");
        sb.append(fragment.hashCode());
        sb.append(" is ");
        sb.append(fragment);
        StringBuilderCache.release(sb);
        FeedItemFragmentVM feedItemFragmentVM2 = this.e;
        if (feedItemFragmentVM2 != null && (qLiveData18 = feedItemFragmentVM2.b) != null) {
            qLiveData18.observe(fragment, new AObjectS170S0100000_33(this, 396));
        }
        FeedItemFragmentVM feedItemFragmentVM3 = this.e;
        if (feedItemFragmentVM3 != null && (qLiveData17 = feedItemFragmentVM3.k) != null) {
            qLiveData17.observe(fragment, new AObjectS170S0100000_33(this, 397));
        }
        FeedItemFragmentVM feedItemFragmentVM4 = this.e;
        if (feedItemFragmentVM4 != null && (qLiveData16 = feedItemFragmentVM4.f) != null) {
            qLiveData16.observe(fragment, this.V0);
        }
        FeedItemFragmentVM feedItemFragmentVM5 = this.e;
        if (feedItemFragmentVM5 != null && (qLiveData15 = feedItemFragmentVM5.e) != null) {
            qLiveData15.observe(fragment, new AObjectS170S0100000_33(this, 398));
        }
        FeedItemFragmentVM feedItemFragmentVM6 = this.e;
        if (feedItemFragmentVM6 != null && (qLiveData14 = feedItemFragmentVM6.i) != null) {
            qLiveData14.observe(fragment, this.b1);
        }
        FeedItemFragmentVM feedItemFragmentVM7 = this.e;
        if (feedItemFragmentVM7 != null && (qLiveData13 = feedItemFragmentVM7.h) != null) {
            qLiveData13.observe(fragment, new AObjectS170S0100000_33(this, 399));
        }
        FeedItemFragmentVM feedItemFragmentVM8 = this.e;
        if (feedItemFragmentVM8 != null && (qLiveData12 = feedItemFragmentVM8.A) != null) {
            qLiveData12.observe(fragment, new AObjectS170S0100000_33(this, 400));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("SPP observe mFeedItemViewModel?.onHandleResumeP-");
        FeedItemFragmentVM feedItemFragmentVM9 = this.e;
        C1025120cfr c1025120cfr = null;
        if (feedItemFragmentVM9 != null && (qLiveData11 = feedItemFragmentVM9.K4) != null) {
            iHashCode3 = qLiveData11.hashCode();
        } else {
            iHashCode3 = 0;
        }
        sb2.append(iHashCode3);
        StringBuilderCache.release(sb2);
        FeedItemFragmentVM feedItemFragmentVM10 = this.e;
        if (feedItemFragmentVM10 != null && (qLiveData10 = feedItemFragmentVM10.K4) != null) {
            qLiveData10.observe(fragment, new AObjectS170S0100000_33(this, 401));
        }
        FeedItemFragmentVM feedItemFragmentVM11 = this.e;
        if (feedItemFragmentVM11 != null && (qLiveData9 = feedItemFragmentVM11.L4) != null) {
            qLiveData9.observe(fragment, new AObjectS170S0100000_33(this, 402));
        }
        FeedItemFragmentVM feedItemFragmentVM12 = this.e;
        if (feedItemFragmentVM12 != null && (qLiveData8 = feedItemFragmentVM12.B5) != null) {
            qLiveData8.observe(fragment, new AObserverS256S0100000_26(this, 102));
        }
        FeedItemFragmentVM feedItemFragmentVM13 = this.e;
        if (feedItemFragmentVM13 != null && (qLiveData7 = feedItemFragmentVM13.Y5) != null) {
            qLiveData7.observe(fragment, new AObjectS170S0100000_33(this, 403));
        }
        C1653950t26 c1653950t26 = C1653940t25.LIZ;
        if (c1653950t26.LIZJ() && c1653950t26.LJI()) {
            FeedItemFragmentVM feedItemFragmentVM14 = this.e;
            if (feedItemFragmentVM14 != null && (mutableLiveData = feedItemFragmentVM14.Q5) != null) {
                mutableLiveData.observe(fragment, new AObjectS170S0100000_33(this, 390));
            }
            FeedItemFragmentVM feedItemFragmentVM15 = this.e;
            if (feedItemFragmentVM15 != null && (qLiveData6 = feedItemFragmentVM15.N5) != null) {
                qLiveData6.observe(fragment, new AObjectS170S0100000_33(this, 392));
            }
        }
        FeedItemFragmentVM feedItemFragmentVM16 = this.e;
        if (feedItemFragmentVM16 != null && (qLiveData5 = feedItemFragmentVM16.k6) != null) {
            qLiveData5.observe(fragment, new AObjectS80S0200000_24(this, fragment, 16));
        }
        if (ViewLeakFixV3.LIZ()) {
            fragment2 = fragment;
        } else {
            fragment2 = this.videoItemParams.fragment;
        }
        CleanModeExecutor.INSTANCE.observeHolderClean(fragment2, this.videoItemParams.getEventType(), new AObjectS170S0100000_33(this, 391));
        FeedItemFragmentVM feedItemFragmentVM17 = this.e;
        if (feedItemFragmentVM17 != null && (qLiveData4 = feedItemFragmentVM17.F) != null) {
            qLiveData4.observe(fragment, new AObserverS263S0100000_33(this, 167));
        }
        FeedItemFragmentVM feedItemFragmentVM18 = this.e;
        if (feedItemFragmentVM18 != null && (qLiveData3 = feedItemFragmentVM18.b6) != null) {
            qLiveData3.observe(fragment, new AObserverS263S0100000_33(this, 168));
        }
        C1655810t56 c1655810t56 = this.f;
        if (c1655810t56 != null && (qLiveData2 = c1655810t56.f3556m) != null) {
            qLiveData2.observe(fragment, new AObjectS87S0200000_33(this, fragment, 30));
        }
        C1655810t56 c1655810t562 = this.f;
        if (c1655810t562 != null) {
            c1655810t562.D = new ALambdaS857S0100000_26(this, 1167);
        }
        C1655810t56 c1655810t563 = this.f;
        if (c1655810t563 != null) {
            c1655810t563.H = new ALambdaS864S0100000_33(this, 995);
        }
        C1655810t56 c1655810t564 = this.f;
        if (c1655810t564 != null) {
            c1655810t564.f3555O = new ALambdaS864S0100000_33(this, 996);
        }
        C1655810t56 c1655810t565 = this.f;
        if (c1655810t565 != null && (qLiveData = c1655810t565.z) != null) {
            qLiveData.setValue(Integer.valueOf(this.H));
        }
        InterfaceC1657860t8P interfaceC1657860t8P = this.r;
        if (interfaceC1657860t8P != null) {
            interfaceC1657860t8P.Er0(fragment, new AObjectS170S0100000_33(this, 388));
        }
        InterfaceC1657860t8P interfaceC1657860t8P2 = this.r;
        if (interfaceC1657860t8P2 != null) {
            interfaceC1657860t8P2.Pt(fragment, new AObjectS170S0100000_33(this, 389));
        }
        InterfaceC1657860t8P interfaceC1657860t8P3 = this.r;
        if (interfaceC1657860t8P3 != null) {
            interfaceC1657860t8P3.l81(fragment, new AObjectS144S0100000_4(this, 261));
        }
        Context context = this.a;
        if (context != null && (fragmentActivityTryAsFragmentActivity2 = ObjectExtKt.tryAsFragmentActivity(context)) != null) {
            FeedPinchService.INSTANCE.getSpeedService().LIZIZ(fragmentActivityTryAsFragmentActivity2, this.h, fragment, new AObjectS170S0100000_33(this, 387));
        }
        this.videoItemParams.mFeedContext.feedPlayerContext().observer(fragment, new FeedPlayContextObserver() { // from class: X.0mNI
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
            public final long getFeedPlayerContextFlags() {
                return FeedPlayContextObserver.I0 | FeedPlayContextObserver.FLAG_Playing;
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
            public final void a4(FeedPlayStopParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void yD(FeedResumePlayParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void cI(FeedPlayFailedParam param) {
                CommonHorizonPresenter commonHorizonPresenter;
                IFeedSlidesPhotosVM iFeedSlidesPhotosVM13;
                String aid;
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onPlayFailed(this, param);
                if (this.a.Y(param.getId()) && (iFeedSlidesPhotosVM13 = (commonHorizonPresenter = this.a).s) != null) {
                    Aweme aweme = commonHorizonPresenter.j;
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    iFeedSlidesPhotosVM13.sj1(new Pair<>(aid, Boolean.FALSE));
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void eN(FeedPlayingParam param) {
                CommonHorizonPresenter commonHorizonPresenter;
                IFeedSlidesPhotosVM iFeedSlidesPhotosVM13;
                String aid;
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onPlaying(this, param);
                if (this.a.Y(param.getId()) && (iFeedSlidesPhotosVM13 = (commonHorizonPresenter = this.a).s) != null) {
                    Aweme aweme = commonHorizonPresenter.j;
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    iFeedSlidesPhotosVM13.sj1(new Pair<>(aid, Boolean.TRUE));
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
        Aweme aweme = this.j;
        if (aweme != null) {
            aweme.photosCurPos = this.H;
        }
        FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null) {
            c1025120cfr = videoItemParams.feedItemFragment;
        }
        InterfaceC1658360t9D pinchItemViewModel = feedPinchService.getPinchItemViewModel(c1025120cfr);
        this.f12696t = pinchItemViewModel;
        if (pinchItemViewModel != null) {
            pinchItemViewModel.D91(a0().getCurrentPosition());
        }
        Context context2 = this.a;
        if (context2 != null && (fragmentActivityTryAsFragmentActivity = ObjectExtKt.tryAsFragmentActivity(context2)) != null) {
            this.u = feedPinchService.getPinchViewModel(fragmentActivityTryAsFragmentActivity, this.h);
        }
        IPinchViewModel iPinchViewModel = this.u;
        if (iPinchViewModel != null) {
            iPinchViewModel.ta0(fragment, new AObjectS170S0100000_33(this, 407));
        }
        IPinchViewModel iPinchViewModel2 = this.u;
        if (iPinchViewModel2 != null) {
            iPinchViewModel2.V30(fragment, new AObjectS170S0100000_33(this, 408));
        }
        AObjectS170S0100000_33 aObjectS170S0100000_33 = new AObjectS170S0100000_33(this, 409);
        QPlayVM qPlayVM = this.v;
        if (qPlayVM != null && (c1680020ti9 = qPlayVM.h) != null) {
            c1680020ti9.observe(fragment, aObjectS170S0100000_33);
        }
    }
}
