package com.ss.videoarch.strategy.utils;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;

/* loaded from: classes3.dex */
public class LibraryLoader {
    public static Loader sLoader;

    public interface Loader {
        void loadLibrary(String str);

        void loadLibraryFromPath(String str);
    }

    public static void setupLibraryLoader(Loader loader) {
        sLoader = loader;
    }

    public static void loadLibrary(String str) throws Exception {
        Loader loader = sLoader;
        if (!TextUtils.isEmpty(str)) {
            if (loader != null) {
                loader.loadLibrary(str);
                return;
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(str);
                return;
            }
        }
        throw new Exception("Invalid library name.");
    }

    public static void loadLibraryFromPath(String str) throws Exception {
        Loader loader = sLoader;
        if (!TextUtils.isEmpty(str)) {
            File file = new File(str);
            if (file.exists()) {
                if (loader != null) {
                    loader.loadLibraryFromPath(file.getAbsolutePath());
                    return;
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_load_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_load(file.getAbsolutePath());
                    return;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Not found library '");
            sb.append(str);
            sb.append("' file.");
            throw new Exception(StringBuilderCache.release(sb));
        }
        throw new Exception("Invalid library name.");
    }
}
