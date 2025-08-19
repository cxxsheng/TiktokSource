package com.ss.android.ugc.aweme.discover.ui.feedcontainer.poi;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixCardInteractModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class PoiCardInteractModuleFactory implements IModule.IFactory {
    public static volatile PoiCardInteractModuleFactory LIZ;

    public static PoiCardInteractModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (PoiCardInteractModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new PoiCardInteractModuleFactory();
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
        return "CardInteract";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new MixCardInteractModule() { // from class: X.02oz
            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixCardInteractModule, X.InterfaceC1073290dvY
            public final String getEventType() {
                return "search_result_lifeservice_video";
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixCardInteractModule, X.InterfaceC1073290dvY
            public final String o2() {
                return "search_result_lifeservice_video";
            }
        };
    }
}
