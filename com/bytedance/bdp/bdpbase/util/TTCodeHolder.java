package com.bytedance.bdp.bdpbase.util;

import android.content.Context;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class TTCodeHolder {
    public static final TTCodeHolder INSTANCE = new TTCodeHolder();
    public static volatile TTCode LIZ;

    @JvmStatic
    public static final TTCode getCode(Context context) {
        TTCode tTCodeGenerateTTCode;
        Intrinsics.checkNotNullParameter(context, "context");
        TTCode tTCode = LIZ;
        if (tTCode != null) {
            return tTCode;
        }
        synchronized (INSTANCE) {
            tTCodeGenerateTTCode = LIZ;
            if (tTCodeGenerateTTCode == null) {
                tTCodeGenerateTTCode = SafetyUtil.generateTTCode(context);
                LIZ = tTCodeGenerateTTCode;
                Intrinsics.checkNotNullExpressionValue(tTCodeGenerateTTCode, "run {\n                Sa…          }\n            }");
            }
        }
        return tTCodeGenerateTTCode;
    }
}
