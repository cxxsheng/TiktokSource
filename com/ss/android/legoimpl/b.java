package com.ss.android.legoimpl;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vmsdk.service.IVmSdkHostService;
import com.ss.android.ugc.aweme.plugin.OldPluginService;

/* loaded from: classes21.dex */
public final class b implements IVmSdkHostService {
    public final boolean LIZ = true;

    @Override // com.bytedance.vmsdk.service.IVmSdkHostService
    public String getLynxPluginName() {
        return "m.l.lynx.svs.impl";
    }

    @Override // com.bytedance.vmsdk.service.IVmSdkHostService
    public String getV8PluginName() {
        return "com.ss.android.ugc.aweme.v8";
    }

    @Override // com.bytedance.vmsdk.service.IVmSdkHostService
    public String getVmSdkPluginName() {
        return "com.ss.android.ugc.aweme.vmsdk_plugin";
    }

    @Override // com.bytedance.vmsdk.service.IVmSdkHostService
    public boolean setAsHostClassLoader(String str) {
        return true;
    }

    @Override // com.bytedance.vmsdk.service.IVmSdkHostService
    public boolean setAsPluginClassLoader(String str) {
        return true;
    }

    @Override // com.bytedance.vmsdk.service.IVmSdkHostService
    public boolean isVmSdkPluginSettingsEnable() {
        return this.LIZ;
    }

    @Override // com.bytedance.vmsdk.service.IVmSdkHostService
    public boolean isPluginInstalled(String str) {
        return OldPluginService.createIPluginServicebyMonsterPlugin(false).checkPluginInstalled(str);
    }

    @Override // com.bytedance.vmsdk.service.IVmSdkHostService
    public boolean loadPlugin(String str) {
        if (!OldPluginService.createIPluginServicebyMonsterPlugin(false).checkPluginInstalled(str)) {
            try {
                IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
                if (!iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginInstalled(str)) {
                    iPluginServiceCreateIPluginServicebyMonsterPlugin.preload(str);
                    return true;
                }
                return true;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.leg2.HostVmSdkServiceImpl", "loplu", "java/lang/Throwable", ProfileManager.VERSION);
                return false;
            }
        }
        return true;
    }
}
