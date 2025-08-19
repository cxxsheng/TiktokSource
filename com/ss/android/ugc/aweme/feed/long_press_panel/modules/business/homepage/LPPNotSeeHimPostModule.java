package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.AnonymousClass1164;
import X.C841600Wt9;
import X.InterfaceC19301810Wn;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPConfigSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPNotSeeHimPostModule extends LongPressPanelAbsModule {
    public final LPPConfigSpace g = LPPConfigSpace.PRIORITY_BLOCK_POST;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPNotSeeHimPostModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.g;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final int LJJIII(LongPressPanelParams params) {
        FeedParam feedParamLJJ;
        Intrinsics.checkNotNullParameter(params, "params");
        IFamiliarStoryService familiarStoryService = FamiliarFeedService.INSTANCE.getFamiliarStoryService();
        Aweme aweme = getAweme();
        VideoItemParams videoItemParamsLJII = params.LJII();
        if (videoItemParamsLJII != null) {
            feedParamLJJ = videoItemParamsLJII.LJJ();
        } else {
            feedParamLJJ = null;
        }
        if (familiarStoryService.LJII(aweme, feedParamLJJ)) {
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        User author;
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy<Integer> lazy = LongPressPanelCommonItemView.q;
        LongPressPanelCommonItemView longPressPanelCommonItemViewLIZ = C841600Wt9.LIZ(context, LJIL());
        InterfaceC19301810Wn interfaceC19301810WnLJIJI = AnonymousClass1164.LIZIZ.LJIJI();
        Aweme aweme = LJIL().getAweme();
        if (aweme != null) {
            author = aweme.getAuthor();
        } else {
            author = null;
        }
        longPressPanelCommonItemViewLIZ.e2(interfaceC19301810WnLJIJI.LJIIIIZZ(author));
        longPressPanelCommonItemViewLIZ.T1(R.drawable.__res_0x7f082e06, false);
        LJJIJL(longPressPanelCommonItemViewLIZ, new ALambdaS908S0100000_24(this, 440));
        return longPressPanelCommonItemViewLIZ;
    }
}
