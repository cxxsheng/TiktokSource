package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.center;

import X.C2297808sf;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeLayoutUIOpt;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OLandscapePlayPausePresenter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes45.dex */
public final class LandscapePlayPauseModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LandscapePlayPauseModule";
    }

    public LandscapePlayPauseModule() {
        super(R.id.n71);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        if (LandscapeLayoutUIOpt.LJ()) {
            final Fragment fragment = getUiManager().getFragment();
            Intrinsics.checkNotNull(fragment);
            return new OLandscapePlayPausePresenter(fragment) { // from class: X.08rT
                public final int A;
                public final int B;

                @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OLandscapePlayPausePresenter
                public final int LLLILZ() {
                    return this.A;
                }

                @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OLandscapePlayPausePresenter
                public final int LLLILZJ() {
                    return this.B;
                }

                @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OLandscapePlayPausePresenter
                public final void LLLIILIL() {
                    getView().setBackgroundResource(R.drawable.__res_0x7f084448);
                    float f = 18;
                    getView().setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }

                @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OLandscapePlayPausePresenter
                public final void LLLJ() {
                    getQuery().image(R.drawable.__res_0x7f084435);
                    float f = 4;
                    getView().setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    getView().setBackground(null);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(fragment);
                    Intrinsics.checkNotNullParameter(fragment, "fragment");
                    this.A = R.drawable.__res_0x7f084439;
                    this.B = R.drawable.__res_0x7f082a8e;
                }
            };
        }
        Fragment fragment2 = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment2);
        return new OLandscapePlayPausePresenter(fragment2);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(context, "context");
        DuxImageView duxImageView = new DuxImageView(context, null, 6, 0);
        if (LandscapeLayoutUIOpt.LJ()) {
            int i = C2297808sf.LJI;
            layoutParams = new ViewGroup.LayoutParams(i, i);
        } else {
            int i2 = C2297808sf.LJFF;
            layoutParams = new ViewGroup.LayoutParams(i2, i2);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, layoutParams);
        return duxImageView;
    }
}
