package com.facebook.common.executors;

import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes21.dex */
public interface HandlerExecutorService extends ScheduledExecutorService {
    boolean isHandlerThread();

    void quit();
}
