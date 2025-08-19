package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.jump;

import X.AbstractC1023460cdB;
import X.AbstractC888220Ym9;
import X.C0ZHL;
import X.InterfaceC862090Xl6;
import com.ss.android.ugc.aweme.discover.absettings.SearchCachalotListLeakOptimize;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class MixDetailJumpModule extends BaseModule implements InterfaceC862090Xl6 {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 676));

    @Override // X.InterfaceC862090Xl6
    public final AbstractC1023460cdB<?, ?> LJIIZILJ() {
        return (AbstractC1023460cdB) this.d.getValue();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void onDetach() {
        super.onDetach();
        AbstractC888220Ym9 abstractC888220Ym9 = (AbstractC888220Ym9) this.d.getValue();
        abstractC888220Ym9.getClass();
        if (((Boolean) SearchCachalotListLeakOptimize.LIZ.getValue()).booleanValue()) {
            abstractC888220Ym9.a = null;
            abstractC888220Ym9.b = null;
            abstractC888220Ym9.c = null;
            abstractC888220Ym9.g = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
    }
}
