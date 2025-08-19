package com.ss.android.ttapkdiffpatch;

import X.C21744319wc;
import X.InterfaceC21744419wd;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttapkdiffpatch.applier.ApplyPatchFailException;

/* loaded from: classes41.dex */
public final class SoLoadUtils {
    public final InterfaceC21744419wd LIZIZ = null;
    public final C21744319wc LIZ = new InterfaceC21744419wd() { // from class: X.19wc
    };

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SharedObject {
        public static final /* synthetic */ SharedObject[] $VALUES;
        public static final SharedObject hpatchz;
        public boolean isLoaded;
        public final String libName = "hpatchz";

        static {
            SharedObject sharedObject = new SharedObject();
            hpatchz = sharedObject;
            $VALUES = new SharedObject[]{sharedObject};
        }

        public static SharedObject[] values() {
            return (SharedObject[]) $VALUES.clone();
        }

        public static SharedObject valueOf(String str) {
            return (SharedObject) Enum.valueOf(SharedObject.class, str);
        }
    }

    public final void LIZ(SharedObject sharedObject) {
        ApplyPatchFailException applyPatchFailException;
        Object obj = this.LIZ;
        Object obj2 = this.LIZIZ;
        if (obj2 != null) {
            obj = obj2;
        }
        if (sharedObject.isLoaded) {
            return;
        }
        try {
            String str = sharedObject.libName;
            ((C21744319wc) obj).getClass();
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(str);
            } finally {
                try {
                    sharedObject.isLoaded = true;
                } finally {
                }
            }
            sharedObject.isLoaded = true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.ttapkdiffpatch.SoLoadUtils", "loadSoOrException", "java/lang/Throwable", ProfileManager.VERSION);
            throw new ApplyPatchFailException(2004, th);
        }
    }
}
