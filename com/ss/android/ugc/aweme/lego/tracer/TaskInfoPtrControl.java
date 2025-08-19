package com.ss.android.ugc.aweme.lego.tracer;

import android.os.SystemClock;
import com.ss.android.ugc.aweme.lego.experiment.LegoDataCacheEnable;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class TaskInfoPtrControl {
    public static final TaskInfoPtrControl INSTANCE = new TaskInfoPtrControl();
    public static final ConcurrentLinkedQueue<TaskInfoPtr> cache = new ConcurrentLinkedQueue<>();

    public final void clear() {
        cache.clear();
    }

    public final TaskInfoPtr create() {
        TaskInfoPtr taskInfoPtrPoll = cache.poll();
        if (taskInfoPtrPoll == null) {
            taskInfoPtrPoll = new TaskInfoPtr();
        }
        taskInfoPtrPoll.setBegin(System.currentTimeMillis());
        taskInfoPtrPoll.setStart(SystemClock.uptimeMillis());
        taskInfoPtrPoll.setCpuStart(SystemClock.currentThreadTimeMillis());
        return taskInfoPtrPoll;
    }

    public final boolean recycle(TaskInfoPtr info) {
        Intrinsics.checkNotNullParameter(info, "info");
        if (!LegoDataCacheEnable.INSTANCE.getEnableReportHelper()) {
            return false;
        }
        info.setName(null);
        info.setTaskClass(null);
        info.setBegin(0L);
        info.setStart(0L);
        info.setEnd(0L);
        info.setCpuStart(0L);
        info.setCpuEnd(0L);
        info.setScheduleType(0);
        info.setResourceType(0);
        info.setPrev(null);
        info.setNext(null);
        ConcurrentLinkedQueue<TaskInfoPtr> concurrentLinkedQueue = cache;
        if (concurrentLinkedQueue.size() >= 64) {
            return false;
        }
        concurrentLinkedQueue.offer(info);
        return true;
    }
}
