package com.bytedance.classroom.hostapi.foundation.base;

import java.util.concurrent.ExecutorService;

/* loaded from: classes14.dex */
public interface IBaseHostExecutors {
    ExecutorService cpuExecutors();

    ExecutorService ioExecutors();

    ExecutorService singleThreadExecutors();
}
