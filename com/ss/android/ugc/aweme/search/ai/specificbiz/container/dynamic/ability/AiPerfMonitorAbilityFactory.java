package com.ss.android.ugc.aweme.search.ai.specificbiz.container.dynamic.ability;

import com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility;

/* loaded from: classes20.dex */
public class AiPerfMonitorAbilityFactory implements ISearchDynamicAbility.IFactory {
    public static volatile AiPerfMonitorAbilityFactory LIZ;

    public static AiPerfMonitorAbilityFactory LIZ() {
        if (LIZ == null) {
            synchronized (AiPerfMonitorAbilityFactory.class) {
                if (LIZ == null) {
                    LIZ = new AiPerfMonitorAbilityFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final String getName() {
        return "AiPerfMonitorAbility";
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final int getScope() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final ISearchDynamicAbility create() {
        return new AiPerfMonitorAbility();
    }
}
