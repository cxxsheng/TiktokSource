package com.ss.android.ugc.aweme.discover.discuss.module;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class GeneralCommentBottomBarModuleFactory implements IModule.IFactory {
    public static volatile GeneralCommentBottomBarModuleFactory LIZJ;
    public final String LIZ = "DiscussPanel";
    public final String LIZIZ = "general";

    public static GeneralCommentBottomBarModuleFactory LIZ() {
        if (LIZJ == null) {
            synchronized (GeneralCommentBottomBarModuleFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new GeneralCommentBottomBarModuleFactory();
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
        return new GeneralCommentBottomBarModule();
    }
}
