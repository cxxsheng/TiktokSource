package com.ss.android.ugc.aweme.search.dynamic.ability.common;

import X.C892590YtC;
import com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility;

/* loaded from: classes15.dex */
public class JsbMessageBusAbilityFactory implements ISearchDynamicAbility.IFactory {
    public static volatile JsbMessageBusAbilityFactory LIZ;

    public static JsbMessageBusAbilityFactory LIZ() {
        if (LIZ == null) {
            synchronized (JsbMessageBusAbilityFactory.class) {
                if (LIZ == null) {
                    LIZ = new JsbMessageBusAbilityFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final String getName() {
        return "JsHandleAbility";
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final int getScope() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final ISearchDynamicAbility create() {
        return new C892590YtC();
    }
}
