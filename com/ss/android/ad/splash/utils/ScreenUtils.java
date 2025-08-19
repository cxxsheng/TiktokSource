package com.ss.android.ad.splash.utils;

import android.content.Context;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowInsets;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ScreenUtils {
    public static final String LIZ;
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;
    public static final Lazy LJ;
    public static final Lazy LJFF;
    public static final Lazy LJI;
    public static final Lazy LJII;

    static {
        String BRAND = Build.BRAND;
        Intrinsics.checkNotNullExpressionValue(BRAND, "BRAND");
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
        String lowerCase = BRAND.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        LIZ = lowerCase;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(164));
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(BalanceExecutionNormalLow.ID));
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(163));
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(161));
        LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(159));
        LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(162));
        LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(158));
    }

    public static int LIZJ(Context context) {
        DisplayMetrics displayMetrics;
        if (context == null || (displayMetrics = context.getResources().getDisplayMetrics()) == null) {
            return 0;
        }
        return displayMetrics.heightPixels;
    }

    public static int LIZLLL(Context context) {
        DisplayMetrics displayMetrics;
        if (context == null || (displayMetrics = context.getResources().getDisplayMetrics()) == null) {
            return 0;
        }
        return displayMetrics.widthPixels;
    }

    public static int LJ(Context context) {
        int dimensionPixelSize = 0;
        if (context == null) {
            return 0;
        }
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(context.getResources(), "status_bar_height", "dimen", "android");
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0 && (dimensionPixelSize = context.getResources().getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier)) > 0) {
            return dimensionPixelSize;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            Object systemService = context.getSystemService("window");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            return ((WindowManager) systemService).getCurrentWindowMetrics().getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.statusBars()).top;
        }
        return dimensionPixelSize;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZ(android.content.Context r8) {
        /*
            r2 = 0
            if (r8 != 0) goto L4
            return r2
        L4:
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 24
            r7 = 1
            if (r1 < r0) goto Lfc
            int r4 = LIZIZ(r8, r7)
            int r3 = LIZIZ(r8, r2)
            int r0 = java.lang.Math.max(r4, r3)
            float r1 = (float) r0
            int r0 = java.lang.Math.min(r4, r3)
            float r0 = (float) r0
            float r1 = r1 / r0
            double r5 = (double) r1
            r3 = 4611055514479556035(0x3ffdc28f5c28f5c3, double:1.86)
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 <= 0) goto Lfc
            int r5 = LIZIZ(r8, r7)
            kotlin.Lazy r0 = com.ss.android.ad.splash.utils.ScreenUtils.LIZJ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L6d
            android.content.ContentResolver r1 = r8.getContentResolver()
            java.lang.String r0 = "navigation_mode"
            int r1 = android.provider.Settings.Secure.getInt(r1, r0, r2)
            r0 = 2
            if (r1 != r0) goto L85
            android.content.ContentResolver r1 = r8.getContentResolver()
            java.lang.String r0 = "buttons_show_on_screen_navkeys"
            int r0 = android.provider.Settings.Secure.getInt(r1, r0, r2)
            if (r0 == 0) goto L6b
        L53:
            android.content.res.Resources r4 = r8.getResources()
            java.lang.String r3 = "navigation_bar_height"
            java.lang.String r1 = "dimen"
            java.lang.String r0 = "android"
            int r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(r4, r3, r1, r0)
            if (r1 <= 0) goto L6b
            android.content.res.Resources r0 = r8.getResources()
            int r2 = r0.getDimensionPixelSize(r1)
        L6b:
            int r5 = r5 - r2
            return r5
        L6d:
            kotlin.Lazy r0 = com.ss.android.ad.splash.utils.ScreenUtils.LIZIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L88
            android.content.ContentResolver r1 = r8.getContentResolver()
            java.lang.String r0 = "force_fsg_nav_bar"
            int r1 = android.provider.Settings.Secure.getInt(r1, r0, r2)
        L85:
            if (r1 == 0) goto L53
            goto L6b
        L88:
            kotlin.Lazy r0 = com.ss.android.ad.splash.utils.ScreenUtils.LIZLLL
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto La1
            android.content.ContentResolver r1 = r8.getContentResolver()
            java.lang.String r0 = "navigation_gesture_on"
            int r1 = android.provider.Settings.Secure.getInt(r1, r0, r2)
            goto L85
        La1:
            kotlin.Lazy r0 = com.ss.android.ad.splash.utils.ScreenUtils.LJ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lba
            android.content.ContentResolver r1 = r8.getContentResolver()
            java.lang.String r0 = "hide_navigationbar_enable"
            int r1 = android.provider.Settings.Global.getInt(r1, r0, r2)
            goto L85
        Lba:
            kotlin.Lazy r0 = com.ss.android.ad.splash.utils.ScreenUtils.LJFF
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Ld3
            android.content.ContentResolver r1 = r8.getContentResolver()
            java.lang.String r0 = "navigationbar_is_min"
            int r1 = android.provider.Settings.Global.getInt(r1, r0, r2)
            goto L85
        Ld3:
            kotlin.Lazy r0 = com.ss.android.ad.splash.utils.ScreenUtils.LJI
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lec
            android.content.ContentResolver r1 = r8.getContentResolver()
            java.lang.String r0 = "navigationbar_trigger_mode"
            int r1 = android.provider.Settings.Global.getInt(r1, r0, r2)
            goto L85
        Lec:
            kotlin.Lazy r0 = com.ss.android.ad.splash.utils.ScreenUtils.LJII
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L6b
            goto L53
        Lfc:
            int r5 = LIZIZ(r8, r7)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ad.splash.utils.ScreenUtils.LIZ(android.content.Context):int");
    }

    public static int LIZIZ(Context context, boolean z) {
        Object systemService;
        if (context == null || (systemService = context.getSystemService("window")) == null) {
            return 0;
        }
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getRealMetrics(displayMetrics);
        if (z) {
            int i = displayMetrics.heightPixels;
            if (i == 0) {
                return LIZJ(context);
            }
            return i;
        }
        int i2 = displayMetrics.widthPixels;
        if (i2 != 0) {
            return i2;
        }
        return LIZLLL(context);
    }
}
