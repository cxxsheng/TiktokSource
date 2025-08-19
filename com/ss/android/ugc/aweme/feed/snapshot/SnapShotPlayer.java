package com.ss.android.ugc.aweme.feed.snapshot;

import X.C1072340du1;
import X.C1267060iy5;
import X.C1295970jii;
import X.C14HE;
import X.C1621630sBy;
import X.C1674090tYa;
import X.C1677580teD;
import X.C1690690tzM;
import X.C20073113Ze;
import X.C20077613aN;
import X.C20091713ce;
import X.C20226113yK;
import X.C20226213yL;
import X.C20226413yN;
import X.C20226913yS;
import X.C920003bv;
import X.InterfaceC1295980jij;
import X.InterfaceC20176913qO;
import X.RunnableC1232290i40;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.exp.BottomSpaceHeightSeparateExp;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.snapshot.SnapShotGestureController;
import com.ss.android.ugc.aweme.feed.snapshot.SnapShotManager;
import com.ss.android.ugc.aweme.feed.snapshot.SnapShotPlayer;
import com.ss.android.ugc.aweme.services.SurfaceSnapShotService;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.model.PlayConfig;
import com.ss.android.ugc.aweme.video.resolution.ResolutionWrapper;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.playerkit.videoview.SurfaceViewWrapper;
import defpackage.v2;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.ALambdaS216S1100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes36.dex */
public final class SnapShotPlayer {
    public static volatile boolean LIZ;
    public static volatile boolean LIZIZ;
    public static volatile boolean LIZJ;
    public static boolean LIZLLL;
    public static boolean LJ;
    public static WeakReference<SurfaceViewWrapper> LJFF;
    public static Lambda LJI;
    public static Aweme LJII;
    public static volatile IPlayerManager LJIIIIZZ;
    public static String LJIIIZ;
    public static final C20226913yS LJIIJ = C20226913yS.a;
    public static final C20226213yL LJIIJJI = C20226213yL.a;
    public static final C20226113yK LJIIL = C20226113yK.a;
    public static final C1295970jii LJIILIIL = new InterfaceC1295980jij() { // from class: X.0jii
        @Override // X.InterfaceC1295980jij
        public final void LIZ(FeedItemList feedItemList, String dataFrom) {
            Intrinsics.checkNotNullParameter(dataFrom, "dataFrom");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("feed data ready from: ");
            sb.append(dataFrom);
            C1267060iy5.LIZIZ(StringBuilderCache.release(sb));
            SnapShotPlayer.LIZIZ = true;
            SnapShotPlayer.LIZ(feedItemList, dataFrom);
        }
    };

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.03y4, android.view.View, android.view.ViewGroup] */
    public static void LIZJ(ViewGroup baseRootView) {
        int iLJIILJJIL;
        Intrinsics.checkNotNullParameter(baseRootView, "baseRootView");
        if (LIZLLL && !LJ && (baseRootView instanceof FrameLayout) && !SnapShotManager.LIZ().LIZ) {
            LJ = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("快照 prepareSnapShotSurface: ");
            sb.append(SurfaceSnapShotAB.LIZ().getPlayStrategy());
            C1267060iy5.LIZIZ(StringBuilderCache.release(sb));
            C20226413yN.LIZ.getClass();
            final Context context = baseRootView.getContext();
            ?? r3 = new FrameLayout(context) { // from class: X.03y4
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.snapshot.SnapShotViewPagerContainer", "com_ss_android_ugc_aweme_feed_snapshot_SnapShotViewPagerContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            };
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            int i = C14HE.LJIIL;
            C14HE c14he = C920003bv.LIZ;
            C1072340du1.LJ(r3, c14he.LIZLLL);
            if (BottomSpaceHeightSeparateExp.LIZ()) {
                iLJIILJJIL = c14he.LJIILJJIL(AppMonitor.INSTANCE.getCurrentActivity());
            } else {
                iLJIILJJIL = c14he.LJ;
            }
            C1072340du1.LIZ(r3, iLJIILJJIL);
            if (SurfaceSnapShotService.INSTANCE.isV3Enable() && SurfaceSnapShotAB.LIZ().getNeedMaskView()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("setSurfaceSplashBackground() called with baseRootView = ");
                sb2.append(baseRootView);
                C1267060iy5.LIZ(StringBuilderCache.release(sb2));
                DoubleColorBallAnimationView doubleColorBallAnimationView = new DoubleColorBallAnimationView(baseRootView.getContext(), null, "defaultscene");
                doubleColorBallAnimationView.setStartAnimationAfterAttach(true);
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(C1621630sBy.LIZJ(36.0f), C1621630sBy.LIZJ(36.0f));
                layoutParams2.gravity = 17;
                layoutParams2.bottomMargin = C1621630sBy.LIZJ(10.0f);
                baseRootView.addView(doubleColorBallAnimationView, layoutParams2);
                C20226413yN.LIZIZ = doubleColorBallAnimationView;
            }
            r3.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(baseRootView.getContext(), R.color.ConstBGInverse));
            baseRootView.addView((View) r3, 0, layoutParams);
            SnapShotGestureController snapShotGestureControllerLIZ = SnapShotManager.LIZ();
            DoubleColorBallAnimationView doubleColorBallAnimationView2 = C20226413yN.LIZIZ;
            snapShotGestureControllerLIZ.getClass();
            snapShotGestureControllerLIZ.LIZIZ = r3;
            snapShotGestureControllerLIZ.LJIIJJI = baseRootView;
            snapShotGestureControllerLIZ.LIZJ = doubleColorBallAnimationView2;
            SurfaceViewWrapper surfaceViewWrapper = new SurfaceViewWrapper(r3);
            LJFF = new WeakReference<>(surfaceViewWrapper);
            surfaceViewWrapper.LJ(new InterfaceC20176913qO() { // from class: X.13yO
                @Override // X.InterfaceC20176913qO
                public final /* synthetic */ void onSurfaceTextureSizeChanged(int i2, int i3) {
                }

                @Override // X.InterfaceC20176913qO
                public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i2, int i3) {
                }

                @Override // X.InterfaceC20176913qO
                public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
                }

                @Override // X.InterfaceC20176913qO
                public final /* synthetic */ void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
                }

                @Override // X.InterfaceC20176913qO
                public final void onSurfaceDestroyed() {
                    SnapShotManager.LIZ().LIZ(SnapShotGestureController.QuitAction.SURFACE_DESTROYED);
                }

                @Override // X.InterfaceC20176913qO
                public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
                    onSurfaceDestroyed();
                }

                /* JADX WARN: Type inference failed for: r1v0, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
                @Override // X.InterfaceC20176913qO
                public final void onSurfaceAvailable(int i2, int i3) {
                    ?? r1 = SnapShotPlayer.LJI;
                    if (r1 != 0) {
                        C1267060iy5.LIZIZ("快照 onSurfaceAvailable exec runnable");
                        r1.invoke();
                        SnapShotPlayer.LJI = null;
                    }
                }

                @Override // X.InterfaceC20176913qO
                public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i2, int i3) {
                    onSurfaceAvailable(i2, i3);
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.0i55] */
    public static void LIZ(final FeedItemList feedItemList, final String dataFrom) {
        Intrinsics.checkNotNullParameter(dataFrom, "dataFrom");
        if (LIZ) {
            C1267060iy5.LIZIZ("snapshot video has started play");
            return;
        }
        if (!LIZLLL && SurfaceSnapShotAB.LIZ().getPlayStrategy() != 3) {
            C1267060iy5.LIZIZ("invalid page");
            return;
        }
        if (Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), ThreadMethodProxy.currentThread())) {
            LIZIZ(feedItemList, dataFrom);
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SnapShotPlayer_playSnapShotVideo");
        RunnableC1232290i40 runnableC1232290i40 = new RunnableC1232290i40(new Runnable() { // from class: X.0i55
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SnapShotPlayer.LIZIZ(feedItemList, dataFrom);
            }
        });
        synchronized (RunnableC1232290i40.class) {
            RunnableC1232290i40.b = runnableC1232290i40;
        }
        AsyncStackHandler.postAtFrontOfQueue(transmitHandler, runnableC1232290i40);
        LJI = new ALambdaS216S1100000_40(feedItemList, dataFrom, 2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002c, code lost:
    
        if (r0 != null) goto L5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(com.ss.android.ugc.aweme.feed.model.FeedItemList r11, java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.snapshot.SnapShotPlayer.LIZIZ(com.ss.android.ugc.aweme.feed.model.FeedItemList, java.lang.String):void");
    }

    public static void LIZLLL(Aweme aweme, SurfaceViewWrapper surfaceViewWrapper, String str) {
        IPlayerManager iPlayerManagerLIZJ = C1690690tzM.LIZJ();
        Video video = aweme.getVideo();
        ResolutionWrapper resolutionWrapper = ResolutionWrapper.SuperHigh;
        PlayConfig playConfigLIZ = C1674090tYa.LIZ();
        playConfigLIZ.setTag("snapshot");
        C20077613aN c20077613aN = new C20077613aN(video, resolutionWrapper, 0, playConfigLIZ, aweme.isMeteor());
        Video video2 = aweme.getVideo();
        if (video2 != null) {
            video2.setSourceId(aweme.getAid());
        }
        C1677580teD.LIZ(surfaceViewWrapper, SurfaceSnapShotAB.LIZ().getEnableCollection());
        C20073113Ze.LJ(aweme.getAid());
        FeedPlayerWrapperV3 feedPlayerWrapperV3 = (FeedPlayerWrapperV3) iPlayerManagerLIZJ;
        feedPlayerWrapperV3.setSurface(surfaceViewWrapper.getSurface());
        LJIIIZ = str;
        C20091713ce c20091713ce = C20091713ce.LJIJI;
        c20091713ce.LIZ.LIZLLL(aweme.getAid(), LJIIJ);
        c20091713ce.LIZJ.LIZJ(aweme.getAid(), LJIIJJI);
        c20091713ce.LJII.LIZJ(aweme.getAid(), LJIIL);
        feedPlayerWrapperV3.LJLJJLL(c20077613aN);
        LJIIIIZZ = feedPlayerWrapperV3;
    }
}
