package com.bytedance.android.ug.legacy.material.settings;

import com.bytedance.android.ug.legacy.material.MaterialSchemaLauncher;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.PropertyReference0Impl;

@SettingsKey("material_schema_launch_timeout")
/* loaded from: classes19.dex */
public final class MaterialSchemaLaunchTimeoutConfig {
    @JvmStatic
    public static final int LIZ() {
        try {
            return SettingsManager.getInstance().getIntValue("material_schema_launch_timeout", 24);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.mat.set1.mat26", "gtim2hou1", "java/lang/Exception", ProfileManager.VERSION);
            final MaterialSchemaLauncher materialSchemaLauncher = MaterialSchemaLauncher.LIZ;
            CrashlyticsWrapper.log(6, new PropertyReference0Impl(materialSchemaLauncher) { // from class: com.bytedance.android.ug.legacy.material.settings.MaterialSchemaLaunchTimeoutConfig$getTimeoutHours$1
                @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return "MaterialSchemaLauncher";
                }
            }.toString(), "getTimeoutHours -> error. " + e.getStackTrace());
            return 24;
        }
    }
}
