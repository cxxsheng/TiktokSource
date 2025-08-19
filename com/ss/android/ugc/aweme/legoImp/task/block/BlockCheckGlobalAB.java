package com.ss.android.ugc.aweme.legoImp.task.block;

import X.C1I1S;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;

@ABKey("block_check_config")
/* loaded from: classes48.dex */
public final class BlockCheckGlobalAB {

    @Group(isDefault = true, value = "default")
    public static final C1I1S LIZ = new C1I1S();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(189));

    public static C1I1S LIZ() {
        return (C1I1S) LIZIZ.getValue();
    }
}
