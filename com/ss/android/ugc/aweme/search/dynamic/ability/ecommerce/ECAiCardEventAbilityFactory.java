package com.ss.android.ugc.aweme.search.dynamic.ability.ecommerce;

import X.C1183400gn9;
import com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility;

/* loaded from: classes20.dex */
public final class ECAiCardEventAbilityFactory implements ISearchDynamicAbility.IFactory {
    public static volatile ECAiCardEventAbilityFactory LIZ;

    public static ECAiCardEventAbilityFactory LIZ() {
        if (LIZ == null) {
            synchronized (ECAiCardEventAbilityFactory.class) {
                if (LIZ == null) {
                    LIZ = new ECAiCardEventAbilityFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final String getName() {
        return "ECAiCardEventAbility";
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final int getScope() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final ISearchDynamicAbility create() {
        return new C1183400gn9();
    }
}
