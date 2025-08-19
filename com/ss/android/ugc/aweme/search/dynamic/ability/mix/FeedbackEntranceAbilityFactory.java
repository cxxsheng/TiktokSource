package com.ss.android.ugc.aweme.search.dynamic.ability.mix;

import com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility;

/* loaded from: classes15.dex */
public class FeedbackEntranceAbilityFactory implements ISearchDynamicAbility.IFactory {
    public static volatile FeedbackEntranceAbilityFactory LIZ;

    public static FeedbackEntranceAbilityFactory LIZ() {
        if (LIZ == null) {
            synchronized (FeedbackEntranceAbilityFactory.class) {
                if (LIZ == null) {
                    LIZ = new FeedbackEntranceAbilityFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final String getName() {
        return "FeedbackEntranceAbility";
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final int getScope() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final ISearchDynamicAbility create() {
        return new FeedbackEntranceAbility();
    }
}
