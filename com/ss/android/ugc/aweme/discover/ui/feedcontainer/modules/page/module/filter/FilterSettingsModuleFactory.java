package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.filter;

import X.C770702sw;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class FilterSettingsModuleFactory implements IModule.IFactory {
    public static volatile FilterSettingsModuleFactory LIZ;

    public static FilterSettingsModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (FilterSettingsModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new FilterSettingsModuleFactory();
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
        return "filter_settings";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        C770702sw c770702sw;
        if (obj instanceof C770702sw) {
            c770702sw = (C770702sw) obj;
        } else {
            c770702sw = null;
        }
        return new FilterSettingsModule(c770702sw);
    }
}
