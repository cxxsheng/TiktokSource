package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.mob;

import X.C0Z4V;
import X.C0ZHL;
import X.C1201670hGc;
import X.C1205140hMD;
import X.InterfaceC1197140h9J;
import X.InterfaceC897020Z0v;
import Y.AObjectS144S0100000_4;
import Y.AObjectS164S0100000_26;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchAiMobEventModule extends BaseModule {
    public long k;

    /* renamed from: m, reason: collision with root package name */
    public List<String> f12028m;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 741));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 735));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 738));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 740));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 737));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 736));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 739));
    public boolean l = true;

    public final C1201670hGc I0() {
        return (C1201670hGc) this.h.getValue();
    }

    public final SearchAiViewModel J0() {
        return (SearchAiViewModel) this.d.getValue();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        C1205140hMD c1205140hMD;
        InterfaceC1197140h9J interfaceC1197140h9JLJIILL;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        ALambdaS499S0200000_26 aLambdaS499S0200000_26 = new ALambdaS499S0200000_26(this, moduleContext, 65);
        C0Z4V c0z4v = (C0Z4V) this.f.getValue();
        if (c0z4v != null && (c1205140hMD = c0z4v.b) != null && (interfaceC1197140h9JLJIILL = c1205140hMD.LJIILL()) != null) {
            interfaceC1197140h9JLJIILL.LJJIIZI(moduleContext.LIZIZ, new AObjectS164S0100000_26(this, 138));
        }
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC1197140h9J) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof InterfaceC1197140h9J) {
            obj = next;
        }
        InterfaceC897020Z0v interfaceC897020Z0v = (InterfaceC897020Z0v) obj;
        if (interfaceC897020Z0v != null) {
            interfaceC897020Z0v.G(moduleContext.LIZIZ, new AObjectS144S0100000_4(aLambdaS499S0200000_26, 257));
        }
    }
}
