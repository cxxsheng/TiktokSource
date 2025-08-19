package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.network;

import X.C1193120h2p;
import X.C1200460hEf;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes15.dex */
public class StreamRequestTriggerModuleFactory implements IModule.IFactory {
    public static volatile StreamRequestTriggerModuleFactory LIZ;

    public static StreamRequestTriggerModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (StreamRequestTriggerModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new StreamRequestTriggerModuleFactory();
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
        return "SearchAiStreamRequestTrigger";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        C1193120h2p c1193120h2p;
        if (!(obj instanceof C1193120h2p) || (c1193120h2p = (C1193120h2p) obj) == null) {
            c1193120h2p = new C1193120h2p(null, false, false, false, false, null, false, 16383);
        }
        return new C1200460hEf(c1193120h2p);
    }
}
