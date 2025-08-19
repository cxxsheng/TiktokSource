package com.ss.android.ugc.aweme.watch_video_task;

import X.C1146340fpN;
import X.C1146410fpU;
import X.C1146450fpY;
import X.C19AW;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.watch_video_task.model.TaskState;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class HomepageWatchVideoManager implements ByteXGenericLifecycleObserver {
    public static final Lazy<Keva> e = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(530));
    public boolean a;
    public CountDownTask b;
    public C19AW c;
    public boolean d;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        } else if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        this.a = true;
        throw null;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        CountDownTask countDownTask = this.b;
        if (countDownTask != null) {
            countDownTask.LIZ();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        if (this.b != null) {
            ALog.d("HomepageWatchVideoManager", "mainActivity in background, try pause task");
            CountDownTask countDownTask = this.b;
            if (countDownTask != null) {
                countDownTask.LIZJ();
            }
        }
    }

    public final C1146410fpU LIZ(C1146340fpN taskData) {
        Intrinsics.checkNotNullParameter(taskData, "taskData");
        throw null;
    }

    public final boolean LIZJ(C1146340fpN taskData) {
        Intrinsics.checkNotNullParameter(taskData, "taskData");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scheduleTask, taskData=");
        sb.append(taskData);
        ALog.d("HomepageWatchVideoManager", StringBuilderCache.release(sb));
        if (this.a) {
            ALog.d("HomepageWatchVideoManager", "scheduleTask, task manager is destroyed");
            return false;
        }
        throw null;
    }

    public final void LIZIZ(boolean z) {
        TaskState state;
        long j;
        C1146450fpY c1146450fpY = TaskState.Companion;
        CountDownTask countDownTask = this.b;
        if (countDownTask == null || (state = countDownTask.LIZIZ().LIZIZ) == null) {
            state = TaskState.ERROR;
        }
        c1146450fpY.getClass();
        Intrinsics.checkNotNullParameter(state, "state");
        boolean z2 = true;
        if (!C1146450fpY.LIZ(state) && state != TaskState.ERROR) {
            z2 = false;
        }
        CountDownTask countDownTask2 = this.b;
        if (countDownTask2 != null) {
            j = countDownTask2.LIZIZ().LIZ;
            if (j <= 0 || z2) {
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("time", Double.valueOf(j / 1000.0d));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("fresh_task_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.watch_video_task.HomepageWatchVideoManager", "com.ss.android.ugc.aweme.watch_video_task.HomepageWatchVideoManager", "mobFreshTaskShow", "(Z)V", "0");
        }
        j = 0;
        if (!z) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("time", Double.valueOf(j / 1000.0d));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("fresh_task_show", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.watch_video_task.HomepageWatchVideoManager", "com.ss.android.ugc.aweme.watch_video_task.HomepageWatchVideoManager", "mobFreshTaskShow", "(Z)V", "0");
    }
}
