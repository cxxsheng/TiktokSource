package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C1090710eNe;
import X.C1090720eNf;
import X.C13E4;
import X.C21629519e6;
import X.C841600Wt9;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LongPressPanelReportExitOpt;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPFeedbackAndControlSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.api.LPPModuleItemStruct;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPReportModule extends LongPressPanelAbsModule {
    public static final /* synthetic */ int i = 0;
    public final Function1<View, Unit> g = new ALambdaS908S0100000_24(this, 445);
    public final LPPFeedbackAndControlSpace h = LPPFeedbackAndControlSpace.PRIORITY_REPORT;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPReportModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.h;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final int LJJIII(LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Aweme aweme = getAweme();
        if (aweme == null) {
            return 8;
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if ((awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.isSimilarAdShowing()) || C13E4.LIZJ(aweme, params.b) || C21629519e6.LJJJJLL(aweme) || C21629519e6.LJJIZ(aweme)) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIIZI(Context context) {
        String itemTitle;
        Intrinsics.checkNotNullParameter(context, "context");
        C1090720eNf c1090720eNfLIZ = C1090710eNe.LIZ(context, LJIL());
        LPPModuleItemStruct lPPModuleItemStruct = this.e;
        if (lPPModuleItemStruct == null || (itemTitle = lPPModuleItemStruct.getItemTitle()) == null) {
            itemTitle = "举报";
        }
        c1090720eNfLIZ.L1(itemTitle);
        c1090720eNfLIZ.E1(R.drawable.__res_0x7f083012);
        if (LJIL().V0 && ((Boolean) LongPressPanelReportExitOpt.LIZ.getValue()).booleanValue()) {
            LJJIJIL(c1090720eNfLIZ, this.g);
            return c1090720eNfLIZ;
        }
        LJJIJL(c1090720eNfLIZ, this.g);
        return c1090720eNfLIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy<Integer> lazy = LongPressPanelCommonItemView.q;
        LongPressPanelCommonItemView longPressPanelCommonItemViewLIZ = C841600Wt9.LIZ(context, LJIL());
        longPressPanelCommonItemViewLIZ.e2("举报");
        longPressPanelCommonItemViewLIZ.T1(R.drawable.__res_0x7f083012, false);
        if (LJIL().V0 && ((Boolean) LongPressPanelReportExitOpt.LIZ.getValue()).booleanValue()) {
            LJJIJIL(longPressPanelCommonItemViewLIZ, this.g);
            return longPressPanelCommonItemViewLIZ;
        }
        LJJIJL(longPressPanelCommonItemViewLIZ, this.g);
        return longPressPanelCommonItemViewLIZ;
    }
}
