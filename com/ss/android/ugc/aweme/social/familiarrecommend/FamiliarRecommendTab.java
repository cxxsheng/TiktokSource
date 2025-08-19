package com.ss.android.ugc.aweme.social.familiarrecommend;

import X.AbstractC19287710Rc;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FamiliarRecommendTab implements IProfileTab {
    public static volatile FamiliarRecommendTab LIZ;

    public static FamiliarRecommendTab LIZ() {
        if (LIZ == null) {
            synchronized (FamiliarRecommendTab.class) {
                if (LIZ == null) {
                    LIZ = new FamiliarRecommendTab();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab
    public final boolean isProfileTabV3() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab
    public final boolean shouldAddWhenInit(User user, IProfileTabManager profileTabManager) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(profileTabManager, "profileTabManager");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab
    public final String tabName(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        return "推荐";
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab
    public final int tabType() {
        return 33;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab
    public final AbstractC19287710Rc createFragment(IProfileTabManager profileTabManager) {
        Intrinsics.checkNotNullParameter(profileTabManager, "profileTabManager");
        return new FamiliarRecommendTabFragment();
    }
}
