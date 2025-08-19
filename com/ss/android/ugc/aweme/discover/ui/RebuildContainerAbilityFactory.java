package com.ss.android.ugc.aweme.discover.ui;

import X.C1190500gyb;
import X.InterfaceC1190660gyr;
import com.ss.android.ugc.aweme.newhubble.ability.AbilityId;
import com.ss.android.ugc.aweme.newhubble.ability.IAbilityFactory;

/* loaded from: classes12.dex */
public final class RebuildContainerAbilityFactory implements IAbilityFactory {
    public static volatile RebuildContainerAbilityFactory LIZ;

    public static RebuildContainerAbilityFactory LIZ() {
        if (LIZ == null) {
            synchronized (RebuildContainerAbilityFactory.class) {
                if (LIZ == null) {
                    LIZ = new RebuildContainerAbilityFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.newhubble.ability.IAbilityFactory
    public final AbilityId id() {
        return AbilityId.REBUILD_CONTAINER;
    }

    @Override // com.ss.android.ugc.aweme.newhubble.ability.IAbilityFactory
    public final InterfaceC1190660gyr create(Object obj) {
        return new C1190500gyb();
    }
}
