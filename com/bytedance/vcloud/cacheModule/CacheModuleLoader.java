package com.bytedance.vcloud.cacheModule;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.vcbkit.VCBaseKitLoader;

/* loaded from: classes49.dex */
public class CacheModuleLoader {
    public static final String TAG = "CacheModuleLoader";
    public static volatile boolean inited = false;
    public static LibraryLoaderProxy sLibraryLoaderProxy = null;

    public interface LibraryLoaderProxy {
        boolean loadLibrary(String str);
    }

    public static class DefaultLibraryLoaderProxy implements LibraryLoaderProxy {
        public DefaultLibraryLoaderProxy() {
        }

        @Override // com.bytedance.vcloud.cacheModule.CacheModuleLoader.LibraryLoaderProxy
        public boolean loadLibrary(String str) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(str);
                return true;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.vcloud.cacheModule.CacheModuleLoader$DefaultLibraryLoaderProxy", "lolib", "java/lang/Throwable", ProfileManager.VERSION);
                return false;
            }
        }
    }

    public static synchronized boolean loadLibrary() {
        if (inited) {
            return true;
        }
        VCBaseKitLoader.loadLibrary();
        if (sLibraryLoaderProxy == null) {
            sLibraryLoaderProxy = new DefaultLibraryLoaderProxy();
        }
        try {
            inited = sLibraryLoaderProxy.loadLibrary("cachemodule");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.vcloud.cacheModule.CacheModuleLoader", "lolib", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return inited;
    }

    public static void setLoadProxy(LibraryLoaderProxy libraryLoaderProxy) {
        sLibraryLoaderProxy = libraryLoaderProxy;
    }
}
