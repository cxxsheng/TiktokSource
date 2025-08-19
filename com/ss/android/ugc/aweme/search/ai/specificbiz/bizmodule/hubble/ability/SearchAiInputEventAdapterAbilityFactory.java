package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.hubble.ability;

import X.C1190550gyg;
import X.C1190670gys;
import X.InterfaceC1190660gyr;
import com.ss.android.ugc.aweme.newhubble.ability.AbilityId;
import com.ss.android.ugc.aweme.newhubble.ability.IAbilityFactory;

/* loaded from: classes12.dex */
public final class SearchAiInputEventAdapterAbilityFactory implements IAbilityFactory {
    public static volatile SearchAiInputEventAdapterAbilityFactory LIZ;

    public static SearchAiInputEventAdapterAbilityFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiInputEventAdapterAbilityFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiInputEventAdapterAbilityFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.newhubble.ability.IAbilityFactory
    public final AbilityId id() {
        return AbilityId.AI_ADAPTER_ABILITY;
    }

    @Override // com.ss.android.ugc.aweme.newhubble.ability.IAbilityFactory
    public final InterfaceC1190660gyr create(Object obj) {
        C1190550gyg c1190550gyg;
        if (obj instanceof C1190550gyg) {
            c1190550gyg = (C1190550gyg) obj;
        } else {
            c1190550gyg = null;
        }
        return new C1190670gys(c1190550gyg);
    }
}
