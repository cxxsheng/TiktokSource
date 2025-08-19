package com.ss.android.ugc.aweme.profile.tab.tabimpl;

import X.AbstractC19287710Rc;
import X.C10W6;
import X.C817760Vvn;
import android.content.res.Resources;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.model.TabSetting;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.BrandTabFragment;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class BrandTab implements IProfileTab {
    public static volatile BrandTab LIZ;

    public static BrandTab LIZ() {
        if (LIZ == null) {
            synchronized (BrandTab.class) {
                if (LIZ == null) {
                    LIZ = new BrandTab();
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
        return 7;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab
    public final AbstractC19287710Rc createFragment(IProfileTabManager profileTabManager) {
        Intrinsics.checkNotNullParameter(profileTabManager, "profileTabManager");
        return new BrandTabFragment();
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab
    public final String tabName(User user) throws Resources.NotFoundException {
        com.ss.android.ugc.aweme.profile.model.BrandTab brandTab;
        String title;
        Intrinsics.checkNotNullParameter(user, "user");
        TabSetting tabSetting = user.getTabSetting();
        if (tabSetting != null && (brandTab = tabSetting.getBrandTab()) != null && (title = brandTab.getTitle()) != null && title.length() > 0) {
            return title;
        }
        String string = C817760Vvn.LJ().getString(R.string.__res_0x7f112bb9);
        Intrinsics.checkNotNull(string);
        return string;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab
    public final boolean shouldAddWhenInit(User user, IProfileTabManager profileTabManager) {
        TabSetting tabSetting;
        com.ss.android.ugc.aweme.profile.model.BrandTab brandTab;
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(profileTabManager, "profileTabManager");
        if (C10W6.LJJI(user) || (tabSetting = user.getTabSetting()) == null || (brandTab = tabSetting.getBrandTab()) == null || !brandTab.isShowBrandTab()) {
            return false;
        }
        return true;
    }
}
