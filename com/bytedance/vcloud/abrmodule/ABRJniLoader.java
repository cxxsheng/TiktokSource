package com.bytedance.vcloud.abrmodule;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes4.dex */
public class ABRJniLoader {
    public static volatile String exception = "";
    public static volatile boolean isLibraryLoaded;
    public static LibraryLoaderProxy mLibraryLoader;

    public static class DefaultLoader implements LibraryLoaderProxy {
        public DefaultLoader() {
        }

        @Override // com.bytedance.vcloud.abrmodule.LibraryLoaderProxy
        public boolean loadLibrary(String str) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(str);
                return true;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.vcloud.abrmodule.ABRJniLoader$DefaultLoader", "lolib", "java/lang/Throwable", ProfileManager.VERSION);
                return false;
            }
        }
    }

    public static synchronized boolean loadLibrary() {
        try {
        } finally {
            return isLibraryLoaded;
        }
        if (!isLibraryLoaded) {
            LibraryLoaderProxy defaultLoader = mLibraryLoader;
            if (defaultLoader == null) {
                defaultLoader = new DefaultLoader();
            }
            isLibraryLoaded = defaultLoader.loadLibrary("abrmodule");
        }
        return isLibraryLoaded;
    }

    public static void setLoadProxy(LibraryLoaderProxy libraryLoaderProxy) {
        mLibraryLoader = libraryLoaderProxy;
    }
}
