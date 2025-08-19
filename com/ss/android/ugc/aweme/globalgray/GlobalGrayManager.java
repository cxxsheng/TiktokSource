package com.ss.android.ugc.aweme.globalgray;

import X.AbstractC21677719ls;
import X.C21675819lZ;
import X.C21677819lt;
import X.C21677919lu;
import X.C358401Kp;
import Y.AObjectS48S0000000_45;
import android.app.Activity;
import android.app.Dialog;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.view.View;
import android.view.Window;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes41.dex */
public final class GlobalGrayManager {
    public static final GlobalGrayManager INSTANCE = new GlobalGrayManager();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new AObjectS48S0000000_45(0));
    public static final GlobalGrayDepend LIZIZ;
    public static boolean LIZJ;
    public static long LIZLLL;
    public static boolean LJ;
    public static final TransmitHandler LJFF;
    public static final C21677919lu LJI;
    public static final C21675819lZ LJII;

    public static C21677819lt LJI() {
        return (C21677819lt) LIZ.getValue();
    }

    public static AbstractC21677719ls LJII() {
        if (LIZIZ.isTeenMode()) {
            return LJII;
        }
        return LJI;
    }

    public static boolean LIZJ() {
        if (!LJI().LIZ() || LIZLLL < LJI().LIZIZ || LIZLLL > LJI().LIZJ) {
            return false;
        }
        return true;
    }

    public static void LJ() {
        AbstractC21677719ls abstractC21677719lsLJII = LJII();
        if (abstractC21677719lsLJII.LIZJ) {
            INSTANCE.getClass();
            if (LJI().LIZJ()) {
                ALog.i("GlobalGrayManager", "exitRecommendTab, resetMainActivity");
                abstractC21677719lsLJII.LJIIJ();
            }
        }
    }

    public static boolean LJIIIIZZ() {
        if (C358401Kp.LIZ() && LIZLLL >= LJI().LIZIZ && LIZLLL <= LJI().LIZJ) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.19lu] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.19lZ] */
    static {
        GlobalGrayDepend globalGrayDependLIZJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(GlobalGrayDepend.class, false);
        if (serviceFromMap != null) {
            globalGrayDependLIZJ = (GlobalGrayDepend) serviceFromMap;
        } else {
            globalGrayDependLIZJ = GlobalGrayDependImpl.LIZJ();
        }
        Intrinsics.checkNotNullExpressionValue(globalGrayDependLIZJ, "getService(...)");
        LIZIZ = globalGrayDependLIZJ;
        LIZLLL = -1L;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "GlobalGrayManager_<clinit>_mainHandler");
        LJFF = transmitHandler;
        LJI = new AbstractC21677719ls() { // from class: X.19lu
            @Override // X.AbstractC21677719ls
            public final boolean LJII() {
                return GlobalGrayManager.LIZIZ.LJI();
            }

            @Override // X.AbstractC21677719ls
            public final boolean LJIIIIZZ() {
                return GlobalGrayManager.LIZIZ.LJIIIZ();
            }

            @Override // X.AbstractC21677719ls
            public final boolean LJIIIZ(Activity activity) {
                return GlobalGrayManager.LIZIZ.isMainActivity(activity);
            }
        };
        LJII = new AbstractC21677719ls() { // from class: X.19lZ
            @Override // X.AbstractC21677719ls
            public final boolean LJII() {
                return GlobalGrayManager.LIZIZ.LIZ();
            }

            @Override // X.AbstractC21677719ls
            public final boolean LJIIIIZZ() {
                return GlobalGrayManager.LIZIZ.LJ();
            }

            @Override // X.AbstractC21677719ls
            public final void LJFF() {
                GlobalGrayManager.INSTANCE.getClass();
                GlobalGrayManager.LIZLLL = GlobalGrayManager.LIZIZ.LIZLLL() / 1000;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("refresh BootTime in TeenMode:");
                sb.append(GlobalGrayManager.LIZLLL);
                ALog.i("GlobalGrayManager", StringBuilderCache.release(sb));
            }

            @Override // X.AbstractC21677719ls
            public final boolean LJIIIZ(Activity activity) {
                return GlobalGrayManager.LIZIZ.LJFF(activity);
            }
        };
    }

    public final void tryApplyToDialog(Dialog dialog) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        if (dialog != null && LJII().LIZIZ()) {
            Window window = dialog.getWindow();
            if (window != null) {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
            }
            LIZIZ(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
        }
    }

    public final void tryApplyToPopupWindow(PopupWindow popupWindow) {
        if (popupWindow != null && LJII().LIZIZ()) {
            LIZIZ(popupWindow.getContentView());
        }
    }

    public static void LIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        AbstractC21677719ls abstractC21677719lsLJII = LJII();
        abstractC21677719lsLJII.getClass();
        if (abstractC21677719lsLJII.LJ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("apply back from: ");
            sb.append(scene);
            ALog.i("GlobalGrayManager", StringBuilderCache.release(sb));
            abstractC21677719lsLJII.LJI();
            abstractC21677719lsLJII.LJ = false;
        }
    }

    public static void LIZIZ(View view) {
        if (view != null) {
            float f = LJI().LIZLLL;
            Paint paint = new Paint();
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(f);
            paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
            view.setLayerType(2, paint);
        }
    }

    public static void LJFF(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        AbstractC21677719ls abstractC21677719lsLJII = LJII();
        abstractC21677719lsLJII.getClass();
        if (abstractC21677719lsLJII.LIZJ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("force reset from: ");
            sb.append(scene);
            ALog.i("GlobalGrayManager", StringBuilderCache.release(sb));
            abstractC21677719lsLJII.LJIIJ();
            abstractC21677719lsLJII.LJ = true;
        }
    }

    public static void LJIIIZ(Activity activity) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        if (activity != null && LIZJ()) {
            String name = activity.getClass().getName();
            List<String> list = LJI().LJ;
            List<String> list2 = LJI().LJFF;
            if (list != null && (!list.isEmpty())) {
                if (!list.contains(name)) {
                    return;
                }
            } else if (list2 != null && list2.contains(name)) {
                return;
            }
            Window window = activity.getWindow();
            if (window != null) {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
            }
            LIZIZ(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
            LJ = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("gray effect on: ");
            sb.append(activity.getClass().getName());
            ALog.i("GlobalGrayManager", StringBuilderCache.release(sb));
        }
    }

    public static void LIZLLL(Integer num, boolean z) {
        AbstractC21677719ls abstractC21677719lsLJII = LJII();
        abstractC21677719lsLJII.getClass();
        if (num != null) {
            num.intValue();
            if (z) {
                if (abstractC21677719lsLJII.LIZJ() || abstractC21677719lsLJII.LIZLLL()) {
                    abstractC21677719lsLJII.LJ(num.intValue());
                    return;
                }
                return;
            }
            if (!abstractC21677719lsLJII.LIZJ() || !abstractC21677719lsLJII.LJIIIZ(ActivityStack.getTopActivity()) || !abstractC21677719lsLJII.LJII()) {
                return;
            }
            abstractC21677719lsLJII.LJ(num.intValue());
        }
    }
}
