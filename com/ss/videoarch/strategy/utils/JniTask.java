package com.ss.videoarch.strategy.utils;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.videoarch.strategy.dataCenter.config.LSSettings;
import com.ss.videoarch.strategy.network.ThreadPoolApi;

/* loaded from: classes3.dex */
public class JniTask {
    public ThreadPoolApi mThreadPoolApi = new ThreadPoolApi();

    public static class JniTaskInstance {
        public static final JniTask mInstance = new JniTask();
    }

    public native void nativeStart(boolean z);

    public static JniTask getInstance() {
        return JniTaskInstance.mInstance;
    }

    public void Start() {
        final boolean z = true;
        if (LSSettings.inst().mEnableJniQueue != 1) {
            z = false;
        }
        this.mThreadPoolApi.execute(new Runnable() { // from class: com.ss.videoarch.strategy.utils.JniTask.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                JniTask.this.nativeStart(z);
            }
        });
    }
}
