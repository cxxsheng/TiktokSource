package com.bytedance.android.shopping.store.home.presenter;

import Y.AObjectS71S0200000_14;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;

/* loaded from: classes7.dex */
public final class ECShopBackgroundPresenterBrand extends ECShopBasePresenter {
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f7225t;
    public SimpleDraweeView u;
    public ViewGroup v;
    public View w;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        d0().f7288m.LIZIZ(i0(), new AObjectS71S0200000_14(this, K0(), 8), false);
    }

    public ECShopBackgroundPresenterBrand(Fragment fragment) {
        super(fragment);
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 381));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 382));
        this.f7225t = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 383));
    }

    public static void M0(float f, View view) {
        if (view == null) {
            return;
        }
        int i = (int) (51 + (102 * f));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
        gradientDrawable.setColors(new int[]{i << 24, -1040187392, ViewCompat.MEASURED_STATE_MASK});
        gradientDrawable.setGradientCenter(0.5f, 0.5f);
        gradientDrawable.setGradientType(0);
        gradientDrawable.setShape(0);
        view.setBackground(gradientDrawable);
    }
}
