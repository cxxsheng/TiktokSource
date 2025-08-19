package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@ABKey("fresco_cover_shrink_opt")
/* loaded from: classes33.dex */
public final class ABFrescoCoverShrinkOpt {
    public static final ABFrescoCoverShrinkOpt INSTANCE = new ABFrescoCoverShrinkOpt();

    @Group(isDefault = true, value = "线上逻辑")
    public static final float multiple = 1.0f;
    public static final Lazy opt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(658));
    public static final Lazy enable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(657));

    public final float getMultiple() {
        return multiple;
    }

    public final boolean getEnable() {
        return ((Boolean) enable$delegate.getValue()).booleanValue();
    }

    public final float getOpt() {
        return ((Number) opt$delegate.getValue()).floatValue();
    }
}
