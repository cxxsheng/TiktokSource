package com.ss.android.ugc.aweme.storytab;

import X.AbstractC19287710Rc;
import X.C1D1Y;
import X.C2253271D1e;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabManager;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class StoryProfileTab implements IProfileTab {
    public static volatile StoryProfileTab LIZ;

    public static StoryProfileTab LIZ() {
        if (LIZ == null) {
            synchronized (StoryProfileTab.class) {
                if (LIZ == null) {
                    LIZ = new StoryProfileTab();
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
    public final int tabType() {
        return 38;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab
    public final String tabName(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        String strLJII = C2253271D1e.LIZIZ().LJII();
        if (strLJII == null) {
            return BrandService.INSTANCE.getString("{social_brand}");
        }
        return strLJII;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab
    public final AbstractC19287710Rc createFragment(IProfileTabManager profileTabManager) {
        String uid;
        Intrinsics.checkNotNullParameter(profileTabManager, "profileTabManager");
        C1D1Y c1d1y = C1D1Y.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SocialProfileStoryTab_");
        User tabUser = profileTabManager.getTabUser();
        if (tabUser != null) {
            uid = tabUser.getUid();
        } else {
            uid = null;
        }
        sb.append(uid);
        return (AbstractC19287710Rc) c1d1y.LJ(StringBuilderCache.release(sb), c1d1y.LIZIZ(new ALambdaS932S0100000_48(profileTabManager, 456)));
    }
}
