package com.ss.android.ugc.bytex.pthread.base.convergence.handler;

import android.os.Message;

/* loaded from: classes21.dex */
public interface IHandlerExecutor {
    void dispatchMessage(Message message);

    IMessageQueue getQueue();

    boolean isCurrentThread();
}
