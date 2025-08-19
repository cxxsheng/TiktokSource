package com.bytedance.android.livesdkapi.view;

import X.C0ZQ0;
import X.C903620ZQf;
import X.InterfaceC1451005fN;
import X.RunnableC903560ZPz;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.model.PlayerSurfaceRenderConfig;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService;
import com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.view.SurfaceViewWrapper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class SurfaceViewWrapper {
    public final LivePlayerView LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public final SurfaceView LJ;
    public final CopyOnWriteArrayList<InterfaceC1451005fN> LJFF;
    public final Lazy LJI;
    public final RunnableC903560ZPz LJII;
    public final C0ZQ0 LJIIIIZZ;

    public final boolean LIZIZ() {
        DisplayMetrics displayMetrics;
        Display defaultDisplay;
        SurfaceView surfaceView = this.LJ;
        if (surfaceView == null) {
            return false;
        }
        Context context = surfaceView.getContext();
        int i = C903620ZQf.LIZIZ;
        if (i == 0 && context != null) {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (windowManager != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
                Point point = new Point();
                defaultDisplay.getSize(point);
                C903620ZQf.LIZ = point.x;
                C903620ZQf.LIZIZ = point.y;
            }
            if ((C903620ZQf.LIZ == 0 || C903620ZQf.LIZIZ == 0) && (displayMetrics = context.getResources().getDisplayMetrics()) != null) {
                C903620ZQf.LIZ = displayMetrics.widthPixels;
                C903620ZQf.LIZIZ = displayMetrics.heightPixels;
            }
            i = C903620ZQf.LIZIZ;
        }
        Rect surfaceFrame = surfaceView.getHolder().getSurfaceFrame();
        Intrinsics.checkNotNullExpressionValue(surfaceFrame, "getSurfaceFrame(...)");
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(surfaceView, iArr);
        int iHeight = iArr[1] + (surfaceFrame.height() / 2);
        if (iHeight >= 0 && iHeight <= i) {
            return false;
        }
        return true;
    }

    public final void LIZLLL() {
        Boolean boolValueOf;
        if (!((PlayerSurfaceRenderConfig) ((ILivePlayerService) this.LJI.getValue()).getConfig(PlayerSurfaceRenderConfig.class)).LIZJ()) {
            return;
        }
        if (!this.LIZIZ && LIZIZ()) {
            this.LIZ.detachSurfaceViewNotCheck();
            if (this.LIZLLL) {
                PlayerSurfaceRenderConfig playerSurfaceRenderConfig = (PlayerSurfaceRenderConfig) ((ILivePlayerService) this.LJI.getValue()).getConfig(PlayerSurfaceRenderConfig.class);
                if (playerSurfaceRenderConfig != null) {
                    boolValueOf = Boolean.valueOf(playerSurfaceRenderConfig.LIZLLL());
                } else {
                    boolValueOf = null;
                }
                if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && Build.VERSION.SDK_INT < 33) {
                    TimonTransmit.android_view_View_post(this.LIZ, this.LJII);
                } else if (Build.VERSION.SDK_INT >= 33) {
                    TimonTransmit.android_view_View_post(this.LIZ, this.LJIIIIZZ);
                }
                this.LIZLLL = false;
            }
        }
        this.LIZJ = false;
    }

    public static Rect LIZ(View view) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        try {
            Field declaredField = SurfaceView.class.getDeclaredField("mRTLastReportedPosition");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(view);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.graphics.Rect");
            return (Rect) obj;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv4.v.sur19", "gsurvpos1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0ZPz] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0ZQ0] */
    public SurfaceViewWrapper(LivePlayerView livePlayerView) {
        SurfaceView surfaceView;
        SurfaceHolder holder;
        Intrinsics.checkNotNullParameter(livePlayerView, "livePlayerView");
        this.LIZ = livePlayerView;
        this.LJFF = new CopyOnWriteArrayList<>();
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(585));
        View selfView = livePlayerView.getRenderView().getSelfView();
        if (selfView instanceof SurfaceView) {
            surfaceView = (SurfaceView) selfView;
        } else {
            surfaceView = null;
        }
        this.LJ = surfaceView;
        if (surfaceView != null && (holder = surfaceView.getHolder()) != null) {
            SurfaceHolder.Callback callback = new SurfaceHolder.Callback() { // from class: X.05fM
                public AsyncContext _async_context;

                @Override // android.view.SurfaceHolder.Callback
                public final void surfaceDestroyed(SurfaceHolder holder2) {
                    Intrinsics.checkNotNullParameter(holder2, "holder");
                    Iterator<InterfaceC1451005fN> it = this.a.LJFF.iterator();
                    while (it.hasNext()) {
                        it.next().onSurfaceDestroyed();
                    }
                }

                @Override // android.view.SurfaceHolder.Callback
                public final void surfaceCreated(SurfaceHolder holder2) {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        Intrinsics.checkNotNullParameter(holder2, "holder");
                        Iterator<InterfaceC1451005fN> it = this.a.LJFF.iterator();
                        while (it.hasNext()) {
                            it.next().LIZ();
                        }
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }

                @Override // android.view.SurfaceHolder.Callback
                public final void surfaceChanged(SurfaceHolder holder2, int i, int i2, int i3) {
                    Intrinsics.checkNotNullParameter(holder2, "holder");
                    Iterator<InterfaceC1451005fN> it = this.a.LJFF.iterator();
                    while (it.hasNext()) {
                        it.next().LIZIZ();
                    }
                }
            };
            CallbackContextCarrier.captureAndSet(callback);
            holder.addCallback(callback);
        }
        this.LJII = new Runnable() { // from class: X.0ZPz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
                SurfaceView surfaceView2;
                SurfaceViewWrapper surfaceViewWrapper = this.a;
                if (!surfaceViewWrapper.LIZIZ) {
                    Object renderView = surfaceViewWrapper.LIZ.getRenderView();
                    if ((renderView instanceof SurfaceView) && (surfaceView2 = (SurfaceView) renderView) != null) {
                        Rect rectLIZ = SurfaceViewWrapper.LIZ(surfaceView2);
                        int i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().heightPixels;
                        if (((PlayerSurfaceRenderConfig) ((ILivePlayerService) surfaceViewWrapper.LJI.getValue()).getConfig(PlayerSurfaceRenderConfig.class)).LJ()) {
                            if (rectLIZ != null) {
                                if (rectLIZ.centerX() == 0) {
                                    IPlayerLogger iPlayerLoggerLogger = surfaceViewWrapper.LIZ.getClient().logger();
                                    if (iPlayerLoggerLogger != null) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("abnormal case, rect?.centerX() = 0,");
                                        sb.append(rectLIZ);
                                        iPlayerLoggerLogger.logPlayerView(StringBuilderCache.release(sb), null, true);
                                        return;
                                    }
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else if (rectLIZ == null) {
                            return;
                        }
                        if (rectLIZ.centerX() >= i) {
                            return;
                        }
                        IPlayerLogger iPlayerLoggerLogger2 = surfaceViewWrapper.LIZ.getClient().logger();
                        if (iPlayerLoggerLogger2 != null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("abnormal case, unselected SurfaceView still on screen, try set gone/visible,");
                            sb2.append(rectLIZ);
                            iPlayerLoggerLogger2.logPlayerView(StringBuilderCache.release(sb2), null, true);
                        }
                        surfaceView2.setVisibility(8);
                        surfaceView2.setVisibility(0);
                    }
                }
            }
        };
        this.LJIIIIZZ = new Runnable() { // from class: X.0ZQ0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
                SurfaceView surfaceView2;
                DisplayMetrics displayMetrics;
                Display defaultDisplay;
                SurfaceViewWrapper surfaceViewWrapper = this.a;
                if (!surfaceViewWrapper.LIZIZ) {
                    Object renderView = surfaceViewWrapper.LIZ.getRenderView();
                    if ((renderView instanceof SurfaceView) && (surfaceView2 = (SurfaceView) renderView) != null) {
                        Rect rectLIZ = SurfaceViewWrapper.LIZ(surfaceView2);
                        IPlayerLogger iPlayerLoggerLogger = surfaceViewWrapper.LIZ.getClient().logger();
                        if (iPlayerLoggerLogger != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("checkAbnormalSurfaceViewCaseInAndroid13 called ");
                            sb.append(surfaceViewWrapper.LIZ);
                            sb.append(", ");
                            sb.append(rectLIZ);
                            iPlayerLoggerLogger.logPlayerView(StringBuilderCache.release(sb), null, true);
                        }
                        if (rectLIZ != null) {
                            if (!rectLIZ.isEmpty()) {
                                int iCenterX = rectLIZ.centerX();
                                Context context = surfaceView2.getContext();
                                int i = C903620ZQf.LIZ;
                                if (i == 0 && context != null) {
                                    WindowManager windowManager = (WindowManager) context.getSystemService("window");
                                    if (windowManager != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
                                        Point point = new Point();
                                        defaultDisplay.getSize(point);
                                        C903620ZQf.LIZ = point.x;
                                        C903620ZQf.LIZIZ = point.y;
                                    }
                                    if ((C903620ZQf.LIZ == 0 || C903620ZQf.LIZIZ == 0) && (displayMetrics = context.getResources().getDisplayMetrics()) != null) {
                                        C903620ZQf.LIZ = displayMetrics.widthPixels;
                                        C903620ZQf.LIZIZ = displayMetrics.heightPixels;
                                    }
                                    i = C903620ZQf.LIZ;
                                }
                                if (iCenterX >= i) {
                                    return;
                                }
                            }
                            IPlayerLogger iPlayerLoggerLogger2 = surfaceViewWrapper.LIZ.getClient().logger();
                            if (iPlayerLoggerLogger2 != null) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("rect is in screen ");
                                sb2.append(surfaceViewWrapper.LIZ);
                                iPlayerLoggerLogger2.logPlayerView(StringBuilderCache.release(sb2), null, true);
                            }
                            if (surfaceViewWrapper.LIZIZ()) {
                                IPlayerLogger iPlayerLoggerLogger3 = surfaceViewWrapper.LIZ.getClient().logger();
                                if (iPlayerLoggerLogger3 != null) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("isSurfaceViewCenterYNotInScreen ");
                                    sb3.append(surfaceViewWrapper.LIZ);
                                    iPlayerLoggerLogger3.logPlayerView(StringBuilderCache.release(sb3), null, true);
                                }
                                surfaceView2.setVisibility(4);
                            }
                        }
                    }
                }
            }
        };
    }

    public final void LIZJ(boolean z) {
        SurfaceView surfaceView;
        View view;
        if (!((PlayerSurfaceRenderConfig) ((ILivePlayerService) this.LJI.getValue()).getConfig(PlayerSurfaceRenderConfig.class)).LIZJ()) {
            return;
        }
        this.LIZIZ = z;
        IPlayerLogger iPlayerLoggerLogger = this.LIZ.getClient().logger();
        if (iPlayerLoggerLogger != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSelected:");
            sb.append(z);
            iPlayerLoggerLogger.logPlayerView(StringBuilderCache.release(sb), null, true);
        }
        if (z) {
            this.LIZ.attachSurfaceView();
            if (Build.VERSION.SDK_INT >= 33 && (this.LIZ.getRenderView() instanceof SurfaceView)) {
                Object renderView = this.LIZ.getRenderView();
                if ((renderView instanceof SurfaceView) && (view = (View) renderView) != null && view.getVisibility() == 0) {
                    return;
                }
                Object renderView2 = this.LIZ.getRenderView();
                if (!(renderView2 instanceof SurfaceView) || (surfaceView = (SurfaceView) renderView2) == null) {
                    return;
                }
                surfaceView.setVisibility(0);
                return;
            }
            return;
        }
        if (!this.LIZJ) {
            if (!(this.LIZ.getRenderView() instanceof SurfaceView)) {
                return;
            }
            if (this.LIZ.getTranslationX() == 0.0f && LIZIZ()) {
                this.LIZ.detachSurfaceViewNotCheck();
            }
            if (Build.VERSION.SDK_INT < 33) {
                return;
            }
            TimonTransmit.android_view_View_post(this.LIZ, this.LJIIIIZZ);
            return;
        }
        this.LIZLLL = true;
    }
}
