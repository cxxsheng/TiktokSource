package com.bytedance.ies.ugc.aweme.photos.log;

import com.ss.android.agilelogger.ALog;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PhotosALog {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(53));

    public static void LIZ(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        LIZJ(3, tag, str);
    }

    public static void LIZIZ(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        LIZJ(4, tag, str);
    }

    public static void LIZJ(int i, String str, String str2) {
        ALog.LogInstance logInstance = (ALog.LogInstance) LIZ.getValue();
        if (logInstance == null) {
            return;
        }
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        if (i == 6) {
                            logInstance.e(str, str2);
                            return;
                        }
                        return;
                    }
                    logInstance.w(str, str2);
                    return;
                }
                logInstance.i(str, str2);
                return;
            }
            logInstance.d(str, str2);
            return;
        }
        logInstance.LIZJ(str, str2);
    }
}
