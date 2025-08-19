package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.perform;

import X.C0Z9G;
import X.C0ZH3;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes15.dex */
public class PerformanceEventModuleFactory implements IModule.IFactory {
    public static volatile PerformanceEventModuleFactory LIZ;

    public static PerformanceEventModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (PerformanceEventModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new PerformanceEventModuleFactory();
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
        return "PerformanceEvent";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new C0Z9G((C0ZH3) obj);
    }
}
