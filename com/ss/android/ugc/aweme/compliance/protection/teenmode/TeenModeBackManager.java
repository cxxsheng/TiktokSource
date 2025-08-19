package com.ss.android.ugc.aweme.compliance.protection.teenmode;

import X.C1314760kD1;
import X.InterfaceC1277160jEN;
import com.bytedance.keva.Keva;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.teen.host.service.TeenServiceImpl;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

/* loaded from: classes22.dex */
public final class TeenModeBackManager implements InterfaceC1277160jEN {
    @Override // X.InterfaceC1277160jEN
    public final void onMainActivityResumed() {
        InterfaceC1277160jEN interfaceC1277160jENLIZIZ;
        if (ComplianceServiceProvider.teenModeService().isTeenModeON() && (interfaceC1277160jENLIZIZ = C1314760kD1.LIZIZ.LIZIZ()) != null) {
            interfaceC1277160jENLIZIZ.onMainActivityResumed();
        }
    }

    @Override // X.InterfaceC1277160jEN
    public final void onAppEnterForeground() {
        InterfaceC1277160jEN interfaceC1277160jENLIZIZ;
        Lazy lazy = TeenageEERefactorExp.LIZ;
        TeenageEERefactorExp.LIZ(AFLambdaS326S0000000_28.get$arr$(189), AFLambdaS326S0000000_28.get$arr$(BuildConfig.VERSION_CODE));
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            Keva.getRepo("teen_mode_time_repo").storeLong("teen_mode_start_time", System.currentTimeMillis());
        }
        if (ComplianceServiceProvider.teenModeService().isTeenModeON() && (interfaceC1277160jENLIZIZ = C1314760kD1.LIZIZ.LIZIZ()) != null) {
            interfaceC1277160jENLIZIZ.onAppEnterForeground();
        }
    }

    @Override // X.InterfaceC1277160jEN
    public final void onAppEnterBackGround() {
        InterfaceC1277160jEN interfaceC1277160jENLIZIZ;
        String str;
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            if (TeenServiceImpl.LIZLLL().LIZIZ() == 1) {
                str = "android_fallback";
            } else {
                str = "";
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - Keva.getRepo("teen_mode_time_repo").getLong("teen_mode_start_time", 0L);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("close_method", "exit_background");
            eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
            eventMapBuilderNewBuilder.appendParam("teen_special_version", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_mode_duration", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenModeBackManager", "com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenModeBackManager", "onAppEnterBackGround", "()V", "0");
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("enter_from", "exit_background");
            eventMapBuilderNewBuilder2.appendParam("teen_special_version", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_exit", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenModeBackManager", "com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenModeBackManager", "onAppEnterBackGround", "()V", "0");
        }
        if (ComplianceServiceProvider.teenModeService().isTeenModeON() && (interfaceC1277160jENLIZIZ = C1314760kD1.LIZIZ.LIZIZ()) != null) {
            interfaceC1277160jENLIZIZ.onAppEnterBackGround();
        }
    }
}
