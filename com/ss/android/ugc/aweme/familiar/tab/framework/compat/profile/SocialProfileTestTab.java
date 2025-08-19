package com.ss.android.ugc.aweme.familiar.tab.framework.compat.profile;

import X.AbstractC19287710Rc;
import X.C1D1X;
import X.C1D1Y;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabManager;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class SocialProfileTestTab implements IProfileTab {
    public static volatile SocialProfileTestTab LIZ;

    public static SocialProfileTestTab LIZ() {
        if (LIZ == null) {
            synchronized (SocialProfileTestTab.class) {
                if (LIZ == null) {
                    LIZ = new SocialProfileTestTab();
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
        return "测试社交tab";
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab
    public final int tabType() {
        return 9999;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab
    public final AbstractC19287710Rc createFragment(IProfileTabManager profileTabManager) {
        Intrinsics.checkNotNullParameter(profileTabManager, "profileTabManager");
        return C1D1X.LIZ("SocialProfileTab", C1D1Y.LIZIZ.LIZIZ(new ALambdaS932S0100000_48(profileTabManager, 106)));
    }
}
