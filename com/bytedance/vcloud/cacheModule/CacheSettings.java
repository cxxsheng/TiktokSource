package com.bytedance.vcloud.cacheModule;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vcloud.cacheModule.utils.CmLog;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes49.dex */
public class CacheSettings {
    public static final String TAG = "CacheSettings";
    public IExchangeUrlCallback mExchangeUrlCallback;
    public IGenerateFileKeyCallback mGenerateFileKeyCallback;
    public final Map<OptionKey, String> mStrOptionMap;

    public static class CacheSettingsHandler {
        public static CacheSettings sInstance = new CacheSettings();
    }

    public interface IExchangeUrlCallback {
        String exchangeUrl(String str);
    }

    /* loaded from: classes30.dex */
    public interface IGenerateFileKeyCallback {
        String generateFileKey(String str, String str2, Map<String, String> map);
    }

    private native void _setExchangeUrlCb(boolean z);

    private native void _setGenerateFileKeyCb(boolean z);

    private native void _setStringOption(int i, String str);

    public static class OptionKey {
        public int mName;
        public static final OptionKey CACHE_DIR = new OptionKey(0);
        public static final OptionKey DOWNLOAD_DIR = new OptionKey(1);
        public static final OptionKey ENABLE_PRELOAD_FIRST_TS = new OptionKey(2);
        public static final OptionKey ENABLE_OPTIMIZE_NOT_PROXY_IF_TS_URL_ENCODED = new OptionKey(com.byted.mgl.merge.local.BuildConfig.VERSION_CODE);

        public int value() {
            return this.mName;
        }

        public OptionKey(int i) {
            this.mName = i;
        }
    }

    public static CacheSettings getInstance() {
        return CacheSettingsHandler.sInstance;
    }

    static {
        CacheModuleLoader.loadLibrary();
    }

    public CacheSettings() {
        this.mStrOptionMap = new HashMap();
        this.mGenerateFileKeyCallback = null;
        this.mExchangeUrlCallback = null;
    }

    public static String exchangeUrlCB(String str) {
        IExchangeUrlCallback iExchangeUrlCallback = getInstance().mExchangeUrlCallback;
        if (iExchangeUrlCallback == null) {
            return null;
        }
        return iExchangeUrlCallback.exchangeUrl(str);
    }

    public String getStringOption(OptionKey optionKey) {
        return this.mStrOptionMap.get(optionKey);
    }

    public void setExchangeUrlCallback(IExchangeUrlCallback iExchangeUrlCallback) {
        boolean z;
        this.mExchangeUrlCallback = iExchangeUrlCallback;
        if (CacheModuleLoader.inited) {
            try {
                if (this.mExchangeUrlCallback != null) {
                    z = true;
                } else {
                    z = false;
                }
                _setExchangeUrlCb(z);
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.b.vcloud.cacheModule.CacheSettings", "setExchangeUrlCallback", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                CmLog.w(TAG, O.C("api-native not match: ", e.getMessage()));
            }
        }
    }

    public void setGenerateFileKeyCallback(IGenerateFileKeyCallback iGenerateFileKeyCallback) {
        boolean z;
        this.mGenerateFileKeyCallback = iGenerateFileKeyCallback;
        if (CacheModuleLoader.inited) {
            try {
                if (this.mGenerateFileKeyCallback != null) {
                    z = true;
                } else {
                    z = false;
                }
                _setGenerateFileKeyCb(z);
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.b.vcloud.cacheModule.CacheSettings", "setGenerateFileKeyCallback", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                CmLog.w(TAG, O.C("api-native not match: ", e.getMessage()));
            }
        }
    }

    public void setStringOption(OptionKey optionKey, String str) {
        this.mStrOptionMap.put(optionKey, str);
        if (CacheModuleLoader.inited) {
            try {
                _setStringOption(optionKey.value(), str);
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.b.vcloud.cacheModule.CacheSettings", "sestropt2", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                CmLog.w(TAG, O.C("api-native not match: ", e.getMessage()));
            }
        }
    }

    public static String generateFileKeyCB(String str, String str2, Object obj) {
        IGenerateFileKeyCallback iGenerateFileKeyCallback = getInstance().mGenerateFileKeyCallback;
        if (iGenerateFileKeyCallback == null) {
            return null;
        }
        return iGenerateFileKeyCallback.generateFileKey(str, str2, (Map) obj);
    }
}
