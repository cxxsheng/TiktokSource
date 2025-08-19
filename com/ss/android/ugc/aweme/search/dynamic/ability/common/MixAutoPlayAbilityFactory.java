package com.ss.android.ugc.aweme.search.dynamic.ability.common;

import com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility;

/* loaded from: classes15.dex */
public class MixAutoPlayAbilityFactory implements ISearchDynamicAbility.IFactory {
    public static volatile MixAutoPlayAbilityFactory LIZ;

    public static MixAutoPlayAbilityFactory LIZ() {
        if (LIZ == null) {
            synchronized (MixAutoPlayAbilityFactory.class) {
                if (LIZ == null) {
                    LIZ = new MixAutoPlayAbilityFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final String getName() {
        return "MixAutoPlayAbility";
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final int getScope() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final ISearchDynamicAbility create() {
        return new MixAutoPlayAbility();
    }
}
