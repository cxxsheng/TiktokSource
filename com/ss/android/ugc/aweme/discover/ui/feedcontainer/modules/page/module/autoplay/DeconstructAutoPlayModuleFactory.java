package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.autoplay;

import X.AnonymousClass0338;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.autoplay.DeconstructAutoPlayerManager;
import com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class DeconstructAutoPlayModuleFactory implements IModule.IFactory {
    public static volatile DeconstructAutoPlayModuleFactory LIZ;

    public static DeconstructAutoPlayModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (DeconstructAutoPlayModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new DeconstructAutoPlayModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "deconstruct";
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
        return new GeneralAutoPlayModule(anonymousClass0338) { // from class: X.0YaK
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
                return new DeconstructAutoPlayerManager(c0z2h, fragment, viewLJJIJL, recyclerViewAbstractE, interfaceC884120YfXLJJLIIIJJIZ, tabFeedModelI0, interfaceC887870Yla, c0yr8LLJJIJIIJIL);
            }
        };
    }
}
