package com.ss.android.token;

import O.O;
import X.C0VYC;
import X.C0VYY;
import X.C0VZC;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes13.dex */
public final class TokenGuardTemporarySettings {
    public static final /* synthetic */ KProperty[] LIZ;
    public static final Lazy LIZIZ;
    public static final TokenGuardTemporarySettings LIZJ;

    public static C0VZC LIZIZ() {
        Lazy lazy = LIZIZ;
        KProperty[] kPropertyArr = LIZ;
        return (C0VZC) lazy.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(TokenGuardTemporarySettings.class), "storage", "getStorage()Lcom/ss/android/token/TokenGuardTemporarySettings$Storage;");
        Reflection.property1(propertyReference1Impl);
        LIZ = new KProperty[]{propertyReference1Impl};
        LIZJ = new TokenGuardTemporarySettings();
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(157));
    }

    public static boolean LIZ() {
        String str = C0VYY.LIZIZ;
        Intrinsics.checkExpressionValueIsNotNull(str, "TokenGuardSettingManager.getConfigVersion()");
        if (LIZIZ().LIZ != null && !(!Intrinsics.areEqual(str, LIZIZ().LIZ))) {
            return false;
        }
        C0VZC c0vzcLIZIZ = LIZIZ();
        c0vzcLIZIZ.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resetAllTemporarySettings, oldVersion: ");
        sb.append(c0vzcLIZIZ.LIZ);
        sb.append(", newVersion: ");
        sb.append(str);
        C0VYC.LIZLLL("TokenGuardTemporarySettings", StringBuilderCache.release(sb));
        synchronized (c0vzcLIZIZ.LIZJ) {
            c0vzcLIZIZ.LIZ = str;
            c0vzcLIZIZ.LIZIZ.clear();
            c0vzcLIZIZ.LIZ();
        }
        return true;
    }

    public static boolean LIZJ(String str) {
        C0VYY.LIZ();
        if (!C0VYY.LJII) {
            return false;
        }
        try {
            if (LIZ()) {
                return false;
            }
            boolean zContains = LIZIZ().LIZIZ.contains(str);
            if (zContains) {
                C0VYC.LIZLLL("TokenGuardTemporarySettings", O.C("path is in temporary settings: ", str, ", config_version: ", LIZIZ().LIZ));
            }
            return zContains;
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.tok2.TokenGuardTemporarySettings", "isPathInTemporarySettings", "java/lang/IllegalStateException", ProfileManager.VERSION);
            C0VYC.LIZJ("TokenGuardTemporarySettings", "Context is null", e);
            return false;
        }
    }
}
