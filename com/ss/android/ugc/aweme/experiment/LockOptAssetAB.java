package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey("lock_opt_asset")
/* loaded from: classes20.dex */
public final class LockOptAssetAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(280));

    @JvmStatic
    public static final int LIZ(int i) {
        if (i != 4) {
            if (i != 8) {
                boolean z = true;
                if (i == 16) {
                    return 1;
                }
                int iIntValue = (((Number) LIZ.getValue()).intValue() >> (i * 4)) & 15;
                if (iIntValue >= 1) {
                    if (iIntValue <= 3) {
                        z = false;
                    }
                    if (!(false | z)) {
                        return iIntValue;
                    }
                }
                return 0;
            }
            return ((Number) LiveLockOptAssetAB.LIZ.getValue()).intValue();
        }
        return ((Number) SearchLockOptAssetAB.LIZ.getValue()).intValue();
    }
}
