package com.ss.android.ugc.aweme.search.intermediate.dynamic.ability;

import com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility;

/* loaded from: classes20.dex */
public final class SearchIntermediateComponentLoadedAbilityFactory implements ISearchDynamicAbility.IFactory {
    public static volatile SearchIntermediateComponentLoadedAbilityFactory LIZJ;
    public final int LIZ = 1;
    public final String LIZIZ = "SearchIntermediateComponentLoadedAbility";

    public static SearchIntermediateComponentLoadedAbilityFactory LIZ() {
        if (LIZJ == null) {
            synchronized (SearchIntermediateComponentLoadedAbilityFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new SearchIntermediateComponentLoadedAbilityFactory();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final String getName() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final int getScope() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final ISearchDynamicAbility create() {
        return new SearchIntermediateComponentLoadedAbility();
    }
}
