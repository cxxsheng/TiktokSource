package com.bytedance.dux.window;

import X.C0X0A;
import X.C1227850hwq;
import X.C1EI9;
import X.C1I10;
import X.C1I11;
import X.InterfaceC1297170jke;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.Window;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.common.DuxConfig;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.controller.DuxBreakPointController;
import com.bytedance.dux.window.controller.DuxWindowSizeController;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.lang.ref.WeakReference;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class DuxWindowAdaptManager {
    public static final DuxWindowAdaptManager INSTANCE = new DuxWindowAdaptManager();
    public static final DuxBreakPointController LIZ = new DuxBreakPointController();
    public static final DuxWindowSizeController LIZIZ = DuxWindowSizeController.a;

    @Deprecated(message = "无法兼容分屏情况", replaceWith = @ReplaceWith(expression = "getViewBreakPoint(config)", imports = {}))
    public static BreakPointClass LJIIIZ() {
        BreakPointConfig breakPointConfig = new BreakPointConfig((View) null);
        breakPointConfig.setOrientation(1);
        return LJIILIIL(breakPointConfig);
    }

    @Deprecated(message = "无法兼容分屏情况", replaceWith = @ReplaceWith(expression = "getViewBreakPoint(config)", imports = {}))
    public static BreakPointClass LJIIJ() {
        BreakPointConfig breakPointConfig = new BreakPointConfig((View) null);
        breakPointConfig.setOrientation(2);
        return LJIILIIL(breakPointConfig);
    }

    public static int LJIIJJI() {
        Activity activity;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        LIZIZ.getClass();
        WeakReference<Activity> weakReference = DuxWindowSizeController.b;
        if (weakReference != null && (activity = weakReference.get()) != null && (window = activity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            C1I11 c1i11LJ = C1I10.LJ(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
            if (c1i11LJ != null) {
                return c1i11LJ.LIZJ;
            }
            Set<Integer> set = C0X0A.LIZ;
            return C0X0A.LIZIZ(activity, viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getWidth(), viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getHeight()).LIZ;
        }
        return -1;
    }

    public static boolean LJIILJJIL() {
        Activity activity;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        LIZIZ.getClass();
        WeakReference<Activity> weakReference = DuxWindowSizeController.b;
        if (weakReference != null && (activity = weakReference.get()) != null && (window = activity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            C1I11 c1i11LJ = C1I10.LJ(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
            if (c1i11LJ != null) {
                return c1i11LJ.LJI;
            }
            Set<Integer> set = C0X0A.LIZ;
            return C0X0A.LIZIZ(activity, viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getWidth(), viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getHeight()).LIZIZ;
        }
        return false;
    }

    public static boolean LJIILL() {
        Activity activity;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        LIZIZ.getClass();
        WeakReference<Activity> weakReference = DuxWindowSizeController.b;
        if (weakReference != null && (activity = weakReference.get()) != null && (window = activity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            C1I11 c1i11LJ = C1I10.LJ(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
            if (c1i11LJ != null) {
                return c1i11LJ.LJ;
            }
            Set<Integer> set = C0X0A.LIZ;
            if (C0X0A.LIZIZ(activity, viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getWidth(), viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getHeight()).LIZ == 2) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJIIZILJ() {
        Activity activity;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        LIZIZ.getClass();
        WeakReference<Activity> weakReference = DuxWindowSizeController.b;
        if (weakReference != null && (activity = weakReference.get()) != null && (window = activity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            C1I11 c1i11LJ = C1I10.LJ(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
            if (c1i11LJ != null) {
                return c1i11LJ.LJFF;
            }
            Set<Integer> set = C0X0A.LIZ;
            return C0X0A.LIZIZ(activity, viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getWidth(), viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getHeight()).LIZJ;
        }
        return false;
    }

    public static AvailableWindowSize LJI(View view) {
        return LIZIZ.LIZIZ(view);
    }

    public static BreakPointClass LJIILIIL(BreakPointConfig breakPointConfig) {
        return LIZ.LIZJ(breakPointConfig);
    }

    public static void LIZJ(OnBreakPointChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        DuxBreakPointController duxBreakPointController = LIZ;
        duxBreakPointController.getClass();
        duxBreakPointController.c.add(listener);
    }

    public static void LJIJ(Observer observer) {
        if (observer == null) {
            return;
        }
        LIZ.LJ(observer);
    }

    public static void LJIJI(OnBreakPointChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        DuxBreakPointController duxBreakPointController = LIZ;
        duxBreakPointController.getClass();
        duxBreakPointController.c.remove(listener);
    }

    public static void LJIJJ(Observer observer) {
        if (observer == null) {
            return;
        }
        LIZIZ.LIZJ(observer);
    }

    public static AvailableWindowSize LJII(Context context) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        if (context instanceof Activity) {
            Window window = ((Activity) context).getWindow();
            if (window != null) {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            }
            return LJI(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
        }
        return LJI(null);
    }

    public static int LJIIIIZZ(FragmentActivity fragmentActivity) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window;
        LIZIZ.getClass();
        if (fragmentActivity != null && (window = fragmentActivity.getWindow()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        }
        return C1I10.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView).LJIIJ;
    }

    public static int LJIIL(Activity activity) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window;
        LIZIZ.getClass();
        if (activity != null && (window = activity.getWindow()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        }
        return C1I10.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView).LIZJ;
    }

    public static boolean LJIILLIIL(Activity activity) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window;
        LIZIZ.getClass();
        if (activity != null && (window = activity.getWindow()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        }
        return C1I10.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView).LJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0054  */
    @kotlin.Deprecated(message = "推荐业务自己计算", replaceWith = @kotlin.ReplaceWith(expression = "calculateBaseGridColumnWidth(sizeInPx, baseGridConfig)", imports = {}))
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static float LJFF(com.bytedance.dux.window.bean.BreakPointConfig r6) {
        /*
            com.bytedance.dux.window.controller.DuxBreakPointController r4 = com.bytedance.dux.window.DuxWindowAdaptManager.LIZ
            r4.getClass()
            if (r6 == 0) goto L54
            android.view.View r0 = r6.LIZ
            if (r0 == 0) goto L54
            boolean r1 = r0.isAttachedToWindow()
            r0 = 1
            if (r1 != r0) goto L54
        L12:
            java.lang.String r5 = "baseGridConfig"
            if (r0 == 0) goto L56
            java.util.List<com.bytedance.dux.window.bean.BreakPointClass> r0 = com.bytedance.dux.window.bean.BreakPointConfig.LIZLLL
            int r0 = r6.LIZJ
            boolean r0 = X.C10M7.LIZ(r0)
            if (r0 == 0) goto L49
            com.bytedance.dux.window.controller.DuxWindowSizeController r1 = com.bytedance.dux.window.controller.DuxWindowSizeController.a
            android.view.View r0 = r6.LIZ
            com.bytedance.dux.window.bean.AvailableWindowSize r0 = r1.LIZIZ(r0)
            int r3 = r0.LIZJ
        L2a:
            com.bytedance.dux.window.bean.BreakPointClass r1 = r4.LIZJ(r6)
            com.bytedance.dux.window.DuxWindowAdaptManager r0 = com.bytedance.dux.window.DuxWindowAdaptManager.INSTANCE
            X.0VsG r2 = r1.LIZIZ
            r0.getClass()
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r5)
            int r0 = r2.LIZJ
            int r1 = r2.LIZIZ
            int r2 = r2.LIZ
            int r0 = r0 * 2
            int r3 = r3 - r0
            int r0 = r2 + (-1)
            int r0 = r0 * r1
            int r3 = r3 - r0
            float r1 = (float) r3
            float r0 = (float) r2
            float r1 = r1 / r0
            return r1
        L49:
            com.bytedance.dux.window.controller.DuxWindowSizeController r1 = com.bytedance.dux.window.controller.DuxWindowSizeController.a
            android.view.View r0 = r6.LIZ
            com.bytedance.dux.window.bean.AvailableWindowSize r0 = r1.LIZIZ(r0)
            int r3 = r0.LIZLLL
            goto L2a
        L54:
            r0 = 0
            goto L12
        L56:
            java.lang.Float r0 = r4.a
            if (r0 != 0) goto L87
            com.bytedance.dux.window.controller.DuxWindowSizeController r0 = com.bytedance.dux.window.controller.DuxWindowSizeController.a
            r1 = 0
            com.bytedance.dux.window.bean.AvailableWindowSize r0 = r0.LIZIZ(r1)
            int r3 = r0.LIZJ
            com.bytedance.dux.window.bean.BreakPointClass r1 = r4.LIZJ(r1)
            com.bytedance.dux.window.DuxWindowAdaptManager r0 = com.bytedance.dux.window.DuxWindowAdaptManager.INSTANCE
            X.0VsG r2 = r1.LIZIZ
            r0.getClass()
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r5)
            int r0 = r2.LIZJ
            int r1 = r2.LIZIZ
            int r2 = r2.LIZ
            int r0 = r0 * 2
            int r3 = r3 - r0
            int r0 = r2 + (-1)
            int r0 = r0 * r1
            int r3 = r3 - r0
            float r1 = (float) r3
            float r0 = (float) r2
            float r1 = r1 / r0
            java.lang.Float r0 = java.lang.Float.valueOf(r1)
            r4.a = r0
        L87:
            float r1 = r0.floatValue()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.dux.window.DuxWindowAdaptManager.LJFF(com.bytedance.dux.window.bean.BreakPointConfig):float");
    }

    public static Observer LIZ(BreakPointConfig config, OnBreakPointChangeListener listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        return LIZIZ(config, false, listener);
    }

    public static Observer LIZIZ(BreakPointConfig config, boolean z, OnBreakPointChangeListener listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        return LIZ.LIZ(config, z, listener);
    }

    public static Observer LJ(C1227850hwq windowSizeConfig, boolean z, InterfaceC1297170jke listener) {
        Intrinsics.checkNotNullParameter(windowSizeConfig, "windowSizeConfig");
        Intrinsics.checkNotNullParameter(listener, "listener");
        return LIZIZ.LIZ(windowSizeConfig, z, listener);
    }

    public static void LJIJJLI(Activity activity, Rect rect, Rect oldRect) {
        Activity activity2;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2;
        WeakReference<Activity> weakReference;
        Activity activity3;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(rect, "rect");
        Intrinsics.checkNotNullParameter(oldRect, "oldRect");
        DuxBreakPointController duxBreakPointController = LIZ;
        duxBreakPointController.getClass();
        WeakReference<Activity> weakReference2 = duxBreakPointController.b;
        Activity activity4 = null;
        if (weakReference2 != null) {
            activity2 = weakReference2.get();
        } else {
            activity2 = null;
        }
        if (!Intrinsics.areEqual(activity2, activity)) {
            duxBreakPointController.b = new WeakReference<>(activity);
        }
        if (!DuxConfig.LIZ && !DuxConfig.LIZIZ) {
            C1EI9.LIZIZ("DuxBreakPointController", "updateWindowSize：only support pad or fold!", null);
            if (DuxConfig.LIZ() && (weakReference = duxBreakPointController.b) != null && weakReference.get() != null) {
                WeakReference<Activity> weakReference3 = duxBreakPointController.b;
                if (weakReference3 != null) {
                    activity3 = weakReference3.get();
                } else {
                    activity3 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(activity3, "Dux屏幕尺寸监听使用不规范：only support pad or fold!", 0));
            }
        } else {
            Window window = activity.getWindow();
            if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null && C1I10.LJFF(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) == null) {
                duxBreakPointController.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 3, rect, oldRect);
            }
        }
        DuxWindowSizeController duxWindowSizeController = LIZIZ;
        if (!Intrinsics.areEqual(duxBreakPointController, duxWindowSizeController)) {
            duxWindowSizeController.getClass();
            WeakReference<Activity> weakReference4 = DuxWindowSizeController.b;
            if (weakReference4 != null) {
                activity4 = weakReference4.get();
            }
            if (!Intrinsics.areEqual(activity4, activity)) {
                DuxWindowSizeController.b = new WeakReference<>(activity);
            }
            Window window2 = activity.getWindow();
            if (window2 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null && C1I10.LJII(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2) == null) {
                duxWindowSizeController.LIZLLL(rect, oldRect, viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2);
            }
        }
    }

    public static Observer LIZLLL(View view, int i, boolean z, InterfaceC1297170jke listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1227850hwq c1227850hwq = new C1227850hwq(view);
        c1227850hwq.LIZIZ = i;
        return LJ(c1227850hwq, z, listener);
    }
}
