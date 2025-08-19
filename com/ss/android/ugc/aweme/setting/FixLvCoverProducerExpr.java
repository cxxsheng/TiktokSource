package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

@ABKey("fix_lv_cover_producer_enable")
/* loaded from: classes11.dex */
public final class FixLvCoverProducerExpr {

    @Group(isDefault = true, value = "对照组-线上")
    public static final int v0 = 0;
    public static final FixLvCoverProducerExpr INSTANCE = new FixLvCoverProducerExpr();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(352));

    public final boolean enable() {
        if (getValue() != 0) {
            return true;
        }
        return false;
    }

    public final int getValue() {
        return ((Number) value$delegate.getValue()).intValue();
    }
}
