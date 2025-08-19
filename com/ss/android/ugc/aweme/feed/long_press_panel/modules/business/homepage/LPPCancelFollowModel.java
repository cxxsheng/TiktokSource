package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C10W6;
import X.C1328330kYu;
import X.C19512111Fk;
import X.C21629519e6;
import X.C841600Wt9;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPConfigSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPCancelFollowModel extends LongPressPanelAbsModule {
    public final LPPConfigSpace g = LPPConfigSpace.PRIORITY_CANCEL_FOLLOW;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPCancelFollowModel";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.g;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final int LJJIII(LongPressPanelParams params) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(params, "params");
        if (C1328330kYu.LIZIZ.LJ() || (aweme = getAweme()) == null || aweme.isAd() || FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJJI(params.getAweme()) || C21629519e6.LJJJJLL(aweme)) {
            return 8;
        }
        C19512111Fk.LIZIZ.getBlockService().LJ();
        if (TextUtils.equals(getEnterFrom(), "homepage_familiar") && C10W6.LJIIL(aweme)) {
            return 8;
        }
        boolean zEquals = TextUtils.equals(getEnterFrom(), "homepage_hot");
        if ((!TextUtils.equals(getEnterFrom(), "homepage_follow") && !TextUtils.equals(getEnterFrom(), "homepage_follow_ecom") && !TextUtils.equals(getEnterFrom(), "homepage_familiar") && !zEquals) || !C10W6.LJIIL(aweme)) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy<Integer> lazy = LongPressPanelCommonItemView.q;
        LongPressPanelCommonItemView longPressPanelCommonItemViewLIZ = C841600Wt9.LIZ(context, LJIL());
        longPressPanelCommonItemViewLIZ.e2("取消关注");
        longPressPanelCommonItemViewLIZ.T1(R.drawable.__res_0x7f082db2, false);
        longPressPanelCommonItemViewLIZ.f2();
        LJJIJL(longPressPanelCommonItemViewLIZ, new ALambdaS906S0100000_22(this, 362));
        return longPressPanelCommonItemViewLIZ;
    }
}
