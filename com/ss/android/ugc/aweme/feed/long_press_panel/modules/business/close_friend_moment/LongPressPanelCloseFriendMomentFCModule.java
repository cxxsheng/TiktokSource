package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.close_friend_moment;

import X.C1090680eNb;
import X.C13E4;
import X.C21629519e6;
import X.C2272281Dq3;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPPanelSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPDislikeVideoModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPFeedShareModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPSaveVideoModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPUpdateReminderModule;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LongPressPanelCloseFriendMomentFCModule extends LongPressPanelAbsModule {
    public final View g;
    public final LPPPanelSpace h;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LongPressPanelCloseFriendMomentFCModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.h;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final List<QUIModule> LJJIJLIJ() {
        ArrayList arrayList = new ArrayList();
        if (C21629519e6.LJJJJLL(LJIL().getAweme())) {
            arrayList.add(new LPPSaveVideoModule());
            if (!C2272281Dq3.LIZIZ.LJ(LJIL().getAweme())) {
                arrayList.add(new LPPFeedShareModule());
            }
            return arrayList;
        }
        if (!TextUtils.equals(LJIL().b, "close_friends_moment") && !C13E4.LIZJ(LJIL().getAweme(), LJIL().b)) {
            arrayList.add(new LPPDislikeVideoModule());
        }
        arrayList.add(new LPPSaveVideoModule());
        if (!C2272281Dq3.LIZIZ.LJ(LJIL().getAweme())) {
            arrayList.add(new LPPFeedShareModule());
        }
        arrayList.add(new LPPUpdateReminderModule());
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.g;
    }

    public LongPressPanelCloseFriendMomentFCModule(View root, C1090680eNb pUIManager, LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(pUIManager, "pUIManager");
        Intrinsics.checkNotNullParameter(params, "params");
        this.g = root;
        this.d = params;
        this.b = pUIManager;
        this.h = LPPPanelSpace.PRIORITY_HSR_FC;
    }
}
