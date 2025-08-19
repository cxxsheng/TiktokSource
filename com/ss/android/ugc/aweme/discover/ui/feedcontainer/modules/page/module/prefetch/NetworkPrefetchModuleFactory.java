package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.prefetch;

import X.C810102zI;
import X.C897990Z4o;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes12.dex */
public final class NetworkPrefetchModuleFactory implements IModule.IFactory {
    public static volatile NetworkPrefetchModuleFactory LIZJ;
    public final String LIZ = "network_prefetch";
    public final String LIZIZ = "";

    public static NetworkPrefetchModuleFactory LIZ() {
        if (LIZJ == null) {
            synchronized (NetworkPrefetchModuleFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new NetworkPrefetchModuleFactory();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        if (obj instanceof C810102zI) {
            return new C897990Z4o((C810102zI) obj);
        }
        return new C897990Z4o(new C810102zI(CollectionsKt__CollectionsKt.emptyList()));
    }
}
