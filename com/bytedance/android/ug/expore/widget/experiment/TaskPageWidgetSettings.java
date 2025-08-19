package com.bytedance.android.ug.expore.widget.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("task_page_widget_configs")
/* loaded from: classes19.dex */
public final class TaskPageWidgetSettings {

    @Group(isDefault = true)
    public static final TaskPageWidgetSettingsModel LIZ = new TaskPageWidgetSettingsModel(null, false, false, 0, null, null, null, 0, 0, false, false, false, 0, null, null, null, null, null, null, 524287, null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(51));
    public static boolean LIZJ;

    public static TaskPageWidgetSettingsModel LIZ() {
        TaskPageWidgetSettingsModel taskPageWidgetSettingsModel = (TaskPageWidgetSettingsModel) LIZIZ.getValue();
        if (taskPageWidgetSettingsModel == null) {
            taskPageWidgetSettingsModel = LIZ;
        }
        if (!Intrinsics.areEqual(taskPageWidgetSettingsModel.getConfigVersion(), "2")) {
            return LIZ;
        }
        if (!LIZJ) {
            String configVersion = taskPageWidgetSettingsModel.getConfigVersion();
            if (configVersion == null) {
                configVersion = ProfileManager.VERSION;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("config_version", configVersion);
            eventMapBuilderNewBuilder.appendParam("enter_from", "task_page_widget");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("dylite_app_widget_guide_settings", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.expore.widget.mob.AppWidgetMonitorUtils", "com.bytedance.android.ug.expore.widget.mob.AppWidgetMonitorUtils", "mobAppWidgetSettings", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
            LIZJ = true;
        }
        return taskPageWidgetSettingsModel;
    }
}
