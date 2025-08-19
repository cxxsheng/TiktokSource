package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.lynx;

import X.C895480Yxr;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes15.dex */
public class DynamicDocumentModuleFactory implements IModule.IFactory {
    public static volatile DynamicDocumentModuleFactory LIZ;

    public static DynamicDocumentModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (DynamicDocumentModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new DynamicDocumentModuleFactory();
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
        return "DynamicDocumentConfig";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        DynamicDocumentModuleConfig dynamicDocumentModuleConfig;
        if (obj instanceof DynamicDocumentModuleConfig) {
            dynamicDocumentModuleConfig = (DynamicDocumentModuleConfig) obj;
        } else {
            dynamicDocumentModuleConfig = null;
        }
        return new C895480Yxr(dynamicDocumentModuleConfig);
    }
}
