package com.ss.android.ugc.aweme.search.dynamic.ability.ad;

import com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility;

/* loaded from: classes15.dex */
public class AdDelegateAbilityFactory implements ISearchDynamicAbility.IFactory {
    public static volatile AdDelegateAbilityFactory LIZ;

    public static AdDelegateAbilityFactory LIZ() {
        if (LIZ == null) {
            synchronized (AdDelegateAbilityFactory.class) {
                if (LIZ == null) {
                    LIZ = new AdDelegateAbilityFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final String getName() {
        return "AdDelegateAbility";
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final int getScope() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final ISearchDynamicAbility create() {
        return new AdDelegateAbility();
    }
}
