package com.minigame.merge.miniapphost.ubasicbase.ucbase.game;

import X.C0J2A;
import X.C484670Iso;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class IUnityGameAbilityService extends ContextService<BdpAppContext> {
    public abstract C0J2A getUnityAbility();

    public abstract void setUnityAbility(C0J2A c0j2a);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IUnityGameAbilityService(C484670Iso context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
