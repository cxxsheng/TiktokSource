package com.ss.android.ugc.aweme.lancet;

import android.os.Handler;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes45.dex */
public class LifeCycleHookUtils {
    public static void doAddObserver(Handler handler, final Lifecycle lifecycle, final LifecycleObserver lifecycleObserver) {
        handler.post(new Runnable() { // from class: com.ss.android.ugc.aweme.lancet.LifeCycleHookUtils.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                Lifecycle lifecycle2 = lifecycle;
                if (lifecycle2 != null) {
                    lifecycle2.addObserver(lifecycleObserver);
                }
            }
        });
    }
}
