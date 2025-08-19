package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.doublecolumn;

import X.C1208810hS8;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public final class DoubleColumnBgControlModuleFactory implements IModule.IFactory {
    public static volatile DoubleColumnBgControlModuleFactory LIZ;

    public static DoubleColumnBgControlModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (DoubleColumnBgControlModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new DoubleColumnBgControlModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "ai_chat";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "DoubleColumnBgControlModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new C1208810hS8();
    }
}
