package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.preload;

import X.C1181120gjT;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes15.dex */
public class PreloadResourceModuleFactory implements IModule.IFactory {
    public static volatile PreloadResourceModuleFactory LIZ;

    public static PreloadResourceModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (PreloadResourceModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new PreloadResourceModuleFactory();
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
        return "preload_resource";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[create] config:");
        sb.append(obj);
        sb.append(' ');
        C1181120gjT.LIZ("PreloadResourceModule", StringBuilderCache.release(sb));
        return new PreloadResourceModule();
    }
}
