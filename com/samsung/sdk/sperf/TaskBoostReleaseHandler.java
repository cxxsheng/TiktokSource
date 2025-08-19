package com.samsung.sdk.sperf;

import android.content.Context;
import android.os.Message;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes43.dex */
public class TaskBoostReleaseHandler extends TransmitHandler implements Runnable {
    public CallbackRunnable _d_p;
    public SPerfManager sPerfManager;
    public int type;

    public TaskBoostReleaseHandler(Context context, SPerfManager sPerfManager, int i) {
        super(context.getMainLooper());
        this.sPerfManager = sPerfManager;
        this.type = i;
    }

    public void com_samsung_sdk_sperf_TaskBoostReleaseHandler_fork_by_async_handleMessage(Message message) {
        if (message.what == 15067) {
            run();
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            com_samsung_sdk_sperf_TaskBoostReleaseHandler_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        this.sPerfManager.stopBoost(this.type, PerformanceManager.getPid());
    }

    public void startBoostTimeout(int i) {
        QmiHandler.removeMessages2(this, 15067);
        sendEmptyMessageDelayed(15067, i);
    }
}
