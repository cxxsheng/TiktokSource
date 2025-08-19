package com.ss.android.ugc.aweme.search.dynamic.ability.mix;

import com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility;

/* loaded from: classes15.dex */
public final class VsProgrammeAbilityFactory implements ISearchDynamicAbility.IFactory {
    public static volatile VsProgrammeAbilityFactory LIZ;

    public static VsProgrammeAbilityFactory LIZ() {
        if (LIZ == null) {
            synchronized (VsProgrammeAbilityFactory.class) {
                if (LIZ == null) {
                    LIZ = new VsProgrammeAbilityFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final String getName() {
        return "VsProgrammeAbility";
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final int getScope() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final ISearchDynamicAbility create() {
        return new VsProgrammeAbility();
    }
}
