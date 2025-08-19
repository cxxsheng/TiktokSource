package com.ss.android.ugc.aweme.search.intermediate.dynamic.ability;

import com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility;

/* loaded from: classes20.dex */
public final class SearchIntermediatePageHeightAbilityFactory implements ISearchDynamicAbility.IFactory {
    public static volatile SearchIntermediatePageHeightAbilityFactory LIZJ;
    public final int LIZ = 1;
    public final String LIZIZ = "SearchIntermediatePageHeightAbility";

    public static SearchIntermediatePageHeightAbilityFactory LIZ() {
        if (LIZJ == null) {
            synchronized (SearchIntermediatePageHeightAbilityFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new SearchIntermediatePageHeightAbilityFactory();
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
        return new SearchIntermediatePageHeightAbility();
    }
}
