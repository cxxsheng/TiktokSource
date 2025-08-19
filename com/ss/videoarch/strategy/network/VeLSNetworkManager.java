package com.ss.videoarch.strategy.network;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.videoarch.strategy.utils.LibraryLoader;
import com.ss.videoarch.strategy.utils.VeLSUtils;

/* loaded from: classes3.dex */
public class VeLSNetworkManager {
    public static String TAG = "VeLSSettingsManager";
    public final ThreadPoolApi mThreadPoolApi = new ThreadPoolApi();

    private native String nativeGetAbrAutoSettings();

    private native void nativeGetLSSettings();

    private native String nativeGetLSStrategySDKSettings();

    private native String nativeGetLivePlayerSettings();

    private native String nativeGetQuicSettings();

    private native String nativeGetRTMPlayer();

    private native String nativeGetStrategyConfig();

    private native String nativeGetStrategyConfigByName(String str, String str2);

    public native void nativeStartPeriodicRequest();

    static {
        if (!VeLSUtils.isLoadSoSuccess()) {
            VeLSUtils.setLoadSoSuccess(loadLibrary("livestrategy"));
        }
    }

    public String GetAbrAutoSettings() {
        if (!VeLSUtils.isLoadSoSuccess()) {
            return "";
        }
        return nativeGetAbrAutoSettings();
    }

    public void GetLSSettings() {
        if (!VeLSUtils.isLoadSoSuccess()) {
            return;
        }
        nativeGetLSSettings();
    }

    public String GetLSStrategySDKSettings() {
        if (!VeLSUtils.isLoadSoSuccess()) {
            return "";
        }
        return nativeGetLSStrategySDKSettings();
    }

    public String GetLivePlayerSettings() {
        if (!VeLSUtils.isLoadSoSuccess()) {
            return "";
        }
        return nativeGetLivePlayerSettings();
    }

    public String GetQuicSettings() {
        if (!VeLSUtils.isLoadSoSuccess()) {
            return "";
        }
        return nativeGetQuicSettings();
    }

    public String GetRTMPlayer() {
        if (!VeLSUtils.isLoadSoSuccess()) {
            return "";
        }
        return nativeGetRTMPlayer();
    }

    public String GetStrategyConfig() {
        if (!VeLSUtils.isLoadSoSuccess()) {
            return "";
        }
        return nativeGetStrategyConfig();
    }

    public void StartPeriodicRequest() {
        if (!VeLSUtils.isLoadSoSuccess()) {
            return;
        }
        this.mThreadPoolApi.execute(new Runnable() { // from class: com.ss.videoarch.strategy.network.VeLSNetworkManager.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                VeLSNetworkManager.this.nativeStartPeriodicRequest();
            }
        });
    }

    public void init(LSSDKConfig lSSDKConfig) {
        VeLSNetworkManagerImpl.getInstance().init(lSSDKConfig);
    }

    public static boolean loadLibrary(String str) {
        try {
            LibraryLoader.loadLibrary(str);
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.vid8.str.n.VeLSNetworkManager", "lolib", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public String getStrategyConfigByName(String str, String str2) {
        if (!VeLSUtils.isLoadSoSuccess()) {
            return "";
        }
        return nativeGetStrategyConfigByName(str, str2);
    }
}
