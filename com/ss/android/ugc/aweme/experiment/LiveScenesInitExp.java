package com.ss.android.ugc.aweme.experiment;

import X.C777420UUv;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

/* loaded from: classes21.dex */
public final class LiveScenesInitExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(737));

    public static float LIZ(int i) {
        int iIntValue;
        Map<Integer, Integer> mapLIZ;
        Integer num;
        C777420UUv c777420UUv = (C777420UUv) LIZ.getValue();
        if (c777420UUv != null && (mapLIZ = c777420UUv.LIZ()) != null && (num = mapLIZ.get(Integer.valueOf(i))) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        return (iIntValue % 100) / 100.0f;
    }

    public static long LIZIZ(int i) {
        int iIntValue;
        Map<Integer, Integer> mapLIZ;
        Integer num;
        C777420UUv c777420UUv = (C777420UUv) LIZ.getValue();
        if (c777420UUv != null && (mapLIZ = c777420UUv.LIZ()) != null && (num = mapLIZ.get(Integer.valueOf(i))) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        return iIntValue / 100;
    }

    public static boolean LIZJ(int i, int i2) {
        int i3;
        boolean z;
        Set<Integer> setKeySet;
        C777420UUv c777420UUv;
        Map<Integer, Integer> mapLIZ;
        Map<Integer, Integer> mapLIZ2;
        if (i != 1 && i != 2 && i != 3) {
            if (5 == i2) {
                i3 = 16;
            } else {
                i3 = 32;
            }
        } else {
            i3 = 8;
        }
        if (LiveInitOptNewAB.LJI() && (i3 & LiveInitOptNewAB.LIZJ().LJI()) == 0) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scenesType: ");
        sb.append(i);
        sb.append("   ");
        Lazy lazy = LIZ;
        C777420UUv c777420UUv2 = (C777420UUv) lazy.getValue();
        if (c777420UUv2 != null && (mapLIZ2 = c777420UUv2.LIZ()) != null) {
            setKeySet = mapLIZ2.keySet();
        } else {
            setKeySet = null;
        }
        sb.append(setKeySet);
        sb.append(", isUserStrategyUnEnableReal: ");
        sb.append(z);
        StringBuilderCache.release(sb);
        if (!z && (c777420UUv = (C777420UUv) lazy.getValue()) != null && (mapLIZ = c777420UUv.LIZ()) != null && mapLIZ.containsKey(Integer.valueOf(i))) {
            return true;
        }
        return false;
    }
}
