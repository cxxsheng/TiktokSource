package com.ss.android.ugc.aweme.basic.experiment;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("groupon_cache_ability_setting")
/* loaded from: classes.dex */
public final class GrouponCacheAbilitySetting {

    @Group(isDefault = true)
    public static final GrouponCacheAbilityConfig LIZ = new GrouponCacheAbilityConfig(10, 168);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((GrouponCacheAbilitySetting$config$2) new Function0<GrouponCacheAbilityConfig>() { // from class: com.ss.android.ugc.aweme.basic.experiment.GrouponCacheAbilitySetting$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ GrouponCacheAbilityConfig invoke() {
            SettingsManager settingsManager = SettingsManager.getInstance();
            GrouponCacheAbilityConfig grouponCacheAbilityConfig = GrouponCacheAbilitySetting.LIZ;
            GrouponCacheAbilityConfig grouponCacheAbilityConfig2 = (GrouponCacheAbilityConfig) settingsManager.getValueSafely("groupon_cache_ability_setting", GrouponCacheAbilityConfig.class, grouponCacheAbilityConfig);
            if (grouponCacheAbilityConfig2 != null) {
                return grouponCacheAbilityConfig2;
            }
            return grouponCacheAbilityConfig;
        }
    });
}
