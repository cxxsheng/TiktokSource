package com.ss.android.ugc.aweme.favorites.ui.subtab;

import X.C10OS;
import X.C19269310Ka;
import com.ss.android.ugc.aweme.profile.ui.subtab.IProfileCollectSubTabCreator;
import com.ss.android.ugc.aweme.tools.external.ToolsExternalBusinessServiceImpl;
import com.ss.android.ugc.aweme.tools.external.profile.ui.TemplateCollectionFragment;

/* loaded from: classes33.dex */
public final class TemplateListTabCollect implements IProfileCollectSubTabCreator {
    public static volatile TemplateListTabCollect LIZ;

    public static TemplateListTabCollect LIZ() {
        if (LIZ == null) {
            synchronized (TemplateListTabCollect.class) {
                if (LIZ == null) {
                    LIZ = new TemplateListTabCollect();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.subtab.IProfileSubTabCreator
    public final C19269310Ka getSubTabItemData() {
        return new C19269310Ka(15, "模板");
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.subtab.IProfileSubTabCreator
    public final C10OS createFragment(boolean z) {
        ToolsExternalBusinessServiceImpl.LJJJJZI().LJJIIJZLJL();
        TemplateCollectionFragment templateCollectionFragment = new TemplateCollectionFragment();
        templateCollectionFragment.c = true;
        return templateCollectionFragment;
    }
}
