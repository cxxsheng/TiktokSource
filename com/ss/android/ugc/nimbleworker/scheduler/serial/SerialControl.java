package com.ss.android.ugc.nimbleworker.scheduler.serial;

/* loaded from: classes21.dex */
public interface SerialControl {
    void release();

    boolean tryAcquire();

    /* renamed from: com.ss.android.ugc.nimbleworker.scheduler.serial.SerialControl$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void release(SerialControl serialControl) {
            if (serialControl != null) {
                serialControl.release();
            }
        }

        public static boolean tryAcquire(SerialControl serialControl) {
            if (serialControl != null) {
                return serialControl.tryAcquire();
            }
            return true;
        }
    }
}
