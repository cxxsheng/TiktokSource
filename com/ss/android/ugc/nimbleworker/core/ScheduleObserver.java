package com.ss.android.ugc.nimbleworker.core;

import com.ss.android.ugc.nimbleworker.core.task.CacheWrapper;

/* loaded from: classes21.dex */
public interface ScheduleObserver {
    void notifyConfigUpdate();

    void notifyStateChanged();

    void notifyTaskChanged(CacheWrapper cacheWrapper);

    void notifyWorkFinished();
}
