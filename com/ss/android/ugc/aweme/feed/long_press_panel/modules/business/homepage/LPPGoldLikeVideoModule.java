package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C841600Wt9;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.downgradeimpl.GoldLikeInteractionDowngradeImpl;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPFeedbackAndControlSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.goldbooster_api.goldlike.IGoldLikeInteraction;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class LPPGoldLikeVideoModule extends LongPressPanelAbsModule {
    public Disposable g;
    public final LPPFeedbackAndControlSpace h = LPPFeedbackAndControlSpace.PRIORITY_GOLD_LIKE;

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final void LJJIIJ() {
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final void LJJIJIIJIL() {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPGoldLikeVideoModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.h;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final int LJJIII(LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        IGoldLikeInteraction iGoldLikeInteractionLIZ = GoldLikeInteractionDowngradeImpl.LIZ();
        if (iGoldLikeInteractionLIZ != null && iGoldLikeInteractionLIZ.shouldShowGoldLikeInPanel(params.getAweme())) {
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        int i;
        String authorUid;
        Intrinsics.checkNotNullParameter(context, "context");
        IGoldLikeInteraction iGoldLikeInteractionLIZ = GoldLikeInteractionDowngradeImpl.LIZ();
        if (iGoldLikeInteractionLIZ != null && iGoldLikeInteractionLIZ.shouldShowGoldLikeInPanel(getAweme())) {
            Aweme aweme = getAweme();
            if (aweme != null) {
                authorUid = aweme.getAuthorUid();
            } else {
                authorUid = null;
            }
            iGoldLikeInteractionLIZ.goldCoinsLikeShowEvent(authorUid, getAweme(), "long_press_board");
        }
        Lazy<Integer> lazy = LongPressPanelCommonItemView.q;
        LongPressPanelCommonItemView longPressPanelCommonItemViewLIZ = C841600Wt9.LIZ(context, LJIL());
        longPressPanelCommonItemViewLIZ.e2(iGoldLikeInteractionLIZ.getCoinsLikeGiftType(getAweme()).getTitle());
        if (iGoldLikeInteractionLIZ.getCoinsLikeGiftType(getAweme()) == IGoldLikeInteraction.GoldLikeGiftType.GOLD_LIKE_DEFAULT) {
            i = R.drawable.__res_0x7f0813d7;
        } else {
            i = R.drawable.__res_0x7f0813d6;
        }
        longPressPanelCommonItemViewLIZ.T1(i, false);
        longPressPanelCommonItemViewLIZ.f2();
        LJJIJL(longPressPanelCommonItemViewLIZ, new ALambdaS930S0100000_46(this, 417));
        return longPressPanelCommonItemViewLIZ;
    }
}
