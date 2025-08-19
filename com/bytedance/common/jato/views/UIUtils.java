package com.bytedance.common.jato.views;

import android.util.AndroidRuntimeException;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* loaded from: classes17.dex */
public class UIUtils {
    public static void checkRunOnUIThread() {
        if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
        } else {
            throw new ViewCalledFromWrongThreadException("Only the original thread that created a view hierarchy can touch its views.");
        }
    }

    public static final class ViewCalledFromWrongThreadException extends AndroidRuntimeException {
        public ViewCalledFromWrongThreadException(String str) {
            super(str);
        }
    }
}
