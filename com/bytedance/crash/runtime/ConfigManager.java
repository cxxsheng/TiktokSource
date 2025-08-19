package com.bytedance.crash.runtime;

import X.C1264080itH;
import X.C1264610iu8;
import X.C1265600ivj;
import X.C442860HIb;
import X.InterfaceC1264810iuS;
import com.bytedance.crash.config.NetConfig;
import com.bytedance.crash.monitor.MonitorManager;

/* loaded from: classes21.dex */
public class ConfigManager {
    public boolean mEnsureEnable = true;

    public long getDefaultAnrCheckInterval() {
        return C1264610iu8.LIZIZ;
    }

    public boolean isDebugMode() {
        return C1264610iu8.LIZJ;
    }

    public boolean isReportErrorEnable() {
        return C1264610iu8.LJ;
    }

    public String getAlogUploadUrl() {
        NetConfig.get();
        return NetConfig.getAlogUploadUrl();
    }

    public String getNativeCrashUploadUrl() {
        return NetConfig.getNativeCrashUploadUrl();
    }

    public boolean isEnsureEnable() {
        C1265600ivj appMonitor;
        C1264080itH c1264080itH;
        if (!C1264610iu8.LJFF || (appMonitor = MonitorManager.getAppMonitor()) == null || (c1264080itH = appMonitor.getEnsureDeliver().a) == null) {
            return false;
        }
        if (!c1264080itH.LIZLLL && !c1264080itH.LIZIZ) {
            return false;
        }
        return true;
    }

    public void setCurrentProcessName(String str) {
        C442860HIb.LIZ = str;
    }

    public void setDebugMode(boolean z) {
        C1264610iu8.LIZJ = z;
    }

    public void setDefaultAnrCheckInterval(long j) {
        C1264610iu8.LIZIZ = j;
    }

    public void setEnsureEnable(boolean z) {
        C1264610iu8.LJFF = z;
    }

    public void setLaunchCrashInterval(long j) {
        C1264610iu8.LIZ = j;
    }

    public void setReportErrorEnable(boolean z) {
        C1264610iu8.LJ = z;
    }

    public void setAlogUploadUrl(String str) {
        NetConfig.get().setAlogUploadUrl(str);
    }

    public void setConfigGetUrl(String str) {
        NetConfig.get().setConfigGetUrl(str);
    }

    public void setEncryptImpl(InterfaceC1264810iuS interfaceC1264810iuS) {
        if (interfaceC1264810iuS != null) {
            C1264610iu8.LIZLLL = interfaceC1264810iuS;
        }
    }

    public void setJavaCrashUploadUrl(String str) {
        NetConfig.get().setJavaCrashUploadUrl(str);
    }

    public void setLaunchCrashUrl(String str) {
        NetConfig.get().setLaunchCrashUrl(str);
    }

    public void setNativeCrashUrl(String str) {
        NetConfig.get().setNativeCrashUrl(str);
    }
}
