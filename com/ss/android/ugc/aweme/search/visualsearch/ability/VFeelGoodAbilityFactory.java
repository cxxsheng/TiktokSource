package com.ss.android.ugc.aweme.search.visualsearch.ability;

import X.InterfaceC1190660gyr;
import com.ss.android.ugc.aweme.newhubble.ability.AbilityId;
import com.ss.android.ugc.aweme.newhubble.ability.IAbilityFactory;

/* loaded from: classes12.dex */
public final class VFeelGoodAbilityFactory implements IAbilityFactory {
    public static volatile VFeelGoodAbilityFactory LIZ;

    public static VFeelGoodAbilityFactory LIZ() {
        if (LIZ == null) {
            synchronized (VFeelGoodAbilityFactory.class) {
                if (LIZ == null) {
                    LIZ = new VFeelGoodAbilityFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.newhubble.ability.IAbilityFactory
    public final AbilityId id() {
        return AbilityId.VISUAL_FEEL_GOOD;
    }

    @Override // com.ss.android.ugc.aweme.newhubble.ability.IAbilityFactory
    public final InterfaceC1190660gyr create(Object obj) {
        return new VisualSearchFeelGoodAbility();
    }
}
