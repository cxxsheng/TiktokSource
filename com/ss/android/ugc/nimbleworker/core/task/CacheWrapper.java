package com.ss.android.ugc.nimbleworker.core.task;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Task;
import com.ss.android.ugc.nimbleworker.condition.DynamicCondition;
import com.ss.android.ugc.nimbleworker.core.CacheIndex;
import com.ss.android.ugc.nimbleworker.core.DelayTime;
import com.ss.android.ugc.nimbleworker.scheduler.serial.SerialControl;
import com.ss.android.ugc.nimbleworker.scheduler.session.SessionStrategy;
import com.ss.android.ugc.nimbleworker.stage.StageOrder;
import com.ss.android.ugc.nimbleworker.task.Delegate;
import com.ss.android.ugc.nimbleworker.task.IgnoreSessionWrapper;
import com.ss.android.ugc.nimbleworker.task.RunnableSession;
import com.ss.android.ugc.nimbleworker.task.Serial;
import com.ss.android.ugc.nimbleworker.task.State;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes21.dex */
public abstract class CacheWrapper implements Task, State, RunnableSession, CacheIndex, StageOrder, DelayTime, Serial, Delegate, Runnable, IgnoreSessionWrapper {
    public static final AtomicInteger I_CREATOR = new AtomicInteger(0);
    public CallbackRunnable _d_p;
    public volatile DynamicCondition dynamicCondition;
    public volatile DynamicConditionProvider dynamicConditionProvider;
    public volatile Executor executor;
    public volatile RunnableProvider runnableProvider;
    public volatile SessionStrategyProvider sessionStrategyProvider;
    public final AtomicBoolean scheduled = new AtomicBoolean(false);
    public volatile int order = 0;
    public volatile long sessionParent = -1;
    public volatile long sessionKey = -1;
    public volatile long sessionLevel = -1;
    public volatile long sessionStrategy = -1;
    public volatile int reschedule = 0;
    public final AtomicInteger dynamicConditionChecker = new AtomicInteger(0);
    public final int index = I_CREATOR.incrementAndGet();

    public interface DynamicConditionProvider {
        DynamicCondition getCondition(String str);
    }

    public interface RunnableProvider {
        void run();
    }

    public interface SessionStrategyProvider {
        boolean overrideImmediately();

        SessionStrategy sessionStrategy();
    }

    @Override // com.ss.android.ugc.nimbleworker.Task
    public /* synthetic */ int getPriority() {
        return Task.CC.$default$getPriority(this);
    }

    @Override // com.ss.android.ugc.nimbleworker.task.Serial
    public /* synthetic */ SerialControl getSerial() {
        return Serial.CC.$default$getSerial(this);
    }

    @Override // com.ss.android.ugc.nimbleworker.core.DelayTime
    public /* synthetic */ long getStartNanoTime() {
        return DelayTime.CC.$default$getStartNanoTime(this);
    }

    public abstract Condition getTaskCondition();

    public int getTaskOrder() {
        return 0;
    }

    public abstract ResourceType getTaskResourceType();

    public abstract ScheduleType getTaskScheduleType();

    public final Executor getExecutor() {
        return this.executor;
    }

    @Override // com.ss.android.ugc.nimbleworker.core.CacheIndex
    public final int getIndex() {
        return this.index;
    }

    public final int getReschedule() {
        return this.reschedule;
    }

    @Override // com.ss.android.ugc.nimbleworker.task.RunnableSession
    public final long getSessionKey() {
        return this.sessionKey;
    }

    @Override // com.ss.android.ugc.nimbleworker.task.RunnableSession
    public final long getSessionLevel() {
        return this.sessionLevel;
    }

    @Override // com.ss.android.ugc.nimbleworker.task.RunnableSession
    public final long getSessionParent() {
        return this.sessionParent;
    }

    @Override // com.ss.android.ugc.nimbleworker.task.RunnableSession
    public final long getSessionStrategy() {
        return this.sessionStrategy;
    }

    public final void recycle() {
        DynamicCondition dynamicCondition = this.dynamicCondition;
        if (dynamicCondition != null) {
            dynamicCondition.recycle();
        }
    }

    public final boolean checkScheduled() {
        return !this.scheduled.compareAndSet(false, true);
    }

    @Override // com.ss.android.ugc.nimbleworker.stage.StageOrder
    public final int getOrder() {
        int taskOrder = getTaskOrder();
        if (taskOrder != 0) {
            return taskOrder;
        }
        return this.order;
    }

    @Override // com.ss.android.ugc.nimbleworker.task.State
    public final int getState() {
        Condition condition = getCondition();
        if (condition != null) {
            return condition.getState();
        }
        return 1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RunnableProvider runnableProvider = this.runnableProvider;
        if (runnableProvider != null) {
            runnableProvider.run();
        }
        this.runnableProvider = null;
    }

    @Override // com.ss.android.ugc.nimbleworker.Task
    public final ResourceType getResourceType() {
        SessionStrategyProvider sessionStrategyProvider = this.sessionStrategyProvider;
        if (sessionStrategyProvider != null) {
            ResourceType taskResourceType = getTaskResourceType();
            ResourceType resourceType = ResourceType.MAIN;
            if (taskResourceType == resourceType) {
                return resourceType;
            }
            if (!sessionStrategyProvider.overrideImmediately() && getTaskScheduleType() == ScheduleType.IMMEDIATELY) {
                ResourceType taskResourceType2 = getTaskResourceType();
                ResourceType resourceType2 = ResourceType.DIRECT;
                if (taskResourceType2 == resourceType2) {
                    return resourceType2;
                }
            }
            ResourceType resourceType3 = sessionStrategyProvider.sessionStrategy().resourceType(getSessionLevel());
            if (resourceType3 != null) {
                return resourceType3;
            }
        }
        return getTaskResourceType();
    }

    @Override // com.ss.android.ugc.nimbleworker.Task
    public final ScheduleType getScheduleType() {
        SessionStrategyProvider sessionStrategyProvider = this.sessionStrategyProvider;
        if (sessionStrategyProvider != null) {
            if (!sessionStrategyProvider.overrideImmediately()) {
                ScheduleType taskScheduleType = getTaskScheduleType();
                ScheduleType scheduleType = ScheduleType.IMMEDIATELY;
                if (taskScheduleType == scheduleType && (getTaskResourceType() == ResourceType.MAIN || getTaskResourceType() == ResourceType.DIRECT)) {
                    return scheduleType;
                }
            }
            ScheduleType scheduleType2 = sessionStrategyProvider.sessionStrategy().scheduleType(getSessionLevel());
            if (scheduleType2 != null) {
                return scheduleType2;
            }
        }
        return getTaskScheduleType();
    }

    @Override // com.ss.android.ugc.nimbleworker.Task
    public final Condition getCondition() {
        if (this.dynamicConditionChecker.get() < 2) {
            while (true) {
                if (this.dynamicConditionChecker.compareAndSet(0, 1)) {
                    if (this.dynamicConditionProvider != null) {
                        this.dynamicCondition = this.dynamicConditionProvider.getCondition(key());
                    }
                    this.dynamicConditionChecker.compareAndSet(1, 2);
                } else if (this.dynamicConditionChecker.get() > 1) {
                    break;
                }
            }
        }
        DynamicCondition dynamicCondition = this.dynamicCondition;
        if (dynamicCondition != null) {
            dynamicCondition.setCondition(getTaskCondition());
            return dynamicCondition;
        }
        return getTaskCondition();
    }

    public final void setDynamicConditionProvider(DynamicConditionProvider dynamicConditionProvider) {
        this.dynamicConditionProvider = dynamicConditionProvider;
    }

    public final void setExecutor(Executor executor) {
        this.executor = executor;
    }

    public final void setOrder(int i) {
        this.order = i;
    }

    public final void setReschedule(int i) {
        this.reschedule = i;
    }

    public final void setRunnableProvider(RunnableProvider runnableProvider) {
        this.runnableProvider = runnableProvider;
    }

    public final void setSessionKey(long j) {
        this.sessionKey = j;
    }

    public final void setSessionLevel(long j) {
        this.sessionLevel = j;
    }

    public final void setSessionStrategy(long j) {
        this.sessionStrategy = j;
    }

    public final void setSessionStrategyProvider(SessionStrategyProvider sessionStrategyProvider) {
        this.sessionStrategyProvider = sessionStrategyProvider;
    }

    public final void setSession(long j, long j2, long j3, long j4) {
        this.sessionKey = j2;
        this.sessionParent = j;
        this.sessionLevel = j3;
        this.sessionStrategy = j4;
    }
}
