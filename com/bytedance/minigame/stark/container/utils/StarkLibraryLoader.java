package com.bytedance.minigame.stark.container.utils;

import X.C491680J9v;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;

/* loaded from: classes4.dex */
public class StarkLibraryLoader {
    public static boolean loadLibraryAtPath(String str) {
        if (!C491680J9v.LJII(str)) {
            BdpLogger.w("StarkLibraryLoader", str, "not exists");
            return false;
        }
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadLibraryAtPath: ");
            sb.append(str);
            BdpLogger.d("StarkLibraryLoader", StringBuilderCache.release(sb));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_load_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_load(str);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("load library ");
            sb2.append(str);
            sb2.append(" succeed");
            BdpLogger.d("StarkLibraryLoader", StringBuilderCache.release(sb2));
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.sta.con.ut.sta51", "lolibatpat", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("load ");
            sb3.append(str);
            sb3.append(" failed, error: ");
            sb3.append(e);
            BdpLogger.e("StarkLibraryLoader", StringBuilderCache.release(sb3));
            return false;
        }
    }

    public static boolean loadLibrary(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (str.startsWith("lib") && str.endsWith(".so")) {
            str = str.substring(3, str.length() - 3);
        }
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadLibrary: ");
            sb.append(str);
            BdpLogger.d("StarkLibraryLoader", StringBuilderCache.release(sb));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(str);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("loadLibrary ");
            sb2.append(str);
            sb2.append(" succeed");
            BdpLogger.d("StarkLibraryLoader", StringBuilderCache.release(sb2));
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.sta.con.ut.sta51", "lolib", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("load ");
            sb3.append(str);
            sb3.append(" failed, error: ");
            sb3.append(e);
            BdpLogger.e("StarkLibraryLoader", StringBuilderCache.release(sb3));
            return false;
        }
    }

    public static boolean loadLibrary(String str, String str2) {
        String strRelease;
        if (TextUtils.isEmpty(str2)) {
            return false;
        }
        if (!C491680J9v.LJI(str)) {
            if (str2.startsWith("lib") && str2.endsWith(".so")) {
                str2 = str2.substring(3, str2.length() - 3);
            }
            return loadLibrary(str2);
        }
        if (str2.startsWith("lib") && str2.endsWith(".so")) {
            strRelease = str2;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("lib");
            sb.append(str2);
            sb.append(".so");
            strRelease = StringBuilderCache.release(sb);
        }
        String path = new File(str, strRelease).getPath();
        if (C491680J9v.LJII(path)) {
            return loadLibraryAtPath(path);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(path);
        sb2.append(" not exists, trying to load ");
        sb2.append(str2);
        sb2.append(" from system dir");
        BdpLogger.w("StarkLibraryLoader", StringBuilderCache.release(sb2));
        return loadLibrary(str2);
    }
}
