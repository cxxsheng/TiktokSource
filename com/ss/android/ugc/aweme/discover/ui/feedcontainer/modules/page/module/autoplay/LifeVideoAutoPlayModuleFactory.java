package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.autoplay;

import X.AnonymousClass0338;
import X.C880690Ya0;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class LifeVideoAutoPlayModuleFactory implements IModule.IFactory {
    public static volatile LifeVideoAutoPlayModuleFactory LIZ;

    public static LifeVideoAutoPlayModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (LifeVideoAutoPlayModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new LifeVideoAutoPlayModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "life_service_video";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "auto_play";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        boolean z = obj instanceof AnonymousClass0338;
        return new C880690Ya0();
    }
}
