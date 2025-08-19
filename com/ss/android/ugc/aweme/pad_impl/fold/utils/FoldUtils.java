package com.ss.android.ugc.aweme.pad_impl.fold.utils;

import X.C2210101BVd;
import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes3.dex */
public final class FoldUtils {
    public static final Keva LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("fold_utils", 1);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(242));
    public static volatile Integer LIZJ;
    public static volatile Integer LIZLLL;
    public static volatile Integer LJ;

    public static int[] LJFF() {
        return new int[]{C2210101BVd.LIZIZ(), C2210101BVd.LIZ()};
    }

    public static int LIZ() {
        int iLIZLLL;
        int iLIZIZ = LIZIZ();
        if (iLIZIZ == 0 && (iLIZLLL = LIZLLL()) != 0) {
            iLIZIZ = 1;
            if (iLIZLLL != 1) {
                if (iLIZLLL == 2) {
                    Boolean boolLJII = LJII();
                    if (!Intrinsics.areEqual(boolLJII, Boolean.TRUE)) {
                        if (!Intrinsics.areEqual(boolLJII, Boolean.FALSE)) {
                            return 0;
                        }
                    } else {
                        return 3;
                    }
                } else {
                    return 0;
                }
            } else {
                Boolean boolLJII2 = LJII();
                if (!Intrinsics.areEqual(boolLJII2, Boolean.TRUE)) {
                    if (Intrinsics.areEqual(boolLJII2, Boolean.FALSE)) {
                        return 3;
                    }
                    return 0;
                }
            }
        }
        return iLIZIZ;
    }

    public static Boolean LJII() {
        int i;
        int[] iArrLJFF = LJFF();
        boolean z = false;
        int i2 = iArrLJFF[0];
        if (i2 > 0 && (i = iArrLJFF[1]) > 0) {
            if (RangesKt___RangesKt.coerceAtLeast(i2, i) * 9 >= RangesKt___RangesKt.coerceAtMost(iArrLJFF[0], iArrLJFF[1]) * 16) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
        return null;
    }

    public static int[] LJ() {
        Integer num = LIZLLL;
        if (num != null) {
            int iIntValue = num.intValue();
            Integer num2 = LJ;
            if (num2 != null) {
                return new int[]{iIntValue, num2.intValue()};
            }
        }
        Keva keva = LIZ;
        if (keva.contains("fold_out_screen_width") && keva.contains("fold_out_screen_height")) {
            int i = keva.getInt("fold_out_screen_width", 0);
            int i2 = keva.getInt("fold_out_screen_height", 0);
            if (i > 0 && i2 > 0) {
                LIZLLL = Integer.valueOf(i);
                LJ = Integer.valueOf(i2);
                return new int[]{i, i2};
            }
        }
        if (LIZ() == 1) {
            int[] iArrLJFF = LJFF();
            int i3 = iArrLJFF[0];
            int i4 = iArrLJFF[1];
            if (i3 > 0 && i4 > 0) {
                LIZLLL = Integer.valueOf(i3);
                LJ = Integer.valueOf(i4);
                keva.storeInt("fold_out_screen_width", i3);
                keva.storeInt("fold_out_screen_height", i4);
            }
            return iArrLJFF;
        }
        return new int[]{0, 0};
    }

    public static int LIZIZ() {
        String lowerCase;
        String str = Build.BRAND;
        if (str != null) {
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            lowerCase = str.toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        int i = 3;
        int i2 = 0;
        if (Intrinsics.areEqual(lowerCase, "xiaomi")) {
            try {
                int i3 = Settings.Global.getInt(AppContextManager.INSTANCE.getApplicationContext().getContentResolver(), "device_posture", 0);
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 != 3) {
                            i = 0;
                        }
                    } else {
                        i = 2;
                    }
                } else {
                    i = 1;
                }
                try {
                    Result.m1866constructorimpl(Unit.INSTANCE);
                    return i;
                } catch (Throwable th) {
                    th = th;
                    i2 = i;
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pad.fol1.ut.fol10", "gfol1stafbra", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                    return i2;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } else if (Intrinsics.areEqual(lowerCase, "huawei")) {
            try {
                int i4 = Settings.Global.getInt(AppContextManager.INSTANCE.getApplicationContext().getContentResolver(), "hw_fold_display_mode_prepare", 0);
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 != 3) {
                            if (i4 != 7) {
                                i = 0;
                            } else {
                                i = 4;
                            }
                        } else {
                            i = 2;
                        }
                    } else {
                        i = 1;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
            try {
                Result.m1866constructorimpl(Unit.INSTANCE);
                return i;
            } catch (Throwable th4) {
                th = th4;
                i2 = i;
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pad.fol1.ut.fol10", "gfol1stafbra", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return i2;
            }
        }
        return i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x0100, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r1, java.lang.Boolean.FALSE) != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0116, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r1, java.lang.Boolean.FALSE) != false) goto L62;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZLLL() {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.fold.utils.FoldUtils.LIZLLL():int");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJI() {
        /*
            Method dump skipped, instructions count: 531
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.fold.utils.FoldUtils.LJI():boolean");
    }

    public static int LIZJ(Context context) {
        String lowerCase;
        Intrinsics.checkNotNullParameter(context, "context");
        String str = Build.BRAND;
        if (str != null) {
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            lowerCase = str.toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (Intrinsics.areEqual(lowerCase, "huawei") && Settings.Global.getInt(AppContextManager.INSTANCE.getApplicationContext().getContentResolver(), "hw_fold_display_mode_prepare", 0) == 7) {
            return 4;
        }
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        BreakPointConfig breakPointConfig = new BreakPointConfig(context);
        breakPointConfig.setOrientation(1);
        duxWindowAdaptManager.getClass();
        BreakPointClass breakPointClassLJIILIIL = DuxWindowAdaptManager.LJIILIIL(breakPointConfig);
        AvailableWindowSize availableWindowSizeLJII = DuxWindowAdaptManager.LJII(context);
        float height = availableWindowSizeLJII.getHeight();
        float width = availableWindowSizeLJII.getWidth();
        Lazy lazy = LIZIZ;
        if (height >= ((Number) lazy.getValue()).intValue()) {
            if (breakPointClassLJIILIIL.LIZ < 480) {
                return 1;
            }
            return 3;
        }
        if (width < ((Number) lazy.getValue()).intValue()) {
            return 0;
        }
        return 1;
    }
}
