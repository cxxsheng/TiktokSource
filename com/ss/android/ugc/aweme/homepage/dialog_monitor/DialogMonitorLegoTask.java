package com.ss.android.ugc.aweme.homepage.dialog_monitor;

import X.AnonymousClass1463;
import Y.AConsumerS107S0100000_20;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.manager.DialogMonitorOccasionManager;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class DialogMonitorLegoTask implements LegoTask {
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
        return WorkType.BACKGROUND;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(final Context context) {
        DialogMonitorOccasionManager.LIZ.getClass();
        ThreadUtils.LIZIZ(new Runnable() { // from class: com.ss.android.ugc.aweme.homepage.dialog_monitor.manager.DialogMonitorOccasionManager$startObserve$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Application application;
                DialogMonitorOccasionManager dialogMonitorOccasionManager = DialogMonitorOccasionManager.LIZ;
                DialogMonitorOccasionManager.DialogMonitorOccasion dialogMonitorOccasion = new DialogMonitorOccasionManager.DialogMonitorOccasion(DialogMonitorOccasionManager.DialogMonitorOccasion.Type.COLD_BOOT, null, 6);
                dialogMonitorOccasionManager.getClass();
                DialogMonitorOccasionManager.LJ(dialogMonitorOccasion);
                DialogMonitorOccasionManager.LIZIZ(ActivityStack.getMainActivity());
                Context context2 = context;
                if ((context2 instanceof Application) && (application = (Application) context2) != null) {
                    application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.0XbL
                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityPaused(Activity activity) {
                            Intrinsics.checkNotNullParameter(activity, "activity");
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                            Intrinsics.checkNotNullParameter(activity, "activity");
                            Intrinsics.checkNotNullParameter(outState, "outState");
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityStarted(Activity activity) {
                            Intrinsics.checkNotNullParameter(activity, "activity");
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityStopped(Activity activity) {
                            Intrinsics.checkNotNullParameter(activity, "activity");
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityDestroyed(final Activity activity) {
                            Intrinsics.checkNotNullParameter(activity, "activity");
                            DialogMonitorOccasionManager.LIZ.getClass();
                            if (activity instanceof AnonymousClass1463) {
                                CollectionsKt__MutableCollectionsKt.removeAll((List) DialogMonitorOccasionManager.LJIIJ.getValue(), (Function1) new Function1<WeakReference<AnonymousClass1463>, Boolean>() { // from class: com.ss.android.ugc.aweme.homepage.dialog_monitor.manager.DialogMonitorOccasionManager$removeDetailActivityPageChangeObserver$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Boolean invoke(WeakReference<AnonymousClass1463> weakReference) {
                                        WeakReference<AnonymousClass1463> it = weakReference;
                                        Intrinsics.checkNotNullParameter(it, "it");
                                        return Boolean.valueOf(Intrinsics.areEqual(it.get(), activity));
                                    }
                                });
                            }
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Removed duplicated region for block: B:16:0x0045  */
                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void onActivityResumed(android.app.Activity r7) {
                            /*
                                r6 = this;
                                java.lang.String r0 = "activity"
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                                boolean r0 = r7 instanceof X.InterfaceC848903Dg
                                if (r0 == 0) goto La
                                return
                            La:
                                boolean r0 = com.ss.android.ugc.aweme.homepage.dialog_monitor.manager.DialogMonitorOccasionManager.LJII
                                r4 = 0
                                r5 = 0
                                if (r0 == 0) goto L22
                                com.ss.android.ugc.aweme.homepage.dialog_monitor.manager.DialogMonitorOccasionManager.LJII = r5
                                com.ss.android.ugc.aweme.homepage.dialog_monitor.manager.DialogMonitorOccasionManager r3 = com.ss.android.ugc.aweme.homepage.dialog_monitor.manager.DialogMonitorOccasionManager.LIZ
                                com.ss.android.ugc.aweme.homepage.dialog_monitor.manager.DialogMonitorOccasionManager$DialogMonitorOccasion r2 = new com.ss.android.ugc.aweme.homepage.dialog_monitor.manager.DialogMonitorOccasionManager$DialogMonitorOccasion
                                com.ss.android.ugc.aweme.homepage.dialog_monitor.manager.DialogMonitorOccasionManager$DialogMonitorOccasion$Type r1 = com.ss.android.ugc.aweme.homepage.dialog_monitor.manager.DialogMonitorOccasionManager.DialogMonitorOccasion.Type.HOT_BOOT
                                r0 = 6
                                r2.<init>(r1, r4, r0)
                                r3.getClass()
                                com.ss.android.ugc.aweme.homepage.dialog_monitor.manager.DialogMonitorOccasionManager.LJ(r2)
                            L22:
                                com.ss.android.ugc.aweme.homepage.dialog_monitor.manager.DialogMonitorOccasionManager r0 = com.ss.android.ugc.aweme.homepage.dialog_monitor.manager.DialogMonitorOccasionManager.LIZ
                                r0.getClass()
                                boolean r0 = r7 instanceof X.AnonymousClass1463
                                if (r0 == 0) goto L7b
                                kotlin.Lazy r0 = com.ss.android.ugc.aweme.homepage.dialog_monitor.manager.DialogMonitorOccasionManager.LJIIJ
                                java.lang.Object r1 = r0.getValue()
                                java.util.List r1 = (java.util.List) r1
                                boolean r0 = r1 instanceof java.util.Collection
                                r2 = 1
                                if (r0 == 0) goto L8a
                                r0 = r1
                                java.util.Collection r0 = (java.util.Collection) r0
                                boolean r0 = r0.isEmpty()
                                if (r0 == 0) goto L8a
                            L41:
                                boolean r0 = r7 instanceof androidx.fragment.app.FragmentActivity
                                if (r0 == 0) goto L7b
                                kotlin.jvm.internal.Ref$BooleanRef r4 = new kotlin.jvm.internal.Ref$BooleanRef
                                r4.<init>()
                                r4.element = r2
                                X.0M0g r1 = X.AbstractC21647719h2.w
                                r0 = r7
                                androidx.fragment.app.FragmentActivity r0 = (androidx.fragment.app.FragmentActivity) r0
                                r1.getClass()
                                X.19h2 r3 = X.C565630M0g.LIZ(r0)
                                if (r3 == 0) goto L66
                                r2 = r7
                                androidx.lifecycle.LifecycleOwner r2 = (androidx.lifecycle.LifecycleOwner) r2
                                Y.AObserverS213S0300000_20 r1 = new Y.AObserverS213S0300000_20
                                r0 = 0
                                r1.<init>(r4, r3, r7, r0)
                                r3.ul1(r2, r1)
                            L66:
                                com.ss.android.ugc.aweme.homepage.dialog_monitor.manager.DialogMonitorOccasionManager r0 = com.ss.android.ugc.aweme.homepage.dialog_monitor.manager.DialogMonitorOccasionManager.LIZ
                                r0.getClass()
                                kotlin.Lazy r0 = com.ss.android.ugc.aweme.homepage.dialog_monitor.manager.DialogMonitorOccasionManager.LJIIJ
                                java.lang.Object r1 = r0.getValue()
                                java.util.List r1 = (java.util.List) r1
                                java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
                                r0.<init>(r7)
                                r1.add(r0)
                            L7b:
                                com.ss.android.ugc.aweme.homepage.dialog_monitor.manager.DialogMonitorOccasionManager r0 = com.ss.android.ugc.aweme.homepage.dialog_monitor.manager.DialogMonitorOccasionManager.LIZ
                                r0.getClass()
                                com.ss.android.ugc.aweme.homepage.dialog_monitor.manager.DialogMonitorOccasionManager.LIZIZ(r7)
                                boolean r0 = com.ss.android.ugc.aweme.homepage.dialog_monitor.manager.DialogMonitorOccasionManager.LJI
                                if (r0 == 0) goto La5
                                com.ss.android.ugc.aweme.homepage.dialog_monitor.manager.DialogMonitorOccasionManager.LJI = r5
                                return
                            L8a:
                                java.util.Iterator r1 = r1.iterator()
                            L8e:
                                boolean r0 = r1.hasNext()
                                if (r0 == 0) goto L41
                                java.lang.Object r0 = r1.next()
                                java.lang.ref.Reference r0 = (java.lang.ref.Reference) r0
                                java.lang.Object r0 = r0.get()
                                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)
                                if (r0 == 0) goto L8e
                                goto L7b
                            La5:
                                com.ss.android.ugc.aweme.homepage.dialog_monitor.manager.DialogMonitorOccasionManager.LIZJ(r7)
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C856040XbL.onActivityResumed(android.app.Activity):void");
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityCreated(Activity activity, Bundle bundle) {
                            Intrinsics.checkNotNullParameter(activity, "activity");
                            if (!(activity instanceof InterfaceC848903Dg) && DialogMonitorOccasionManager.LJII) {
                                DialogMonitorOccasionManager.LJII = false;
                                DialogMonitorOccasionManager dialogMonitorOccasionManager2 = DialogMonitorOccasionManager.LIZ;
                                DialogMonitorOccasionManager.DialogMonitorOccasion dialogMonitorOccasion2 = new DialogMonitorOccasionManager.DialogMonitorOccasion(DialogMonitorOccasionManager.DialogMonitorOccasion.Type.WARM_BOOT, null, 6);
                                dialogMonitorOccasionManager2.getClass();
                                DialogMonitorOccasionManager.LJ(dialogMonitorOccasion2);
                            }
                        }
                    });
                }
                AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS107S0100000_20((Function1) AFLambdaS378S0000000_20.get$arr$(153), 37));
            }
        });
    }
}
