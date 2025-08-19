package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.hardad.action;

import X.C09AI;
import X.C841600Wt9;
import X.InterfaceC841560Wt5;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import com.bytedance.bdp.bdpbase.util.ActivityUtil;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeFeedServiceImpl;
import com.ss.android.ugc.aweme.feed.experiment.LongPressAdFeedbackTitleExp;
import com.ss.android.ugc.aweme.feed.experiment.LongPressAdFeedbackTitleSettings;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPHardAdActionSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPHardAdCommentModule extends LongPressPanelAbsModule {
    public final LPPHardAdActionSpace g = LPPHardAdActionSpace.PRIORITY_ADS_COMMENT;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPHardAdCommentModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.g;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final void LJJIIJ() {
        LongPressPanelCommonItemView longPressPanelCommonItemView;
        final SmartCircleImageView iconImageView;
        View view = getView();
        if ((view instanceof LongPressPanelCommonItemView) && (longPressPanelCommonItemView = (LongPressPanelCommonItemView) view) != null && (iconImageView = longPressPanelCommonItemView.getIconImageView()) != null) {
            if (ViewCompat.isAttachedToWindow(iconImageView)) {
                C09AI c09aiLJIIIIZZ = CommercializeFeedServiceImpl.LJJJJZI().LJIIIIZZ();
                Aweme aweme = getAweme();
                Activity activityIfNecessary = ActivityUtil.getActivityIfNecessary(LJIJJLI().LIZIZ.LIZIZ());
                Intrinsics.checkNotNullExpressionValue(activityIfNecessary, "getActivityIfNecessary(...)");
                c09aiLJIIIIZZ.LIZLLL(iconImageView, aweme, activityIfNecessary);
                return;
            }
            iconImageView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0ePt
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View view2) {
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View view2) {
                    iconImageView.removeOnAttachStateChangeListener(this);
                    C09AI c09aiLJIIIIZZ2 = CommercializeFeedServiceImpl.LJJJJZI().LJIIIIZZ();
                    Aweme aweme2 = this.getAweme();
                    SmartCircleImageView smartCircleImageView = iconImageView;
                    Activity activityIfNecessary2 = ActivityUtil.getActivityIfNecessary(this.LJIJJLI().LIZIZ.LIZIZ());
                    Intrinsics.checkNotNullExpressionValue(activityIfNecessary2, "getActivityIfNecessary(...)");
                    c09aiLJIIIIZZ2.LIZLLL(smartCircleImageView, aweme2, activityIfNecessary2);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final int LJJIII(LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (CommercializeFeedServiceImpl.LJJJJZI().LJIIIIZZ().LIZ(params.getAweme())) {
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy<Integer> lazy = LongPressPanelCommonItemView.q;
        LongPressPanelCommonItemView longPressPanelCommonItemViewLIZ = C841600Wt9.LIZ(context, LJIL());
        if (((Boolean) LongPressAdFeedbackTitleExp.LIZ.getValue()).booleanValue()) {
            str = (String) LongPressAdFeedbackTitleSettings.LIZ.getValue();
        } else {
            str = "广告体验评价";
        }
        longPressPanelCommonItemViewLIZ.e2(str);
        longPressPanelCommonItemViewLIZ.T1(R.drawable.__res_0x7f082b0f, false);
        LJJIJL(longPressPanelCommonItemViewLIZ, new ALambdaS908S0100000_24(this, 400));
        return longPressPanelCommonItemViewLIZ;
    }
}
