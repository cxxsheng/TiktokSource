package com.ss.android.ugc.aweme.timertask;

import Y.AConsumerS106S0100000_19;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.lucky.service.timertask.ITimerSceneService;
import com.bytedance.ug.sdk.lucky.service.timertask.ITimerTask;
import com.bytedance.ug.sdk.lucky.service.timertask.ITimerTaskService;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class TimerTaskServiceImpl implements ITimerTaskService {
    public ConcurrentHashMap<String, ITimerTask> taskList = new ConcurrentHashMap<>();
    public ConcurrentHashMap<String, Disposable> observableList = new ConcurrentHashMap<>();
    public ConcurrentHashMap<String, Long> timeList = new ConcurrentHashMap<>();

    public final ConcurrentHashMap<String, ITimerTask> getTaskList() {
        return this.taskList;
    }

    @Override // com.bytedance.ug.sdk.lucky.service.timertask.ITimerTaskService
    public void init() {
        ALog.i("TimerTaskServiceImpl", "init() ");
    }

    public final void setTaskList(ConcurrentHashMap<String, ITimerTask> concurrentHashMap) {
        Intrinsics.checkNotNullParameter(concurrentHashMap, "<set-?>");
        this.taskList = concurrentHashMap;
    }

    @Override // com.bytedance.ug.sdk.lucky.service.timertask.ITimerTaskService
    public ITimerTask getTimerTask(String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        return this.taskList.get(taskId);
    }

    @Override // com.bytedance.ug.sdk.lucky.service.timertask.ITimerTaskService
    public void cancelTask(ITimerTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        this.taskList.remove(task.getTaskId());
        Disposable disposableRemove = this.observableList.remove(task.getTaskId());
        if (disposableRemove != null) {
            disposableRemove.dispose();
        }
    }

    public final void updateTimerTask(ITimerTask iTimerTask) {
        ALog.i("TimerTaskServiceImpl", "updateTimerTask");
        ITimerSceneService iTimerSceneService = (ITimerSceneService) ServiceManager.get().getService(ITimerSceneService.class);
        HashMap<String, Long> map = new HashMap<>();
        Iterator it = ArrayIteratorKt.iterator(iTimerTask.getTimerScenes());
        while (it.hasNext()) {
            String str = (String) it.next();
            long countingForScene = iTimerSceneService.getCountingForScene(str);
            ConcurrentHashMap<String, Long> concurrentHashMap = this.timeList;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(iTimerTask.getTaskId());
            sb.append(str);
            Long l = concurrentHashMap.get(StringBuilderCache.release(sb));
            Intrinsics.checkNotNull(l);
            map.put(str, Long.valueOf(countingForScene - l.longValue()));
            ConcurrentHashMap<String, Long> concurrentHashMap2 = this.timeList;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(iTimerTask.getTaskId());
            sb2.append(str);
            concurrentHashMap2.put(StringBuilderCache.release(sb2), Long.valueOf(iTimerSceneService.getCountingForScene(str)));
        }
        iTimerTask.onSceneTimeUpdate(map);
    }

    @Override // com.bytedance.ug.sdk.lucky.service.timertask.ITimerTaskService
    public void executeTask(ITimerTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        ALog.i("TestTimerTask", "executeTask");
        ITimerSceneService iTimerSceneService = (ITimerSceneService) ServiceManager.get().getService(ITimerSceneService.class);
        Iterator it = ArrayIteratorKt.iterator(task.getTimerScenes());
        while (it.hasNext()) {
            String str = (String) it.next();
            ConcurrentHashMap<String, Long> concurrentHashMap = this.timeList;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(task.getTaskId());
            sb.append(str);
            concurrentHashMap.put(StringBuilderCache.release(sb), Long.valueOf(iTimerSceneService.getCountingForScene(str)));
        }
        this.taskList.put(task.getTaskId(), task);
        Observable<Long> observableInterval = Observable.interval(task.timeInterval(), TimeUnit.MILLISECONDS);
        final TimerTaskServiceImpl$executeTask$disposable$1 timerTaskServiceImpl$executeTask$disposable$1 = (TimerTaskServiceImpl$executeTask$disposable$1) new Function1<Long, Boolean>() { // from class: com.ss.android.ugc.aweme.timertask.TimerTaskServiceImpl$executeTask$disposable$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Long l) {
                Long it2 = l;
                Intrinsics.checkNotNullParameter(it2, "it");
                return Boolean.valueOf(!AppMonitor.INSTANCE.isAppBackground());
            }
        };
        this.observableList.put(task.getTaskId(), observableInterval.filter(new Predicate(timerTaskServiceImpl$executeTask$disposable$1) { // from class: X.0Ugw
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(timerTaskServiceImpl$executeTask$disposable$1, "function");
                this.a = timerTaskServiceImpl$executeTask$disposable$1;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS492S0200000_19(this, task, 120), 224), new AConsumerS106S0100000_19((Function1) TimerTaskServiceImpl$executeTask$disposable$3.INSTANCE, 224)));
    }
}
