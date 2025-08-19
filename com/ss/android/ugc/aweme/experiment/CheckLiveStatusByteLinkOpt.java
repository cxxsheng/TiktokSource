package com.ss.android.ugc.aweme.experiment;

import X.C916230ZqE;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;

@ABKey("check_live_status_byte_link_opt")
/* loaded from: classes16.dex */
public final class CheckLiveStatusByteLinkOpt {

    @Group(isDefault = true, value = "默认配置")
    public static final C916230ZqE LIZ = new C916230ZqE();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(745));

    public static C916230ZqE LIZ() {
        return (C916230ZqE) LIZIZ.getValue();
    }
}
