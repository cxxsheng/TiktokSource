package com.ss.android.ugc.aweme.base.service;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.api.mainframe.IMainFrameService;
import com.ss.android.ugc.aweme.api.mainframe.STATUS;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.component.MPFAssistantPushApiComponent;
import com.ss.android.ugc.aweme.base.component.MPFPublishToastComponent;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.tetris.BaseComponentGroup;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MainFrameServiceImpl implements IMainFrameService {
    public BaseComponentGroup<? extends ViewModel> getMPFMainFrameGroup() {
        return new BaseComponentGroup<ViewModel>() { // from class: X.03op
            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            public final String LIZLLL() {
                return "MPFMainFrameGroup";
            }

            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            @Deprecated(message = "存在重构实验，新增component需要在该方法add，也要实现IBaseComponentFactory")
            public final void LIZJ() {
                LIZ(new MPFAssistantPushApiComponent());
                LIZ(new MPFPublishToastComponent());
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.api.mainframe.IMainFrameService
    public void reportCommonTaskProcessEvent(STATUS status, String businessKey, String str) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(businessKey, "businessKey");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("status", status.getStatus());
        eventMapBuilderNewBuilder.appendParam("business_key", businessKey);
        eventMapBuilderNewBuilder.appendParam("error_msg", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dylite_common_task_process", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dylite_assistant.reporter.CommonTaskProcessEventReporter", "com.ss.android.ugc.aweme.dylite_assistant.reporter.CommonTaskProcessEventReporter", "reportCommonTaskProcessEvent", "(Lcom/ss/android/ugc/aweme/api/mainframe/STATUS;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
