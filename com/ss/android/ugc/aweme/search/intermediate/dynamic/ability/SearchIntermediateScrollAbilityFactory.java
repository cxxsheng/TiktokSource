package com.ss.android.ugc.aweme.search.intermediate.dynamic.ability;

import com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility;

/* loaded from: classes20.dex */
public final class SearchIntermediateScrollAbilityFactory implements ISearchDynamicAbility.IFactory {
    public static volatile SearchIntermediateScrollAbilityFactory LIZIZ;
    public final String LIZ = "SearchIntermediateScrollAbility";

    public static SearchIntermediateScrollAbilityFactory LIZ() {
        if (LIZIZ == null) {
            synchronized (SearchIntermediateScrollAbilityFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SearchIntermediateScrollAbilityFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final int getScope() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final String getName() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final ISearchDynamicAbility create() {
        return new SearchIntermediateScrollAbility();
    }
}
