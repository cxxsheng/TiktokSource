package com.bytedance.vcloud.cacheModule;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vcloud.cacheModule.utils.CmLog;
import com.ss.mediakit.medialoader.AVMDLDataLoader;

/* loaded from: classes49.dex */
public class CacheModule {
    public static final String TAG = "CacheModule";
    public static CacheModuleInfoListener sCacheModuleInfoListener;

    public static native String _generateProxyUrl(String str, String str2);

    public static native String _generateProxyUrl(String str, String str2, String str3);

    public static native String _generateProxyUrl(String str, String str2, String str3, String str4);

    public static native long _getLongValue(int i);

    public static native void _setNeedCacheModuleInfo(boolean z);

    public static native void _setProxyUrlGenerator(long j);

    static {
        CacheModuleLoader.loadLibrary();
        sCacheModuleInfoListener = null;
    }

    public static long getMdlProtocolHandle() {
        return AVMDLDataLoader.getInstance().getLongValue(7218);
    }

    public static long getHlsProxyProtocol() {
        long j_getLongValue = -1;
        if (!CacheModuleLoader.inited) {
            return -1L;
        }
        try {
            j_getLongValue = _getLongValue(1000);
            return j_getLongValue;
        } catch (UnsatisfiedLinkError e) {
            CatcherTrace.reportThrowable(e, "c.b.vcloud.cacheModule.CacheModule", "getHlsProxyProtocol", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            CmLog.w(TAG, O.C("api-native not match: ", e.getMessage()));
            return j_getLongValue;
        }
    }

    public static synchronized void setCacheModuleInfoListener(CacheModuleInfoListener cacheModuleInfoListener) {
        boolean z;
        sCacheModuleInfoListener = cacheModuleInfoListener;
        if (cacheModuleInfoListener != null) {
            z = true;
        } else {
            z = false;
        }
        _setNeedCacheModuleInfo(z);
    }

    public static void setProxyUrlGenerator(long j) {
        if (!CacheModuleLoader.inited) {
            return;
        }
        try {
            _setProxyUrlGenerator(j);
        } catch (UnsatisfiedLinkError e) {
            CatcherTrace.reportThrowable(e, "c.b.vcloud.cacheModule.CacheModule", "setProxyUrlGenerator", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            CmLog.w(TAG, O.C("api-native not match: ", e.getMessage()));
        }
    }

    public static synchronized void cacheModuleInfoCallback(int i, String str) {
        CacheModuleInfoListener cacheModuleInfoListener = sCacheModuleInfoListener;
        if (cacheModuleInfoListener == null) {
            return;
        }
        cacheModuleInfoListener.onInfoListener(i, str);
    }

    public static String generateM3u8ProxyUrl(String str, String str2, String str3, String str4) {
        String str_generateProxyUrl = "";
        if (!CacheModuleLoader.inited) {
            return "";
        }
        try {
            str_generateProxyUrl = _generateProxyUrl(str, str2, str3, str4);
            return str_generateProxyUrl;
        } catch (UnsatisfiedLinkError e) {
            CatcherTrace.reportThrowable(e, "c.b.vcloud.cacheModule.CacheModule", "generateM3u8ProxyUrl", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            CmLog.w(TAG, O.C("api-native not match: ", e.getMessage()));
            try {
                str_generateProxyUrl = _generateProxyUrl(str2, str3, str4);
                return str_generateProxyUrl;
            } catch (UnsatisfiedLinkError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.vcloud.cacheModule.CacheModule", "generateM3u8ProxyUrl", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                CmLog.w(TAG, O.C("api-native not match: ", e2.getMessage()));
                try {
                    str_generateProxyUrl = _generateProxyUrl(str2, str3);
                    return str_generateProxyUrl;
                } catch (UnsatisfiedLinkError e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.vcloud.cacheModule.CacheModule", "generateM3u8ProxyUrl", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                    CmLog.w(TAG, O.C("api-native not match: ", e2.getMessage()));
                    return str_generateProxyUrl;
                }
            }
        }
    }
}
