package com.bytedance.minigame.bdp.unitycontainer.game.impl;

import X.C0J2A;
import X.C484670Iso;
import com.minigame.merge.miniapphost.ubasicbase.ucbase.game.IUnityGameAbilityService;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class UnityGameAbilityServiceImpl extends IUnityGameAbilityService {
    public WeakReference<C0J2A> abilityWk;
    public final C484670Iso context;

    public final WeakReference<C0J2A> getAbilityWk() {
        return this.abilityWk;
    }

    public final C484670Iso getContext() {
        return this.context;
    }

    @Override // com.minigame.merge.miniapphost.ubasicbase.ucbase.game.IUnityGameAbilityService
    public C0J2A getUnityAbility() {
        WeakReference<C0J2A> weakReference = this.abilityWk;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final void setAbilityWk(WeakReference<C0J2A> weakReference) {
        this.abilityWk = weakReference;
    }

    @Override // com.minigame.merge.miniapphost.ubasicbase.ucbase.game.IUnityGameAbilityService
    public void setUnityAbility(C0J2A c0j2a) {
        this.abilityWk = new WeakReference<>(c0j2a);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnityGameAbilityServiceImpl(C484670Iso context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }
}
