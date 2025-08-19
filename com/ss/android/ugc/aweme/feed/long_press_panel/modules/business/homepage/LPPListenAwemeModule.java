package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C1072340du1;
import X.C1088680eKN;
import X.C1088690eKO;
import X.C1090710eNe;
import X.C1090720eNf;
import X.C1091720ePH;
import X.C1091730ePI;
import X.C1693080u3D;
import X.C21629519e6;
import X.C816080Vt5;
import X.C841600Wt9;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgPlayEntranceOptConfig;
import com.ss.android.ugc.aweme.discover.absettings.SearchInnerXiGuaVideoShowListenAweme;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPFeedbackAndControlSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.api.LPPModuleItemStruct;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.subscene.LongPressPanelSubSceneEnum;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.backgroundplay.ListenAwemeComponent;
import com.ss.android.ugc.aweme.flowfeed.utils.i;
import com.ss.android.ugc.aweme.listen.experiment.ListenAwemeABKt;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS247S0300000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public final class LPPListenAwemeModule extends LongPressPanelAbsModule {
    public final LPPFeedbackAndControlSpace g = LPPFeedbackAndControlSpace.PRIORITY_LISTEN_AWEME;
    public final Function1<View, Unit> h = new ALambdaS908S0100000_24(this, 436);

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPListenAwemeModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.g;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIIJZLJL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1088690eKO c1088690eKOLIZ = C1088680eKN.LIZ(context, LJIL());
        c1088690eKOLIZ.D1(R.drawable.__res_0x7f082cf9, false);
        c1088690eKOLIZ.I1(C816080Vt5.LIZ.getListenAwemeTitle());
        LJJIJL(c1088690eKOLIZ, this.h);
        return c1088690eKOLIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIIZI(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1090720eNf c1090720eNfLIZ = C1090710eNe.LIZ(context, LJIL());
        c1090720eNfLIZ.L1(C816080Vt5.LIZ.getListenAwemeTitle());
        c1090720eNfLIZ.E1(R.drawable.__res_0x7f082cf9);
        LJJIJL(c1090720eNfLIZ, this.h);
        return c1090720eNfLIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final int LJJIII(LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!ListenAwemeABKt.LIZ()) {
            return 8;
        }
        Set<String> set = ListenAwemeComponent.o;
        if (!C1091730ePI.LIZ(new C1091720ePH(params.b, params.f9894t, params.i)) || PhotosService.LIZIZ.LJJJ().isSlides(params.getAweme()) || C21629519e6.LJJIJL(getAweme()) || C1693080u3D.LJIIJ(params.getAweme())) {
            return 8;
        }
        if ((!((Boolean) SearchInnerXiGuaVideoShowListenAweme.LIZ.getValue()).booleanValue() && params.c == LongPressPanelSubSceneEnum.SEARCH_INNER && i.LIZJ(params.getAweme())) || C21629519e6.LJJLIIIJLLLLLLLZ(params.getAweme())) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy<Integer> lazy = LongPressPanelCommonItemView.q;
        LongPressPanelCommonItemView longPressPanelCommonItemViewLIZ = C841600Wt9.LIZ(context, LJIL());
        longPressPanelCommonItemViewLIZ.T1(R.drawable.__res_0x7f082cf9, false);
        longPressPanelCommonItemViewLIZ.e2(C816080Vt5.LIZ.getListenAwemeTitle());
        if (BgPlayEntranceOptConfig.LIZ()) {
            LPPModuleItemStruct lPPModuleItemStruct = this.e;
            if (lPPModuleItemStruct != null) {
                lPPModuleItemStruct.getItemId();
            }
            longPressPanelCommonItemViewLIZ.P1(new ALambdaS247S0300000_24(context, this, longPressPanelCommonItemViewLIZ, 33));
            FrameLayout frameLayoutQ1 = longPressPanelCommonItemViewLIZ.Q1();
            ConstraintLayout.LayoutParams layoutParams2 = null;
            if (frameLayoutQ1 != null) {
                layoutParams = frameLayoutQ1.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            }
            if (layoutParams2 != null) {
                layoutParams2.startToEnd = R.id._2m3_res_0x7f0aba1a;
                layoutParams2.constrainedWidth = true;
                layoutParams2.horizontalBias = 1.0f;
            }
            FrameLayout frameLayoutQ12 = longPressPanelCommonItemViewLIZ.Q1();
            if (frameLayoutQ12 != null) {
                C1072340du1.LIZJ(frameLayoutQ12, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            FrameLayout frameLayoutQ13 = longPressPanelCommonItemViewLIZ.Q1();
            if (frameLayoutQ13 != null) {
                C1072340du1.LIZLLL(frameLayoutQ13, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
        } else {
            longPressPanelCommonItemViewLIZ.f2();
        }
        LJJIJL(longPressPanelCommonItemViewLIZ, this.h);
        return longPressPanelCommonItemViewLIZ;
    }
}
