package com.ss.android.ugc.aweme.favorites.ui.subtab;

import X.C10OS;
import X.C19269310Ka;
import com.ss.android.ugc.aweme.profile.ui.subtab.IProfileCollectSubTabCreator;
import com.ss.android.ugc.aweme.tools.external.ToolsExternalBusinessServiceImpl;
import com.ss.android.ugc.aweme.tools.external.profile.ui.EffectTemplateCollectionFragment;

/* loaded from: classes33.dex */
public final class EffectTemplateListTabCollect implements IProfileCollectSubTabCreator {
    public static volatile EffectTemplateListTabCollect LIZ;

    public static EffectTemplateListTabCollect LIZ() {
        if (LIZ == null) {
            synchronized (EffectTemplateListTabCollect.class) {
                if (LIZ == null) {
                    LIZ = new EffectTemplateListTabCollect();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.subtab.IProfileSubTabCreator
    public final C19269310Ka getSubTabItemData() {
        return new C19269310Ka(22, "特效与模版");
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.subtab.IProfileSubTabCreator
    public final C10OS createFragment(boolean z) {
        ToolsExternalBusinessServiceImpl.LJJJJZI().LJJIIJZLJL();
        EffectTemplateCollectionFragment effectTemplateCollectionFragment = new EffectTemplateCollectionFragment();
        effectTemplateCollectionFragment.c = true;
        return effectTemplateCollectionFragment;
    }
}
