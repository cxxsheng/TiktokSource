package com.ss.android.ugc.aweme.detail.ultra.component.arch.anim.enter;

import X.AbstractC551370Ld6;
import X.AbstractC551380Ld7;
import X.C551300Lcz;
import X.InterfaceC551310Ld0;
import com.ss.android.ugc.aweme.detail.ultra.component.base.lifecycle.LifecycleOwnerType;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes6.dex */
public final class EnterAnimComponent extends AbstractC551370Ld6 {
    @Override // X.AbstractC551370Ld6
    public final void LJIL(C551300Lcz customized) {
        Intrinsics.checkNotNullParameter(customized, "customized");
        LJJI(customized.a);
    }

    @Override // X.AbstractC551370Ld6, X.InterfaceC551500LdJ
    public final void LJIIL(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        LJIJJ();
        InterfaceC551310Ld0 interfaceC551310Ld0 = LJIILL().getConfig().LIZ.LJII;
        if (interfaceC551310Ld0 instanceof C551300Lcz) {
            InterfaceC551310Ld0 interfaceC551310Ld02 = ((C551300Lcz) interfaceC551310Ld0).a;
            if (interfaceC551310Ld02 instanceof AbstractC551380Ld7) {
                Intrinsics.checkNotNull(interfaceC551310Ld02, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.ultra.config.style.AbsTransitionComponent");
                FlowKt.launchIn(FlowKt.onEach(((AbstractC551380Ld7) interfaceC551310Ld02).c, new EnterAnimComponent$onCreate$1(this, null)), LJIILL().LLJIJIL());
                return;
            }
        }
        LJIJJLI();
    }
}
