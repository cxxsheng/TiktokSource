package com.ss.android.ugc.aweme.dsp.luna;

import X.C1766660vxt;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class FakeProgressHandler {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(140));

    public static String LIZ(float f) {
        int iLJFF = C1766660vxt.LIZ().LJFF();
        if (iLJFF <= 0) {
            return String.valueOf((int) f);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("%.");
        sb.append(iLJFF);
        sb.append('f');
        String str = String.format(StringBuilderCache.release(sb), Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static float LIZIZ(float f) {
        if (ABManager.getInstance().getIntValue(true, "download_progress_opt", 31744, 0) != 0) {
            int intValue = ABManager.getInstance().getIntValue(true, "download_progress_opt", 31744, 0);
            if (f <= 2.0f) {
                return ((Number) LIZ.getValue()).floatValue();
            }
            if (f > 0.0f && f < 100.0f) {
                float fFloatValue = ((Number) LIZ.getValue()).floatValue();
                double dSqrt = f;
                for (int i = 0; i < intValue; i++) {
                    dSqrt = Math.sqrt(dSqrt) * 10;
                }
                return Math.max(fFloatValue, (float) dSqrt);
            }
            return (float) (Math.sqrt(f) * 10);
        }
        return f;
    }
}
