package com.ss.android.ugc.aweme.search.ai.specificbiz.container.dynamic.ability;

import com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility;

/* loaded from: classes15.dex */
public final class AiStreamMessageAbilityFactory implements ISearchDynamicAbility.IFactory {
    public static volatile AiStreamMessageAbilityFactory LIZ;

    public static AiStreamMessageAbilityFactory LIZ() {
        if (LIZ == null) {
            synchronized (AiStreamMessageAbilityFactory.class) {
                if (LIZ == null) {
                    LIZ = new AiStreamMessageAbilityFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final String getName() {
        return "AiStreamMessageAbility";
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final int getScope() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final ISearchDynamicAbility create() {
        return new AiStreamMessageAbility();
    }
}
