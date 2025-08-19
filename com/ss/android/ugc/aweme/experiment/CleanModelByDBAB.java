package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;

@ABKey("clean_model_by_db")
/* loaded from: classes47.dex */
public final class CleanModelByDBAB {

    @Group(isDefault = true, value = "default")
    public static final CleanModelByDBABConfig LIZ = new CleanModelByDBABConfig();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(316));

    public static CleanModelByDBABConfig LIZ() {
        return (CleanModelByDBABConfig) LIZIZ.getValue();
    }
}
