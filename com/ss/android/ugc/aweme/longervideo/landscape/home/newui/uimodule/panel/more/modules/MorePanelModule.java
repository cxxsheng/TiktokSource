package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modules;

import X.C1214150hak;
import X.C21620319cc;
import X.C2174108Wy;
import X.C2296808sV;
import X.C793202wZ;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.longervideo.landscape.view.MorePanelFlexBoxLayout;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes45.dex */
public final class MorePanelModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "MorePanelModule";
    }

    public MorePanelModule() {
        super(-1, null);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        Fragment fragment = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment);
        return new MorePanelPresenter(fragment);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        List<QUIModule> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new LandscapeFullScreenModule(), new DanmakuSettingsModule(), new KeepBgPlayModule(), new LandscapePiPModule(), new LandscapeAutoRotateModule(), new DisLikeModule(), new ReportModule(), new PlaybackModeModule(), new LandscapeTimingCloseModule(), new LandscapePcResumeModule(), new LandscapeSubtitleSettingModule());
        if (C2296808sV.LIZ) {
            listMutableListOf.add(0, new AddWatchLaterModule());
        }
        if (C793202wZ.LIZ) {
            listMutableListOf.add(new LandscapeCacheVideoModule());
        }
        return listMutableListOf;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d231d, viewGroup, false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ViewGroup.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 315.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), -1));
        MorePanelFlexBoxLayout morePanelFlexBoxLayout = (MorePanelFlexBoxLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.i_n);
        morePanelFlexBoxLayout.setVerticalSpace(20);
        morePanelFlexBoxLayout.setHorizontalSpace(16);
        morePanelFlexBoxLayout.setMaxLineWidth(ReportExperiment.MASK_REPORT);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.rkd);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tj9);
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        if (iLargeFontModeServiceLIZ.isLargeFontMode() || iLargeFontModeServiceLIZ.isElderModeEnable()) {
            int i = C2174108Wy.LIZ[C21620319cc.LIZIZ.LIZIZ().ordinal()];
            if (i != 1) {
                if (i == 2) {
                    morePanelFlexBoxLayout.setVerticalSpace(20);
                    morePanelFlexBoxLayout.setHorizontalSpace(20);
                    morePanelFlexBoxLayout.setMaxLineWidth(227);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(DuxUnitExtensionKt.dp2px(18), 0, DuxUnitExtensionKt.dp2px(70), 0);
                    IMExtKt.setLeftMargin(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 18, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    C1214150hak.LJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
            } else {
                morePanelFlexBoxLayout.setVerticalSpace(23);
                morePanelFlexBoxLayout.setHorizontalSpace(16);
                morePanelFlexBoxLayout.setMaxLineWidth(269);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(DuxUnitExtensionKt.dp2px(20), 0, DuxUnitExtensionKt.dp2px(26), 0);
                IMExtKt.setLeftMargin(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                C1214150hak.LJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 26, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
