package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.foldview;

import X.C0ZHL;
import X.C1200500hEj;
import X.C1207650hQG;
import X.C874120YAt;
import X.InterfaceC1208950hSM;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import java.util.Iterator;
import kotlin.jvm.internal.AFLambdaS439S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchAiFoldViewModule extends BaseModule {
    public C1207650hQG d;

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void onDetach() {
        Object next;
        C874120YAt c874120YAt;
        super.onDetach();
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC1208950hSM) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (!(next instanceof InterfaceC1208950hSM)) {
                next = null;
            }
        } else {
            next = null;
        }
        C1207650hQG c1207650hQG = this.d;
        AFLambdaS439S0000000_26 block = AFLambdaS439S0000000_26.get$arr$(9);
        Intrinsics.checkNotNullParameter(block, "block");
        if (next == null || c1207650hQG == null || block.invoke(next, c1207650hQG) == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDetach, top1CardModuleApi or foldViewListener null! foldViewListener: ");
            sb.append(this.d);
            C1200500hEj.LJIIIIZZ("SearchAiFoldViewModule", StringBuilderCache.release(sb));
        }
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
                if (next instanceof InterfaceC1208950hSM) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof InterfaceC1208950hSM) {
            obj = next;
        }
        InterfaceC1208950hSM interfaceC1208950hSM = (InterfaceC1208950hSM) obj;
        if (interfaceC1208950hSM != null) {
            C1207650hQG c1207650hQG = this.d;
            if (c1207650hQG == null) {
                c1207650hQG = new C1207650hQG(moduleContext);
                this.d = c1207650hQG;
            }
            interfaceC1208950hSM.LJJLL(c1207650hQG);
            return;
        }
        C1200500hEj.LJIIIIZZ("SearchAiFoldViewModule", "onAllModulesAttached, ITopOneCardModuleApi get null!");
    }
}
