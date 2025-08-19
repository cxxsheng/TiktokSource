package com.ss.android.ugc.aweme.search.visualsearch.ability;

import X.InterfaceC1190660gyr;
import com.ss.android.ugc.aweme.newhubble.ability.AbilityId;
import com.ss.android.ugc.aweme.newhubble.ability.IAbilityFactory;

/* loaded from: classes12.dex */
public final class SearchAbilityFactory implements IAbilityFactory {
    public static volatile SearchAbilityFactory LIZ;

    public static SearchAbilityFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchAbilityFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchAbilityFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.newhubble.ability.IAbilityFactory
    public final AbilityId id() {
        return AbilityId.VISUAL_SEARCH_ABILITY;
    }

    @Override // com.ss.android.ugc.aweme.newhubble.ability.IAbilityFactory
    public final InterfaceC1190660gyr create(Object obj) {
        return new VisualSearchAbility();
    }
}
