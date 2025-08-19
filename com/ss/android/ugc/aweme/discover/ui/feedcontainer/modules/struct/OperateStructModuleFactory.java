package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.struct;

import X.C1188860gvx;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class OperateStructModuleFactory implements IModule.IFactory {
    public static volatile OperateStructModuleFactory LIZ;

    public static OperateStructModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (OperateStructModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new OperateStructModuleFactory();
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
        return "OperateStructModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new C1188860gvx();
    }
}
