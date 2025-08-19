package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@ABKey("record_inspire_detail_ui_opt")
/* loaded from: classes12.dex */
public final class InspireTabDetailPageUIOpt {

    @Group(isDefault = true, value = "默认，线上")
    public static final boolean DEFAULT = false;
    public static final InspireTabDetailPageUIOpt INSTANCE = new InspireTabDetailPageUIOpt();

    @Group("UI优化")
    public static final boolean OPT = true;
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(845));

    public final boolean getValue() {
        return ((Boolean) value$delegate.getValue()).booleanValue();
    }
}
