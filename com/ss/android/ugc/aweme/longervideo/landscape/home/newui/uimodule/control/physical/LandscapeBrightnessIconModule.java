package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.physical;

import X.C0HHR;
import X.C1105704Ea;
import android.content.Context;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.common.LandscapeVisibilityQUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeLayoutUIOpt;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapePhysicalUIExp;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes45.dex */
public final class LandscapeBrightnessIconModule extends LandscapeVisibilityQUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LandscapeBrightnessIconModule";
    }

    public LandscapeBrightnessIconModule() {
        super(R.id.p7w, 2);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        Fragment fragment = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment);
        return new LandscapeBrightnessIconPresenter(fragment);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        float f;
        DisplayMetrics displayMetrics;
        Intrinsics.checkNotNullParameter(context, "context");
        C1105704Ea c1105704Ea = new C1105704Ea(context);
        if (LandscapePhysicalUIExp.LIZ()) {
            float f2 = 60;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 8388627);
            if (LandscapeLayoutUIOpt.LIZJ()) {
                f = 42;
                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            } else {
                f = 38;
                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            }
            layoutParams.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, displayMetrics));
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            c1105704Ea.setPadding(iRoundToInt, iRoundToInt, iRoundToInt, iRoundToInt);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1105704Ea, layoutParams);
            if (LandscapeLayoutUIOpt.LJ()) {
                c1105704Ea.setBackgroundResource(R.drawable.__res_0x7f08447a);
            } else {
                c1105704Ea.setBackgroundResource(R.drawable.__res_0x7f084479);
            }
        } else {
            float f3 = 44;
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 8388627);
            layoutParams2.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 46, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            c1105704Ea.setPadding(iRoundToInt2, iRoundToInt2, iRoundToInt2, iRoundToInt2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1105704Ea, layoutParams2);
            c1105704Ea.setBackgroundResource(R.drawable.__res_0x7f084478);
        }
        c1105704Ea.setImageResource(R.drawable.__res_0x7f08443a);
        c1105704Ea.setClickable(true);
        C0HHR.LIZ(c1105704Ea, context.getString(R.string.__res_0x7f115519));
        return c1105704Ea;
    }
}
