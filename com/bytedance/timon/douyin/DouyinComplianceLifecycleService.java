package com.bytedance.timon.douyin;

import X.C1243510iM6;
import android.app.Application;
import com.bytedance.timon_monitor_api.IMonitorBusinessService;
import com.bytedance.timon_monitor_dynamic.MonitorDynamicBusiness;
import com.bytedance.timon_monitor_impl.MonitorBusinessServiceImpl;
import com.bytedance.timonbase.ITMLifecycleService;
import com.bytedance.timonbase.TMEnv;
import com.bytedance.timonbase.utils.EnumUtils$Priority;
import com.bytedance.timonbase.utils.EnumUtils$WorkType;
import com.bytedance.timonbase.utils.TMThreadUtils;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS552S0200000_27;
import kotlin.jvm.internal.ALambdaS911S0100000_27;

/* loaded from: classes14.dex */
public final class DouyinComplianceLifecycleService implements ITMLifecycleService {
    public static volatile DouyinComplianceLifecycleService LIZ;

    public static DouyinComplianceLifecycleService LIZIZ() {
        if (LIZ == null) {
            synchronized (DouyinComplianceLifecycleService.class) {
                if (LIZ == null) {
                    LIZ = new DouyinComplianceLifecycleService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final String LIZ() {
        return "douyin";
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void LJJIFFI() {
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void LJJIJIIJIL() {
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final boolean enable() {
        return true;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void onConfigUpdate() {
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final EnumUtils$WorkType LJJ() {
        return EnumUtils$WorkType.MAIN;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final EnumUtils$Priority priority() {
        return EnumUtils$Priority.HIGH;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void LJIIJJI(int i, String str, Function0<String> function0, Application application, C1243510iM6 c1243510iM6) {
        if (TMEnv.LJIILJJIL) {
            IMonitorBusinessService iMonitorBusinessServiceLIZ = MonitorBusinessServiceImpl.LIZ();
            iMonitorBusinessServiceLIZ.LJJJ(new ALambdaS911S0100000_27(application, 9));
            iMonitorBusinessServiceLIZ.LJIJI(AFLambdaS378S0000000_20.get$arr$(58));
            MonitorDynamicBusiness.LIZ().LJJIII(AFLambdaS378S0000000_20.get$arr$(59));
            Lazy lazy = TMThreadUtils.LIZ;
            TMThreadUtils.LIZ(new ALambdaS552S0200000_27(this, application, 14));
        }
    }
}
