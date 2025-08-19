package com.ss.android.ugc.aweme.search.dynamic.business.monitor;

import com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility;

/* loaded from: classes15.dex */
public class PerfMonitorAbilityFactory implements ISearchDynamicAbility.IFactory {
    public static volatile PerfMonitorAbilityFactory LIZ;

    public static PerfMonitorAbilityFactory LIZ() {
        if (LIZ == null) {
            synchronized (PerfMonitorAbilityFactory.class) {
                if (LIZ == null) {
                    LIZ = new PerfMonitorAbilityFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final String getName() {
        return "PerfMonitorAbility";
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final int getScope() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final ISearchDynamicAbility create() {
        return new PerfMonitorAbility();
    }
}
