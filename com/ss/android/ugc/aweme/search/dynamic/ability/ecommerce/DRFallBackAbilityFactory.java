package com.ss.android.ugc.aweme.search.dynamic.ability.ecommerce;

import com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility;

/* loaded from: classes15.dex */
public class DRFallBackAbilityFactory implements ISearchDynamicAbility.IFactory {
    public static volatile DRFallBackAbilityFactory LIZ;

    public static DRFallBackAbilityFactory LIZ() {
        if (LIZ == null) {
            synchronized (DRFallBackAbilityFactory.class) {
                if (LIZ == null) {
                    LIZ = new DRFallBackAbilityFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final String getName() {
        return "drFallbackStatus";
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final int getScope() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final ISearchDynamicAbility create() {
        return new DRFallBackAbility();
    }
}
