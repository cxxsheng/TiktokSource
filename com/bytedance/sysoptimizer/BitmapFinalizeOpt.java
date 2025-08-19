package com.bytedance.sysoptimizer;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* loaded from: classes3.dex */
public class BitmapFinalizeOpt {
    public static native int nStart();

    public static int start(Context context, boolean z) {
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            if (z) {
                ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: com.bytedance.sysoptimizer.BitmapFinalizeOpt.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        while (true) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(1024, 1024, Bitmap.Config.ARGB_8888).setPixel(0, 0, ViewCompat.MEASURED_SIZE_MASK);
                            SystemClock.sleep(1L);
                        }
                    }
                }));
            }
            return nStart();
        }
        return -1;
    }
}
