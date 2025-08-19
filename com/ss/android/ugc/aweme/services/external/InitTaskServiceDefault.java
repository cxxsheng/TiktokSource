package com.ss.android.ugc.aweme.services.external;

import X.InterfaceC2221041Bpb;
import android.content.Context;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.lego.common.Triggerconverter;
import com.ss.android.ugc.aweme.lego.extensions.PluginLegoTask;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class InitTaskServiceDefault implements IInitTaskService {
    @Override // com.ss.android.ugc.aweme.services.external.IInitTaskService
    public void avCameraInitManagerInit(int i, boolean z, boolean z2) {
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInitTaskService
    public void avCameraInitManagerInit(boolean z, boolean z2, int i, boolean z3, boolean z4) {
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInitTaskService
    public List<InterfaceC2221041Bpb> getAVStorageList() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInitTaskService
    public void init(int i, Object obj) {
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInitTaskService
    public LegoTask initTask(int i) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInitTaskService
    public Runnable initTask(int i, Object obj) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInitTaskService
    public LegoTask mainCleanEffectsTask() {
        return new PluginLegoTask() { // from class: com.ss.android.ugc.aweme.services.external.InitTaskServiceDefault.mainCleanEffectsTask.1
            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
            public void run(Context context) {
            }

            @Override // com.ss.android.ugc.aweme.lego.extensions.PluginLegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
            public int targetProcess() {
                return 233832311;
            }

            @Override // com.ss.android.ugc.aweme.lego.extensions.PluginLegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
            public String key() {
                return "";
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask
            public WorkType type() {
                return WorkType.MAIN;
            }

            @Override // com.ss.android.ugc.aweme.lego.extensions.PluginLegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
            public TriggerType triggerType() {
                TriggerType triggerTypeTask2Trigger = Triggerconverter.sConverter.task2Trigger(type());
                Intrinsics.checkNotNullExpressionValue(triggerTypeTask2Trigger, "task2Trigger(...)");
                return triggerTypeTask2Trigger;
            }
        };
    }
}
