package com.bytedance.ies.im.core.exp;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("im_db_database_repair_opt")
/* loaded from: classes17.dex */
public final class ImDbRepairOptExperiment {

    @Group(isDefault = true)
    public static final boolean DEFAULT = false;
    public static final ImDbRepairOptExperiment INSTANCE = new ImDbRepairOptExperiment();
    public static final Lazy isEnable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(28));

    @JvmStatic
    public static /* synthetic */ void isEnable$annotations() {
    }

    public final boolean getDEFAULT() {
        return DEFAULT;
    }

    public static final boolean isEnable() {
        return ((Boolean) isEnable$delegate.getValue()).booleanValue();
    }
}
