package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.autoplay;

import X.AnonymousClass0338;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class GeneralAutoPlayModuleFactory implements IModule.IFactory {
    public static volatile GeneralAutoPlayModuleFactory LIZ;

    public static GeneralAutoPlayModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (GeneralAutoPlayModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new GeneralAutoPlayModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "general";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "auto_play";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        AnonymousClass0338 anonymousClass0338;
        if (obj instanceof AnonymousClass0338) {
            anonymousClass0338 = (AnonymousClass0338) obj;
        } else {
            anonymousClass0338 = null;
        }
        return new GeneralAutoPlayModule(anonymousClass0338);
    }
}
