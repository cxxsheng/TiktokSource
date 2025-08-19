package com.ss.android.ugc.aweme.search.dynamic.ability.ecommerce;

import X.C889710YoY;
import com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility;

/* loaded from: classes15.dex */
public class EcomPitayaAbilityFactory implements ISearchDynamicAbility.IFactory {
    public static volatile EcomPitayaAbilityFactory LIZ;

    public static EcomPitayaAbilityFactory LIZ() {
        if (LIZ == null) {
            synchronized (EcomPitayaAbilityFactory.class) {
                if (LIZ == null) {
                    LIZ = new EcomPitayaAbilityFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final String getName() {
        return "EcomPitayaAbility";
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final int getScope() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final ISearchDynamicAbility create() {
        return new C889710YoY();
    }
}
