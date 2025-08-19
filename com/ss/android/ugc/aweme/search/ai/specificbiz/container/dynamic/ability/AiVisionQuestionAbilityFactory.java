package com.ss.android.ugc.aweme.search.ai.specificbiz.container.dynamic.ability;

import com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility;

/* loaded from: classes15.dex */
public final class AiVisionQuestionAbilityFactory implements ISearchDynamicAbility.IFactory {
    public static volatile AiVisionQuestionAbilityFactory LIZ;

    public static AiVisionQuestionAbilityFactory LIZ() {
        if (LIZ == null) {
            synchronized (AiVisionQuestionAbilityFactory.class) {
                if (LIZ == null) {
                    LIZ = new AiVisionQuestionAbilityFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final String getName() {
        return "AiVisionQuestionAbility";
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final int getScope() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final ISearchDynamicAbility create() {
        return new AiVisionQuestionAbility();
    }
}
