package com.bytedance.commerce.base.util;

import X.InterfaceC840870Wry;
import android.R;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.context.ApplicationUtil;
import com.bytedance.commerce.base.util.KeyboardUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class KeyboardUtil {
    public static final KeyboardUtil INSTANCE = new KeyboardUtil();
    public static int LIZ;
    public static long LIZIZ;

    public static void LIZLLL() {
        Object systemService = ApplicationUtil.INSTANCE.getApplication().getSystemService("input_method");
        if (!(systemService instanceof InputMethodManager)) {
            systemService = null;
        }
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        if (inputMethodManager != null) {
            inputMethodManager.toggleSoftInput(2, 1);
        }
    }

    public final void hideSoftInput(View view) {
        if (view != null) {
            Object systemService = ApplicationUtil.INSTANCE.getApplication().getSystemService("input_method");
            if (!(systemService instanceof InputMethodManager)) {
                systemService = null;
            }
            InputMethodManager inputMethodManager = (InputMethodManager) systemService;
            if (inputMethodManager != null) {
                inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
            }
        }
    }

    public static int LIZ(Window window) {
        if (window == null) {
            return 0;
        }
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "window.decorView");
        Rect rect = new Rect();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, rect);
        int iAbs = Math.abs(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getBottom() - rect.bottom);
        ScreenUtil screenUtil = ScreenUtil.INSTANCE;
        screenUtil.getClass();
        if (iAbs <= ScreenUtil.LIZ() + screenUtil.getNavigationBarHeight()) {
            LIZ = iAbs;
            return 0;
        }
        return iAbs - LIZ;
    }

    public static void LJ(Window window) {
        if (window != null) {
            View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.content);
            Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById, "window.findViewById(android.R.id.content)");
            Object tag = viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.getTag(-8);
            if (tag instanceof ViewTreeObserver.OnGlobalLayoutListener) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.getViewTreeObserver(), (ViewTreeObserver.OnGlobalLayoutListener) tag);
            }
        }
    }

    public final void LIZIZ(Window window) {
        if (window != null) {
            View currentFocus = window.getCurrentFocus();
            if (currentFocus == null) {
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "window.decorView");
                currentFocus = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.findViewWithTag("keyboardTagView");
                if (currentFocus == null) {
                    currentFocus = new EditText(window.getContext());
                    currentFocus.setTag("keyboardTagView");
                    ((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView).addView(currentFocus, 0, 0);
                }
                currentFocus.requestFocus();
            }
            hideSoftInput(currentFocus);
        }
    }

    public static void LIZJ(final Window window, final InterfaceC840870Wry interfaceC840870Wry) {
        if (window != null && interfaceC840870Wry != null) {
            if ((window.getAttributes().flags & 512) != 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 512);
            }
            View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.content);
            Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById, "window.findViewById(android.R.id.content)");
            final int[] iArr = {LIZ(window)};
            ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0Wrx
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    KeyboardUtil keyboardUtil = KeyboardUtil.INSTANCE;
                    Window window2 = window;
                    keyboardUtil.getClass();
                    int iLIZ = KeyboardUtil.LIZ(window2);
                    if (iArr[0] != iLIZ) {
                        interfaceC840870Wry.LIZ(iLIZ);
                        iArr[0] = iLIZ;
                    }
                }
            };
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.getViewTreeObserver(), onGlobalLayoutListener);
            viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.setTag(-8, onGlobalLayoutListener);
        }
    }
}
