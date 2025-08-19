package com.ss.android.ugc.aweme.social.camera.util;

import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IAVMonitorService;
import com.ss.android.ugc.aweme.services.performance.IPerfStepMonitor;
import com.ss.android.ugc.aweme.social.camera.exp.SocialCameraRecordPerformanceSetting;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;

/* loaded from: classes5.dex */
public final class SocialCameraOpenUtil {
    public static void LIZ() {
        IExternalService orNull;
        IAVMonitorService iAVMonitorServiceMonitorService;
        IPerfStepMonitor iPerfStepMonitorProvidePerfStepMonitor;
        if (((Boolean) SocialCameraRecordPerformanceSetting.LIZ.getValue()).booleanValue()) {
            IExternalService.Companion companion = IExternalService.Companion;
            if (companion.isInjected() && (orNull = companion.getOrNull()) != null && (iAVMonitorServiceMonitorService = orNull.monitorService()) != null && (iPerfStepMonitorProvidePerfStepMonitor = iAVMonitorServiceMonitorService.providePerfStepMonitor()) != null) {
                iPerfStepMonitorProvidePerfStepMonitor.pathStart("creative_tools_pref_path_record_first_frame", AFLambdaS371S0000000_16.get$arr$(342));
            }
        }
    }

    public static void LIZIZ() {
        IExternalService orNull;
        IAVMonitorService iAVMonitorServiceMonitorService;
        IPerfStepMonitor iPerfStepMonitorProvidePerfStepMonitor;
        if (((Boolean) SocialCameraRecordPerformanceSetting.LIZ.getValue()).booleanValue()) {
            IExternalService.Companion companion = IExternalService.Companion;
            if (companion.isInjected() && (orNull = companion.getOrNull()) != null && (iAVMonitorServiceMonitorService = orNull.monitorService()) != null && (iPerfStepMonitorProvidePerfStepMonitor = iAVMonitorServiceMonitorService.providePerfStepMonitor()) != null) {
                iPerfStepMonitorProvidePerfStepMonitor.path("creative_tools_pref_path_record_first_frame", AFLambdaS371S0000000_16.get$arr$(343));
            }
        }
    }
}
