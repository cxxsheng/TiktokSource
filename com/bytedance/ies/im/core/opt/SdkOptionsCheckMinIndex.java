package com.bytedance.ies.im.core.opt;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;

@ABKey("im_sdk_check_min_index")
/* loaded from: classes19.dex */
public final class SdkOptionsCheckMinIndex {
    public static final SdkOptionsCheckMinIndex INSTANCE = new SdkOptionsCheckMinIndex();

    @Group(isDefault = true, value = "Online")
    public static final boolean DEFAULT = true;

    @Group("Check minIndex")
    public static final boolean EXP1 = true;
    public static final Lazy enableCheckMinIndex$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(91));

    @JvmStatic
    public static /* synthetic */ void getEnableCheckMinIndex$annotations() {
    }

    public final boolean getDEFAULT() {
        return DEFAULT;
    }

    public final boolean getEXP1() {
        return EXP1;
    }

    public static final boolean getEnableCheckMinIndex() {
        return ((Boolean) enableCheckMinIndex$delegate.getValue()).booleanValue();
    }
}
