package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.preload;

import X.C1181120gjT;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes15.dex */
public class PreloadDynamicComponentModuleFactory implements IModule.IFactory {
    public static volatile PreloadDynamicComponentModuleFactory LIZ;

    public static PreloadDynamicComponentModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (PreloadDynamicComponentModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new PreloadDynamicComponentModuleFactory();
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
        return "preload_dynamic_component";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[create] config:");
        sb.append(obj);
        sb.append(' ');
        C1181120gjT.LIZ("PreloadDynamicComponent", StringBuilderCache.release(sb));
        return new PreloadDynamicComponentModule();
    }
}
