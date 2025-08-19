package com.ss.android.ugc.aweme.search.dynamic.ability.ecommerce;

import com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility;

/* loaded from: classes15.dex */
public class DiggPresenterAbilityFactory implements ISearchDynamicAbility.IFactory {
    public static volatile DiggPresenterAbilityFactory LIZ;

    public static DiggPresenterAbilityFactory LIZ() {
        if (LIZ == null) {
            synchronized (DiggPresenterAbilityFactory.class) {
                if (LIZ == null) {
                    LIZ = new DiggPresenterAbilityFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final String getName() {
        return "DiggPresenterAbility";
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final int getScope() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final ISearchDynamicAbility create() {
        return new DiggPresenterAbility();
    }
}
