package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.titlebar;

import X.C09D4;
import X.C21571819Np;
import X.C2266508nc;
import X.C2297808sf;
import X.C2315108vS;
import android.content.Context;
import android.graphics.RectF;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.IRelatedVideoService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.model.LandscapeEnterParams;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes45.dex */
public final class TitleDiggIconModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "TitleDiggIconModule";
    }

    public TitleDiggIconModule() {
        super(R.id.p6u);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        Fragment fragment = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment);
        return new C09D4(fragment);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        LandscapeFeedItem landscapeFeedItem2;
        LandscapeEnterParams enterParams;
        if (!C2315108vS.LJIIIIZZ(qModel) || qModel == null) {
            return 8;
        }
        boolean z = qModel instanceof LandscapeFeedItem;
        Aweme aweme = null;
        if (z) {
            landscapeFeedItem = (LandscapeFeedItem) qModel;
        } else {
            landscapeFeedItem = null;
        }
        if (landscapeFeedItem != null && (enterParams = landscapeFeedItem.getEnterParams()) != null && enterParams.a) {
            return 8;
        }
        if (!C2315108vS.LJ(qModel)) {
            return 0;
        }
        IRelatedVideoService.Companion.get().LJJIJIL();
        if (!C21571819Np.LIZ.LJII()) {
            ILongVideoPlusService.LIZ.getClass();
            ILongVideoPlusService iLongVideoPlusServiceLIZ = ILongVideoPlusService.Companion.LIZ();
            if (z && (landscapeFeedItem2 = (LandscapeFeedItem) qModel) != null) {
                aweme = landscapeFeedItem2.getAweme();
            }
            if (!iLongVideoPlusServiceLIZ.LJJ(aweme)) {
                return 8;
            }
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        C2266508nc c2266508nc = new C2266508nc(context);
        FontMode fontMode = FontMode.LargeFont115;
        C2266508nc.LIZJ(c2266508nc, R.drawable.__res_0x7f082cfb, null, 14);
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        if (iLargeFontModeServiceLIZ.isLargeFontMode() || iLargeFontModeServiceLIZ.isElderModeEnable()) {
            float fontScale = fontMode.getFontScale() * TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            c2266508nc.LIZLLL(fontScale, fontScale);
            C2266508nc.LJ(c2266508nc, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 19.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 12.8d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            C2266508nc.LIZJ(c2266508nc, R.drawable.__res_0x7f082cfe, new RectF(fontScale - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), fontScale - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 15.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), fontScale, fontScale), 12);
        }
        c2266508nc.getRootFrameLayout().setMinimumHeight(0);
        c2266508nc.getRootFrameLayout().setMinimumWidth(C2297808sf.LJIIL);
        c2266508nc.getTextView().setMaxLines(1);
        c2266508nc.getTextView().LJIJJ();
        FrameLayout rootFrameLayout = c2266508nc.getRootFrameLayout();
        ViewGroup.LayoutParams layoutParams = rootFrameLayout.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = -2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(rootFrameLayout, layoutParams);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
            int i = C2297808sf.LIZIZ;
            layoutParams2.setMargins(0, i, C2297808sf.LJIILIIL, i);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c2266508nc, layoutParams2);
            return c2266508nc;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }
}
