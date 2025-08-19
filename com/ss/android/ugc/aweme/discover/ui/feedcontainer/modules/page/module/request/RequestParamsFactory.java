package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request;

import X.C1183710gne;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class RequestParamsFactory implements IModule.IFactory {
    public static volatile RequestParamsFactory LIZ;

    public static RequestParamsFactory LIZ() {
        if (LIZ == null) {
            synchronized (RequestParamsFactory.class) {
                if (LIZ == null) {
                    LIZ = new RequestParamsFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "default";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "RequestParamsModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        RequestParamsConfig requestParamsConfig;
        if (obj instanceof RequestParamsConfig) {
            requestParamsConfig = (RequestParamsConfig) obj;
        } else {
            requestParamsConfig = null;
        }
        return new C1183710gne(requestParamsConfig);
    }
}
