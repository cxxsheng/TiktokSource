package com.ss.android.ugc.aweme.search.visualsearch.module;

import X.C880100YXt;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class VSearchVideoEventModuleFactory implements IModule.IFactory {
    public static volatile VSearchVideoEventModuleFactory LIZ;

    public static VSearchVideoEventModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (VSearchVideoEventModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new VSearchVideoEventModuleFactory();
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
        return "VisualSearchVideoEventModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new C880100YXt();
    }
}
