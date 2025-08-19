package com.ss.android.ugc.aweme.legoImp.task;

import android.app.Activity;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Predicate;
import java.lang.reflect.Field;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PhoneLayoutInflaterLeakProtectTask implements LegoTask {
    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
    public final /* synthetic */ Worker.Result doWork() {
        return LegoTask.CC.$default$doWork(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Condition getCondition() {
        return LegoTask.CC.$default$getCondition(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ int getPriority() {
        return LegoTask.CC.$default$getPriority(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ResourceType getResourceType() {
        return LegoTask.CC.$default$getResourceType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ScheduleType getScheduleType() {
        return LegoTask.CC.$default$getScheduleType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ int getState() {
        return LegoTask.CC.$default$getState(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Worker getWorker() {
        LegoComponent.CC.$default$getWorker(this);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ String key() {
        return getClass().getSimpleName();
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ ProcessType process() {
        return ProcessType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ boolean serialExecute() {
        return LegoTask.CC.$default$serialExecute(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final int targetProcess() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (ABManager.getInstance().getBooleanValue(true, "phone_layout_inflater_leak_protect_ab", 31744, false)) {
            Observable<Activity> observableFilter = AppMonitor.INSTANCE.getActivityDestoryedOb().filter(new Predicate<Activity>() { // from class: X.02NJ
                @Override // io.reactivex.functions.Predicate
                public final boolean test(Activity t2) {
                    Intrinsics.checkNotNullParameter(t2, "t");
                    return Intrinsics.areEqual(t2.getClass().getName(), "com.ss.android.ugc.aweme.main.MainActivity");
                }
            });
            final Function1<Activity, Unit> function1 = new Function1<Activity, Unit>() { // from class: com.ss.android.ugc.aweme.legoImp.task.PhoneLayoutInflaterLeakProtectTask.run.1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Activity activity) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
                    Activity activity2 = activity;
                    PhoneLayoutInflaterLeakProtectTask phoneLayoutInflaterLeakProtectTask = PhoneLayoutInflaterLeakProtectTask.this;
                    Intrinsics.checkNotNull(activity2);
                    phoneLayoutInflaterLeakProtectTask.getClass();
                    Object systemService = activity2.getSystemService("layout_inflater");
                    Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
                    try {
                        Field declaredField = systemService.getClass().getSuperclass().getDeclaredField("mContext");
                        Intrinsics.checkNotNullExpressionValue(declaredField, "getDeclaredField(...)");
                        declaredField.setAccessible(true);
                        declaredField.set(systemService, AppContextManager.INSTANCE.getApplicationContext());
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.pho39", "pro14", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return Unit.INSTANCE;
                }
            };
            Consumer<? super Activity> consumer = new Consumer(function1) { // from class: X.02d3
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(function1, "function");
                    this.a = function1;
                }

                @Override // io.reactivex.functions.Consumer
                public final /* synthetic */ void accept(Object obj) {
                    this.a.invoke(obj);
                }
            };
            final AnonymousClass2 anonymousClass2 = (AnonymousClass2) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.legoImp.task.PhoneLayoutInflaterLeakProtectTask.run.2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    return Unit.INSTANCE;
                }
            };
            observableFilter.subscribe(consumer, new Consumer(anonymousClass2) { // from class: X.02d3
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(anonymousClass2, "function");
                    this.a = anonymousClass2;
                }

                @Override // io.reactivex.functions.Consumer
                public final /* synthetic */ void accept(Object obj) {
                    this.a.invoke(obj);
                }
            });
        }
    }
}
