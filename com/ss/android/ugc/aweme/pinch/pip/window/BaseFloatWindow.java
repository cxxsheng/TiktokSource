package com.ss.android.ugc.aweme.pinch.pip.window;

import X.C1049903ws;
import X.C1655700t4v;
import X.C1656820t6j;
import X.C1659760tBT;
import X.C1664540tJB;
import X.C1664840tJf;
import X.C1665990tLW;
import X.C1667900tOb;
import X.C1667910tOc;
import X.C1667930tOe;
import X.C1668020tOn;
import X.C1ISK;
import X.C21629519e6;
import X.C2226908hE;
import X.C2227308hI;
import X.C2319041FjH;
import X.C871930Y2i;
import X.HandlerC2235308ia;
import X.InterfaceC1122530fCy;
import X.InterfaceC1657860t8P;
import X.InterfaceC1667990tOk;
import X.InterfaceC1668010tOm;
import X.InterpolatorC836940Wld;
import X.RunnableC1667940tOf;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.view.Surface;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.horizon.base.IPlayController;
import com.bytedance.android.horizon.base.model.HorizonScaleType;
import com.bytedance.android.horizon.progress.IProgressCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgPIPPlayOptConfig;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.feed.api.model.PlayMobType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.play.QPlayVM;
import com.ss.android.ugc.aweme.feed.service.VideoSpeedService;
import com.ss.android.ugc.aweme.floatwindow.FloatWinMgr;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.horizon.CommonHorizonView;
import com.ss.android.ugc.aweme.horizon.api.IPlayerContext;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonConfig;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonModel;
import com.ss.android.ugc.aweme.horizon.model.HorizonEnterFrom;
import com.ss.android.ugc.aweme.horizon.model.MusicProgressParams;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.metrics.VideoPlayPauseEvent;
import com.ss.android.ugc.aweme.pinch.pip.window.BaseFloatWindow;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.ss.ugc.aweme.NowPostInfo;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public abstract class BaseFloatWindow implements LifecycleOwner {
    public static final /* synthetic */ int E = 0;
    public final C1668020tOn A;
    public final C1664840tJf B;
    public final MutableLiveData<MusicProgressParams> C;
    public String D;
    public final FragmentActivity a;
    public final Fragment b;
    public final FeedFloatWindowConfig c;
    public Aweme d;
    public final HandlerC2235308ia e;
    public final QPlayVM f;
    public final LifecycleRegistry g;
    public FloatWinMgr h;
    public boolean i;
    public boolean j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11573m;
    public WeakReference<View> n;
    public WeakReference<Surface> o;
    public WeakReference<SmartImageView> p;
    public WeakReference<View> q;
    public CommonHorizonView r;
    public C1049903ws s;

    /* renamed from: t, reason: collision with root package name */
    public float f11574t;
    public boolean u;
    public final C1667900tOb v;
    public final C1667910tOc w;
    public final C1667930tOe x;
    public ValueAnimator y;
    public Integer z;

    public abstract void LJII();

    public abstract View LJIILIIL(Context context);

    public abstract void LJIILL(boolean z);

    public abstract void LJIILLIIL(boolean z);

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.g;
    }

    public final boolean LJIIIIZZ() {
        FloatWinMgr floatWinMgr = this.h;
        if (floatWinMgr == null || !floatWinMgr.LJ()) {
            return false;
        }
        return true;
    }

    public final boolean LJIIIZ() {
        List<Aweme> listLJI = LJI();
        if (listLJI == null || listLJI.size() <= 1) {
            return false;
        }
        return true;
    }

    public final boolean LJIIJJI() {
        FloatWinMgr floatWinMgr = this.h;
        if (floatWinMgr != null) {
            return floatWinMgr.LJ();
        }
        return false;
    }

    public final boolean LJIIL() {
        InterfaceC1668010tOm floatWindowContext = this.c.getFloatWindowContext();
        if (floatWindowContext != null) {
            return floatWindowContext.LIZLLL();
        }
        return false;
    }

    public final boolean LJIIJ() {
        IPlayerManager playerManager = this.c.getPlayerManager();
        if (playerManager == null || !playerManager.isPlaying()) {
            return false;
        }
        return true;
    }

    public final void LJIJJ() {
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2 = this.y;
        if (valueAnimator2 != null && valueAnimator2.isRunning() && (valueAnimator = this.y) != null) {
            valueAnimator.cancel();
        }
    }

    public final void LIZLLL() {
        View view;
        InterfaceC1667990tOk floatWindowCallback = this.c.getFloatWindowCallback();
        if (floatWindowCallback != null) {
            floatWindowCallback.LIZJ();
        }
        LJIJJ();
        QmiHandler.removeMessages2(this.e, 10);
        sendEmptyMessageDelayed(10, PageSessionHandleDelay.DEFAULT);
        WeakReference<View> weakReference = this.q;
        if (weakReference != null && (view = weakReference.get()) != null) {
            view.setAlpha(1.0f);
        }
    }

    public final List<Aweme> LJI() {
        if (LJIIL()) {
            InterfaceC1657860t8P storyFeedViewModel = this.c.getStoryFeedViewModel();
            if (storyFeedViewModel != null) {
                return storyFeedViewModel.MG(storyFeedViewModel.Y01(this.d.getStoryWrappedAwemeId()));
            }
            return null;
        }
        return CollectionsKt__CollectionsKt.mutableListOf(this.d);
    }

    public final CommonHorizonConfig.Builder LJFF() {
        CommonHorizonConfig.Builder builder = new CommonHorizonConfig.Builder();
        builder.enterFrom(HorizonEnterFrom.PIP);
        builder.videoInitialStartTimeMs(this.c.getVideoInitialStartTimeMs());
        builder.musicBeatsDriveState(this.c.getMusicBeatsDriveState());
        builder.autoPlay(true);
        builder.observeForever(true);
        builder.dragEnabled(false);
        builder.scaleType(HorizonScaleType.FIT_CENTER);
        builder.scrollAnimationDuration(700L);
        builder.clipPlayDuration(2000L);
        builder.progressInterval(500L);
        builder.showStickerTag(false);
        builder.pinchEnabled(false);
        builder.pageType(Integer.valueOf(this.c.getPageType()));
        builder.playMobType(PlayMobType.ACTIVE);
        builder.useMusicBeatsDriver(PhotosService.LIZIZ.LJJJ().isSlides(this.d));
        return builder;
    }

    public final void LJIILJJIL() {
        View view;
        CommonHorizonView commonHorizonView = this.r;
        if (commonHorizonView != null) {
            commonHorizonView.stopLoop();
        }
        CommonHorizonView commonHorizonView2 = this.r;
        if (commonHorizonView2 != null) {
            commonHorizonView2.removeProgressCallback(this.v);
        }
        CommonHorizonView commonHorizonView3 = this.r;
        if (commonHorizonView3 != null) {
            commonHorizonView3.unbind();
        }
        CommonHorizonView commonHorizonView4 = this.r;
        if (commonHorizonView4 != null) {
            commonHorizonView4.onDestroy();
        }
        this.r = null;
        this.s = null;
        this.f11574t = 0.0f;
        WeakReference<View> weakReference = this.n;
        if (weakReference != null && (view = weakReference.get()) != null) {
            view.setVisibility(8);
        }
        CommonHorizonView commonHorizonView5 = this.r;
        if (commonHorizonView5 != null) {
            commonHorizonView5.onDestroy();
        }
        QmiHandler.removeMessages2(this.e, 30);
        this.j = false;
        this.z = null;
        EventBusWrapper.unregister(this);
    }

    public final void LJIJ() {
        final View view;
        WeakReference<View> weakReference = this.q;
        if (weakReference != null && (view = weakReference.get()) != null) {
            LJIJJ();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat.setDuration(320L);
            valueAnimatorOfFloat.setInterpolator(new InterpolatorC836940Wld(4));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.04XK
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    view.setVisibility(0);
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation, boolean z) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    view.setVisibility(8);
                }
            });
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(view, 211));
            valueAnimatorOfFloat.start();
            this.y = valueAnimatorOfFloat;
        }
    }

    public final void LJIJI() {
        WeakReference<SmartImageView> weakReference;
        SmartImageView smartImageView;
        Aweme awemeLIZ;
        ImageUrlStruct imageUrlStruct;
        C2226908hE c2226908hE;
        UrlModel urlModel;
        Aweme awemeLIZ2;
        Video video;
        if (LJIIL() && (weakReference = this.p) != null && (smartImageView = weakReference.get()) != null) {
            C1665990tLW.LIZIZ(smartImageView, AppContextManager.INSTANCE.getApplicationContext());
            smartImageView.setTranslationY(((Number) this.l.getValue()).intValue());
            InterfaceC1668010tOm floatWindowContext = this.c.getFloatWindowContext();
            UrlModel originCover = null;
            if (floatWindowContext != null && (awemeLIZ = floatWindowContext.LIZ()) != null) {
                if (!C21629519e6.LJJJIL(awemeLIZ) && !C21629519e6.LJIL(awemeLIZ)) {
                    InterfaceC1668010tOm floatWindowContext2 = this.c.getFloatWindowContext();
                    if (floatWindowContext2 != null && (awemeLIZ2 = floatWindowContext2.LIZ()) != null && (video = awemeLIZ2.getVideo()) != null) {
                        originCover = video.getOriginCover();
                    }
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(originCover));
                    lightenImageRequestBuilderLoad.into(smartImageView);
                    lightenImageRequestBuilderLoad.display();
                    return;
                }
                if (C2319041FjH.LIZIZ.LJIILL(null, awemeLIZ) && C1ISK.LIZIZ.LJIILJJIL(this.d)) {
                    NowPostInfo nowPostInfo = awemeLIZ.nowPostInfo;
                    if (nowPostInfo != null && (urlModel = nowPostInfo.backImage) != null) {
                        c2226908hE = new C2226908hE(urlModel.getUri(), urlModel.getUrlList());
                    } else {
                        return;
                    }
                } else {
                    List<ImageUrlStruct> list = awemeLIZ.images;
                    if (list != null && (imageUrlStruct = list.get(0)) != null) {
                        c2226908hE = new C2226908hE(imageUrlStruct.uri, imageUrlStruct.urlList);
                    } else {
                        return;
                    }
                }
                Lighten.load(c2226908hE).loadBitmap(new DummyImageLoadListener() { // from class: X.0tOi
                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onCompleted(Bitmap bitmap) {
                        if (bitmap != null) {
                            this.a.getClass();
                        }
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onFailed(Throwable th) {
                        ALog.e("FeedFloatWindow", " onPreloadBitmap", th);
                    }
                });
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJLI() {
        /*
            r5 = this;
            boolean r0 = r5.LJIIIIZZ()
            if (r0 == 0) goto L7
            return
        L7:
            r2 = 1
            r5.i = r2
            androidx.lifecycle.LifecycleRegistry r1 = r5.g
            androidx.lifecycle.Lifecycle$Event r0 = androidx.lifecycle.Lifecycle.Event.ON_CREATE
            r1.handleLifecycleEvent(r0)
            X.08Tr r3 = new X.08Tr
            r3.<init>()
            r3.LJIIJJI = r2
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.d
            kotlin.Pair r0 = r5.LIZIZ(r0)
            kotlin.Triple r4 = new kotlin.Triple
            java.lang.Object r2 = r0.getFirst()
            java.lang.Object r1 = r0.getSecond()
            r0 = 0
            r4.<init>(r2, r1, r0)
            r3.LJI = r4
            kotlin.jvm.internal.ALambdaS864S0100000_33 r1 = new kotlin.jvm.internal.ALambdaS864S0100000_33
            r0 = 881(0x371, float:1.235E-42)
            r1.<init>(r5, r0)
            r3.LIZ = r1
            kotlin.jvm.internal.ALambdaS917S0100000_33 r1 = new kotlin.jvm.internal.ALambdaS917S0100000_33
            r0 = 539(0x21b, float:7.55E-43)
            r1.<init>(r5, r0)
            r3.LJIILIIL = r1
            Y.ACListenerS42S0100000_4 r2 = new Y.ACListenerS42S0100000_4
            r1 = r5
            com.ss.android.ugc.aweme.pinch.pip.window.FloatWindow r1 = (com.ss.android.ugc.aweme.pinch.pip.window.FloatWindow) r1
            r0 = 452(0x1c4, float:6.33E-43)
            r2.<init>(r1, r0)
            r3.LIZLLL = r2
            kotlin.jvm.internal.ALambdaS864S0100000_33 r1 = new kotlin.jvm.internal.ALambdaS864S0100000_33
            r0 = 882(0x372, float:1.236E-42)
            r1.<init>(r5, r0)
            r3.LIZIZ = r1
            kotlin.jvm.internal.ALambdaS917S0100000_33 r1 = new kotlin.jvm.internal.ALambdaS917S0100000_33
            r0 = 540(0x21c, float:7.57E-43)
            r1.<init>(r5, r0)
            r3.LIZJ = r1
            com.ss.android.ugc.aweme.floatwindow.FloatWinMgr r0 = new com.ss.android.ugc.aweme.floatwindow.FloatWinMgr
            r0.<init>(r3)
            r5.h = r0
            kotlin.Pair r2 = r0.LJIIIIZZ()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "tryShowFloatWindow result = "
            r1.append(r0)
            java.lang.Object r0 = r2.getFirst()
            r1.append(r0)
            java.lang.String r0 = ", by "
            r1.append(r0)
            java.lang.Object r0 = r2.getSecond()
            r1.append(r0)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r1 = 6
            java.lang.String r0 = "BaseFloatWindow"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r1, r0, r2)
            com.ss.android.ugc.aweme.floatwindow.FloatWinMgr r3 = r5.h
            if (r3 == 0) goto Lb8
            X.1Dq3 r1 = X.C2272281Dq3.LIZIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.d
            boolean r0 = r1.LJIIIZ(r0)
            r0 = r0 ^ 1
            r1 = 8192(0x2000, float:1.14794E-41)
            if (r0 != 0) goto Lc3
            android.view.WindowManager$LayoutParams r2 = r3.LIZLLL
            if (r2 == 0) goto Laf
            int r0 = r2.flags
            r0 = r0 & r1
            if (r0 == r1) goto Lb8
            int r0 = r2.flags
            r0 = r0 | r1
            r2.flags = r0
        Laf:
            android.view.WindowManager r1 = r3.LIZIZ
            if (r1 == 0) goto Lb8
            X.0tQZ r0 = r3.LIZJ
            r1.updateViewLayout(r0, r2)
        Lb8:
            androidx.lifecycle.LifecycleRegistry r1 = r5.g
            androidx.lifecycle.Lifecycle$Event r0 = androidx.lifecycle.Lifecycle.Event.ON_START
            r1.handleLifecycleEvent(r0)
            com.ss.android.ugc.aweme.utils.EventBusWrapper.register(r5)
            return
        Lc3:
            android.view.WindowManager$LayoutParams r2 = r3.LIZLLL
            if (r2 == 0) goto Lb8
            int r0 = r2.flags
            r0 = r0 & r1
            if (r0 != r1) goto Lb8
            int r0 = r2.flags
            r0 = r0 & (-8193(0xffffffffffffdfff, float:NaN))
            r2.flags = r0
            android.view.WindowManager r1 = r3.LIZIZ
            if (r1 == 0) goto Lb8
            X.0tQZ r0 = r3.LIZJ
            r1.updateViewLayout(r0, r2)
            goto Lb8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pinch.pip.window.BaseFloatWindow.LJIJJLI():void");
    }

    public final void LJ(final Bundle bundle) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PIPC dismissFloatWin() stopLoop() ");
        sb.append(this.d.getAid());
        ALog.i("slides_clip", StringBuilderCache.release(sb));
        CrashlyticsWrapper.log(6, "BaseFloatWindow", "dismissFloatWin");
        this.g.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
        LJIILJJIL();
        post(new Runnable() { // from class: X.0tOj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FloatWinMgr floatWinMgr = this.a.h;
                if (floatWinMgr != null) {
                    floatWinMgr.LIZIZ(bundle, null);
                }
            }
        });
    }

    public final void LJJ(boolean z) {
        FloatWinMgr floatWinMgr = this.h;
        if (floatWinMgr != null && floatWinMgr.LJ()) {
            LJIILLIIL(z);
            LJII();
            QmiHandler.removeMessages2(this.e, 30);
            sendEmptyMessageDelayed(30, 200L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<java.lang.Integer, java.lang.Integer> LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme r7) {
        /*
            Method dump skipped, instructions count: 313
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pinch.pip.window.BaseFloatWindow.LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme):kotlin.Pair");
    }

    @Subscribe
    public final void onVideoPlayerEvent(C871930Y2i status) {
        CommonHorizonView commonHorizonView;
        Aweme aweme;
        String aid;
        CommonHorizonView commonHorizonView2;
        CommonHorizonView commonHorizonView3;
        CommonHorizonView commonHorizonView4;
        Triple<String, String, Float> playSpeed;
        Intrinsics.checkNotNullParameter(status, "status");
        int i = status.LIZJ;
        final boolean z = true;
        final boolean z2 = false;
        if (i != 2 && i != 3) {
            if (i != 4) {
                if (i != 5) {
                    if (i != 7) {
                        if (i == 10) {
                            this.z = null;
                            return;
                        }
                        return;
                    }
                    LJJ(true);
                    InterfaceC1667990tOk floatWindowCallback = this.c.getFloatWindowCallback();
                    if (floatWindowCallback != null) {
                        floatWindowCallback.LIZLLL();
                    }
                    if (!LJIIIIZZ() || !LJIIL() || C1664540tJB.LJ(this.d, LJIIL())) {
                        return;
                    }
                    C1659760tBT feedPIPViewModel = this.c.getFeedPIPViewModel();
                    C1655700t4v c1655700t4v = new C1655700t4v();
                    c1655700t4v.LIZ = 1;
                    c1655700t4v.LIZIZ = this.d.getStoryWrappedAwemeId();
                    feedPIPViewModel.Ig1(c1655700t4v);
                    return;
                }
                postDelayed(new RunnableC1667940tOf(this), 100L);
                FloatWinMgr floatWinMgr = this.h;
                if (floatWinMgr == null || !floatWinMgr.LJ()) {
                    return;
                }
                if (LJIIL()) {
                    LJIJI();
                    Pair<Integer, Integer> pairLIZIZ = LIZIZ(this.d);
                    FloatWinMgr floatWinMgr2 = this.h;
                    if (floatWinMgr2 != null) {
                        floatWinMgr2.LJIIJJI(pairLIZIZ.getFirst().intValue(), pairLIZIZ.getSecond().intValue());
                    }
                    FloatWinMgr floatWinMgr3 = this.h;
                    if (floatWinMgr3 != null) {
                        floatWinMgr3.LIZ();
                    }
                }
                Aweme aweme2 = this.d;
                if (aweme2 != null && (playSpeed = this.c.getPlaySpeed()) != null) {
                    float fFloatValue = playSpeed.getThird().floatValue();
                    if (VideoSpeedService.LJIIL().LJII(aweme2)) {
                        IPlayerManager playerManager = this.c.getPlayerManager();
                        if (playerManager != null) {
                            playerManager.setSpeed(fFloatValue);
                        }
                    } else {
                        IPlayerManager playerManager2 = this.c.getPlayerManager();
                        if (playerManager2 != null) {
                            playerManager2.setSpeed(1.0f);
                        }
                        this.c.setPlaySpeed(null);
                    }
                }
                if (!C21629519e6.LJJJIL(this.d) || (commonHorizonView4 = this.r) == null) {
                    return;
                }
                IPlayController.DefaultImpls.startLoop$default(commonHorizonView4, false, 1, null);
                return;
            }
            postDelayed(new Runnable() { // from class: X.0tOl
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJIILL(z2);
                }
            }, 100L);
            if (LJIIJ() || (aweme = this.d) == null || (aid = aweme.getAid()) == null || !aid.equals(status.LJFF)) {
                return;
            }
            if (!C21629519e6.LJJJIL(this.d) && !C21629519e6.LJIJI(this.d)) {
                return;
            }
            if (C1664540tJB.LIZJ(this.d) && (((commonHorizonView2 = this.r) != null && commonHorizonView2.isLooping()) || ((commonHorizonView3 = this.r) != null && commonHorizonView3.isSingleLooping()))) {
                CommonHorizonView commonHorizonView5 = this.r;
                if (commonHorizonView5 == null) {
                    return;
                }
                commonHorizonView5.pauseLoop();
                return;
            }
            CommonHorizonView commonHorizonView6 = this.r;
            if (commonHorizonView6 == null) {
                return;
            }
            commonHorizonView6.stopLoop();
            return;
        }
        postDelayed(new Runnable() { // from class: X.0tOl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIILL(z);
            }
        }, 100L);
        if (!LJIIJ() || !C21629519e6.LJJJIL(this.d)) {
            return;
        }
        if (!this.c.isSlideLoopingOnPause() && !this.j) {
            return;
        }
        if (C1664540tJB.LIZJ(this.d) && (commonHorizonView = this.r) != null && commonHorizonView.isPaused()) {
            CommonHorizonView commonHorizonView7 = this.r;
            if (commonHorizonView7 == null) {
                return;
            }
            commonHorizonView7.resumeLoop();
            return;
        }
        CommonHorizonView commonHorizonView8 = this.r;
        if (commonHorizonView8 == null) {
            return;
        }
        IPlayController.DefaultImpls.startLoop$default(commonHorizonView8, false, 1, null);
    }

    public final void LIZ(int i, Aweme aweme, boolean z) {
        int i2;
        int size;
        if (aweme != null && (C21629519e6.LJJJIL(aweme) || C2319041FjH.LIZIZ.LJIILL(null, aweme))) {
            CommonHorizonModel commonHorizonModel = new CommonHorizonModel(aweme, null, 6);
            List<ImageUrlStruct> list = aweme.images;
            if (list != null && 1 <= (size = list.size()) && size <= i) {
                i2 = i % size;
            } else {
                i2 = i;
            }
            CommonHorizonView commonHorizonView = this.r;
            if (commonHorizonView != null) {
                CommonHorizonConfig commonHorizonConfigBuild = LJFF().build();
                commonHorizonView.addOnPageChangeListener(this.x);
                commonHorizonView.setConfig(commonHorizonConfigBuild);
                commonHorizonView.bind(commonHorizonModel);
                commonHorizonView.setCurrentPosition(i2, false, 0L);
                commonHorizonView.setIsSelected(true);
                if (!this.c.isSlideLoopingOnPause() && !this.j) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("PIPC bindSlides()#1 stopLoop() ");
                    sb.append(this.d.getAid());
                    ALog.i("slides_clip", StringBuilderCache.release(sb));
                    commonHorizonView.stopLoop();
                } else {
                    commonHorizonView.startLoop(z);
                }
                C1049903ws c1049903ws = this.s;
                if (c1049903ws != null) {
                    c1049903ws.setVisibility(0);
                }
                this.f11574t = i / commonHorizonView.getClipCount();
                String str = this.D;
                if (str != null) {
                    str.equals(aweme.getAid());
                }
                this.D = aweme.getAid();
                return;
            }
            return;
        }
        CommonHorizonView commonHorizonView2 = this.r;
        if (commonHorizonView2 == null) {
            return;
        }
        commonHorizonView2.stopLoop();
        commonHorizonView2.unbind();
        C1049903ws c1049903ws2 = this.s;
        if (c1049903ws2 == null) {
            return;
        }
        c1049903ws2.setVisibility(8);
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [X.0tOb] */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.0tOc] */
    /* JADX WARN: Type inference failed for: r0v18, types: [X.0tOe] */
    /* JADX WARN: Type inference failed for: r0v19, types: [X.0tOn] */
    /* JADX WARN: Type inference failed for: r0v20, types: [X.0tJf] */
    public BaseFloatWindow(FragmentActivity activity, Fragment fragment, FeedFloatWindowConfig config, Aweme curAweme) {
        QPlayVM qPlayVM;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(curAweme, "curAweme");
        this.a = activity;
        this.b = fragment;
        this.c = config;
        this.d = curAweme;
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.08ia
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    super.handleMessage(msg);
                    int i = msg.what;
                    if (i != 10) {
                        if (i == 30) {
                            this.r.LJJ(false);
                        }
                    } else {
                        this.r.LJIJ();
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "BaseFloatWindow_<init>_H");
        this.e = (HandlerC2235308ia) transmitHandler;
        try {
            qPlayVM = (QPlayVM) ViewModelProviders.of(fragment).get(QPlayVM.class);
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pin.pip.wi.bas171", "<i", "java/lang/IllegalStateException", ProfileManager.VERSION);
            qPlayVM = null;
        }
        this.f = qPlayVM;
        this.g = new LifecycleRegistry(this);
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 880));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 879));
        this.f11573m = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 878));
        this.v = new IProgressCallback() { // from class: X.0tOb
            @Override // com.bytedance.android.horizon.progress.IProgressCallback
            public final void onPlayCompleted(int i) {
                int size;
                CommonHorizonView commonHorizonView;
                CommonHorizonView commonHorizonView2;
                if (!this.a.LJIIJJI()) {
                    return;
                }
                List<ImageUrlStruct> list = this.a.d.images;
                if (list != null) {
                    size = list.size();
                } else {
                    size = 0;
                }
                if (i >= size - 1) {
                    BaseFloatWindow baseFloatWindow = this.a;
                    baseFloatWindow.u = true;
                    if (C21629519e6.LJJJIL(baseFloatWindow.d) && this.a.LJIIL() && this.a.LJIIIZ()) {
                        BaseFloatWindow baseFloatWindow2 = this.a;
                        C1659760tBT feedPIPViewModel = baseFloatWindow2.c.getFeedPIPViewModel();
                        C1655700t4v c1655700t4v = new C1655700t4v();
                        c1655700t4v.LIZ = 1;
                        c1655700t4v.LIZIZ = baseFloatWindow2.d.getStoryWrappedAwemeId();
                        feedPIPViewModel.Ig1(c1655700t4v);
                        BaseFloatWindow baseFloatWindow3 = this.a;
                        if (C1664540tJB.LJ(baseFloatWindow3.d, baseFloatWindow3.LJIIL()) && (commonHorizonView = this.a.r) != null && !commonHorizonView.isLooping() && (commonHorizonView2 = this.a.r) != null) {
                            commonHorizonView2.restartLoop();
                            return;
                        }
                        return;
                    }
                    return;
                }
                this.a.u = false;
            }

            /* JADX WARN: Removed duplicated region for block: B:31:0x0063  */
            @Override // com.bytedance.android.horizon.progress.IProgressCallback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onProgressChanged(int r8, float r9, float r10, long r11, boolean r13, long r14) {
                /*
                    r7 = this;
                    com.ss.android.ugc.aweme.pinch.pip.window.BaseFloatWindow r0 = r7.a
                    boolean r0 = r0.LJIIJJI()
                    if (r0 != 0) goto L9
                    return
                L9:
                    com.ss.android.ugc.aweme.pinch.pip.window.BaseFloatWindow r0 = r7.a
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.d
                    java.util.List<com.ss.ugc.aweme.ImageUrlStruct> r0 = r0.images
                    if (r0 == 0) goto Lac
                    int r1 = r0.size()
                    com.ss.android.ugc.aweme.pinch.pip.window.BaseFloatWindow r3 = r7.a
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r3.d
                    boolean r0 = X.C1664540tJB.LIZJ(r0)
                    if (r0 == 0) goto L63
                    com.ss.android.ugc.aweme.pinch.pip.window.BaseFloatWindow r0 = r7.a
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.d
                    java.util.List<com.ss.ugc.aweme.ImageUrlStruct> r0 = r0.images
                    if (r0 == 0) goto L5f
                    int r0 = r0.size()
                L2b:
                    if (r8 >= r0) goto L63
                    r0 = 1
                    r1 = 0
                    r2 = 2700(0xa8c, float:3.784E-42)
                    r4 = 0
                    if (r8 < r0) goto L6c
                    r6 = 0
                L35:
                    com.ss.android.ugc.aweme.pinch.pip.window.BaseFloatWindow r0 = r7.a
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.d
                    java.util.List<com.ss.ugc.aweme.ImageUrlStruct> r0 = r0.images
                    if (r0 == 0) goto L5d
                    java.lang.Object r5 = kotlin.collections.CollectionsKt.getOrNull(r0, r6)
                    com.ss.ugc.aweme.ImageUrlStruct r5 = (com.ss.ugc.aweme.ImageUrlStruct) r5
                L43:
                    boolean r0 = X.C1660490tCe.LJI(r5)
                    if (r0 == 0) goto L5a
                    if (r5 == 0) goto L5a
                    com.ss.android.ugc.aweme.feed.model.Video r0 = r5.video
                    if (r0 == 0) goto L5a
                    int r0 = r0.getDuration()
                L53:
                    float r0 = (float) r0
                    float r4 = r4 + r0
                    int r6 = r6 + 1
                    if (r6 >= r8) goto L6c
                    goto L35
                L5a:
                    r0 = 2700(0xa8c, float:3.784E-42)
                    goto L53
                L5d:
                    r5 = r1
                    goto L43
                L5f:
                    r0 = 2147483647(0x7fffffff, float:NaN)
                    goto L2b
                L63:
                    int r0 = r8 * 100
                    float r4 = (float) r0
                    float r4 = r4 + r9
                    int r0 = r1 * 100
                    float r0 = (float) r0
                    float r4 = r4 / r0
                    goto L9d
                L6c:
                    com.ss.android.ugc.aweme.pinch.pip.window.BaseFloatWindow r0 = r7.a
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.d
                    java.util.List<com.ss.ugc.aweme.ImageUrlStruct> r0 = r0.images
                    if (r0 == 0) goto L7a
                    java.lang.Object r1 = kotlin.collections.CollectionsKt.getOrNull(r0, r8)
                    com.ss.ugc.aweme.ImageUrlStruct r1 = (com.ss.ugc.aweme.ImageUrlStruct) r1
                L7a:
                    boolean r0 = X.C1660490tCe.LJI(r1)
                    if (r0 == 0) goto L8a
                    if (r1 == 0) goto L8a
                    com.ss.android.ugc.aweme.feed.model.Video r0 = r1.video
                    if (r0 == 0) goto L8a
                    int r2 = r0.getDuration()
                L8a:
                    float r1 = (float) r2
                    r0 = 1120403456(0x42c80000, float:100.0)
                    float r0 = r9 / r0
                    float r1 = r1 * r0
                    float r4 = r4 + r1
                    com.ss.android.ugc.aweme.pinch.pip.window.BaseFloatWindow r2 = r7.a
                    java.lang.Integer r0 = r2.z
                    if (r0 == 0) goto Lad
                    int r2 = r0.intValue()
                L9b:
                    float r0 = (float) r2
                    float r4 = r4 / r0
                L9d:
                    r3.f11574t = r4
                    com.ss.android.ugc.aweme.pinch.pip.window.BaseFloatWindow r0 = r7.a
                    com.ss.android.ugc.aweme.pinch.pip.window.FeedFloatWindowConfig r0 = r0.c
                    X.0t8P r0 = r0.getStoryFeedViewModel()
                    if (r0 == 0) goto Lac
                    r0.Xp(r9, r8)
                Lac:
                    return
                Lad:
                    com.ss.android.ugc.aweme.feed.model.Aweme r1 = r2.d
                    boolean r0 = r2.LJIIL()
                    int r2 = X.C1664540tJB.LIZ(r1, r0)
                    com.ss.android.ugc.aweme.pinch.pip.window.BaseFloatWindow r1 = r7.a
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
                    r1.z = r0
                    goto L9b
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1667900tOb.onProgressChanged(int, float, float, long, boolean, long):void");
            }
        };
        this.w = new C1656820t6j() { // from class: X.0tOc
            @Override // X.C1656820t6j, com.bytedance.android.horizon.progress.IHorizonProgressEnable
            public final boolean checkRepeatEnabled() {
                return true;
            }

            @Override // X.C1656820t6j, com.bytedance.android.horizon.progress.IHorizonProgressEnable
            public final Boolean checkNextEnabled() {
                InterfaceC1657860t8P storyFeedViewModel;
                BaseFloatWindow baseFloatWindow = this.LIZ;
                boolean z = true;
                if (baseFloatWindow.u && baseFloatWindow.LJIIL() && this.LIZ.LJIIIZ() && ((storyFeedViewModel = this.LIZ.c.getStoryFeedViewModel()) == null || !storyFeedViewModel.wL())) {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        };
        this.x = new ViewPager.OnPageChangeListener() { // from class: X.0tOe
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PIPC onPageSelected position:");
                sb.append(i);
                sb.append(' ');
                sb.append(this.a.d.getAid());
                ALog.i("slides_clip", StringBuilderCache.release(sb));
                EventBusWrapper.post(new C1656760t6d(this.a.c.getEventType(), this.a.d.getAid(), i));
            }
        };
        this.A = new InterfaceC1122530fCy() { // from class: X.0tOn
            @Override // X.InterfaceC1122530fCy
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC1122530fCy
            public final void LIZ() {
                BaseFloatWindow.LJIIZILJ(this.LIZ, true, true, 4);
            }
        };
        this.B = new IPlayerContext() { // from class: X.0tJf
            @Override // com.ss.android.ugc.aweme.horizon.api.IPlayerContext
            public final LifecycleOwner getLifeCycleOwner() {
                return this.a;
            }

            @Override // com.ss.android.ugc.aweme.horizon.api.IPlayerContext
            public final LiveData<MusicProgressParams> getProgressLiveData() {
                return this.a.C;
            }

            @Override // com.ss.android.ugc.aweme.horizon.api.IPlayerContext
            public final boolean isInFastSpeedMode() {
                return IPlayerContext.DefaultImpls.isInFastSpeedMode(this);
            }

            @Override // com.ss.android.ugc.aweme.horizon.api.IPlayerContext
            public final boolean isPlaying() {
                return this.a.LJIIJ();
            }
        };
        this.C = new MutableLiveData<>();
    }

    public static void LJIIZILJ(BaseFloatWindow baseFloatWindow, boolean z, boolean z2, int i) {
        CommonHorizonView commonHorizonView;
        String aid;
        User author;
        String uid;
        int iIntValue = 0;
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        if (z && !baseFloatWindow.LJIIJ()) {
            return;
        }
        if (z2) {
            if (!baseFloatWindow.LJIIIIZZ()) {
                return;
            }
        } else {
            baseFloatWindow.getClass();
        }
        Aweme aweme = baseFloatWindow.d;
        Integer numValueOf = Integer.valueOf(baseFloatWindow.c.getPageType());
        String eventType = baseFloatWindow.c.getEventType();
        if (!z2) {
            baseFloatWindow.c.getFeedPIPViewModel().e.getValue();
        }
        String value = baseFloatWindow.c.getFeedPIPViewModel().d.getValue();
        String str = "";
        if (BgPIPPlayOptConfig.LIZ()) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
            eventMapBuilderNewBuilder.appendParam("is_small_window", ProfileManager.VERSION);
            if (value == null) {
                value = "switch_to_background";
            }
            eventMapBuilderNewBuilder.appendParam("small_window_enter_method", value);
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            eventMapBuilderNewBuilder.appendParam("group_id", aid);
            if (aweme != null && (author = aweme.getAuthor()) != null && (uid = author.getUid()) != null) {
                str = uid;
            }
            eventMapBuilderNewBuilder.appendParam("author_id", str);
            eventMapBuilderNewBuilder.appendParam("small_window_type", "pinch");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("video_play_pause", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pinch.pip.util.FeedPIPMobHelper", "com.ss.android.ugc.aweme.pinch.pip.util.FeedPIPMobHelper", "mobVideoPause", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
        } else {
            VideoPlayPauseEvent videoPlayPauseEvent = new VideoPlayPauseEvent();
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            }
            videoPlayPauseEvent.LJJJJIZL(iIntValue, aweme);
            if (eventType == null) {
                eventType = "";
            }
            videoPlayPauseEvent.LJJJJZI = eventType;
            videoPlayPauseEvent.post();
        }
        IPlayerManager playerManager = baseFloatWindow.c.getPlayerManager();
        if (playerManager != null) {
            playerManager.LJIIIZ();
        }
        if ((!C21629519e6.LJJJIL(baseFloatWindow.d) && !C21629519e6.LJIJI(baseFloatWindow.d)) || (commonHorizonView = baseFloatWindow.r) == null) {
            return;
        }
        commonHorizonView.pauseLoop();
    }
}
