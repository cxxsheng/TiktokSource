package com.ss.android.ugc.aweme.search.visualsearch.module;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class ClickToLoadMoreModuleFactory implements IModule.IFactory {
    public static volatile ClickToLoadMoreModuleFactory LIZ;

    public static ClickToLoadMoreModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (ClickToLoadMoreModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new ClickToLoadMoreModuleFactory();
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
        return "delete_ecom_load_more";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new VisualDeleteEcomLoadMoreModule();
    }
}
