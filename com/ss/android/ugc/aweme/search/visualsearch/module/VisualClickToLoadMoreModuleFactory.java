package com.ss.android.ugc.aweme.search.visualsearch.module;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.search.module.ClickToLoadMoreModule;

/* loaded from: classes12.dex */
public class VisualClickToLoadMoreModuleFactory implements IModule.IFactory {
    public static volatile VisualClickToLoadMoreModuleFactory LIZ;

    public static VisualClickToLoadMoreModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (VisualClickToLoadMoreModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new VisualClickToLoadMoreModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "general_vision_ai";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "hubble_load_more";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new ClickToLoadMoreModule() { // from class: X.02p8
            @Override // com.ss.android.ugc.aweme.search.module.ClickToLoadMoreModule
            public final String J0() {
                return "895615";
            }

            @Override // com.ss.android.ugc.aweme.search.module.ClickToLoadMoreModule
            public final void M0() {
                N0();
            }
        };
    }
}
