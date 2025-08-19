package com.bytedance.android.shopping.store.home.module.white;

import X.AbstractViewOnClickListenerC600230NZi;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.bytedance.android.shopping.store.home.module.ECShopBaseModule;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.Pair;

/* loaded from: classes7.dex */
public final class ECShopInfoFollowModuleWhite extends ECShopBaseModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECShopInfoFollowModuleWhite";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        final Fragment fragment = this.a;
        return new AbstractViewOnClickListenerC600230NZi(fragment) { // from class: X.0NUo
            @Override // X.AbstractViewOnClickListenerC600230NZi
            public final C599000NUp S0() {
                if (d0().Cl1() && C0NV6.LIZ) {
                    return new C599000NUp(C357840Dtj.LIZIZ(2));
                }
                return null;
            }

            @Override // X.AbstractViewOnClickListenerC600230NZi
            public final boolean M0() {
                if (!d0().Cl1()) {
                    return true;
                }
                boolean z = C0NV6.LIZ;
                if (!C0NV6.LIZ || d0().i) {
                    return true;
                }
                Object parent = getView().getParent();
                if (!(parent instanceof ViewGroup) || ((View) parent).getId() == R.id.g4h) {
                    return true;
                }
                return false;
            }

            @Override // X.AbstractViewOnClickListenerC600230NZi
            public final int[] Q0() {
                if (d0().Cl1()) {
                    boolean z = C0NV6.LIZ;
                    if (C0NV6.LIZ) {
                        return new int[]{872349776, 872349776};
                    }
                }
                return new int[]{-5138, -5138};
            }

            @Override // X.AbstractViewOnClickListenerC600230NZi
            public final void U0(boolean z) {
                Pair pair;
                if (z) {
                    pair = new Pair(855638016, -1);
                } else {
                    pair = new Pair(-50350, -1);
                }
                int iIntValue = ((Number) pair.getFirst()).intValue();
                int iIntValue2 = ((Number) pair.getSecond()).intValue();
                View view = getQuery().find(R.id.g9m).view();
                GradientDrawable gradientDrawable = new GradientDrawable();
                C363000E4x.LJI(gradientDrawable, GradientDrawable.Orientation.TL_BR);
                gradientDrawable.setCornerRadius(C357840Dtj.LIZIZ(4));
                C363000E4x.LJFF(gradientDrawable, new int[]{iIntValue, iIntValue});
                C363000E4x.LJ(view, gradientDrawable);
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = C357840Dtj.LIZIZ(52);
                    layoutParams.height = C357840Dtj.LIZIZ(24);
                }
                view.requestLayout();
                ((TextView) getQuery().find(R.id.g9r).view()).setTextColor(iIntValue2);
                ((ImageView) getQuery().find(R.id.g9p).view()).setColorFilter(iIntValue2);
            }
        };
    }

    @Override // com.bytedance.android.shopping.store.home.module.ECShopBaseModule
    public final View LJIIZILJ(ViewGroup viewGroup) {
        return LJIJ(R.layout.__res_0x7f0d0e63, null);
    }

    public ECShopInfoFollowModuleWhite(int i, Fragment fragment) {
        super(i, fragment);
    }
}
