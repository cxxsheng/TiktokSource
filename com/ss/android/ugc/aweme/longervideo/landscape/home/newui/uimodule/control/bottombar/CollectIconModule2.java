package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.bottombar;

import X.C2266508nc;
import X.C2293908s2;
import X.C2297808sf;
import X.C2303108tW;
import X.C2311508us;
import X.C2315108vS;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeCollectLvOpt;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeLayoutUIOpt;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.presenter.CollectPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.model.LandscapeEnterParams;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes45.dex */
public final class CollectIconModule2 extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "CollectIconModule2";
    }

    public CollectIconModule2() {
        super(R.id.p6r);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        C2293908s2 c2293908s2 = new C2293908s2();
        Fragment fragment = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment);
        c2293908s2.add(new CollectPresenter(fragment));
        Fragment fragment2 = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment2);
        c2293908s2.add(new C2311508us(fragment2));
        return c2293908s2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        Aweme aweme;
        LandscapeEnterParams enterParams;
        if (qModel == null || C2315108vS.LJIIIIZZ(qModel)) {
            return 8;
        }
        boolean z = qModel instanceof LandscapeFeedItem;
        LandscapeFeedItem landscapeFeedItem2 = null;
        if (z) {
            landscapeFeedItem2 = (LandscapeFeedItem) qModel;
        }
        if (landscapeFeedItem2 != null && (enterParams = landscapeFeedItem2.getEnterParams()) != null && enterParams.b) {
            return 8;
        }
        if (z && (landscapeFeedItem = (LandscapeFeedItem) qModel) != null && (aweme = landscapeFeedItem.getAweme()) != null && aweme.isCopyRightLongVideo() && !((Boolean) LandscapeCollectLvOpt.LIZ.getValue()).booleanValue()) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        float f;
        Intrinsics.checkNotNullParameter(context, "context");
        C2266508nc c2266508nc = new C2266508nc(context);
        C2266508nc.LIZJ(c2266508nc, R.drawable.__res_0x7f082f0c, null, 14);
        FontMode fontMode = FontMode.LargeFont115;
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        if (iLargeFontModeServiceLIZ.isLargeFontMode() || iLargeFontModeServiceLIZ.isElderModeEnable()) {
            float fApplyDimension = TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * fontMode.getFontScale();
            c2266508nc.LIZLLL(fApplyDimension, fApplyDimension);
            C2266508nc.LJ(c2266508nc, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 19.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 12.8d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            C2266508nc.LIZJ(c2266508nc, R.drawable.__res_0x7f082f11, null, 14);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        int i = C2297808sf.LIZIZ;
        layoutParams.setMargins(0, i, 0, i);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c2266508nc, layoutParams);
        if (LandscapeLayoutUIOpt.LIZJ() || LandscapeLayoutUIOpt.LJ()) {
            if (!LandscapeLayoutUIOpt.LIZ()) {
                c2266508nc.setLayoutMinWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            c2266508nc.b.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 17.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 12.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 18, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
        }
        if (LandscapeLayoutUIOpt.LJ()) {
            DuxTextView textView = c2266508nc.getTextView();
            if (((C2303108tW) LandscapeLayoutUIOpt.LIZIZ.getValue()).LIZJ()) {
                f = 11.0f;
            } else {
                f = 9.0f;
            }
            textView.setTextSize(2, f);
        }
        return c2266508nc;
    }
}
