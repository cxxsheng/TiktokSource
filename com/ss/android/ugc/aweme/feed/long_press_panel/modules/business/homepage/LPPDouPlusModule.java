package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C1091880ePX;
import X.C21629519e6;
import X.C841600Wt9;
import X.InterfaceC1082590eAY;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPFeedbackAndControlSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import com.ss.android.ugc.aweme.live.LiveAdSupportService;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPDouPlusModule extends LongPressPanelAbsModule {
    public static final /* synthetic */ int i = 0;
    public final LPPFeedbackAndControlSpace g = LPPFeedbackAndControlSpace.PRIORITY_DOU_PLUS;
    public C1091880ePX h;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPDouPlusModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.g;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final void onShow() {
        if (this.h == null) {
            this.h = new C1091880ePX(LJIJJLI().LIZIZ.LIZIZ(), LJIL().getAweme(), LJIL().b, LJIL().LIZJ());
        }
        C1091880ePX c1091880ePX = this.h;
        if (c1091880ePX != null) {
            c1091880ePX.LIZLLL(LJIL().y);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final int LJJIII(LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (CommonAdUtilsKt.LJIIJJI(params.getAweme())) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(context, "context");
        if (LiveAdSupportService.LJIJ().LJIIJJI()) {
            i2 = R.drawable.__res_0x7f082c20;
        } else {
            i2 = R.drawable.__res_0x7f082c1e;
        }
        if (C21629519e6.LJJJJLL(LJIL().getAweme())) {
            i3 = R.string.__res_0x7f118089;
        } else {
            i3 = R.string.__res_0x7f11808a;
        }
        C1091880ePX c1091880ePX = this.h;
        if (c1091880ePX != null) {
            List<? extends InterfaceC1082590eAY> list = C1091880ePX.g;
            c1091880ePX.LIZLLL(null);
        }
        Lazy<Integer> lazy = LongPressPanelCommonItemView.q;
        LongPressPanelCommonItemView longPressPanelCommonItemViewLIZ = C841600Wt9.LIZ(context, LJIL());
        longPressPanelCommonItemViewLIZ.T1(i2, false);
        longPressPanelCommonItemViewLIZ.d2(i3);
        longPressPanelCommonItemViewLIZ.f2();
        LJJIJL(longPressPanelCommonItemViewLIZ, new ALambdaS497S0200000_24(this, context, 80));
        return longPressPanelCommonItemViewLIZ;
    }
}
