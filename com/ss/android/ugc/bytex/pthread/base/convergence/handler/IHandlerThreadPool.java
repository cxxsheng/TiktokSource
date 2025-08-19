package com.ss.android.ugc.bytex.pthread.base.convergence.handler;

import android.os.HandlerThread;

/* loaded from: classes21.dex */
public interface IHandlerThreadPool {
    HandlerThread obtain(BusyLevel busyLevel, String str);
}
