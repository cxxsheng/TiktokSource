package com.bytedance.vcloud.networkpredictor;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes3.dex */
public class SpeedPredictorJniLoader {
    public static volatile String exception = "";
    public static volatile boolean isLibraryLoaded;
    public static LibraryLoaderProxy mLibraryLoader;

    public static class DefaultLoader implements LibraryLoaderProxy {
        public DefaultLoader() {
        }

        @Override // com.bytedance.vcloud.networkpredictor.LibraryLoaderProxy
        public boolean loadLibrary(String str) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(str);
                return true;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.vcloud.networkpredictor.SpeedPredictorJniLoader$DefaultLoader", "lolib", "java/lang/Throwable", ProfileManager.VERSION);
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
            isLibraryLoaded = defaultLoader.loadLibrary("networkpredictor");
        }
        return isLibraryLoaded;
    }

    public static void setLoadProxy(LibraryLoaderProxy libraryLoaderProxy) {
        mLibraryLoader = libraryLoaderProxy;
    }
}
