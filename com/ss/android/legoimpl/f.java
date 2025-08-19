package com.ss.android.legoimpl;

import X.C1271920j5v;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vmsdk.monitor.MonitorInfoProvider;
import com.bytedance.vmsdk.monitor.VmSdkMonitorInfo;
import com.ss.android.deviceregister.DeviceRegisterManager;

/* loaded from: classes21.dex */
public final class f implements MonitorInfoProvider {
    @Override // com.bytedance.vmsdk.monitor.MonitorInfoProvider
    public VmSdkMonitorInfo getMonitorInfo() {
        try {
            String deviceId = DeviceRegisterManager.getDeviceId();
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            return new VmSdkMonitorInfo(deviceId, appContextManager.getChannel(), String.valueOf(C1271920j5v.LIZ), String.valueOf(appContextManager.getVersionCode()), String.valueOf(appContextManager.getUpdateVersionCode()), appContextManager.getApplicationContext(), false);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.leg2.MonitorInfoProviderImpl", "getMonitorInfo", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
