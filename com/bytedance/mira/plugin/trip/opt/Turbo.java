package com.bytedance.mira.plugin.trip.opt;

import X.C1278600jGh;
import X.C458780Hs9;
import com.GlobalProxyLancet;
import com.bytedance.shadowhook.ShadowHook;
import dalvik.system.BaseDexClassLoader;

/* loaded from: classes21.dex */
public class Turbo {
    public static C458780Hs9 sConfig;
    public static volatile boolean sHasInit;
    public static volatile boolean sInitResult;

    public static native boolean opt_find_type_id_native();

    public static boolean isInitReady() {
        if (sHasInit && sInitResult) {
            return true;
        }
        return false;
    }

    public static boolean optFindTypeId() {
        if (!isInitReady()) {
            return false;
        }
        return opt_find_type_id_native();
    }

    public static boolean optRegisterDexFile() {
        if (!isInitReady()) {
            return false;
        }
        return RegisterDexFileOpt.optRegisterDexFile();
    }

    public static boolean optZipExtraCrc32() {
        if (!isInitReady()) {
            return false;
        }
        return Crc32Opt.optZipExtraCrc32();
    }

    public static boolean init(C458780Hs9 c458780Hs9) {
        if (!sHasInit) {
            synchronized (Turbo.class) {
                if (!sHasInit) {
                    sInitResult = safeInitWithLock(c458780Hs9);
                    sHasInit = true;
                }
            }
        }
        return sInitResult;
    }

    public static boolean safeInitWithLock(C458780Hs9 c458780Hs9) {
        sConfig = c458780Hs9;
        C1278600jGh c1278600jGh = new C1278600jGh();
        c1278600jGh.LIZJ = true;
        c1278600jGh.LIZIZ = true;
        c1278600jGh.LIZIZ(ShadowHook.Mode.SHARED);
        ShadowHook.init(c1278600jGh.LIZ());
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("turbo");
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean optClassDef(BaseDexClassLoader baseDexClassLoader, String str) {
        if (!isInitReady()) {
            return false;
        }
        return ClassDefOpt.optClassDef(baseDexClassLoader, str);
    }

    public static void reporter(String str, String str2, Throwable th) {
        C458780Hs9 c458780Hs9;
        if (isInitReady() && (c458780Hs9 = sConfig) != null) {
            c458780Hs9.getClass();
        }
    }
}
