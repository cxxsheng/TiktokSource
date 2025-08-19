package com.bytedance.ug.sdk.deeplink.interfaces;

import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.util.concurrent.Executor;

/* loaded from: classes3.dex */
public interface IExecutor extends Executor {
    public static final IExecutor DEFAULT = new IExecutor() { // from class: X.0Gwa
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            if (runnable != null) {
                C436030GwY.LIZ.submit(runnable);
            }
        }

        @Override // com.bytedance.ug.sdk.deeplink.interfaces.IExecutor
        public final void executeWithSingleThread(Runnable runnable) {
            if (runnable != null) {
                C436030GwY.LIZ.submit(runnable);
            } else {
                TransmitThreadPoolExecutor transmitThreadPoolExecutor = C436030GwY.LIZ;
            }
        }
    };

    void executeWithSingleThread(Runnable runnable);
}
