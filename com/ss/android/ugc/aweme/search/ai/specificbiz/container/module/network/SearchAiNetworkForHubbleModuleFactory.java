package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.network;

import X.C1193100h2n;
import X.C1193120h2p;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes20.dex */
public class SearchAiNetworkForHubbleModuleFactory implements IModule.IFactory {
    public static volatile SearchAiNetworkForHubbleModuleFactory LIZ;

    public static SearchAiNetworkForHubbleModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiNetworkForHubbleModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiNetworkForHubbleModuleFactory();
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
        return "SearchAiSseNetworkHubble";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        C1193120h2p c1193120h2p;
        if (!(obj instanceof C1193120h2p) || (c1193120h2p = (C1193120h2p) obj) == null) {
            c1193120h2p = new C1193120h2p(null, false, false, false, false, null, false, 16383);
        }
        return new C1193100h2n(c1193120h2p);
    }
}
