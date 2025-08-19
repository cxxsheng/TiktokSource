package com.ss.android.ugc.nimbleworker.scheduler.serial;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes21.dex */
public class ConcurrentSerialControl implements SerialControl {
    public final AtomicBoolean runnableLock = new AtomicBoolean(false);

    @Override // com.ss.android.ugc.nimbleworker.scheduler.serial.SerialControl
    public void release() {
        this.runnableLock.getAndSet(false);
    }

    @Override // com.ss.android.ugc.nimbleworker.scheduler.serial.SerialControl
    public boolean tryAcquire() {
        return this.runnableLock.compareAndSet(false, true);
    }
}
