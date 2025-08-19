package com.bytedance.vcloud.vctrace;

import android.content.Context;
import com.GlobalProxyLancet;

/* loaded from: classes3.dex */
public class JNILoader {
    public static volatile boolean isLibraryLoaded;

    public static synchronized void loadLibrary(Context context) {
        try {
            if (!isLibraryLoaded) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("vctrace");
                isLibraryLoaded = true;
            }
        } finally {
        }
    }
}
