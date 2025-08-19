package com.ss.android.ugc.aweme.feed_disaster_recovery;

import X.C01R3;
import X.C157000c9;
import android.content.Context;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.exp.FeedDisasterRecoveryExperiment;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.android.ugc.playerkit.peak.DetailPeakInfoHolder;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import java.io.File;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes.dex */
public final class FeedDisasterRecoveryTask implements LegoTask {
    public final String a = "feed_disaster_recovery";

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

    public FeedDisasterRecoveryTask() {
        C01R3 c01r3 = FeedDisasterRecoveryExperiment.LIZ;
        if (FeedDisasterRecoveryExperiment.LIZJ) {
            Observable<Boolean> appEnterBackgroundOb = AppMonitor.INSTANCE.getAppEnterBackgroundOb();
            final Function1<Boolean, Unit> function1 = new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.feed_disaster_recovery.FeedDisasterRecoveryTask$disposable$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    Boolean bool2 = bool;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("app enter background, isAppEnterBackground: ");
                    sb.append(bool2);
                    CrashlyticsWrapper.log("FeedDisasterRecoveryTask", StringBuilderCache.release(sb));
                    if (bool2.booleanValue() && DetailPeakInfoHolder.getInstance().LIZIZ(this.this$0.a)) {
                        FeedDisasterRecoveryDataManager.LIZ();
                    }
                    return Unit.INSTANCE;
                }
            };
            appEnterBackgroundOb.subscribe(new Consumer(function1) { // from class: X.02dJ
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(function1, "function");
                    this.a = function1;
                }

                @Override // io.reactivex.functions.Consumer
                public final /* synthetic */ void accept(Object obj) {
                    this.a.invoke(obj);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        C01R3 c01r3;
        if (C157000c9.LIZ && context != null) {
            Task.callInBackground(new Callable() { // from class: X.02Qj
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    File[] fileArrListFiles;
                    try {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(AppContextManager.INSTANCE.getApplicationContext()).getAbsolutePath());
                        String str = File.separator;
                        sb.append(str);
                        sb.append("keva");
                        sb.append(str);
                        sb.append("repo");
                        File file = new File(StringBuilderCache.release(sb));
                        if (file.exists() && (fileArrListFiles = file.listFiles()) != null) {
                            for (File file2 : fileArrListFiles) {
                                if (file2.isDirectory()) {
                                    String name = file2.getName();
                                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                                    if (StringsKt__StringsJVMKt.startsWith$default(name, "cache_disaster_", false, 2, null)) {
                                        Intrinsics.checkNotNull(file2);
                                        FilesKt__UtilsKt.deleteRecursively(file2);
                                    }
                                }
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.feed_disaster_recovery.FeedDisasterRecoveryTask$deleteOldData$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("deleteOldData error: ");
                        sb2.append(e.getMessage());
                        CrashlyticsWrapper.log(StringBuilderCache.release(sb2));
                    }
                    return Unit.INSTANCE;
                }
            });
        }
        if (FeedDisasterRecoveryExperiment.LIZJ && (c01r3 = (C01R3) FeedDisasterRecoveryExperiment.LIZIZ.getValue()) != null && c01r3.LIZJ()) {
            if (DetailPeakInfoHolder.getInstance().LIZIZ(this.a)) {
                CrashlyticsWrapper.log("FeedDisasterRecoveryTask", "isInValleyPeriod = true");
                FeedDisasterRecoveryDataManager.LIZ();
            } else {
                CrashlyticsWrapper.log("FeedDisasterRecoveryTask", "isInValleyPeriod = false");
            }
        }
    }
}
