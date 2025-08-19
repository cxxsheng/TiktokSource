package com.ss.android.ugc.aweme.search.dynamic.ability.mix;

import X.C889800Yoh;
import com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility;

/* loaded from: classes15.dex */
public final class PatchAbilityAbilityFactory implements ISearchDynamicAbility.IFactory {
    public static volatile PatchAbilityAbilityFactory LIZ;

    public static PatchAbilityAbilityFactory LIZ() {
        if (LIZ == null) {
            synchronized (PatchAbilityAbilityFactory.class) {
                if (LIZ == null) {
                    LIZ = new PatchAbilityAbilityFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final int getScope() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final String getName() {
        return "PatchAbility";
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final ISearchDynamicAbility create() {
        return new C889800Yoh();
    }
}
