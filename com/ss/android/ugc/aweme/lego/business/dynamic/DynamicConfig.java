package com.ss.android.ugc.aweme.lego.business.dynamic;

import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Task;
import com.ss.android.ugc.nimbleworker.Worker;

/* loaded from: classes21.dex */
public interface DynamicConfig {
    public static final Task<?> DISABLE_TASK = new Task<Object>() { // from class: com.ss.android.ugc.aweme.lego.business.dynamic.DynamicConfig.1
        @Override // com.ss.android.ugc.nimbleworker.Task
        public Condition getCondition() {
            return null;
        }

        @Override // com.ss.android.ugc.nimbleworker.Task
        public final /* synthetic */ int getPriority() {
            return Task.CC.$default$getPriority(this);
        }

        @Override // com.ss.android.ugc.nimbleworker.Task
        public ResourceType getResourceType() {
            return null;
        }

        @Override // com.ss.android.ugc.nimbleworker.Task
        public ScheduleType getScheduleType() {
            return null;
        }

        @Override // com.ss.android.ugc.nimbleworker.Task
        public Worker<Object> getWorker() {
            return null;
        }

        @Override // com.ss.android.ugc.nimbleworker.Task
        public String key() {
            return null;
        }
    };

    Task<?> getDynamicTask(Task<?> task);
}
