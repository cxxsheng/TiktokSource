package com.ss.android.ugc.aweme.search.cachalot.feedback;

import X.C888070Ylu;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class CardHelperFactory implements IModule.IFactory {
    public static volatile CardHelperFactory LIZ;

    public static CardHelperFactory LIZ() {
        if (LIZ == null) {
            synchronized (CardHelperFactory.class) {
                if (LIZ == null) {
                    LIZ = new CardHelperFactory();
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
        return "card_helper";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new C888070Ylu();
    }
}
