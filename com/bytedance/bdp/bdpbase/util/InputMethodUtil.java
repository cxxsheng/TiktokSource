package com.bytedance.bdp.bdpbase.util;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes24.dex */
public class InputMethodUtil {
    public static long sLastShowKeyboardCalledTime;

    public static void hideSoftKeyboard(Activity activity) {
        if (activity != null) {
            InputMethodManager inputMethodManager = (InputMethodManager) activity.getApplication().getSystemService("input_method");
            View currentFocus = activity.getCurrentFocus();
            if (currentFocus != null) {
                inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
            }
        }
    }

    public static void hideSoftKeyboardIfNotShowAgain(final Activity activity) {
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "InputMethodUtil_hideSoftKeyboardIfNotShowAgain");
        transmitHandler.postDelayed(new Runnable() { // from class: com.bytedance.bdp.bdpbase.util.InputMethodUtil.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (System.currentTimeMillis() - InputMethodUtil.sLastShowKeyboardCalledTime > 200) {
                    InputMethodUtil.hideSoftKeyboard(activity);
                }
            }
        }, 200L);
    }

    public static void showSoftKeyboard(final View view, final Context context) {
        sLastShowKeyboardCalledTime = System.currentTimeMillis();
        if (view.requestFocus()) {
            TransmitHandler transmitHandler = new TransmitHandler();
            QmiHandler.setName2(transmitHandler, "InputMethodUtil_showSoftKeyboard");
            transmitHandler.post(new Runnable() { // from class: com.bytedance.bdp.bdpbase.util.InputMethodUtil.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    ((InputMethodManager) context.getSystemService("input_method")).showSoftInput(view, 1);
                }
            });
        }
    }

    public static void showSoftKeyboardWeakly(final View view, final Context context) {
        sLastShowKeyboardCalledTime = System.currentTimeMillis();
        if (view.isFocused()) {
            TransmitHandler transmitHandler = new TransmitHandler();
            QmiHandler.setName2(transmitHandler, "InputMethodUtil_showSoftKeyboardWeakly");
            transmitHandler.post(new Runnable() { // from class: com.bytedance.bdp.bdpbase.util.InputMethodUtil.3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    ((InputMethodManager) context.getSystemService("input_method")).showSoftInput(view, 1);
                }
            });
        }
    }

    public static void hideSoftKeyboard(EditText editText, Context context) {
        if (editText != null) {
            ((InputMethodManager) context.getSystemService("input_method")).hideSoftInputFromWindow(editText.getWindowToken(), 0);
        }
    }
}
