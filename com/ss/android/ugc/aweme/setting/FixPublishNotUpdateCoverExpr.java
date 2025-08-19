package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

@ABKey("fix_publish_not_update_cover")
/* loaded from: classes11.dex */
public final class FixPublishNotUpdateCoverExpr {

    @Group(isDefault = true, value = "默认开启")
    public static final boolean DEFAULT = true;
    public static final FixPublishNotUpdateCoverExpr INSTANCE = new FixPublishNotUpdateCoverExpr();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(353));

    public final boolean enable() {
        return getValue();
    }

    public final boolean getValue() {
        return ((Boolean) value$delegate.getValue()).booleanValue();
    }
}
