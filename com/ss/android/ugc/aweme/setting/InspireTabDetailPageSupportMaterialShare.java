package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@ABKey("record_inspire_detail_support_share_material")
/* loaded from: classes2.dex */
public final class InspireTabDetailPageSupportMaterialShare {

    @Group(isDefault = true, value = "默认，线上")
    public static final boolean DEFAULT = false;
    public static final InspireTabDetailPageSupportMaterialShare INSTANCE = new InspireTabDetailPageSupportMaterialShare();

    @Group("支持分享")
    public static final boolean ENABLE = true;
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(541));

    public final boolean getValue() {
        return ((Boolean) value$delegate.getValue()).booleanValue();
    }
}
