package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.filter;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class FilterBoardViewModuleFactory implements IModule.IFactory {
    public static volatile FilterBoardViewModuleFactory LIZ;

    public static FilterBoardViewModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (FilterBoardViewModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new FilterBoardViewModuleFactory();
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
        return "type_filter";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new FilterBoardViewModule();
    }
}
