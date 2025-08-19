package com.ss.android.ugc.aweme.c2page.common.newarchitecture.utils;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.indicator.IndicatorExternalsKt;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.experiment.PadMobOptimizeExperiment;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes33.dex */
public final class DCPadHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(113));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(112));

    public static boolean LIZLLL() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }

    public static int LIZJ() {
        if (LIZLLL()) {
            return 21;
        }
        if (((Boolean) LIZIZ.getValue()).booleanValue()) {
            return 14;
        }
        return 7;
    }

    public static void LJ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        int screenWidth = UIUtils.getScreenWidth(view.getContext());
        if (screenWidth > MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 600, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) && screenWidth < MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1024, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
            IndicatorExternalsKt.LIZ(view, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 156, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        } else if (screenWidth > MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1023, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
            IndicatorExternalsKt.LIZ(view, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 156, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        } else {
            IndicatorExternalsKt.LIZ(view, -2);
        }
    }

    public static int LIZ(Context context) {
        if (PadMobOptimizeExperiment.LIZ()) {
            if (LIZLLL() || ((Boolean) LIZIZ.getValue()).booleanValue()) {
                DuxWindowAdaptManager.INSTANCE.getClass();
                AvailableWindowSize availableWindowSizeLJII = DuxWindowAdaptManager.LJII(context);
                if (availableWindowSizeLJII.getWidth() >= 600.0f) {
                    if (LIZLLL()) {
                        if (availableWindowSizeLJII.getWidth() <= availableWindowSizeLJII.getHeight()) {
                            return 3;
                        }
                        return 4;
                    }
                    int foldStatus = IFoldCommonServiceDelegate.INSTANCE.getFoldStatus();
                    if (foldStatus == 3 || foldStatus == 0) {
                        if (availableWindowSizeLJII.getWidth() <= availableWindowSizeLJII.getHeight() || availableWindowSizeLJII.getHeight() >= availableWindowSizeLJII.getWidth() * 0.8d) {
                            return 3;
                        }
                        return 4;
                    }
                }
            }
        } else {
            IPadCommonServiceDelegate iPadCommonServiceDelegate = IPadCommonServiceDelegate.INSTANCE;
            if (iPadCommonServiceDelegate.isPad() || IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
                DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
                BreakPointConfig breakPointConfig = new BreakPointConfig(context);
                duxWindowAdaptManager.getClass();
                BreakPointClass breakPointClassLJIILIIL = DuxWindowAdaptManager.LJIILIIL(breakPointConfig);
                if (iPadCommonServiceDelegate.LJJIII()) {
                    if (breakPointClassLJIILIIL.LIZ >= iPadCommonServiceDelegate.LJIIJ()) {
                        AvailableWindowSize availableWindowSizeLJII2 = DuxWindowAdaptManager.LJII(context);
                        if (iPadCommonServiceDelegate.isPad()) {
                            if (availableWindowSizeLJII2.getWidth() <= availableWindowSizeLJII2.getHeight()) {
                                return 3;
                            }
                            return 4;
                        }
                        IFoldCommonServiceDelegate iFoldCommonServiceDelegate = IFoldCommonServiceDelegate.INSTANCE;
                        if (iFoldCommonServiceDelegate.getFoldStatus() == 3 || (iFoldCommonServiceDelegate.getFoldStatus() == 0 && breakPointClassLJIILIIL.LIZ > 375)) {
                            if (availableWindowSizeLJII2.getWidth() <= availableWindowSizeLJII2.getHeight() || availableWindowSizeLJII2.getHeight() / availableWindowSizeLJII2.getWidth() >= 0.8d) {
                                return 3;
                            }
                            return 4;
                        }
                    }
                } else if (!Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LIZJ) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LIZLLL) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJ) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJFF)) {
                    if (Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJI) || Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJII) || Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJIIIIZZ)) {
                        return 3;
                    }
                    if (Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJIIIZ) || Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJIIJ)) {
                        return 4;
                    }
                    if (Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJIIJJI)) {
                        return 5;
                    }
                }
            }
        }
        return 2;
    }

    public static int LIZIZ(int i, Context context) {
        int iLIZ = LIZ(context);
        DuxWindowAdaptManager.INSTANCE.getClass();
        return (int) Math.floor(((DuxWindowAdaptManager.LJI(null).LIZJ - (i * (iLIZ + 1))) / iLIZ) * 1.0f);
    }
}
