package com.ss.android.ugc.nimbleworker;

/* loaded from: classes21.dex */
public interface Task<R> {

    /* renamed from: com.ss.android.ugc.nimbleworker.Task$-CC, reason: invalid class name */
    /* loaded from: classes17.dex */
    public final /* synthetic */ class CC<R> {
        public static int $default$getPriority(Task task) {
            return 0;
        }
    }

    Condition getCondition();

    int getPriority();

    ResourceType getResourceType();

    ScheduleType getScheduleType();

    Worker<R> getWorker();

    String key();
}
