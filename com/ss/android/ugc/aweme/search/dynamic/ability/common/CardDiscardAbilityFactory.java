package com.ss.android.ugc.aweme.search.dynamic.ability.common;

import X.C889960Yox;
import com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility;

/* loaded from: classes15.dex */
public final class CardDiscardAbilityFactory implements ISearchDynamicAbility.IFactory {
    public static volatile CardDiscardAbilityFactory LIZ;

    public static CardDiscardAbilityFactory LIZ() {
        if (LIZ == null) {
            synchronized (CardDiscardAbilityFactory.class) {
                if (LIZ == null) {
                    LIZ = new CardDiscardAbilityFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final String getName() {
        return "CardDiscardAbility";
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final int getScope() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final ISearchDynamicAbility create() {
        return new C889960Yox();
    }
}
