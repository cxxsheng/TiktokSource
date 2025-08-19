package com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix;

import Y.AObjectS159S0100000_21;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class MixBusinessModuleFactory implements IModule.IFactory {
    public static volatile MixBusinessModuleFactory LIZ;

    public static MixBusinessModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (MixBusinessModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new MixBusinessModuleFactory();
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
        return "MixBusinessModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new BaseModule() { // from class: X.0YVi
            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
            public final void LLLLLLLZIL(C0ZHL moduleContext) {
                Object obj2;
                Object next;
                Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
                super.LLLLLLLZIL(moduleContext);
                SearchRecomWordModel searchRecomWordModel = (SearchRecomWordModel) ViewModelProviders.of(moduleContext.LIZIZ).get(SearchRecomWordModel.class);
                searchRecomWordModel.gl1(moduleContext.LIZIZ);
                Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
                while (true) {
                    obj2 = null;
                    if (it.hasNext()) {
                        next = it.next();
                        if (next instanceof C0Z12) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                if (next instanceof C0Z12) {
                    obj2 = next;
                }
                C0Z12 c0z12 = (C0Z12) obj2;
                if (c0z12 != null) {
                    c0z12.LJLLILLLL(moduleContext.LIZIZ, new AObjectS159S0100000_21(searchRecomWordModel, 239));
                }
            }
        };
    }
}
