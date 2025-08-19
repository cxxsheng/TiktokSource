package com.ss.android.ugc.aweme.search.visualsearch.ability;

import X.InterfaceC1190660gyr;
import com.ss.android.ugc.aweme.newhubble.ability.AbilityId;
import com.ss.android.ugc.aweme.newhubble.ability.IAbilityFactory;

/* loaded from: classes12.dex */
public final class MemoryMonitorAbilityFactory implements IAbilityFactory {
    public static volatile MemoryMonitorAbilityFactory LIZ;

    public static MemoryMonitorAbilityFactory LIZ() {
        if (LIZ == null) {
            synchronized (MemoryMonitorAbilityFactory.class) {
                if (LIZ == null) {
                    LIZ = new MemoryMonitorAbilityFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.newhubble.ability.IAbilityFactory
    public final AbilityId id() {
        return AbilityId.VISUAL_MEMORY_MONITOR;
    }

    @Override // com.ss.android.ugc.aweme.newhubble.ability.IAbilityFactory
    public final InterfaceC1190660gyr create(Object obj) {
        return new VisualMemoryMonitorAbility();
    }
}
