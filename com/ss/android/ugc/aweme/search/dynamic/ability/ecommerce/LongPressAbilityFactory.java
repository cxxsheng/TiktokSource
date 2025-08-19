package com.ss.android.ugc.aweme.search.dynamic.ability.ecommerce;

import com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility;

/* loaded from: classes15.dex */
public class LongPressAbilityFactory implements ISearchDynamicAbility.IFactory {
    public static volatile LongPressAbilityFactory LIZ;

    public static LongPressAbilityFactory LIZ() {
        if (LIZ == null) {
            synchronized (LongPressAbilityFactory.class) {
                if (LIZ == null) {
                    LIZ = new LongPressAbilityFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final String getName() {
        return "longPressPanel";
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final int getScope() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final ISearchDynamicAbility create() {
        return new LongPressAbility();
    }
}
