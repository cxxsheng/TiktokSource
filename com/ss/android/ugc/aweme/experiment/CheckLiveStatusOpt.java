package com.ss.android.ugc.aweme.experiment;

import X.C938440aQ3;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;

@ABKey("check_live_status_opt")
/* loaded from: classes16.dex */
public final class CheckLiveStatusOpt {

    @Group(isDefault = true, value = "默认配置")
    public static final C938440aQ3 LIZ = new C938440aQ3();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(746));

    @JvmStatic
    public static final boolean LIZ() {
        return LIZIZ().LJ();
    }

    public static C938440aQ3 LIZIZ() {
        return (C938440aQ3) LIZIZ.getValue();
    }
}
