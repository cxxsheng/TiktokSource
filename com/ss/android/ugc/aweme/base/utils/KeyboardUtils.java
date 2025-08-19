package com.ss.android.ugc.aweme.base.utils;

import X.C0XDW;
import X.C0XDY;
import X.C568930MCy;
import X.C840820Wrt;
import android.app.Activity;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.keva.Keva;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class KeyboardUtils {
    public static final List<C0XDW> LIZ;

    static {
        new ArrayList(2);
        LIZ = new ArrayList(2);
        UnitUtils.dp2px(73.0d);
    }

    public static int getKeyBoardHeightInPx() {
        Object value = C568930MCy.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return ((Keva) value).getInt("height", 800);
    }

    public static void LIZIZ(View view) {
        InputMethodManager inputMethodManager = (InputMethodManager) C840820Wrt.LIZJ().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(view, 2);
        }
    }

    public static void dismissKeyboard(View view) {
        InputMethodManager inputMethodManager;
        if (view != null && (inputMethodManager = (InputMethodManager) C840820Wrt.LIZJ().getSystemService("input_method")) != null) {
            inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public static void openKeyboardImplicit(View view) {
        InputMethodManager inputMethodManager = (InputMethodManager) C840820Wrt.LIZJ().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(view, 1);
        }
    }

    public static void saveKeyBoardHeightInPx(int i) {
        Lazy lazy = C568930MCy.LIZ;
        if (i > 0) {
            Object value = C568930MCy.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((Keva) value).storeInt("height", i);
        }
    }

    public static void LIZ(LifecycleOwner lifecycleOwner, View view, C0XDY c0xdy) {
        ((ArrayList) LIZ).add(new C0XDW(lifecycleOwner, view, c0xdy));
    }

    public static void LIZJ(Activity activity, int i, int i2) {
        Window window = activity.getWindow();
        int i3 = window.getAttributes().softInputMode;
        int i4 = i & i2;
        if ((i3 & i2) == i4) {
            return;
        }
        window.setSoftInputMode(i4 ^ ((~i2) & i3));
    }
}
