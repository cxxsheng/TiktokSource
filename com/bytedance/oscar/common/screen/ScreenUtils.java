package com.bytedance.oscar.common.screen;

import X.C0WE2;
import X.C0WNU;
import X.C0WZS;
import X.C827730WSi;
import X.C827740WSj;
import X.PixelCopyOnPixelCopyFinishedListenerC827720WSh;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.PixelCopy;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.oscar.logger.LLog;
import com.bytedance.oscar.threads.OscarDispatcher;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes14.dex */
public final class ScreenUtils {
    public final double LIZ = 82944.0d;
    public static final C827730WSi LIZJ = new C827730WSi();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(112));

    public static void LIZ(Window window, Rect rect, Bitmap bitmap, PixelCopyOnPixelCopyFinishedListenerC827720WSh pixelCopyOnPixelCopyFinishedListenerC827720WSh, C0WNU c0wnu) {
        if (HeliosOptimize.shouldSkip(102104, PixelCopy.class)) {
            PixelCopy.request(window, rect, bitmap, pixelCopyOnPixelCopyFinishedListenerC827720WSh, c0wnu);
            return;
        }
        Object[] objArr = {window, rect, bitmap, pixelCopyOnPixelCopyFinishedListenerC827720WSh, c0wnu};
        if (HeliosOptimize.shouldSkip(102104, PixelCopy.class, objArr)) {
            PixelCopy.request(window, rect, bitmap, pixelCopyOnPixelCopyFinishedListenerC827720WSh, c0wnu);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/view/Window;Landroid/graphics/Rect;Landroid/graphics/Bitmap;Landroid/view/PixelCopy$OnPixelCopyFinishedListener;Landroid/os/Handler;)V");
        extraInfo.setHashTokenValue(-935030390);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(102104, "android/view/PixelCopy", "request", PixelCopy.class, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        PixelCopy.request(window, rect, bitmap, pixelCopyOnPixelCopyFinishedListenerC827720WSh, c0wnu);
    }

    public static int LIZIZ() {
        Object systemService;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Context context = C0WE2.LIZIZ;
        if (context != null && (systemService = context.getSystemService("window")) != null) {
            ((WindowManager) systemService).getDefaultDisplay().getRealMetrics(displayMetrics);
            return displayMetrics.heightPixels;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.view.WindowManager");
    }

    public static int[] LIZLLL() {
        WindowManager windowManagerLIZ;
        Display defaultDisplay;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Context context = C0WE2.LIZIZ;
        if (context != null && (windowManagerLIZ = C827740WSj.LIZ(context)) != null && (defaultDisplay = windowManagerLIZ.getDefaultDisplay()) != null) {
            defaultDisplay.getRealMetrics(displayMetrics);
        }
        return new int[]{displayMetrics.widthPixels, displayMetrics.heightPixels};
    }

    public static int LJ() {
        Object systemService;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Context context = C0WE2.LIZIZ;
        if (context != null && (systemService = context.getSystemService("window")) != null) {
            ((WindowManager) systemService).getDefaultDisplay().getRealMetrics(displayMetrics);
            return displayMetrics.widthPixels;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.view.WindowManager");
    }

    public ScreenUtils(int i) {
    }

    /* JADX WARN: Type inference failed for: r12v1, types: [X.0WSh] */
    public final void LIZJ(final Window window, final Function2<? super Bitmap, ? super Long, Unit> function2) {
        if (Build.VERSION.SDK_INT >= 26) {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "window.decorView");
                if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getWidth() != 0 && viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getHeight() != 0) {
                    final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(RangesKt___RangesKt.coerceAtLeast((int) Math.ceil(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getWidth() * 1.0d), 1), RangesKt___RangesKt.coerceAtLeast((int) Math.ceil(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getHeight() * 1.0d), 1), Bitmap.Config.RGB_565);
                    int[] iArr = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, iArr);
                    int i = iArr[0];
                    Rect rect = new Rect(i, iArr[1], viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getWidth() + i, iArr[1] + viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getHeight());
                    ?? r12 = new PixelCopy.OnPixelCopyFinishedListener() { // from class: X.0WSh
                        @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                        public final void onPixelCopyFinished(int i2) {
                            if (i2 == 0) {
                                function2.invoke(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, Long.valueOf(jCurrentTimeMillis));
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("screenShot success scale=");
                                sb.append(1.0d);
                                sb.append(", maxArea=216.0 * 384.0");
                                LLog.LIZIZ("ScreenUtils", StringBuilderCache.release(sb), new Object[0]);
                                return;
                            }
                            Bitmap bitmapLIZIZ = C0WZS.LIZIZ(window);
                            if (bitmapLIZIZ != null) {
                                function2.invoke(bitmapLIZIZ, Long.valueOf(jCurrentTimeMillis));
                            } else {
                                function2.invoke(null, Long.valueOf(jCurrentTimeMillis));
                            }
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("screenShot failed with error code: ");
                            sb2.append(i2);
                            LLog.LIZJ("ScreenUtils", StringBuilderCache.release(sb2), new Object[0]);
                        }
                    };
                    LIZJ.getClass();
                    Lazy lazy = LIZIZ;
                    KProperty[] kPropertyArr = C827730WSi.LIZ;
                    LIZ(window, rect, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, r12, (C0WNU) lazy.getValue());
                    return;
                }
                function2.invoke(null, Long.valueOf(jCurrentTimeMillis));
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.os.com.scr1.scr55", "getScreenShotV26", "java/lang/Throwable", ProfileManager.VERSION);
                Bitmap bitmapLIZIZ = C0WZS.LIZIZ(window);
                if (bitmapLIZIZ != null) {
                    function2.invoke(bitmapLIZIZ, Long.valueOf(jCurrentTimeMillis));
                } else {
                    function2.invoke(null, Long.valueOf(jCurrentTimeMillis));
                }
                LLog.LJIIIZ.getClass();
                LLog.LJFF("ScreenUtils", th, "screenShot failed", new Object[0]);
                return;
            }
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, OscarDispatcher.LIZIZ, null, new ScreenUtils$getScreenShotV1$1(this, window, function2, null), 2, null);
    }
}
