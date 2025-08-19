package com.ss.android.ugc.aweme.preload;

import X.C395190FUs;
import X.C5838029h;
import X.C674802dT;
import android.app.Application;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.experiment.App32BitPreloadOpt;
import com.ss.android.ugc.aweme.experiment.ColdStartBackPreloadOptAB;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

/* loaded from: classes.dex */
public final class FeedPreloadCheckTask implements LegoTask {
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
        return WorkType.MAIN;
    }

    /* loaded from: classes21.dex */
    public static final class LifecycleCallbacks extends C395190FUs {
        public final Lazy a;
        public final Lazy b;

        public LifecycleCallbacks() {
            LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
            this.a = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS324S0000000_26.get$arr$(446));
            this.b = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS325S0000000_27.get$arr$(1339));
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0054  */
        /* JADX WARN: Removed duplicated region for block: B:16:0x007f  */
        @Override // X.C395190FUs, android.app.Application.ActivityLifecycleCallbacks
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onActivityCreated(android.app.Activity r7, android.os.Bundle r8) {
            /*
                r6 = this;
                java.lang.String r0 = "activity"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                kotlin.Lazy r0 = r6.a
                java.lang.Object r0 = r0.getValue()
                java.lang.String r1 = "getValue(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
                com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi r0 = (com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi) r0
                boolean r0 = r0.LJJIJIIJI(r7)
                if (r0 == 0) goto L19
                return
            L19:
                kotlin.Lazy r0 = r6.b
                java.lang.Object r0 = r0.getValue()
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
                com.ss.android.ugc.aweme.services.IMainService r0 = (com.ss.android.ugc.aweme.services.IMainService) r0
                boolean r0 = r0.isMainPage(r7)
                if (r0 != 0) goto L97
                kotlin.Lazy r0 = r6.b
                java.lang.Object r0 = r0.getValue()
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
                com.ss.android.ugc.aweme.services.IMainService r0 = (com.ss.android.ugc.aweme.services.IMainService) r0
                boolean r0 = r0.isSplashAdActivity(r7)
                if (r0 != 0) goto L97
                java.lang.String r2 = "feed_preload_check_task"
                r0 = 1
                X.C1241500iIr.LIZJ(r0, r2)
                kotlin.Lazy r5 = com.ss.android.ugc.aweme.experiment.ColdStartBackPreloadOptAB.LIZIZ
                java.lang.Object r0 = r5.getValue()
                X.029h r0 = (X.C5838029h) r0
                int r1 = r0.LIZIZ()
                r3 = 1
                if (r1 == r3) goto L9f
                r0 = 2
                if (r1 == r0) goto L55
            L54:
                r3 = 0
            L55:
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "mode: "
                r1.append(r0)
                java.lang.Object r0 = r5.getValue()
                X.029h r0 = (X.C5838029h) r0
                int r0 = r0.LIZIZ()
                r1.append(r0)
                java.lang.String r0 = ", result: "
                r1.append(r0)
                r1.append(r3)
                java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                r1 = 4
                java.lang.String r0 = "ColdStartBackPreloadOptAB"
                com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r1, r0, r2)
                if (r3 == 0) goto L97
                X.0igk r4 = new X.0igk
                r4.<init>()
                java.lang.Object r0 = r5.getValue()
                X.029h r0 = (X.C5838029h) r0
                long r2 = r0.LIZ()
                com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = r4.LIZLLL
                X.0igl r0 = r4.LJ
                r1.postDelayed(r0, r2)
                X.C1256330igm.LIZ = r4
            L97:
                android.app.Application r0 = r7.getApplication()
                r0.unregisterActivityLifecycleCallbacks(r6)
                return
            L9f:
                com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader r0 = com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader.LIZ
                r0.getClass()
                boolean r0 = com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader.LJI(r3)
                if (r0 != 0) goto L54
                goto L55
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.preload.FeedPreloadCheckTask.LifecycleCallbacks.onActivityCreated(android.app.Activity, android.os.Bundle):void");
        }
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        if (!C674802dT.LIZ && !App32BitPreloadOpt.LIZ() && ((C5838029h) ColdStartBackPreloadOptAB.LIZIZ.getValue()).LIZIZ() > 0) {
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            if (applicationContext instanceof Application) {
                ((Application) applicationContext).registerActivityLifecycleCallbacks(new LifecycleCallbacks());
            }
        }
    }
}
