package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DeconstructDataFetchFactory implements IModule.IFactory {
    public static volatile DeconstructDataFetchFactory LIZ;

    public static DeconstructDataFetchFactory LIZ() {
        if (LIZ == null) {
            synchronized (DeconstructDataFetchFactory.class) {
                if (LIZ == null) {
                    LIZ = new DeconstructDataFetchFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "deconstruct";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "dataFetchModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new DataFetchModule() { // from class: X.0YyI
            public C1189990gxm j;

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data.DataFetchModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
            public final void LLLLLLLZIL(C0ZHL moduleContext) {
                Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
                super.LLLLLLLZIL(moduleContext);
                this.j = C881040YaZ.LIZ(moduleContext.LIZJ);
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data.DataFetchModule, X.C0Z12
            public final void c(HashMap<String, Object> params, C1172020gUn requestEnv) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(requestEnv, "requestEnv");
                super.c(params, requestEnv);
                C1189990gxm c1189990gxm = this.j;
                if (c1189990gxm != null) {
                    c1189990gxm.h = System.currentTimeMillis();
                }
            }
        };
    }
}
