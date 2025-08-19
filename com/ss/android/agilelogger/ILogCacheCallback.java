package com.ss.android.agilelogger;

import java.util.Queue;

/* loaded from: classes41.dex */
public interface ILogCacheCallback {
    Queue<LogItem> getCachedLog();

    void notifyCacheLogConsumed();
}
