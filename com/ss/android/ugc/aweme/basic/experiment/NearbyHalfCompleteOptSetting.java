package com.ss.android.ugc.aweme.basic.experiment;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@SettingsKey("nearby_half_complete_opt_setting")
/* loaded from: classes13.dex */
public final class NearbyHalfCompleteOptSetting {

    @Group(isDefault = true)
    public static final HalfCompleteConfig LIZ = new HalfCompleteConfig(CollectionsKt__CollectionsJVMKt.listOf(new ItemConfig("top_util_card", 15, 8, 8)));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(377));
}
