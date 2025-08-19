package com.ss.android.ugc.aweme.livetab;

import X.AbstractC19287710Rc;
import X.C817760Vvn;
import android.content.res.Resources;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.model.ProfileTabInfoStruct;
import com.ss.android.ugc.aweme.profile.model.ProfileTabItem;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabManager;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class LiveTab implements IProfileTab {
    public static volatile LiveTab LIZ;

    public static LiveTab LIZ() {
        if (LIZ == null) {
            synchronized (LiveTab.class) {
                if (LIZ == null) {
                    LIZ = new LiveTab();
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
        return 32;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab
    public final AbstractC19287710Rc createFragment(IProfileTabManager profileTabManager) {
        Intrinsics.checkNotNullParameter(profileTabManager, "profileTabManager");
        return new LiveTabFragment();
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab
    public final String tabName(User user) throws Resources.NotFoundException {
        List<ProfileTabItem> profileTabList;
        Intrinsics.checkNotNullParameter(user, "user");
        ProfileTabInfoStruct profileTabInfoStruct = user.getProfileTabInfoStruct();
        String string = null;
        if (profileTabInfoStruct != null && (profileTabList = profileTabInfoStruct.getProfileTabList()) != null) {
            for (ProfileTabItem profileTabItem : profileTabList) {
                if (profileTabItem.getId() == 32 && !TextUtils.isEmpty(profileTabItem.getName())) {
                    string = profileTabItem.getName();
                }
            }
        }
        if (TextUtils.isEmpty(string)) {
            string = C817760Vvn.LJ().getString(R.string.__res_0x7f115306);
        }
        if (string == null) {
            return "直播";
        }
        return string;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab
    public final boolean shouldAddWhenInit(User user, IProfileTabManager profileTabManager) {
        List<ProfileTabItem> profileTabList;
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(profileTabManager, "profileTabManager");
        ProfileTabInfoStruct profileTabInfoStruct = user.getProfileTabInfoStruct();
        if (profileTabInfoStruct != null && (profileTabList = profileTabInfoStruct.getProfileTabList()) != null) {
            for (Object obj : profileTabList) {
                if (((ProfileTabItem) obj).getId() == 32) {
                    if (obj != null) {
                        return true;
                    }
                    return false;
                }
            }
            return false;
        }
        return false;
    }
}
