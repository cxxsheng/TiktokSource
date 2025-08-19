package com.ss.android.ugc.aweme.legoImp.task;

import X.C1875030ymg;
import android.content.Context;
import com.bytedance.ies.abmock.ConfigurationCallbacks;
import com.ss.android.ugc.aweme.experiment.LaunchConfigTaskOptExperiment;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.global.config.settings.SettingsManagerProxy;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.lego.process.ProcessRuntime;
import com.ss.android.ugc.aweme.setting.SettingManager;
import com.ss.android.ugc.aweme.spi.ISettingsManagerCallbackProvider;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolOptions;
import com.ss.android.ugc.aweme.thread.ThreadPoolType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;

/* loaded from: classes21.dex */
public class SettingsReaderInitTask implements LegoTask {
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
        return 233832439;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BACKGROUND;
    }

    public static class SettingsManagerCallbackProvider implements ISettingsManagerCallbackProvider {
        public static C1875030ymg LIZ;

        public static SettingsManagerCallbackProvider LIZIZ() {
            return new SettingsManagerCallbackProvider();
        }

        @Override // com.ss.android.ugc.aweme.spi.ISettingsManagerCallbackProvider
        public final C1875030ymg LIZ() {
            if (!ProcessRuntime.INSTANCE.checkProcessMulti(233832439)) {
                return null;
            }
            return LIZ;
        }
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.0ymg] */
    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        if (SettingsManagerCallbackProvider.LIZ == null) {
            synchronized (SettingsManagerCallbackProvider.class) {
                SettingsManagerCallbackProvider.LIZ = new ConfigurationCallbacks() { // from class: X.0ymg
                    @Override // com.bytedance.ies.abmock.ConfigurationCallbacks
                    public final void onChanged() {
                        ThreadPoolHelper.createExecutor(ThreadPoolOptions.newBuilder(ThreadPoolType.FIXED).build()).execute(new Runnable() { // from class: X.0ymh
                            @Override // java.lang.Runnable
                            public final void run() {
                                SettingsManagerProxy.inst().notifySettingsChange();
                            }
                        });
                    }
                };
            }
        }
        if (((Boolean) LaunchConfigTaskOptExperiment.LJIIIZ.getValue()).booleanValue()) {
            return;
        }
        CrashlyticsWrapper.log("SettingsReaderInitTask");
        SettingsManagerProxy.inst().addApplicationWatchers();
        SettingManager.inst().getSetSettingCallbackList();
    }
}
