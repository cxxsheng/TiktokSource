package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;

@ABKey("enable_edit_creation_new_custom_tag")
/* loaded from: classes7.dex */
public final class EnableEditCreationNewCustomTag {

    @Group(isDefault = true)
    public static final boolean DEFAULT = false;
    public static final EnableEditCreationNewCustomTag INSTANCE = new EnableEditCreationNewCustomTag();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(614));

    @JvmStatic
    public static /* synthetic */ void getValue$annotations() {
    }

    public static final boolean getValue() {
        return ((Boolean) value$delegate.getValue()).booleanValue();
    }
}
