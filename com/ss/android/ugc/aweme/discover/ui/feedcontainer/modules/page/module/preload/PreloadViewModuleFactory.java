package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.preload;

import X.C0ZH0;
import X.C899080Z8t;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class PreloadViewModuleFactory implements IModule.IFactory {
    public static volatile PreloadViewModuleFactory LIZ;

    public static PreloadViewModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (PreloadViewModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new PreloadViewModuleFactory();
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
        return "preload_view_holder";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        C0ZH0 c0zh0;
        if (obj instanceof C0ZH0) {
            c0zh0 = (C0ZH0) obj;
        } else {
            c0zh0 = null;
        }
        return new C899080Z8t(c0zh0);
    }
}
