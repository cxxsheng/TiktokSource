package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.preload;

import android.os.Bundle;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.discover.absettings.SearchTemplateConfig;
import com.ss.android.ugc.aweme.discover.absettings.SearchTemplatePreloadConfig;
import com.ss.android.ugc.aweme.discover.absettings.SearchTemplatePreloadConfigExperiment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.search.utils.SearchDynamicTools;
import java.util.List;

/* loaded from: classes12.dex */
public class TemplatePreloadModuleFactory implements IModule.IFactory {
    public static volatile TemplatePreloadModuleFactory LIZ;

    public static TemplatePreloadModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (TemplatePreloadModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new TemplatePreloadModuleFactory();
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
        return "preload_template";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new BaseModule() { // from class: X.0Z23
            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
            public final void onCreate(Bundle bundle) {
                PageConfig pageConfig;
                C0Z2H c0z2h;
                boolean zPush = SceneContextTracker.push(this, "onCreate", "business");
                super.onCreate(bundle);
                SceneContextTracker.pop(zPush);
                SearchTemplatePreloadConfig searchTemplatePreloadConfigLIZ = SearchTemplatePreloadConfigExperiment.LIZ();
                C0ZHL c0zhlB0 = B0();
                String str = null;
                if (c0zhlB0 != null) {
                    pageConfig = c0zhlB0.LJ;
                } else {
                    pageConfig = null;
                }
                if ((pageConfig instanceof C0Z2H) && (c0z2h = (C0Z2H) pageConfig) != null) {
                    str = c0z2h.LIZLLL;
                }
                List<SearchTemplateConfig> configByTabType = searchTemplatePreloadConfigLIZ.getConfigByTabType(str);
                if (configByTabType != null) {
                    SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
                    SearchDynamicTools.LJIILLIIL(configByTabType);
                }
            }
        };
    }
}
