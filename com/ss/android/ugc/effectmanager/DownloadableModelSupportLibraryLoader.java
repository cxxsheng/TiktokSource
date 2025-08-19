package com.ss.android.ugc.effectmanager;

import com.GlobalProxyLancet;

/* loaded from: classes47.dex */
public interface DownloadableModelSupportLibraryLoader {
    void loadLibrary(String str);

    public static class SystemLoader implements DownloadableModelSupportLibraryLoader {
        @Override // com.ss.android.ugc.effectmanager.DownloadableModelSupportLibraryLoader
        public void loadLibrary(String str) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(str);
        }
    }
}
