package com.ss.android.ugc.aweme.search.legacy.api.ability;

import com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility;

/* loaded from: classes15.dex */
public class DynamicCardSightAbilityFactory implements ISearchDynamicAbility.IFactory {
    public static volatile DynamicCardSightAbilityFactory LIZ;

    public static DynamicCardSightAbilityFactory LIZ() {
        if (LIZ == null) {
            synchronized (DynamicCardSightAbilityFactory.class) {
                if (LIZ == null) {
                    LIZ = new DynamicCardSightAbilityFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final String getName() {
        return "DynamicCardSightAbility";
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final int getScope() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final ISearchDynamicAbility create() {
        return new DynamicCardSightAbility();
    }
}
