package com.ss.videoarch.strategy.dataCenter.config;

import com.ss.videoarch.strategy.IAppInfoBundle;

/* loaded from: classes3.dex */
public class PlatformDataFetcher {
    public IAppInfoBundle mAppInfoBundle;

    public static class PlatformDataFetcherInstance {
        public static final PlatformDataFetcher mInstance = new PlatformDataFetcher();
    }

    public static PlatformDataFetcher getInstance() {
        return PlatformDataFetcherInstance.mInstance;
    }

    public static void init(IAppInfoBundle iAppInfoBundle) {
        getInstance().mAppInfoBundle = iAppInfoBundle;
    }

    public String GetDolphinSettings_string(String str, String str2) {
        return (String) getDolphinSettings(str, str2);
    }

    private <T> T getDolphinSettings(String str, T t2) {
        IAppInfoBundle iAppInfoBundle = this.mAppInfoBundle;
        if (iAppInfoBundle == null) {
            return t2;
        }
        return (T) iAppInfoBundle.getAppInfoForKey(str, t2);
    }

    public int GetDolphinSettings_int(String str, int i) {
        return ((Integer) getDolphinSettings(str, Integer.valueOf(i))).intValue();
    }
}
