package com.ss.android.ugc.aweme.c2recommend.experiment;

import X.C2207571BLk;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

@ABKey("c2_entry_new_strategy_v3")
/* loaded from: classes42.dex */
public final class C2EntryRoundQuitExp {

    @Group(isDefault = true, value = "默认配置")
    public static final C2207571BLk LIZ = new C2207571BLk();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(156));

    public static boolean LIZ() {
        if (LIZIZ().LIZ() > 0) {
            return true;
        }
        return false;
    }

    public static C2207571BLk LIZIZ() {
        return (C2207571BLk) LIZIZ.getValue();
    }
}
