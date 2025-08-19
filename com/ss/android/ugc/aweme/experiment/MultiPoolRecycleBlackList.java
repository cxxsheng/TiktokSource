package com.ss.android.ugc.aweme.experiment;

import android.util.SparseIntArray;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;

@ABKey("multi_pool_recycle_list_type")
/* loaded from: classes16.dex */
public final class MultiPoolRecycleBlackList {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(757));
    public static boolean LIZIZ = true;
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(756));

    public static boolean LIZ(int i) {
        Lazy lazy = LIZJ;
        if (((SparseIntArray) lazy.getValue()).size() == 0) {
            return true;
        }
        if (LIZIZ) {
            if (((SparseIntArray) lazy.getValue()).get(i, 0) != 1) {
                return false;
            }
        } else if (((SparseIntArray) lazy.getValue()).get(i, 0) == 1) {
            return false;
        }
        return true;
    }
}
