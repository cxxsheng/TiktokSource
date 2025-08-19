package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.drawer;

import com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility;

/* loaded from: classes20.dex */
public final class AiDrawerHistoryAbilityFactory implements ISearchDynamicAbility.IFactory {
    public static volatile AiDrawerHistoryAbilityFactory LIZ;

    public static AiDrawerHistoryAbilityFactory LIZ() {
        if (LIZ == null) {
            synchronized (AiDrawerHistoryAbilityFactory.class) {
                if (LIZ == null) {
                    LIZ = new AiDrawerHistoryAbilityFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final String getName() {
        return "AiDrawerHistoryAbility";
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final int getScope() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final ISearchDynamicAbility create() {
        return new AiDrawerHistoryAbility();
    }
}
