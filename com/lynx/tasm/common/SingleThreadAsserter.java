package com.lynx.tasm.common;

import com.lynx.tasm.base.Assertions;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* loaded from: classes3.dex */
public class SingleThreadAsserter {
    public Thread mThread;

    public void assertNow() {
        boolean z;
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        if (this.mThread == null) {
            this.mThread = threadCurrentThread;
        }
        if (this.mThread == threadCurrentThread) {
            z = true;
        } else {
            z = false;
        }
        Assertions.assertCondition(z);
    }
}
