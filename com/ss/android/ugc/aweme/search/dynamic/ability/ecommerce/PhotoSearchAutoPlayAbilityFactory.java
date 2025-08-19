package com.ss.android.ugc.aweme.search.dynamic.ability.ecommerce;

import com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility;

/* loaded from: classes15.dex */
public class PhotoSearchAutoPlayAbilityFactory implements ISearchDynamicAbility.IFactory {
    public static volatile PhotoSearchAutoPlayAbilityFactory LIZ;

    public static PhotoSearchAutoPlayAbilityFactory LIZ() {
        if (LIZ == null) {
            synchronized (PhotoSearchAutoPlayAbilityFactory.class) {
                if (LIZ == null) {
                    LIZ = new PhotoSearchAutoPlayAbilityFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final String getName() {
        return "PhotoAutoPlayAbility";
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final int getScope() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final ISearchDynamicAbility create() {
        return new PhotoSearchAutoPlayAbility();
    }
}
