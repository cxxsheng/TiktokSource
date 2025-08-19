package com.ss.android.ugc.aweme.search.abtest.settings;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@SettingsKey("search_intermediate_annie_x_basic_ability_block_list")
/* loaded from: classes20.dex */
public final class SearchIntermediateAnnieXBasicAbilityBlockList {

    @Group(isDefault = true, value = "默认")
    public static final String[] LIZ = {"AdDelegateAbility", "PreserveDataAbility"};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(589));

    public static Set LIZ() {
        return (Set) LIZIZ.getValue();
    }
}
