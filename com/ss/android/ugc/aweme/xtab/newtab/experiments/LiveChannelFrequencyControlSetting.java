package com.ss.android.ugc.aweme.xtab.newtab.experiments;

import X.C932670aGk;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;

@ABKey("live_channel_frequency_control_setting")
/* loaded from: classes16.dex */
public final class LiveChannelFrequencyControlSetting {

    @Group(isDefault = true, value = "默认")
    public static final C932670aGk LIZ = new C932670aGk();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(1003));

    public static C932670aGk LIZ() {
        return (C932670aGk) LIZIZ.getValue();
    }
}
