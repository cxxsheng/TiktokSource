package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C841600Wt9;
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
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.doushop.DouShopActionExecutor;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPDouShopModule extends LongPressPanelAbsModule {
    public static final /* synthetic */ int i = 0;
    public final LPPFeedbackAndControlSpace g = LPPFeedbackAndControlSpace.PRIORITY_DOU_SHOP;
    public DouShopActionExecutor h;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPDouShopModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.g;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final void onShow() {
        if (this.h == null) {
            this.h = new DouShopActionExecutor(LJIJJLI().LIZIZ.LIZIZ(), LJIL().getAweme(), LJIL().b, LJIL().LIZJ());
        }
        DouShopActionExecutor douShopActionExecutor = this.h;
        if (douShopActionExecutor != null) {
            douShopActionExecutor.LIZIZ();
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
        Intrinsics.checkNotNullParameter(context, "context");
        DouShopActionExecutor douShopActionExecutor = this.h;
        if (douShopActionExecutor != null) {
            douShopActionExecutor.LIZIZ();
        }
        Lazy<Integer> lazy = LongPressPanelCommonItemView.q;
        LongPressPanelCommonItemView longPressPanelCommonItemViewLIZ = C841600Wt9.LIZ(context, LJIL());
        longPressPanelCommonItemViewLIZ.T1(R.drawable.__res_0x7f0859c2, false);
        longPressPanelCommonItemViewLIZ.d2(R.string.__res_0x7f1125b5);
        longPressPanelCommonItemViewLIZ.f2();
        LJJIJL(longPressPanelCommonItemViewLIZ, new ALambdaS497S0200000_24(this, context, 81));
        return longPressPanelCommonItemViewLIZ;
    }
}
