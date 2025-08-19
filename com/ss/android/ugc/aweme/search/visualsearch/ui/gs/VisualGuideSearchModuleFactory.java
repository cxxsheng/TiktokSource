package com.ss.android.ugc.aweme.search.visualsearch.ui.gs;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class VisualGuideSearchModuleFactory implements IModule.IFactory {
    public static volatile VisualGuideSearchModuleFactory LIZ;

    public static VisualGuideSearchModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (VisualGuideSearchModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new VisualGuideSearchModuleFactory();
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
        return "GuideSearchModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new DeconstructGuideSearchModule();
    }
}
