package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.substream;

import X.C1197310h9a;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request.RequestParamsConfig;

/* loaded from: classes12.dex */
public class SearchAiRequestParamsModuleFactory implements IModule.IFactory {
    public static volatile SearchAiRequestParamsModuleFactory LIZ;

    public static SearchAiRequestParamsModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiRequestParamsModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiRequestParamsModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "ai_chat";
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
        return new C1197310h9a(requestParamsConfig);
    }
}
