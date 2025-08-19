package com.ss.android.ugc.aweme.utils;

import X.C405080Fnj;
import android.R;
import android.app.Activity;
import android.graphics.Color;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.experiment.BottomTabColorChangeOptAB;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class NavigationBarUtil {
    public static final NavigationBarUtil LIZ = new NavigationBarUtil();

    public final int getNavigationBarColorInner(Window window) {
        return window.getNavigationBarColor();
    }

    @JvmStatic
    public static final boolean isNavigationBarLight(Window window) {
        Intrinsics.checkNotNullParameter(window, "<this>");
        return isColorLight(LIZ.getNavigationBarColorInner(window));
    }

    @JvmStatic
    public static final void navigationBarDark(Window window) {
        Intrinsics.checkNotNullParameter(window, "<this>");
        LIZ.setNavigationBarStyleInner(window, ViewCompat.MEASURED_STATE_MASK, Boolean.FALSE);
    }

    @JvmStatic
    public static final void navigationBarLight(Window window) {
        Intrinsics.checkNotNullParameter(window, "<this>");
        LIZ.setNavigationBarStyleInner(window, -1, Boolean.TRUE);
    }

    @JvmStatic
    public static final Boolean isNavigationBarLight(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Window window = activity.getWindow();
        if (window != null) {
            return Boolean.valueOf(isNavigationBarLight(window));
        }
        return null;
    }

    @JvmStatic
    public static final Unit navigationBarDark(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Window window = activity.getWindow();
        if (window != null) {
            navigationBarDark(window);
            return Unit.INSTANCE;
        }
        return null;
    }

    @JvmStatic
    public static final Unit navigationBarLight(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Window window = activity.getWindow();
        if (window != null) {
            navigationBarLight(window);
            return Unit.INSTANCE;
        }
        return null;
    }

    public final int getViewBottomLocation(View view) {
        if (view == null) {
            return 0;
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        return view.getHeight() + iArr[1];
    }

    @JvmStatic
    public static final C405080Fnj getCurrentNavigationBarAttr(Activity activity) {
        boolean z;
        Intrinsics.checkNotNullParameter(activity, "<this>");
        if (Build.VERSION.SDK_INT >= 26) {
            if ((GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow())) & 16) != 0) {
                z = true;
            } else {
                z = false;
            }
            return new C405080Fnj(activity.getWindow().getNavigationBarColor(), z);
        }
        return null;
    }

    @JvmStatic
    public static final boolean hasVirtualNavigationBar(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow());
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
        NavigationBarUtil navigationBarUtil = LIZ;
        if (navigationBarUtil.getViewBottomLocation(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) != navigationBarUtil.getViewBottomLocation(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, R.id.content))) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean isColorLight(int i) {
        if ((Color.red(i) * 0.299d) + (Color.green(i) * 0.587d) + (Color.blue(i) * 0.114d) >= 192.0d) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void recoverNavigationBarAttr(Activity activity, C405080Fnj c405080Fnj) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        if (c405080Fnj == null) {
            return;
        }
        NavigationBarUtil navigationBarUtil = LIZ;
        Window window = activity.getWindow();
        Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
        navigationBarUtil.setNavigationBarStyleInner(window, c405080Fnj.LIZ, Boolean.valueOf(c405080Fnj.LIZIZ));
    }

    @JvmStatic
    public static final void setLightNavigationBarColor(Window window, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(window, "window");
        if (Build.VERSION.SDK_INT >= 26) {
            int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window));
            if (z) {
                Lazy lazy = BottomTabColorChangeOptAB.LIZ;
                if (((Boolean) BottomTabColorChangeOptAB.LIZ.getValue()).booleanValue()) {
                    WindowManager.LayoutParams attributes = window.getAttributes();
                    if ((attributes.flags & 134217728) != 0) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 134217728);
                    }
                    if ((attributes.flags & Integer.MIN_VALUE) == 0) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
                    }
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 134217728);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
                }
                i = iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility | 16;
            } else {
                i = iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility & (-17);
            }
            if (i != iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), i);
            }
        }
    }

    @JvmStatic
    public static final void setNavigationBarColor(Window window, int i, Boolean bool) {
        Intrinsics.checkNotNullParameter(window, "<this>");
        LIZ.setNavigationBarStyleInner(window, i, bool);
    }

    @JvmStatic
    public static final Unit setNavigationBarColor(Activity activity, int i, Boolean bool) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Window window = activity.getWindow();
        if (window != null) {
            setNavigationBarColor(window, i, bool);
            return Unit.INSTANCE;
        }
        return null;
    }

    public final void setNavigationBarStyleInner(Window window, int i, Boolean bool) {
        boolean zIsColorLight;
        if (Build.VERSION.SDK_INT >= 26) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, i);
            if (bool != null) {
                zIsColorLight = bool.booleanValue();
            } else {
                zIsColorLight = isColorLight(i);
            }
            setLightNavigationBarColor(window, zIsColorLight);
        }
    }

    @JvmStatic
    public static final Unit setNavigationBarColor(Fragment fragment, int i, Boolean bool) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            return setNavigationBarColor(activity, i, bool);
        }
        return null;
    }
}
