package com.ss.android.ugc.aweme.ipc;

import android.app.Activity;
import android.view.View;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ipc.WindowChangeMonitor;

/* loaded from: classes14.dex */
public class WindowChangeMonitor {
    public static volatile boolean cacheAvailable = true;
    public static volatile long lastUpdateTime;

    public static /* synthetic */ WindowInsetsCompat LIZ(View view, WindowInsetsCompat windowInsetsCompat) {
        lambda$listen$0(view, windowInsetsCompat);
        return windowInsetsCompat;
    }

    public static boolean cacheAvailable() {
        if (IPCOptDevAB.INSTANCE.displayFrameInvalidDuration() <= 0) {
            return false;
        }
        if (System.currentTimeMillis() - lastUpdateTime >= r2.displayFrameInvalidDuration()) {
            cacheAvailable = true;
        }
        return cacheAvailable;
    }

    public static void start(Activity activity) {
        if (activity == null || IPCOptDevAB.INSTANCE.displayFrameInvalidDuration() <= 0) {
            return;
        }
        listen(activity);
    }

    public static void listen(Activity activity) {
        if (activity != null && activity.getWindow() != null) {
            ViewCompat.setOnApplyWindowInsetsListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()), new OnApplyWindowInsetsListener() { // from class: X.0WHS
                @Override // androidx.core.view.OnApplyWindowInsetsListener
                public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                    WindowChangeMonitor.LIZ(view, windowInsetsCompat);
                    return windowInsetsCompat;
                }
            });
        }
    }

    public static /* synthetic */ WindowInsetsCompat lambda$listen$0(View view, WindowInsetsCompat windowInsetsCompat) {
        cacheAvailable = false;
        lastUpdateTime = System.currentTimeMillis();
        return windowInsetsCompat;
    }
}
