package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.doublecolumn;

import X.C0ZHE;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.doublecolumn.DoubleColumnDecoration;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class DoubleColumnBackgroundModuleFactory implements IModule.IFactory {
    public static volatile DoubleColumnBackgroundModuleFactory LIZ;

    public static DoubleColumnBackgroundModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (DoubleColumnBackgroundModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new DoubleColumnBackgroundModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "DoubleColumnBackgroundModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        final C0ZHE c0zhe;
        if (!(obj instanceof C0ZHE) || (c0zhe = (C0ZHE) obj) == null) {
            c0zhe = new C0ZHE(null, 3);
        }
        return new BaseModule(c0zhe) { // from class: X.0ZHF
            public final C0ZHE d;

            {
                Intrinsics.checkNotNullParameter(c0zhe, "config");
                this.d = c0zhe;
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
            public final void LLLLLLLZIL(C0ZHL moduleContext) {
                Object obj2;
                Object next;
                View viewLJJIJL;
                RecyclerView recyclerView;
                Object next2;
                Object next3;
                Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
                super.LLLLLLLZIL(moduleContext);
                C0ZHE c0zhe2 = this.d;
                if (c0zhe2.LIZ != null || c0zhe2.LIZIZ != null) {
                    Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
                    while (true) {
                        obj2 = null;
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
                    if (!(next instanceof InterfaceC891850Ys0)) {
                        next = null;
                    }
                    InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) next;
                    if (interfaceC891850Ys0 != null) {
                        viewLJJIJL = interfaceC891850Ys0.LJJIJL();
                    } else {
                        viewLJJIJL = null;
                    }
                    if ((viewLJJIJL instanceof RecyclerView) && (recyclerView = (RecyclerView) viewLJJIJL) != null) {
                        C0ZHE c0zhe3 = this.d;
                        Iterator<T> it2 = moduleContext.LIZLLL.LIZIZ().iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next2 = it2.next();
                                if (next2 instanceof InterfaceC1216770hey) {
                                    break;
                                }
                            } else {
                                next2 = null;
                                break;
                            }
                        }
                        if (!(next2 instanceof InterfaceC1216770hey)) {
                            next2 = null;
                        }
                        InterfaceC1216770hey interfaceC1216770hey = (InterfaceC1216770hey) next2;
                        Iterator<T> it3 = moduleContext.LIZLLL.LIZIZ().iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                next3 = it3.next();
                                if (next3 instanceof InterfaceC887880Ylb) {
                                    break;
                                }
                            } else {
                                next3 = null;
                                break;
                            }
                        }
                        if (next3 instanceof InterfaceC887880Ylb) {
                            obj2 = next3;
                        }
                        recyclerView.addItemDecoration(new DoubleColumnDecoration(c0zhe3, interfaceC1216770hey, (InterfaceC887880Ylb) obj2));
                    }
                }
            }
        };
    }
}
