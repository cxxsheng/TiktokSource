package com.ss.android.ugc.aweme.search.dynamic.business.async;

import com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility;

/* loaded from: classes15.dex */
public final class AsyncPendingAbilityFactory implements ISearchDynamicAbility.IFactory {
    public static volatile AsyncPendingAbilityFactory LIZ;

    public static AsyncPendingAbilityFactory LIZ() {
        if (LIZ == null) {
            synchronized (AsyncPendingAbilityFactory.class) {
                if (LIZ == null) {
                    LIZ = new AsyncPendingAbilityFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final String getName() {
        return "AsyncPendingAbility";
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final int getScope() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final ISearchDynamicAbility create() {
        return new AsyncPendingAbility();
    }
}
