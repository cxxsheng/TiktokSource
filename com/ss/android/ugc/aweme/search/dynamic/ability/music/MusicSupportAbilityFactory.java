package com.ss.android.ugc.aweme.search.dynamic.ability.music;

import com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility;

/* loaded from: classes15.dex */
public class MusicSupportAbilityFactory implements ISearchDynamicAbility.IFactory {
    public static volatile MusicSupportAbilityFactory LIZ;

    public static MusicSupportAbilityFactory LIZ() {
        if (LIZ == null) {
            synchronized (MusicSupportAbilityFactory.class) {
                if (LIZ == null) {
                    LIZ = new MusicSupportAbilityFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final String getName() {
        return "MusicSupportAbility";
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final int getScope() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final ISearchDynamicAbility create() {
        return new MusicSupportAbility();
    }
}
