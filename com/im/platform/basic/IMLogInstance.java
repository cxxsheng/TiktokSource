package com.im.platform.basic;

import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ab.ALogLevelRestrictAB;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;

/* loaded from: classes35.dex */
public final class IMLogInstance {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(242));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS337S0000000_39.get$arr$(305));

    public static void LIZ(int i, String str, String str2) {
        ALog.LogInstance logInstance;
        if (i < ALogLevelRestrictAB.LIZ()) {
            return;
        }
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        if (i == 6 && (logInstance = (ALog.LogInstance) LIZIZ.getValue()) != null) {
                            logInstance.e(str, str2);
                            return;
                        }
                        return;
                    }
                    ALog.LogInstance logInstance2 = (ALog.LogInstance) LIZIZ.getValue();
                    if (logInstance2 == null) {
                        return;
                    }
                    logInstance2.w(str, str2);
                    return;
                }
                ALog.LogInstance logInstance3 = (ALog.LogInstance) LIZIZ.getValue();
                if (logInstance3 == null) {
                    return;
                }
                logInstance3.i(str, str2);
                return;
            }
            ALog.LogInstance logInstance4 = (ALog.LogInstance) LIZIZ.getValue();
            if (logInstance4 == null) {
                return;
            }
            logInstance4.d(str, str2);
            return;
        }
        ALog.LogInstance logInstance5 = (ALog.LogInstance) LIZIZ.getValue();
        if (logInstance5 == null) {
            return;
        }
        logInstance5.LIZJ(str, str2);
    }
}
