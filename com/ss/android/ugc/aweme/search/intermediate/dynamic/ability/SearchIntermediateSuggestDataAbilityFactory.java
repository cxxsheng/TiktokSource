package com.ss.android.ugc.aweme.search.intermediate.dynamic.ability;

import com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility;

/* loaded from: classes20.dex */
public final class SearchIntermediateSuggestDataAbilityFactory implements ISearchDynamicAbility.IFactory {
    public static volatile SearchIntermediateSuggestDataAbilityFactory LIZJ;
    public final int LIZ = 1;
    public final String LIZIZ = "SearchIntermediateSuggestDataAbility";

    public static SearchIntermediateSuggestDataAbilityFactory LIZ() {
        if (LIZJ == null) {
            synchronized (SearchIntermediateSuggestDataAbilityFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new SearchIntermediateSuggestDataAbilityFactory();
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
        return new SearchIntermediateSuggestDataAbility();
    }
}
