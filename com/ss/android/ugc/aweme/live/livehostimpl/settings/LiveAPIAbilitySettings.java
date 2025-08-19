package com.ss.android.ugc.aweme.live.livehostimpl.settings;

import X.C917260Zrt;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;

@ABKey("live_api_ability_config")
/* loaded from: classes16.dex */
public final class LiveAPIAbilitySettings {

    @Group(isDefault = true, value = "默认配置")
    public static final C917260Zrt LIZ = new C917260Zrt();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(930));

    public static C917260Zrt LIZ() {
        return (C917260Zrt) LIZIZ.getValue();
    }
}
