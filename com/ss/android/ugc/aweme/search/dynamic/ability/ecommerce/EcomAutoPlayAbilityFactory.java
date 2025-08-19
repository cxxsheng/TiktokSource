package com.ss.android.ugc.aweme.search.dynamic.ability.ecommerce;

import com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility;

/* loaded from: classes15.dex */
public class EcomAutoPlayAbilityFactory implements ISearchDynamicAbility.IFactory {
    public static volatile EcomAutoPlayAbilityFactory LIZ;

    public static EcomAutoPlayAbilityFactory LIZ() {
        if (LIZ == null) {
            synchronized (EcomAutoPlayAbilityFactory.class) {
                if (LIZ == null) {
                    LIZ = new EcomAutoPlayAbilityFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final String getName() {
        return "EcomAutoPlayAbility";
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final int getScope() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final ISearchDynamicAbility create() {
        return new EcomAutoPlayAbility();
    }
}
