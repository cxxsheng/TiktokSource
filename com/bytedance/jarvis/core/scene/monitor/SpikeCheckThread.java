package com.bytedance.jarvis.core.scene.monitor;

import Y.ARunnableS155S0000000_27;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.LockSupport;

/* loaded from: classes21.dex */
public class SpikeCheckThread {
    public static final AtomicBoolean LIZ = new AtomicBoolean();
    public static final PthreadThreadV2 LIZIZ = new PthreadThreadV2(new ARunnableS155S0000000_27(80), "SpikeCheckThread");

    public static native void nativeCheck();

    public static /* synthetic */ void LIZ() {
        while (true) {
            LockSupport.parkNanos(TimeUnit.SECONDS.toNanos(1L));
            nativeCheck();
        }
    }
}
