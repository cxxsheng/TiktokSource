package com.ss.android.ugc.aweme.wavepublish.infini.utils;

import X.C0T40;
import X.C745150T4s;
import com.bytedance.ies.nle.editor_jni.NLECompileLevel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

/* loaded from: classes11.dex */
public final class InfiniDynamicSliceConfigCenter {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(829));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(830));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(828));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(831));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(833));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(834));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(832));
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(835));
    public static final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(836));
    public static final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(837));

    public static int LIZ(int i, long j) {
        if (0 > j || j >= 102401) {
            i = (102400 > j || j >= 204801) ? (204800 > j || j >= 307201) ? (307200 > j || j >= 512001) ? (512000 > j || j >= 1048577) ? i >> 25 : i >> 20 : i >> 15 : i >> 10 : i >> 5;
        }
        return i & 31;
    }

    public static int LIZJ(C0T40 c0t40) {
        int iIntValue;
        int iLIZ;
        if (c0t40 == null) {
            return 0;
        }
        C745150T4s c745150T4s = c0t40.LIZJ;
        Long l = c745150T4s.LJFF;
        int i = c745150T4s.LIZ;
        if (l != null && l.longValue() > 0 && i >= 0) {
            if (((Number) LJIIIZ.getValue()).intValue() > 0 && l.longValue() < ((Number) r1.getValue()).intValue()) {
                return 0;
            }
            if (i == NLECompileLevel.NLECompileLevelReencode.ordinal()) {
                iIntValue = ((Number) LIZLLL.getValue()).intValue();
            } else {
                iIntValue = ((Number) LJII.getValue()).intValue();
            }
            if (iIntValue > 0 && (iLIZ = LIZ(iIntValue, l.longValue())) > 0) {
                return iLIZ;
            }
        }
        return 0;
    }

    public static Triple LIZIZ(C0T40 c0t40) {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        if (c0t40 == null) {
            return null;
        }
        C745150T4s c745150T4s = c0t40.LIZJ;
        Long l = c745150T4s.LJFF;
        int i = c745150T4s.LIZ;
        if (l != null && l.longValue() > 0 && i >= 0) {
            if (((Number) LJIIIIZZ.getValue()).intValue() > 0 && l.longValue() < ((Number) r1.getValue()).intValue()) {
                return null;
            }
            if (i == NLECompileLevel.NLECompileLevelReencode.ordinal()) {
                iIntValue = ((Number) LIZ.getValue()).intValue();
                iIntValue2 = ((Number) LIZIZ.getValue()).intValue();
                iIntValue3 = ((Number) LIZJ.getValue()).intValue();
            } else {
                iIntValue = ((Number) LJ.getValue()).intValue();
                iIntValue2 = ((Number) LJFF.getValue()).intValue();
                iIntValue3 = ((Number) LJI.getValue()).intValue();
            }
            if (iIntValue > 0 && iIntValue2 > 0 && iIntValue3 > 0) {
                int iLIZ = LIZ(iIntValue, l.longValue());
                int iLIZ2 = LIZ(iIntValue2, l.longValue());
                int iLIZ3 = LIZ(iIntValue3, l.longValue());
                if (iLIZ > 0 && iLIZ2 > 0 && iLIZ3 > 0) {
                    return new Triple(Integer.valueOf(iLIZ * 524288), Integer.valueOf(iLIZ2 * 524288), Integer.valueOf(iLIZ3 * 524288));
                }
            }
        }
        return null;
    }
}
