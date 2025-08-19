package com.ss.android.ugc.aweme.ad.service;

import X.C442370HGe;
import X.PixelCopyOnPixelCopyFinishedListenerC1678530tfk;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.ad.feed.IVideoLuminanceService;
import com.ss.android.ugc.aweme.ad.service.VideoLuminanceService;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS10S0200001_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes28.dex */
public final class VideoLuminanceService implements IVideoLuminanceService {
    public static volatile VideoLuminanceService LJFF;
    public final String LIZ = "DynamicLightCheck";
    public final float LIZIZ = 0.57f;
    public boolean LIZJ;
    public volatile Bitmap LIZLLL;
    public volatile Bitmap LJ;

    public static void LIZJ(SurfaceView surfaceView, Rect rect, Bitmap bitmap, PixelCopyOnPixelCopyFinishedListenerC1678530tfk pixelCopyOnPixelCopyFinishedListenerC1678530tfk, Handler handler) {
        if (HeliosOptimize.shouldSkip(102104, PixelCopy.class)) {
            PixelCopy.request(surfaceView, rect, bitmap, pixelCopyOnPixelCopyFinishedListenerC1678530tfk, handler);
            return;
        }
        Object[] objArr = {surfaceView, rect, bitmap, pixelCopyOnPixelCopyFinishedListenerC1678530tfk, handler};
        if (HeliosOptimize.shouldSkip(102104, PixelCopy.class, objArr)) {
            PixelCopy.request(surfaceView, rect, bitmap, pixelCopyOnPixelCopyFinishedListenerC1678530tfk, handler);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/view/SurfaceView;Landroid/graphics/Rect;Landroid/graphics/Bitmap;Landroid/view/PixelCopy$OnPixelCopyFinishedListener;Landroid/os/Handler;)V");
        extraInfo.setHashTokenValue(-159604803);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(102104, "android/view/PixelCopy", "request", PixelCopy.class, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        PixelCopy.request(surfaceView, rect, bitmap, pixelCopyOnPixelCopyFinishedListenerC1678530tfk, handler);
    }

    public static VideoLuminanceService LIZLLL() {
        if (LJFF == null) {
            synchronized (VideoLuminanceService.class) {
                if (LJFF == null) {
                    LJFF = new VideoLuminanceService();
                }
            }
        }
        return LJFF;
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.IVideoLuminanceService
    public final void LIZ() {
        this.LIZJ = true;
    }

    public final Bitmap LJFF() {
        Bitmap bitmap = this.LIZLLL;
        if (bitmap != null && bitmap.isRecycled()) {
            return null;
        }
        return this.LIZLLL;
    }

    public final Bitmap LJI() {
        Bitmap bitmap = this.LJ;
        if (bitmap != null && bitmap.isRecycled()) {
            return null;
        }
        return this.LJ;
    }

    public static final double LJ(double d) {
        if (d <= 0.03928d) {
            return d / 12.92d;
        }
        return Math.pow((d + 0.055d) / 1.055d, 2.4d);
    }

    public final void LJIIIIZZ(TextureView textureView, float f, Function1<? super Bitmap, Unit> function1) {
        Unit unit;
        Pair pair = TuplesKt.to(Integer.valueOf(textureView.getWidth()), Integer.valueOf(textureView.getHeight()));
        int iIntValue = ((Number) pair.getFirst()).intValue();
        int iIntValue2 = ((Number) pair.getSecond()).intValue();
        if (iIntValue > 0 && iIntValue2 > 0) {
            int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(iIntValue / 2, 1);
            int iCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast(iIntValue2 / 2, 1);
            synchronized (this) {
                Bitmap bitmapLJI = LJI();
                if (bitmapLJI != null && (bitmapLJI.getWidth() != iCoerceAtLeast || bitmapLJI.getHeight() != iCoerceAtLeast2)) {
                    Bitmap bitmapLJI2 = LJI();
                    if (bitmapLJI2 != null) {
                        bitmapLJI2.recycle();
                    }
                    this.LJ = null;
                }
                Bitmap bitmapLJI3 = LJI();
                if (bitmapLJI3 == null) {
                    bitmapLJI3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iCoerceAtLeast, iCoerceAtLeast2, Bitmap.Config.RGB_565);
                    Intrinsics.checkNotNullExpressionValue(bitmapLJI3, "createBitmap(...)");
                }
                this.LJ = bitmapLJI3;
            }
            Bitmap bitmapLJI4 = LJI();
            if (bitmapLJI4 != null) {
                try {
                    Bitmap bitmap = textureView.getBitmap(bitmapLJI4);
                    Intrinsics.checkNotNullExpressionValue(bitmap, "getBitmap(...)");
                    int iCoerceAtLeast3 = RangesKt___RangesKt.coerceAtLeast((int) (bitmap.getHeight() * f), 1);
                    this.LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, RangesKt___RangesKt.coerceAtLeast(bitmap.getHeight() - iCoerceAtLeast3, 0), bitmap.getWidth(), iCoerceAtLeast3);
                    function1.invoke(LJFF());
                    unit = Unit.INSTANCE;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.se.VideoLuminanceService", "handleTextureView", "java/lang/Exception", ProfileManager.VERSION);
                    function1.invoke(null);
                    unit = Unit.INSTANCE;
                }
                if (unit != null) {
                    return;
                }
            }
            function1.invoke(null);
            return;
        }
        function1.invoke(null);
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.IVideoLuminanceService
    public final void LIZIZ(View view, float f, Handler handler, Function1<? super Float, Unit> onLuminanceGet) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(onLuminanceGet, "onLuminanceGet");
        boolean z = false;
        this.LIZJ = false;
        ALambdaS10S0200001_33 aLambdaS10S0200001_33 = new ALambdaS10S0200001_33(this, (VideoLuminanceService) f, (float) onLuminanceGet, (Function1<? super Float, Unit>) 0);
        if (0.0f <= f && f <= 1.0f) {
            z = true;
        }
        if (!z) {
            aLambdaS10S0200001_33.invoke(null);
            return;
        }
        try {
            if (view instanceof TextureView) {
                LJIIIIZZ((TextureView) view, f, aLambdaS10S0200001_33);
            } else if (view instanceof SurfaceView) {
                LJII((SurfaceView) view, f, handler, aLambdaS10S0200001_33);
            } else {
                aLambdaS10S0200001_33.invoke(null);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.se.VideoLuminanceService", "getBottomPartShotBitmap", "java/lang/Exception", ProfileManager.VERSION);
            aLambdaS10S0200001_33.invoke(null);
            EnsureManager.ensureNotReachHere(e, "shot failed");
        }
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [X.0tfk] */
    public final void LJII(SurfaceView surfaceView, float f, Handler handler, final Function1<? super Bitmap, Unit> function1) {
        SurfaceHolder holder;
        Surface surface;
        int i;
        int i2;
        int i3;
        Unit unit;
        if (Build.VERSION.SDK_INT < 24) {
            function1.invoke(null);
            return;
        }
        Pair pair = TuplesKt.to(Integer.valueOf(surfaceView.getWidth()), Integer.valueOf(surfaceView.getHeight()));
        int iIntValue = ((Number) pair.getFirst()).intValue();
        int iIntValue2 = ((Number) pair.getSecond()).intValue();
        if (iIntValue > 0 && iIntValue2 > 0 && (holder = surfaceView.getHolder()) != null && (surface = holder.getSurface()) != null && surface.isValid()) {
            if (!C442370HGe.LJIIIZ()) {
                i2 = iIntValue / 2;
                i = iIntValue2 / 2;
                i3 = (int) (iIntValue2 * (1.0f - f));
                if (iIntValue2 - i3 <= 0) {
                    function1.invoke(null);
                    return;
                }
            } else {
                i = iIntValue2;
                i2 = iIntValue;
                i3 = 0;
            }
            synchronized (this) {
                Bitmap bitmapLJI = LJI();
                if (bitmapLJI != null && (bitmapLJI.getWidth() != i2 || bitmapLJI.getHeight() != i)) {
                    Bitmap bitmapLJI2 = LJI();
                    if (bitmapLJI2 != null) {
                        bitmapLJI2.recycle();
                    }
                    this.LJ = null;
                }
                Bitmap bitmapLJI3 = LJI();
                if (bitmapLJI3 == null) {
                    bitmapLJI3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i2, i, Bitmap.Config.RGB_565);
                    Intrinsics.checkNotNullExpressionValue(bitmapLJI3, "createBitmap(...)");
                }
                this.LJ = bitmapLJI3;
            }
            final Bitmap bitmapLJI4 = LJI();
            if (bitmapLJI4 != null) {
                try {
                    LIZJ(surfaceView, new Rect(0, i3, iIntValue, iIntValue2), bitmapLJI4, new PixelCopy.OnPixelCopyFinishedListener() { // from class: X.0tfk
                        @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                        public final void onPixelCopyFinished(int i4) {
                            Bitmap bitmap;
                            try {
                                VideoLuminanceService videoLuminanceService = this.LIZ;
                                if (i4 == 0) {
                                    bitmap = bitmapLJI4;
                                } else {
                                    bitmap = null;
                                }
                                videoLuminanceService.LIZLLL = bitmap;
                                Function1<Bitmap, Unit> function12 = function1;
                                if (function12 != null) {
                                    function12.invoke(this.LIZ.LJFF());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.se.VideoLuminanceService$handleSurfaceView$3$1", "onPixelCopyFinished", "java/lang/Exception", ProfileManager.VERSION);
                                Function1<Bitmap, Unit> function13 = function1;
                                if (function13 != null) {
                                    function13.invoke(null);
                                }
                            }
                        }
                    }, handler);
                    unit = Unit.INSTANCE;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.se.VideoLuminanceService", "handleSurfaceView", "java/lang/Exception", ProfileManager.VERSION);
                    function1.invoke(null);
                    unit = Unit.INSTANCE;
                }
                if (unit != null) {
                    return;
                }
            }
            function1.invoke(null);
            return;
        }
        function1.invoke(null);
    }
}
