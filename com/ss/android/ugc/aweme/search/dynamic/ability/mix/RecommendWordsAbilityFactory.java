package com.ss.android.ugc.aweme.search.dynamic.ability.mix;

import com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility;

/* loaded from: classes15.dex */
public class RecommendWordsAbilityFactory implements ISearchDynamicAbility.IFactory {
    public static volatile RecommendWordsAbilityFactory LIZ;

    public static RecommendWordsAbilityFactory LIZ() {
        if (LIZ == null) {
            synchronized (RecommendWordsAbilityFactory.class) {
                if (LIZ == null) {
                    LIZ = new RecommendWordsAbilityFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final String getName() {
        return "recommendWords";
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final int getScope() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final ISearchDynamicAbility create() {
        return new RecommendWordsAbility();
    }
}
