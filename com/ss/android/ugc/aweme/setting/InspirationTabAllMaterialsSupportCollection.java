package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;

@ABKey("inspiration_tab_all_materials_support_collection")
/* loaded from: classes9.dex */
public final class InspirationTabAllMaterialsSupportCollection {

    @Group(isDefault = true, value = "关闭")
    public static final boolean CLOSE = false;

    @Group("打开")
    public static final boolean OPEN = true;
    public static final InspirationTabAllMaterialsSupportCollection INSTANCE = new InspirationTabAllMaterialsSupportCollection();
    public static final Lazy enable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(451));

    @JvmStatic
    public static /* synthetic */ void getEnable$annotations() {
    }

    public static final boolean getEnable() {
        return ((Boolean) enable$delegate.getValue()).booleanValue();
    }
}
