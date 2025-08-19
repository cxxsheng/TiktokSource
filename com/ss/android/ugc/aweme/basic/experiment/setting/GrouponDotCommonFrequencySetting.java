package com.ss.android.ugc.aweme.basic.experiment.setting;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleFrequencyBean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@SettingsKey("global_groupon_dot_freqs_array")
/* loaded from: classes17.dex */
public final class GrouponDotCommonFrequencySetting {

    @Group(isDefault = true, value = "默认值")
    public static final NearbyGeneralBubbleFrequencyBean[] LIZ = new NearbyGeneralBubbleFrequencyBean[0];
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(194));
}
