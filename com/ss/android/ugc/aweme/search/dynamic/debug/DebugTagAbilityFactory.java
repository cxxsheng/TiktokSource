package com.ss.android.ugc.aweme.search.dynamic.debug;

import com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility;

/* loaded from: classes15.dex */
public class DebugTagAbilityFactory implements ISearchDynamicAbility.IFactory {
    public static volatile DebugTagAbilityFactory LIZ;

    public static DebugTagAbilityFactory LIZ() {
        if (LIZ == null) {
            synchronized (DebugTagAbilityFactory.class) {
                if (LIZ == null) {
                    LIZ = new DebugTagAbilityFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final String getName() {
        return "DebugTagAbility";
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final int getScope() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final ISearchDynamicAbility create() {
        return new DebugTagAbility();
    }
}
