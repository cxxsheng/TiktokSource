package com.bytedance.commerce.base.util;

import android.os.Bundle;
import android.os.ResultReceiver;
import android.view.inputmethod.InputMethodManager;
import com.bytedance.commerce.base.context.ApplicationUtil;

/* loaded from: classes14.dex */
public final class KeyboardUtil$showSoftInput$2 extends ResultReceiver {
    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        if (i == 1 || i == 3) {
            KeyboardUtil.INSTANCE.getClass();
            Object systemService = ApplicationUtil.INSTANCE.getApplication().getSystemService("input_method");
            if (!(systemService instanceof InputMethodManager)) {
                systemService = null;
            }
            InputMethodManager inputMethodManager = (InputMethodManager) systemService;
            if (inputMethodManager != null) {
                inputMethodManager.toggleSoftInput(0, 0);
            }
        }
    }
}
