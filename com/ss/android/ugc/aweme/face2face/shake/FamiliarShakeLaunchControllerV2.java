package com.ss.android.ugc.aweme.face2face.shake;

import X.C2246981CqL;
import Y.AConsumerS135S0100000_48;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.experiment.NewUserFirstLaunchOptAB;
import com.ss.android.ugc.aweme.face2face.shake.FamiliarShakeStateObserver;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Predicate;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes44.dex */
public final class FamiliarShakeLaunchControllerV2 implements ByteXGenericLifecycleObserver {
    public final LifecycleOwner a;
    public Disposable b;
    public ActivityStack.OnAppBackGroundListener c;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    public final void LIZ() {
        C2246981CqL.LIZ("init v2");
        int i = FamiliarShakeManager.LIZ;
        if (!FamiliarShakeManager.LIZJ) {
            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS879S0100000_48(this, 98));
        } else {
            FamiliarShakeStateObserver.a.LIZ();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        this.b = null;
        this.a.getLifecycle().removeObserver(this);
        ActivityStack.OnAppBackGroundListener onAppBackGroundListener = this.c;
        if (onAppBackGroundListener != null) {
            ActivityStack.removeAppBackGroundListener(onAppBackGroundListener);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onCreate() {
        if (this.c == null) {
            this.c = new ActivityStack.OnAppBackGroundListener() { // from class: X.1Cvu
                @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
                public final void onAppForeground() {
                }

                @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
                public final void onAppBackground() {
                    Disposable disposable = this.a.b;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                }
            };
        }
        ActivityStack.addAppBackGroundListener(this.c);
        if (!NewUserFirstLaunchOptAB.LIZIZ() && !ABManager.getInstance().getBooleanValue(true, "familiar_shake_opt_enable", 31744, false)) {
            LIZIZ();
            return;
        }
        Lego.Transaction transaction = Lego.INSTANCE.transaction();
        transaction.add(new LegoTask() { // from class: com.ss.android.ugc.aweme.face2face.shake.FamiliarShakeLaunchControllerV2.onCreate.2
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
            public final /* synthetic */ int targetProcess() {
                return LegoComponent.CC.$default$targetProcess(this);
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
                FamiliarShakeLaunchControllerV2.this.LIZIZ();
            }
        });
        transaction.commit();
    }

    public final void LIZIZ() {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Observable<Long> observableTake = Observable.interval(2L, 2L, TimeUnit.SECONDS).take(5L);
        final Function1<Long, Boolean> function1 = new Function1<Long, Boolean>() { // from class: com.ss.android.ugc.aweme.face2face.shake.FamiliarShakeLaunchControllerV2$doOnExpValid$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Long l) {
                Long it = l;
                Intrinsics.checkNotNullParameter(it, "it");
                return Boolean.valueOf(booleanRef.element);
            }
        };
        this.b = observableTake.takeUntil(new Predicate(function1) { // from class: X.1Cvv
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(function1, "function");
                this.a = function1;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).doOnDispose(new Action() { // from class: X.1Cvt
            @Override // io.reactivex.functions.Action
            public final void run() {
                FamiliarShakeStateObserver.a.LIZ();
            }
        }).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(booleanRef, 86), 19), new AConsumerS135S0100000_48((Function1) AFLambdaS356S0000000_4.get$arr$(266), 19));
    }

    public FamiliarShakeLaunchControllerV2(FragmentActivity lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = lifecycleOwner;
    }
}
