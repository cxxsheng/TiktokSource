package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C1085160eEh;
import X.C1088680eKN;
import X.C1088690eKO;
import X.C841600Wt9;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LongPressPanelNavModuleOpt;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPFeedbackAndControlSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.api.LPPModuleItemStruct;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public final class LPPDislikeVideoModule extends LongPressPanelAbsModule {
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f9902m;
    public final Lazy n;
    public final Function1<View, Unit> o;
    public final LPPFeedbackAndControlSpace p;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPDislikeVideoModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.p;
    }

    public LPPDislikeVideoModule() {
        if (C1085160eEh.LIZ.LIZ() != 1) {
        }
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 484));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 485));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 487));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 483));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 486));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 481));
        this.f9902m = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 480));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 482));
        this.o = new ALambdaS908S0100000_24(this, 424);
        this.p = LPPFeedbackAndControlSpace.PRIORITY_DISLIKE_VIDEO;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final int LJJIII(LongPressPanelParams params) {
        FeedParam feedParamLJJ;
        Intrinsics.checkNotNullParameter(params, "params");
        LongPressPanelUtils longPressPanelUtils = LongPressPanelUtils.LIZ;
        Aweme aweme = params.getAweme();
        String str = params.b;
        String strLIZJ = params.LIZJ();
        String str2 = params.h;
        VideoItemParams videoItemParamsLJII = params.LJII();
        if (videoItemParamsLJII != null) {
            feedParamLJJ = videoItemParamsLJII.LJJ();
        } else {
            feedParamLJJ = null;
        }
        longPressPanelUtils.getClass();
        if (LongPressPanelUtils.LJIJI(aweme, feedParamLJJ, str, strLIZJ, str2)) {
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIIJZLJL(Context context) {
        String itemTitle;
        Intrinsics.checkNotNullParameter(context, "context");
        C1088690eKO c1088690eKOLIZ = C1088680eKN.LIZ(context, LJIL());
        if (LongPressPanelNavModuleOpt.LIZ()) {
            c1088690eKOLIZ.D1(R.drawable.__res_0x7f082d07, false);
        } else if (LJIL().H0.LIZIZ == LongPressPanelParams.Companion.StyleMode.DarkMode.DARK) {
            c1088690eKOLIZ.D1(R.drawable.__res_0x7f0813ff, true);
        } else {
            c1088690eKOLIZ.D1(R.drawable.__res_0x7f081400, true);
        }
        LPPModuleItemStruct lPPModuleItemStruct = this.e;
        if (lPPModuleItemStruct == null || (itemTitle = lPPModuleItemStruct.getItemTitle()) == null) {
            itemTitle = "不感兴趣";
        }
        c1088690eKOLIZ.I1(itemTitle);
        LJJIJL(c1088690eKOLIZ, this.o);
        return c1088690eKOLIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy<Integer> lazy = LongPressPanelCommonItemView.q;
        LongPressPanelCommonItemView longPressPanelCommonItemViewLIZ = C841600Wt9.LIZ(context, LJIL());
        longPressPanelCommonItemViewLIZ.e2((String) this.g.getValue());
        if (LJIL().H0.LIZIZ() && LJIL().H0.LIZIZ == LongPressPanelParams.Companion.StyleMode.DarkMode.DARK) {
            longPressPanelCommonItemViewLIZ.T1(R.drawable.__res_0x7f0813ff, true);
        } else if (!LJIL().H0.LIZIZ() && LJIL().H0.LIZIZ == LongPressPanelParams.Companion.StyleMode.DarkMode.DARK) {
            longPressPanelCommonItemViewLIZ.T1(R.drawable.__res_0x7f082d07, false);
        } else {
            longPressPanelCommonItemViewLIZ.T1(R.drawable.__res_0x7f081400, true);
        }
        longPressPanelCommonItemViewLIZ.f2();
        if (LJIL().H0.LIZIZ() && LongPressPanelNavModuleOpt.LIZ()) {
            longPressPanelCommonItemViewLIZ.X1(AFLambdaS356S0000000_4.get$arr$(301));
            TextView titleTextView = longPressPanelCommonItemViewLIZ.getTitleTextView();
            ViewGroup.LayoutParams layoutParams = null;
            if (titleTextView != null) {
                layoutParams = titleTextView.getLayoutParams();
            }
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
        }
        LJJIJL(longPressPanelCommonItemViewLIZ, this.o);
        return longPressPanelCommonItemViewLIZ;
    }
}
