package com.bytedance.minigame.nativegame.pipeline;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.minigame.merge.miniapp.report.gametimeline.UnityPackagePointExtraParams;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
public class StarkLocations {
    public String apkPath;
    public String cachePath;
    public Map<String, Object> downloadInfos = new ConcurrentHashMap();
    public String engineFolder;
    public String extCachePath;
    public String extFilePath;
    public String filePath;
    public String libraryPath;
    public String packageName;
    public String versionType;

    public synchronized Map<String, Object> getDownloadInfos() {
        return this.downloadInfos;
    }

    public void putDownloadSize(long j) {
        this.downloadInfos.put(UnityPackagePointExtraParams.UnityPackageSize.toString(), Long.valueOf(j));
    }

    public synchronized void putPkgLoadEnd(UnityPackagePointExtraParams unityPackagePointExtraParams, long j) {
        this.downloadInfos.put(unityPackagePointExtraParams.toString(), Long.valueOf(j));
        BdpLogger.d("tma_UnityNativeAssertManager", "#real ", unityPackagePointExtraParams.toString(), Long.valueOf(j));
    }

    public void putDownloadInfo(int i, int i2, boolean z) {
        this.downloadInfos.put("localPkgCount", Integer.valueOf(i2));
        this.downloadInfos.put("netPkgCount", Integer.valueOf(i));
        this.downloadInfos.put("downMainPkg", Boolean.valueOf(z));
    }
}
