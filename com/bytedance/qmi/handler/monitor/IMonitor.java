package com.bytedance.qmi.handler.monitor;

import android.os.Handler;
import android.os.Message;

/* loaded from: classes21.dex */
public interface IMonitor {

    /* loaded from: classes.dex */
    public enum WorkType {
        MAIN_THREAD,
        ALL_THREAD
    }

    void LIZ(int i);

    void LIZIZ(Handler handler, Message message, long j);

    void LIZJ(int i, Handler handler, int i2, Runnable runnable, Object obj);

    void LIZLLL(Handler handler, Message message);

    WorkType LJ();

    void LJFF(Handler handler, Message message);
}
