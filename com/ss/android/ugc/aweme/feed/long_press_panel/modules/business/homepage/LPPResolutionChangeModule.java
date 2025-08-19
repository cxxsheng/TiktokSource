package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C1090710eNe;
import X.C1090720eNf;
import X.C1214150hak;
import X.C20123013hh;
import X.C841600Wt9;
import X.InterfaceC1659530tB6;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.ResolutionSelectExperiment;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LongPressPanelRemoveRightArrowExp;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPFeedbackAndControlSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LongPressPanelOccasion;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.api.LPPModuleItemStruct;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public final class LPPResolutionChangeModule extends LongPressPanelAbsModule {
    public final Function1<View, Unit> g = new ALambdaS908S0100000_24(this, 446);

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPResolutionChangeModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return LPPFeedbackAndControlSpace.PRIORITY_RESOLUTION_CHANGE;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIIZI(Context context) {
        String itemTitle;
        Intrinsics.checkNotNullParameter(context, "context");
        C1090720eNf c1090720eNfLIZ = C1090710eNe.LIZ(context, LJIL());
        c1090720eNfLIZ.E1(R.drawable.__res_0x7f082cf0);
        LPPModuleItemStruct lPPModuleItemStruct = this.e;
        if (lPPModuleItemStruct == null || (itemTitle = lPPModuleItemStruct.getItemTitle()) == null) {
            itemTitle = "清晰度";
        }
        c1090720eNfLIZ.L1(itemTitle);
        LJJIJL(c1090720eNfLIZ, this.g);
        return c1090720eNfLIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final int LJJIII(LongPressPanelParams params) {
        FeedPlayerContext feedPlayerContext;
        Intrinsics.checkNotNullParameter(params, "params");
        InterfaceC1659530tB6 interfaceC1659530tB6LIZLLL = LJIL().LIZLLL();
        String aid = null;
        if (interfaceC1659530tB6LIZLLL != null && (feedPlayerContext = interfaceC1659530tB6LIZLLL.feedPlayerContext()) != null && feedPlayerContext.LJIIJ() != null) {
            C20123013hh c20123013hh = ResolutionSelectExperiment.LIZ;
            if (ResolutionSelectExperiment.LJ(LJIL().b) && ResolutionSelectExperiment.LIZIZ(params.getAweme())) {
                ICastService companion = ICastService.LIZ.getInstance();
                Aweme aweme = LJIL().getAweme();
                if (aweme != null) {
                    aid = aweme.getAid();
                }
                if (!companion.LJIIL(aid) && LJIL().j != LongPressPanelOccasion.EXTRA_PREVIEW_CARD) {
                    return 0;
                }
            }
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy<Integer> lazy = LongPressPanelCommonItemView.q;
        LongPressPanelCommonItemView longPressPanelCommonItemViewLIZ = C841600Wt9.LIZ(context, LJIL());
        longPressPanelCommonItemViewLIZ.T1(R.drawable.__res_0x7f082cf0, false);
        String string = context.getResources().getString(R.string.__res_0x7f111bff);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        longPressPanelCommonItemViewLIZ.e2(string);
        longPressPanelCommonItemViewLIZ.P1(new ALambdaS497S0200000_24(context, this, 90));
        if (LongPressPanelRemoveRightArrowExp.LIZ()) {
            C1214150hak.LJII(longPressPanelCommonItemViewLIZ.Q1(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            View arrowTailImageView = longPressPanelCommonItemViewLIZ.getArrowTailImageView();
            if (arrowTailImageView != null) {
                arrowTailImageView.setVisibility(8);
            }
        } else {
            C1214150hak.LJII(longPressPanelCommonItemViewLIZ.Q1(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            View arrowTailImageView2 = longPressPanelCommonItemViewLIZ.getArrowTailImageView();
            if (arrowTailImageView2 != null) {
                arrowTailImageView2.setVisibility(0);
            }
        }
        LJJIJL(longPressPanelCommonItemViewLIZ, this.g);
        return longPressPanelCommonItemViewLIZ;
    }
}
