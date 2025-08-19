package com.ss.android.ugc.aweme.globalgray;

import X.AbstractC21678119lw;
import X.C20281614Hj;
import X.C358401Kp;
import X.InterfaceC21678519m0;
import Y.AObjectS48S0000000_45;
import Y.ARunnableS167S0000000_45;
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
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.base.ConfigMode;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes41.dex */
public final class GlobalGrayManagerOp {
    public static final GlobalGrayManagerOp INSTANCE = new GlobalGrayManagerOp();
    public static final GlobalGrayDepend LIZ;
    public static boolean LIZIZ;
    public static long LIZJ;
    public static final TransmitHandler LIZLLL;
    public static final Lazy LJ;
    public static final Lazy LJFF;
    public static final Lazy LJI;
    public static int LJII;
    public static ConfigMode LJIIIIZZ;
    public static int LJIIIZ;
    public static boolean LJIIJ;
    public static final Lazy LJIIJJI;

    public static InterfaceC21678519m0 LJ() {
        return LIZ.LIZIZ(LJFF());
    }

    public static ConfigMode LJFF() {
        GlobalGrayDepend globalGrayDepend = LIZ;
        if (globalGrayDepend.LJIIJ()) {
            return ConfigMode.BASIC_FUNCTION;
        }
        if (globalGrayDepend.isTeenMode()) {
            return ConfigMode.TEEN;
        }
        return ConfigMode.NORMAL;
    }

    public static AbstractC21678119lw LJI() {
        int i = C20281614Hj.LIZ[LJFF().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return (AbstractC21678119lw) LJI.getValue();
                }
                throw new NoWhenBranchMatchedException();
            }
            return (AbstractC21678119lw) LJFF.getValue();
        }
        return (AbstractC21678119lw) LJ.getValue();
    }

    public static boolean LJII() {
        if (C358401Kp.LIZ() && LJ().getEnable() && LIZJ <= LJ().LJ()) {
            return true;
        }
        return false;
    }

    static {
        GlobalGrayDepend globalGrayDependLIZJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(GlobalGrayDepend.class, false);
        if (serviceFromMap != null) {
            globalGrayDependLIZJ = (GlobalGrayDepend) serviceFromMap;
        } else {
            globalGrayDependLIZJ = GlobalGrayDependImpl.LIZJ();
        }
        Intrinsics.checkNotNullExpressionValue(globalGrayDependLIZJ, "getService(...)");
        LIZ = globalGrayDependLIZJ;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "GlobalGrayManagerOp_<clinit>_mainHandler");
        LIZLLL = transmitHandler;
        LJ = LazyKt__LazyJVMKt.lazy(new AObjectS48S0000000_45(1));
        LJFF = LazyKt__LazyJVMKt.lazy(new AObjectS48S0000000_45(2));
        LJI = LazyKt__LazyJVMKt.lazy(new AObjectS48S0000000_45(3));
        LJIIIIZZ = LJFF();
        LJIIIZ = -1;
        LJIIJJI = LazyKt__LazyJVMKt.lazy(new AObjectS48S0000000_45(4));
    }

    public static boolean LJIIIIZZ() {
        if (!LJII()) {
            return false;
        }
        if (Intrinsics.areEqual(LJ().getEffect(), "global") || Intrinsics.areEqual(LJ().LIZIZ(), "global")) {
            return true;
        }
        if (LJI().LIZLLL) {
            return false;
        }
        Activity topActivity = ActivityStack.getTopActivity();
        if (Intrinsics.areEqual(LJ().getEffect(), "tabs")) {
            String currentTabId = LIZ.getCurrentTabId();
            if (LJI().LIZLLL(topActivity) && LJ().LIZLLL(currentTabId)) {
                return true;
            }
        } else if (Intrinsics.areEqual(LJ().LIZIZ(), "home")) {
            if (LJFF() == ConfigMode.TEEN) {
                GlobalGrayDepend globalGrayDepend = LIZ;
                if (!globalGrayDepend.LJFF(topActivity) || !globalGrayDepend.LIZ()) {
                    return false;
                }
                return true;
            }
            if (LJFF() == ConfigMode.BASIC_FUNCTION) {
                return LIZ.LJII(topActivity);
            }
        } else if (Intrinsics.areEqual(LJ().LIZIZ(), "recommend")) {
            if (LJFF() == ConfigMode.TEEN) {
                GlobalGrayDepend globalGrayDepend2 = LIZ;
                if (!globalGrayDepend2.LJFF(topActivity) || !globalGrayDepend2.LIZ() || !globalGrayDepend2.LJ()) {
                    return false;
                }
                return true;
            }
            if (LJFF() == ConfigMode.BASIC_FUNCTION) {
                return LIZ.LJII(topActivity);
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0199  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIL() {
        /*
            Method dump skipped, instructions count: 456
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp.LJIIL():void");
    }

    public static void LJIIJJI(View view) {
        if (view != null) {
            view.setLayerType(0, null);
        }
    }

    public final void tryApplyToDialog(Dialog dialog) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        if (dialog != null && LJIIIIZZ()) {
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
        if (popupWindow != null && LJIIIIZZ()) {
            LIZIZ(popupWindow.getContentView());
        }
    }

    public static void LIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        LJI().getClass();
        GlobalGrayDepend globalGrayDepend = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("apply back from: ");
        sb.append(scene);
        globalGrayDepend.log(StringBuilderCache.release(sb), null);
    }

    public static void LIZIZ(View view) {
        if (view != null) {
            float fLJFF = LJ().LJFF();
            Paint paint = new Paint();
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(fLJFF);
            paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
            view.setLayerType(2, paint);
        }
    }

    public static void LIZLLL(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        LJI().getClass();
        GlobalGrayDepend globalGrayDepend = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("force reset from: ");
        sb.append(scene);
        globalGrayDepend.log(StringBuilderCache.release(sb), null);
    }

    public static void LIZJ(Integer num) {
        AbstractC21678119lw abstractC21678119lwLJI = LJI();
        abstractC21678119lwLJI.getClass();
        INSTANCE.getClass();
        if (!Intrinsics.areEqual(LJ().getEffect(), "global") && !Intrinsics.areEqual(LJ().LIZIZ(), "global") && num != null) {
            num.intValue();
            abstractC21678119lwLJI.LIZIZ.add(num);
            int consumeCount = LJ().getConsumeCount();
            if (consumeCount > 0 && abstractC21678119lwLJI.LIZIZ.size() > consumeCount) {
                abstractC21678119lwLJI.LIZLLL = true;
                abstractC21678119lwLJI.LJ();
                LIZ.log("hasExceedConsumeCount, resetMainActivity", null);
            }
        }
    }

    public static void LJIIJ(boolean z) {
        if (!LIZIZ) {
            LIZ.log("refreshBootTime, not init yet", null);
            return;
        }
        GlobalGrayDepend globalGrayDepend = LIZ;
        LIZJ = globalGrayDepend.LIZLLL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshBootTime: ");
        sb.append(LIZJ);
        sb.append(", ");
        sb.append(LJ());
        globalGrayDepend.log(StringBuilderCache.release(sb), null);
        LJIIIZ(z);
        LIZLLL.post(new ARunnableS167S0000000_45(0));
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0128  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIIZ(boolean r7) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp.LJIIIZ(boolean):void");
    }
}
