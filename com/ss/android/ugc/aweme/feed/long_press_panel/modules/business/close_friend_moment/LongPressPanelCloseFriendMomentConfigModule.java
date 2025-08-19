package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.close_friend_moment;

import X.C1090680eNb;
import X.C21629519e6;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPPanelSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPNotSeeHimModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPSpecialFollowModule;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LongPressPanelCloseFriendMomentConfigModule extends LongPressPanelAbsModule {
    public final View g;
    public final LPPPanelSpace h;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LongPressPanelCloseFriendMomentConfigModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.h;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final List<QUIModule> LJJIJLIJ() {
        ArrayList arrayList = new ArrayList();
        if (!C21629519e6.LJJJJLL(LJIL().getAweme())) {
            TextUtils.equals(LJIL().b, "close_friends_moment");
            arrayList.add(new LPPSpecialFollowModule());
            arrayList.add(new LPPNotSeeHimModule());
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final int LJJIII(LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        List<QUIModule> subModules = getSubModules();
        if (subModules != null && !subModules.isEmpty()) {
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.g;
    }

    public LongPressPanelCloseFriendMomentConfigModule(View root, C1090680eNb pUIManager, LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(pUIManager, "pUIManager");
        Intrinsics.checkNotNullParameter(params, "params");
        this.g = root;
        this.d = params;
        this.b = pUIManager;
        this.h = LPPPanelSpace.PRIORITY_HSR_FC;
    }
}
