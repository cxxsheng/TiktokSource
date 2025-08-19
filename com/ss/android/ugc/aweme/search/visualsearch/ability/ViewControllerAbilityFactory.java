package com.ss.android.ugc.aweme.search.visualsearch.ability;

import X.C1190690gyu;
import X.InterfaceC1190660gyr;
import com.ss.android.ugc.aweme.newhubble.ability.AbilityId;
import com.ss.android.ugc.aweme.newhubble.ability.IAbilityFactory;

/* loaded from: classes12.dex */
public final class ViewControllerAbilityFactory implements IAbilityFactory {
    public static volatile ViewControllerAbilityFactory LIZ;

    public static ViewControllerAbilityFactory LIZ() {
        if (LIZ == null) {
            synchronized (ViewControllerAbilityFactory.class) {
                if (LIZ == null) {
                    LIZ = new ViewControllerAbilityFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.newhubble.ability.IAbilityFactory
    public final AbilityId id() {
        return AbilityId.VISUAL_VIEW_CONTROLLER;
    }

    @Override // com.ss.android.ugc.aweme.newhubble.ability.IAbilityFactory
    public final InterfaceC1190660gyr create(Object obj) {
        return new C1190690gyu();
    }
}
