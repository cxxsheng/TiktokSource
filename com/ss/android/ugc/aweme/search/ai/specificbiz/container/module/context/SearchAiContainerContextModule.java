package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.context;

import X.C0Z4V;
import X.C0ZHL;
import X.C1205140hMD;
import X.C1206370hOC;
import X.C896600Yzf;
import X.C897600Z3b;
import X.C898510Z6o;
import X.InterfaceC1205100hM9;
import X.InterfaceC891850Ys0;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.scene.AiContainerScene;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS113S0201000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchAiContainerContextModule extends BaseModule {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 852));

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        C897600Z3b config;
        Object next;
        C1205140hMD c1205140hMD;
        InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0LJIILIIL;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        int dimension = (int) moduleContext.LIZ.getResources().getDimension(R.dimen.__res_0x7f0709ee);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            config = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC1205100hM9) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof InterfaceC1205100hM9)) {
            next = null;
        }
        InterfaceC1205100hM9 interfaceC1205100hM9 = (InterfaceC1205100hM9) next;
        if (interfaceC1205100hM9 != null) {
            config = interfaceC1205100hM9.getConfig();
        }
        AiContainerScene aiContainerSceneLIZIZ = C1206370hOC.LIZIZ(moduleContext.LJ.LIZ);
        C0Z4V c0z4v = (C0Z4V) this.d.getValue();
        if (c0z4v != null && (c1205140hMD = c0z4v.b) != null && (interfaceC891850Ys0LJIILIIL = c1205140hMD.LJIILIIL()) != null) {
            interfaceC891850Ys0LJIILIIL.f(C896600Yzf.class, new ALambdaS113S0201000_21(config, dimension, aiContainerSceneLIZIZ, 2));
        }
    }
}
