package com.ss.android.ugc.aweme.questionnaire;

import X.C883370YeK;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SearchMixQuestionnaireModuleFactory implements IModule.IFactory {
    public static volatile SearchMixQuestionnaireModuleFactory LIZ;

    public static SearchMixQuestionnaireModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchMixQuestionnaireModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchMixQuestionnaireModuleFactory();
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
        return "SearchMixQuestionnaireModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new C883370YeK();
    }
}
