package com.ss.android.ugc.aweme.search.dynamic.ability.mix;

import com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility;

/* loaded from: classes15.dex */
public class MixSupportAbilityFactory implements ISearchDynamicAbility.IFactory {
    public static volatile MixSupportAbilityFactory LIZ;

    public static MixSupportAbilityFactory LIZ() {
        if (LIZ == null) {
            synchronized (MixSupportAbilityFactory.class) {
                if (LIZ == null) {
                    LIZ = new MixSupportAbilityFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final String getName() {
        return "MixSupportAbility";
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final int getScope() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final ISearchDynamicAbility create() {
        return new MixSupportAbility();
    }
}
