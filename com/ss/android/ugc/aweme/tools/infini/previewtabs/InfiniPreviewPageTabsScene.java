package com.ss.android.ugc.aweme.tools.infini.previewtabs;

import X.C0S0M;
import X.C711620Roz;
import X.C715740Rvd;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.dux.tabs.DuxTabLayout;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class InfiniPreviewPageTabsScene extends UIScene<C715740Rvd, C711620Roz> {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 434));

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        final DuxTabLayout duxTabLayout = (DuxTabLayout) findViewById(R.id._0ro_res_0x7f0aae2c);
        if (duxTabLayout != null) {
            duxTabLayout.setVisibility(0);
            duxTabLayout.setupWithViewPager(getUiStates().getState().LIZ);
            if (getUiStates().getState().LIZIZ) {
                DuxTabLayout.Tab tabLJIIJ = duxTabLayout.LJIIJ(1);
                if (tabLJIIJ != null) {
                    tabLJIIJ.LIZ();
                }
                LLJJIJIIJIL(duxTabLayout, 1);
            } else {
                DuxTabLayout.Tab tabLJIIJ2 = duxTabLayout.LJIIJ(0);
                if (tabLJIIJ2 != null) {
                    tabLJIIJ2.LIZ();
                }
                LLJJIJIIJIL(duxTabLayout, 0);
            }
            duxTabLayout.x.clear();
            final ViewPager viewPager = getUiStates().getState().LIZ;
            duxTabLayout.LIZIZ(new C0S0M(viewPager) { // from class: X.0S0L
                @Override // X.C0S0M, X.C1CUO
                public final void LIZJ(DuxTabLayout.Tab tab) throws Resources.NotFoundException {
                    int position;
                    ViewPager viewPager2 = this.LIZIZ.getUiStates().getState().LIZ;
                    if (tab != null) {
                        position = tab.getPosition();
                    } else {
                        position = 0;
                    }
                    viewPager2.setCurrentItem(position, false);
                }
            });
            getUiStates().getState().LIZ.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0S0K
                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageSelected(int i) {
                    this.a.LLJJIJIIJIL(duxTabLayout, i);
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrolled(int i, float f, int i2) {
                    View viewFindViewById;
                    if (!((Boolean) this.a.a.getValue()).booleanValue() && i2 != 0) {
                        int iArgb = Color.argb(255, (int) (((Color.red(-1) - Color.red(ViewCompat.MEASURED_STATE_MASK)) * f) + Color.red(ViewCompat.MEASURED_STATE_MASK)), (int) (((Color.green(-1) - Color.green(ViewCompat.MEASURED_STATE_MASK)) * f) + Color.green(ViewCompat.MEASURED_STATE_MASK)), (int) (((Color.blue(-1) - Color.blue(ViewCompat.MEASURED_STATE_MASK)) * f) + Color.blue(ViewCompat.MEASURED_STATE_MASK)));
                        Scene parentScene = this.a.getParentScene();
                        if (parentScene != null && (viewFindViewById = parentScene.findViewById(R.id.i44)) != null) {
                            viewFindViewById.setBackgroundColor(iArgb);
                        }
                    }
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJJIJIIJIL(com.bytedance.dux.tabs.DuxTabLayout r13, int r14) {
        /*
            Method dump skipped, instructions count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.previewtabs.InfiniPreviewPageTabsScene.LLJJIJIIJIL(com.bytedance.dux.tabs.DuxTabLayout, int):void");
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e73, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
