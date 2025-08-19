package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.ability;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class AiCommonAbilityModuleFactory implements IModule.IFactory {
    public static volatile AiCommonAbilityModuleFactory LIZ;

    public static AiCommonAbilityModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (AiCommonAbilityModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new AiCommonAbilityModuleFactory();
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
        return "AiCommonAbilityModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new BaseModule() { // from class: X.0Z4W
            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
            public final void u(C0ZHL moduleContext) {
                C0Z4V c0z4vLIZIZ;
                Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
                super.u(moduleContext);
                C0Z4V c0z4vLIZ = C0Z4X.LIZ(moduleContext.LIZIZ);
                if (c0z4vLIZ != null) {
                    C874120YAt c874120YAt = moduleContext.LIZLLL;
                    c0z4vLIZ.a = c874120YAt;
                    c0z4vLIZ.b = new C1205140hMD(c874120YAt);
                }
                if (Intrinsics.areEqual(moduleContext.LJ.LIZ, "ai_chat") && (c0z4vLIZIZ = C0Z4X.LIZIZ(moduleContext.LIZJ)) != null) {
                    C874120YAt c874120YAt2 = moduleContext.LIZLLL;
                    c0z4vLIZIZ.a = c874120YAt2;
                    c0z4vLIZIZ.b = new C1205140hMD(c874120YAt2);
                }
            }
        };
    }
}
