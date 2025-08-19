package com.ss.android.ugc.aweme.commercialize.util;

import X.InterfaceC1678510tfi;
import X.PixelCopyOnPixelCopyFinishedListenerC1673150tX4;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Handler;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import androidx.palette.graphics.Palette;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.commercialize.util.HSBUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class HSBUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(109));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(108));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(107));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(112));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(111));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(110));
    public static volatile Bitmap LJI;
    public static volatile Bitmap LJII;

    public static void LIZ(SurfaceView surfaceView, Bitmap bitmap, PixelCopyOnPixelCopyFinishedListenerC1673150tX4 pixelCopyOnPixelCopyFinishedListenerC1673150tX4, Handler handler) {
        if (HeliosOptimize.shouldSkip(102104, PixelCopy.class)) {
            PixelCopy.request(surfaceView, bitmap, pixelCopyOnPixelCopyFinishedListenerC1673150tX4, handler);
            return;
        }
        Object[] objArr = {surfaceView, bitmap, pixelCopyOnPixelCopyFinishedListenerC1673150tX4, handler};
        if (HeliosOptimize.shouldSkip(102104, PixelCopy.class, objArr)) {
            PixelCopy.request(surfaceView, bitmap, pixelCopyOnPixelCopyFinishedListenerC1673150tX4, handler);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/view/SurfaceView;Landroid/graphics/Bitmap;Landroid/view/PixelCopy$OnPixelCopyFinishedListener;Landroid/os/Handler;)V");
        extraInfo.setHashTokenValue(340417709);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(102104, "android/view/PixelCopy", "request", PixelCopy.class, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        PixelCopy.request(surfaceView, bitmap, pixelCopyOnPixelCopyFinishedListenerC1673150tX4, handler);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ColorCategory {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ColorCategory[] $VALUES;
        public static final ColorCategory BRIGHT_DULL;
        public static final ColorCategory BRIGHT_GRAY;
        public static final ColorCategory BRIGHT_VIVID;
        public static final ColorCategory DARK_DULL;
        public static final ColorCategory DARK_GRAY;
        public static final ColorCategory DARK_VIVID;
        public final String label;

        public static EnumEntries<ColorCategory> getEntries() {
            return $ENTRIES;
        }

        public final String getLabel() {
            return this.label;
        }

        public static ColorCategory[] values() {
            return (ColorCategory[]) $VALUES.clone();
        }

        static {
            ColorCategory colorCategory = new ColorCategory("BRIGHT_GRAY", 0, "亮灰色");
            BRIGHT_GRAY = colorCategory;
            ColorCategory colorCategory2 = new ColorCategory("DARK_GRAY", 1, "暗灰色");
            DARK_GRAY = colorCategory2;
            ColorCategory colorCategory3 = new ColorCategory("BRIGHT_VIVID", 2, "亮清色");
            BRIGHT_VIVID = colorCategory3;
            ColorCategory colorCategory4 = new ColorCategory("BRIGHT_DULL", 3, "亮浊色");
            BRIGHT_DULL = colorCategory4;
            ColorCategory colorCategory5 = new ColorCategory("DARK_VIVID", 4, "暗清色");
            DARK_VIVID = colorCategory5;
            ColorCategory colorCategory6 = new ColorCategory("DARK_DULL", 5, "暗浊色");
            DARK_DULL = colorCategory6;
            ColorCategory[] colorCategoryArr = {colorCategory, colorCategory2, colorCategory3, colorCategory4, colorCategory5, colorCategory6};
            $VALUES = colorCategoryArr;
            $ENTRIES = EnumEntriesKt.enumEntries(colorCategoryArr);
        }

        public static ColorCategory valueOf(String str) {
            return (ColorCategory) Enum.valueOf(ColorCategory.class, str);
        }

        public ColorCategory(String str, int i, String str2) {
            this.label = str2;
        }
    }

    public static Bitmap LIZJ() {
        Bitmap bitmap = LJI;
        if (bitmap != null && bitmap.isRecycled()) {
            return null;
        }
        return LJI;
    }

    public static Bitmap LJ() {
        Bitmap bitmap = LJII;
        if (bitmap != null && bitmap.isRecycled()) {
            return null;
        }
        return LJII;
    }

    public static float[] LJFF(float[] fArr) {
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = 1;
        float fMin = (f2 * Math.min(f3, f4 - f3)) + f3;
        float f5 = 0.0f;
        if (fMin != 0.0f) {
            f5 = 2 * (f4 - (f3 / fMin));
        }
        return new float[]{f, f5, fMin};
    }

    public static void LIZIZ(final Function1 colorPair, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(colorPair, "colorPair");
        if (bitmap == null) {
            colorPair.invoke(null);
            EnsureManager.ensureNotReachHere("getCalculateColor: bitmap be Null");
        } else {
            Palette.from(bitmap).LIZJ(new InterfaceC1678510tfi() { // from class: X.0tX6
                /* JADX WARN: Removed duplicated region for block: B:17:0x003c  */
                @Override // X.InterfaceC1678510tfi
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ(androidx.palette.graphics.Palette r15) {
                    /*
                        Method dump skipped, instructions count: 532
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1673170tX6.LIZ(androidx.palette.graphics.Palette):void");
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [X.0tX4] */
    public static void LIZLLL(View view, final Function1 function1) {
        SurfaceHolder holder;
        Surface surface;
        final Bitmap bitmapLJ;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "HSBUtils_getShotBitmap$default");
        try {
            if (view instanceof TextureView) {
                if (LJ() == null) {
                    LJII = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap((int) (((TextureView) view).getWidth() / 2.0d), (int) (((TextureView) view).getHeight() / 2.0d), Bitmap.Config.RGB_565);
                }
                Bitmap bitmapLJ2 = LJ();
                if (bitmapLJ2 != null) {
                    LJI = ((TextureView) view).getBitmap(bitmapLJ2);
                    function1.invoke(LIZJ());
                    return;
                }
                return;
            }
            if (view instanceof SurfaceView) {
                if (LJ() == null) {
                    LJII = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap((int) (((SurfaceView) view).getWidth() / 2.0d), (int) (((SurfaceView) view).getHeight() / 2.0d), Bitmap.Config.RGB_565);
                }
                if (Build.VERSION.SDK_INT >= 24 && (holder = ((SurfaceView) view).getHolder()) != null && (surface = holder.getSurface()) != null && surface.isValid() && (bitmapLJ = LJ()) != null) {
                    LIZ((SurfaceView) view, bitmapLJ, new PixelCopy.OnPixelCopyFinishedListener() { // from class: X.0tX4
                        @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                        public final void onPixelCopyFinished(int i) {
                            Bitmap bitmap;
                            Lazy lazy = HSBUtils.LIZ;
                            if (i == 0) {
                                bitmap = bitmapLJ;
                            } else {
                                bitmap = null;
                            }
                            HSBUtils.LJI = bitmap;
                            Function1<Bitmap, Unit> function12 = function1;
                            if (function12 != null) {
                                Lazy lazy2 = HSBUtils.LIZ;
                                function12.invoke(HSBUtils.LIZJ());
                            }
                        }
                    }, transmitHandler);
                    return;
                }
                return;
            }
            function1.invoke(null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.uti.hsb", "gsho6bit", "java/lang/Exception", ProfileManager.VERSION);
            function1.invoke(null);
            EnsureManager.ensureNotReachHere(e, "shot failed");
        }
    }
}
