package com.ss.android.ugc.aweme.discover.ui.feedcontainer.live;

import X.AbstractC1023460cdB;
import X.C0YBP;
import X.C0ZHL;
import X.C562600LvD;
import X.InterfaceC862090Xl6;
import X.InterfaceC891850Ys0;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class LiveJumpModule extends BaseModule implements InterfaceC862090Xl6, C0YBP {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 573));

    @Override // X.InterfaceC862090Xl6
    public final AbstractC1023460cdB<?, ?> LJIIZILJ() {
        return (AbstractC1023460cdB) this.d.getValue();
    }

    @Override // X.C0YBP
    public final void LLLIIIIL() {
        C562600LvD.LIZ = (AbstractC1023460cdB) this.d.getValue();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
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
            interfaceC891850Ys0.f(C0YBP.class, new ALambdaS852S0100000_21(this, 574));
        }
    }
}
