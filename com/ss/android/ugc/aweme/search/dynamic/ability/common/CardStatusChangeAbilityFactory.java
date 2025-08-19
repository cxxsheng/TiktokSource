package com.ss.android.ugc.aweme.search.dynamic.ability.common;

import com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility;

/* loaded from: classes15.dex */
public final class CardStatusChangeAbilityFactory implements ISearchDynamicAbility.IFactory {
    public static volatile CardStatusChangeAbilityFactory LIZ;

    public static CardStatusChangeAbilityFactory LIZ() {
        if (LIZ == null) {
            synchronized (CardStatusChangeAbilityFactory.class) {
                if (LIZ == null) {
                    LIZ = new CardStatusChangeAbilityFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final String getName() {
        return "CardStatusChangeAbility";
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final int getScope() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final ISearchDynamicAbility create() {
        return new CardStatusChangeAbility();
    }
}
