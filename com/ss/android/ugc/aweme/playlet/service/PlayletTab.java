package com.ss.android.ugc.aweme.playlet.service;

import X.AbstractC19287710Rc;
import X.C19274510Ma;
import X.C817760Vvn;
import android.content.res.Resources;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PlayletTab implements IProfileTab {
    public static volatile PlayletTab LIZ;

    public static PlayletTab LIZ() {
        if (LIZ == null) {
            synchronized (PlayletTab.class) {
                if (LIZ == null) {
                    LIZ = new PlayletTab();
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
    public final int tabType() {
        return 17;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab
    public final AbstractC19287710Rc createFragment(IProfileTabManager profileTabManager) {
        Intrinsics.checkNotNullParameter(profileTabManager, "profileTabManager");
        return new C19274510Ma();
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab
    public final String tabName(User user) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(user, "user");
        String string = C817760Vvn.LJ().getString(R.string.__res_0x7f116808);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab
    public final boolean shouldAddWhenInit(User user, IProfileTabManager profileTabManager) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(profileTabManager, "profileTabManager");
        Boolean boolLJJIL = PlayletServiceProvider.INSTANCE.getPlayletHelper().LJJIL(user);
        Intrinsics.checkNotNullExpressionValue(boolLJJIL, "hasSeriesTab(...)");
        return boolLJJIL.booleanValue();
    }
}
