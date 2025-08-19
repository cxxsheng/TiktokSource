package com.ss.android.ugc.aweme.search.ai.specificbiz.container.dynamic.ability;

import com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility;

/* loaded from: classes15.dex */
public final class AiSupportAbilityFactory implements ISearchDynamicAbility.IFactory {
    public static volatile AiSupportAbilityFactory LIZ;

    public static AiSupportAbilityFactory LIZ() {
        if (LIZ == null) {
            synchronized (AiSupportAbilityFactory.class) {
                if (LIZ == null) {
                    LIZ = new AiSupportAbilityFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final String getName() {
        return "AiSupportAbility";
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final int getScope() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final ISearchDynamicAbility create() {
        return new AiSupportAbility();
    }
}
