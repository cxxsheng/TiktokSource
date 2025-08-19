package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.entity.module;

import X.AnonymousClass0338;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.autoplay.GeneralAutoPlayModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class SearchAiEntityAutoPlayModuleFactory implements IModule.IFactory {
    public static volatile SearchAiEntityAutoPlayModuleFactory LIZ;

    public static SearchAiEntityAutoPlayModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiEntityAutoPlayModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiEntityAutoPlayModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "ai_entity";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "auto_play";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        final AnonymousClass0338 anonymousClass0338;
        if (obj instanceof AnonymousClass0338) {
            anonymousClass0338 = (AnonymousClass0338) obj;
        } else {
            anonymousClass0338 = null;
        }
        return new GeneralAutoPlayModule(anonymousClass0338) { // from class: X.0YaI
            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.autoplay.AutoPlayModule
            public final C880740Ya5 J0(C0ZHL moduleContext, InterfaceC891850Ys0<?> interfaceC891850Ys0) {
                View viewLJJIJL;
                RecyclerViewAbstract recyclerViewAbstractE;
                InterfaceC884120YfX interfaceC884120YfXLJJLIIIJJIZ;
                Object next;
                Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
                C0Z2H c0z2h = (C0Z2H) moduleContext.LJ;
                Fragment fragment = moduleContext.LIZIZ;
                C0YR8 c0yr8LLJJIJIIJIL = null;
                if (interfaceC891850Ys0 != null) {
                    viewLJJIJL = interfaceC891850Ys0.LJJIJL();
                    recyclerViewAbstractE = interfaceC891850Ys0.e();
                    interfaceC884120YfXLJJLIIIJJIZ = interfaceC891850Ys0.LJJLIIIJJIZ();
                } else {
                    viewLJJIJL = null;
                    recyclerViewAbstractE = null;
                    interfaceC884120YfXLJJLIIIJJIZ = null;
                }
                TabFeedModel tabFeedModelI0 = I0();
                Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (next instanceof InterfaceC887870Yla) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                if (!(next instanceof InterfaceC887870Yla)) {
                    next = null;
                }
                InterfaceC887870Yla interfaceC887870Yla = (InterfaceC887870Yla) next;
                if (interfaceC891850Ys0 != null) {
                    c0yr8LLJJIJIIJIL = interfaceC891850Ys0.LLJJIJIIJIL();
                }
                return new C880740Ya5(c0z2h, fragment, viewLJJIJL, recyclerViewAbstractE, interfaceC884120YfXLJJLIIIJJIZ, tabFeedModelI0, interfaceC887870Yla, c0yr8LLJJIJIIJIL) { // from class: X.0Ya9
                    @Override // X.C880740Ya5
                    public final void LIZIZ(Aweme aweme, C21629419e5 c21629419e5) {
                    }

                    @Override // X.C880740Ya5
                    public final void LJFF() {
                    }

                    @Override // X.C880740Ya5
                    public final void LJI() {
                    }

                    @Override // X.C880740Ya5
                    public final boolean LJIIJ() {
                        return true;
                    }

                    @Override // X.C880740Ya5
                    public final void LJIILIIL(boolean z) {
                    }

                    @Override // X.C880740Ya5, com.ss.android.ugc.aweme.flowfeed.utils.a0.c
                    public final boolean LJJZZI() {
                        return true;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:7:0x000e  */
                    @Override // X.C880740Ya5
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Boolean LJIIIZ(androidx.fragment.app.Fragment r3) {
                        /*
                            r2 = this;
                            if (r3 == 0) goto Le
                            boolean r1 = r3.getUserVisibleHint()
                            r0 = 1
                            if (r1 != r0) goto Le
                        L9:
                            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                            return r0
                        Le:
                            r0 = 0
                            goto L9
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C880780Ya9.LJIIIZ(androidx.fragment.app.Fragment):java.lang.Boolean");
                    }

                    @Override // X.C880740Ya5
                    public final void LJIILJJIL(long j, Aweme aweme, String str, boolean z) {
                        super.LJIILJJIL(j, aweme, str, z);
                    }
                };
            }
        };
    }
}
