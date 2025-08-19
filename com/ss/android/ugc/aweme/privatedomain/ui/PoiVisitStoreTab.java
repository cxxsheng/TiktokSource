package com.ss.android.ugc.aweme.privatedomain.ui;

import X.AbstractC19287710Rc;
import X.C2262281DZv;
import X.C817760Vvn;
import android.content.res.Resources;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class PoiVisitStoreTab implements IProfileTab {
    public static volatile PoiVisitStoreTab LIZ;

    public static PoiVisitStoreTab LIZ() {
        if (LIZ == null) {
            synchronized (PoiVisitStoreTab.class) {
                if (LIZ == null) {
                    LIZ = new PoiVisitStoreTab();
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
        return false;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab
    public final int tabType() {
        return 22;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab
    public final AbstractC19287710Rc createFragment(IProfileTabManager profileTabManager) {
        Intrinsics.checkNotNullParameter(profileTabManager, "profileTabManager");
        return new C2262281DZv();
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab
    public final String tabName(User user) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(user, "user");
        String string = C817760Vvn.LJ().getString(R.string.__res_0x7f116b1e);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
