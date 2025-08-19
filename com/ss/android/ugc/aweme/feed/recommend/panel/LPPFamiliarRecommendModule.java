package com.ss.android.ugc.aweme.feed.recommend.panel;

import X.C1088680eKN;
import X.C1088690eKO;
import X.C2253531D2e;
import X.C2253641D2p;
import X.C841600Wt9;
import X.InterfaceC841560Wt5;
import Y.AConsumerS111S0100000_24;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LongPressPanelNavModuleOpt;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LppAdaptLargeFontModeExp;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPShareSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelUtils;
import com.ss.android.ugc.aweme.feed.recommend.IRenameManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public final class LPPFamiliarRecommendModule extends LongPressPanelAbsModule {
    public static final /* synthetic */ int j = 0;
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 544));
    public final Function1<View, Unit> h = new ALambdaS908S0100000_24(this, 474);
    public final LPPShareSpace i = LPPShareSpace.PRIORITY_FAMILIAR_RECOMMEND;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPFamiliarRecommendModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.i;
    }

    public final boolean LJJJJI() {
        return ((Boolean) this.g.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final void onShow() {
        C2253531D2e c2253531D2eLJJJIL = LJJJIL("show");
        if (LJJJJI()) {
            C2253641D2p.LIZIZ.LJJIJIIJIL(c2253531D2eLJJJIL);
        } else if (AccountProxyService.userService().isLogin()) {
            C2253641D2p.LIZIZ.LJIIJ(c2253531D2eLJJJIL);
        } else {
            C2253641D2p.LIZIZ.LJJJJIZL(c2253531D2eLJJJIL);
        }
    }

    public final void LJJIZ(Function1<? super Boolean, Unit> function1) {
        Observable.timer(200L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS111S0100000_24(new ALambdaS497S0200000_24((Function1) function1, (Function1<? super Boolean, Unit>) this, (LPPFamiliarRecommendModule) 99), 39), new AConsumerS111S0100000_24(AFLambdaS382S0000000_24.get$arr$(86), 39));
    }

    public final C2253531D2e LJJJIL(String str) {
        boolean zLJJLIIIJ = C2253641D2p.LIZIZ.LJJLIIIJ(getAweme(), LJIL().b);
        C2253531D2e c2253531D2e = new C2253531D2e();
        c2253531D2e.LIZ = LJIL().getAweme();
        c2253531D2e.LIZIZ = LJIL().b;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c2253531D2e.LIZJ = str;
        c2253531D2e.LIZLLL = "long_press";
        c2253531D2e.LJ = zLJJLIIIJ ? 1 : 0;
        c2253531D2e.LJFF = LJIL().f9894t;
        return c2253531D2e;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIIJZLJL(Context context) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        C1088690eKO c1088690eKOLIZ = C1088680eKN.LIZ(context, LJIL());
        if (LongPressPanelNavModuleOpt.LIZ() && LJJJJI()) {
            c1088690eKOLIZ.D1(R.drawable.__res_0x7f082f4b, false);
        } else if (LongPressPanelNavModuleOpt.LIZ()) {
            c1088690eKOLIZ.D1(R.drawable.__res_0x7f082f48, false);
        } else if (LJJJJI()) {
            c1088690eKOLIZ.D1(R.drawable.__res_0x7f081405, true);
        } else {
            c1088690eKOLIZ.D1(R.drawable.__res_0x7f081406, true);
        }
        if (LJJJJI()) {
            strLIZ = C2253641D2p.LIZIZ.LJJIJIIJI().LIZJ();
        } else {
            strLIZ = C2253641D2p.LIZIZ.LJJIJIIJI().LIZ(IRenameManager.RecommendEntranceScene.LONG_PRESS_PANEL);
        }
        c1088690eKOLIZ.I1(strLIZ);
        LJJIJL(c1088690eKOLIZ, this.h);
        return c1088690eKOLIZ;
    }

    public final void LJJIL(LongPressPanelCommonItemView longPressPanelCommonItemView) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        LppAdaptLargeFontModeExp.LIZ.getClass();
        if (LppAdaptLargeFontModeExp.LIZLLL()) {
            LongPressPanelUtils longPressPanelUtils = LongPressPanelUtils.LIZ;
            SmartCircleImageView iconImageView = longPressPanelCommonItemView.getIconImageView();
            longPressPanelUtils.getClass();
            LongPressPanelUtils.LJIJ(longPressPanelUtils, iconImageView, Integer.valueOf(LongPressPanelUtils.LJI()), null, null, 12);
            return;
        }
        LongPressPanelUtils longPressPanelUtils2 = LongPressPanelUtils.LIZ;
        SmartCircleImageView iconImageView2 = longPressPanelCommonItemView.getIconImageView();
        longPressPanelUtils2.getClass();
        LongPressPanelUtils.LJIJ(longPressPanelUtils2, iconImageView2, Integer.valueOf(LongPressPanelUtils.LJFF()), null, null, 12);
        TextView titleTextView = longPressPanelCommonItemView.getTitleTextView();
        ViewGroup.LayoutParams layoutParams = null;
        if (titleTextView != null) {
            layoutParams = titleTextView.getLayoutParams();
        }
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) == null) {
            return;
        }
        marginLayoutParams.setMarginStart(LongPressPanelUtils.LIZIZ());
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        ViewGroup.LayoutParams layoutParams;
        int i;
        String strLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy<Integer> lazy = LongPressPanelCommonItemView.q;
        LongPressPanelCommonItemView longPressPanelCommonItemViewLIZ = C841600Wt9.LIZ(context, LJIL());
        TextView titleTextView = longPressPanelCommonItemViewLIZ.getTitleTextView();
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        if (titleTextView != null) {
            layoutParams = titleTextView.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        if (LJIL().LIZ()) {
            LJJIL(longPressPanelCommonItemViewLIZ);
        }
        if (LJJJJI()) {
            i = R.drawable.__res_0x7f081405;
        } else {
            i = R.drawable.__res_0x7f081406;
        }
        longPressPanelCommonItemViewLIZ.T1(i, true);
        longPressPanelCommonItemViewLIZ.X1(new ALambdaS497S0200000_24(this, longPressPanelCommonItemViewLIZ, 98));
        if (LJJJJI()) {
            strLIZ = C2253641D2p.LIZIZ.LJJIJIIJI().LIZJ();
        } else {
            strLIZ = C2253641D2p.LIZIZ.LJJIJIIJI().LIZ(IRenameManager.RecommendEntranceScene.LONG_PRESS_PANEL);
        }
        longPressPanelCommonItemViewLIZ.e2(strLIZ);
        longPressPanelCommonItemViewLIZ.H1();
        LJJIJL(longPressPanelCommonItemViewLIZ, this.h);
        return longPressPanelCommonItemViewLIZ;
    }
}
