package com.ss.android.ugc.aweme.search.ai.specificbiz.container.dynamic.ability;

import com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility;

/* loaded from: classes20.dex */
public final class AiShareAbilityFactory implements ISearchDynamicAbility.IFactory {
    public static volatile AiShareAbilityFactory LIZ;

    public static AiShareAbilityFactory LIZ() {
        if (LIZ == null) {
            synchronized (AiShareAbilityFactory.class) {
                if (LIZ == null) {
                    LIZ = new AiShareAbilityFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final String getName() {
        return "AiShareAbility";
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final int getScope() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final ISearchDynamicAbility create() {
        return new AiShareAbility();
    }
}
