package com.ss.android.ugc.aweme.tabs.effect;

import X.AbstractC19287710Rc;
import X.C10W6;
import X.C1326420kVp;
import X.C817760Vvn;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.feed.api.PropReplaceService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class EffectTab implements IProfileTab {
    public static volatile EffectTab LIZ;

    public static EffectTab LIZ() {
        if (LIZ == null) {
            synchronized (EffectTab.class) {
                if (LIZ == null) {
                    LIZ = new EffectTab();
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
        return 4;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab
    public final AbstractC19287710Rc createFragment(IProfileTabManager profileTabManager) {
        Intrinsics.checkNotNullParameter(profileTabManager, "profileTabManager");
        return new C1326420kVp();
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab
    public final String tabName(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        String strReplace = PropReplaceService.INSTANCE.replace(C817760Vvn.LJ().getString(R.string.__res_0x7f112ecd));
        Intrinsics.checkNotNull(strReplace);
        return strReplace;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab
    public final boolean shouldAddWhenInit(User user, IProfileTabManager profileTabManager) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(profileTabManager, "profileTabManager");
        if (!C10W6.LJJI(user)) {
            if (user.getVerificationType() == 3 || user.isEffectArtist()) {
                return true;
            }
            return false;
        }
        return false;
    }
}
