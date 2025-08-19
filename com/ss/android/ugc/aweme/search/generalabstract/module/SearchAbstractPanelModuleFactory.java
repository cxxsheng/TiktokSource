package com.ss.android.ugc.aweme.search.generalabstract.module;

import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SearchAbstractPanelModuleFactory implements IModule.IFactory {
    public static volatile SearchAbstractPanelModuleFactory LIZ;

    public static SearchAbstractPanelModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchAbstractPanelModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchAbstractPanelModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "general_abstract";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "search_abstract_panel";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new BaseModule() { // from class: X.0h4L
            public RecyclerView d;

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
            public final void u(C0ZHL moduleContext) {
                Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
                super.u(moduleContext);
            }

            /* JADX WARN: Removed duplicated region for block: B:25:0x004e  */
            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LLLLLLLZIL(X.C0ZHL r5) {
                /*
                    r4 = this;
                    java.lang.String r0 = "moduleContext"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                    super.LLLLLLLZIL(r5)
                    X.0YAt r0 = r5.LIZLLL
                    r3 = 0
                    if (r0 == 0) goto L4e
                    java.util.List r0 = r0.LIZIZ()
                    java.util.Iterator r2 = r0.iterator()
                L15:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L4c
                    java.lang.Object r1 = r2.next()
                    boolean r0 = r1 instanceof X.InterfaceC891850Ys0
                    if (r0 == 0) goto L15
                L23:
                    boolean r0 = r1 instanceof X.InterfaceC891850Ys0
                    if (r0 != 0) goto L28
                    r1 = r3
                L28:
                    X.0Ys0 r1 = (X.InterfaceC891850Ys0) r1
                    if (r1 == 0) goto L4e
                    android.view.View r1 = r1.LJJIJL()
                L30:
                    boolean r0 = r1 instanceof androidx.recyclerview.widget.RecyclerView
                    if (r0 == 0) goto L37
                    r3 = r1
                    androidx.recyclerview.widget.RecyclerView r3 = (androidx.recyclerview.widget.RecyclerView) r3
                L37:
                    r4.d = r3
                    boolean r0 = com.ss.android.ugc.aweme.search.generalabstract.exp.SearchAbstractPanelVlmExp.LIZ()
                    if (r0 == 0) goto L4b
                    androidx.recyclerview.widget.RecyclerView r1 = r4.d
                    if (r1 == 0) goto L4b
                    X.0h4M r0 = new X.0h4M
                    r0.<init>()
                    r1.addOnItemTouchListener(r0)
                L4b:
                    return
                L4c:
                    r1 = r3
                    goto L23
                L4e:
                    r1 = r3
                    goto L30
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1194060h4L.LLLLLLLZIL(X.0ZHL):void");
            }
        };
    }
}
