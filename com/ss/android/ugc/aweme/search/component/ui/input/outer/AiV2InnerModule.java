package com.ss.android.ugc.aweme.search.component.ui.input.outer;

import X.C0ZHL;
import X.C1201920hH1;
import X.C1203050hIq;
import X.InterfaceC1203140hIz;
import X.InterfaceC891850Ys0;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import java.util.Iterator;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiV2InnerModule extends BaseModule {
    public C1203050hIq d;

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        FragmentActivity fragmentActivity = moduleContext.LIZJ;
        if (fragmentActivity != null) {
            this.d = C1201920hH1.LIZ(fragmentActivity);
        }
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC891850Ys0) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof InterfaceC891850Ys0) {
            obj = next;
        }
        InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) obj;
        if (interfaceC891850Ys0 != null) {
            interfaceC891850Ys0.f(InterfaceC1203140hIz.class, new ALambdaS857S0100000_26(this, 860));
        }
    }
}
