package com.ss.android.ugc.aweme.property;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;

@ABKey("independent_camera_record_snap_boost")
/* loaded from: classes3.dex */
public final class IndependentCameraRecordSnapBoost {
    public static final int LIZ = ABManager.getInstance().getIntValue(true, "independent_camera_record_snap_boost", 31744, 0);
    public static final boolean LIZIZ;
    public static final boolean LIZJ;
    public static final boolean LIZLLL;
    public static final boolean LJ;
    public static final boolean LJFF;
    public static final boolean LJI;
    public static final boolean LJII;
    public static final boolean LJIIIIZZ;
    public static final Lazy LJIIIZ;

    static {
        boolean z = true;
        boolean zLIZIZ = LIZIZ(1);
        LIZIZ = zLIZIZ;
        boolean zLIZIZ2 = LIZIZ(2);
        LIZJ = zLIZIZ2;
        if (!zLIZIZ && !zLIZIZ2) {
            z = false;
        }
        LIZLLL = z;
        LJ = LIZIZ(4);
        LJFF = LIZIZ(4096);
        LJI = LIZIZ(2097152);
        LJII = LIZIZ(8192);
        LJIIIIZZ = LIZIZ(4194304);
        LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(253));
    }

    @JvmStatic
    public static final boolean LIZIZ(int i) {
        if ((i & LIZ) != 0) {
            return true;
        }
        return false;
    }

    public static int LIZ(int i, int i2, Integer num, Integer num2) {
        if (LIZIZ(i)) {
            return 4;
        }
        if (LIZIZ(i2)) {
            return 3;
        }
        if (num != null && LIZIZ(num.intValue())) {
            return 1;
        }
        if (num2 != null && !LIZIZ(num2.intValue())) {
            return -2;
        }
        return -1;
    }
}
