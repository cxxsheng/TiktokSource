package com.ss.android.ugc.aweme.discover.ui.background;

import X.C0Z8X;
import X.C1162450gFM;
import X.C1167800gNz;
import X.C1219170hiq;
import X.C1219190his;
import android.animation.ArgbEvaluator;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.text.TextUtils;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.ui.background.MixSearchChangeColorManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class MixSearchChangeColorManager {
    public final FragmentActivity LIZ;
    public final Function0<Boolean> LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public int LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public Drawable LJIIJJI;
    public boolean LJIIL;
    public GradientDrawable LJIILIIL;
    public int LJIILJJIL;
    public final int[] LJIILL;
    public int LJIILLIIL;
    public C1219170hiq LJIIZILJ;
    public int LJIJ;
    public int LJIJI;
    public int LJIJJ;
    public int LJIJJLI;

    public final int LIZIZ() {
        return ((Number) this.LIZLLL.getValue()).intValue();
    }

    public final void LIZLLL(boolean z) {
        if (z) {
            GradientDrawable gradientDrawable = this.LJIILIIL;
            if (gradientDrawable != null) {
                gradientDrawable.setColors(new int[]{this.LJIJ, this.LJIJI, LIZIZ()});
                return;
            }
            return;
        }
        GradientDrawable gradientDrawable2 = this.LJIILIIL;
        if (gradientDrawable2 == null) {
            return;
        }
        gradientDrawable2.setColors(new int[]{LIZIZ(), LIZIZ(), LIZIZ()});
    }

    public final void LIZJ(boolean z) {
        RecyclerView recyclerView;
        this.LJIIL = false;
        if (!z) {
            LIZLLL(false);
            return;
        }
        this.LJIJJ = LIZIZ();
        this.LJIJJLI = LIZIZ();
        this.LJIJ = LIZIZ();
        this.LJIJI = LIZIZ();
        C1167800gNz c1167800gNzLIZ = C1219190his.LIZ(this.LIZ);
        ViewPager.OnPageChangeListener onPageChangeListener = (ViewPager.OnPageChangeListener) this.LJIIIIZZ.getValue();
        c1167800gNzLIZ.getClass();
        EventBusWrapper.post(new C1162450gFM(false, onPageChangeListener));
        ((SearchIntermediateViewModel) this.LJ.getValue()).yl1().removeObserver((Observer) this.LJIIJ.getValue());
        C1219170hiq c1219170hiq = this.LJIIZILJ;
        if (c1219170hiq == null || (recyclerView = c1219170hiq.LIZLLL) == null) {
            return;
        }
        recyclerView.removeOnScrollListener((RecyclerView.OnScrollListener) this.LJIIIZ.getValue());
    }

    public final void LIZ(final C1219170hiq param) {
        Intrinsics.checkNotNullParameter(param, "param");
        if (this.LIZIZ.invoke().booleanValue() && C0Z8X.LIZ(this.LIZ)) {
            if (!TextUtils.isEmpty(param.LIZ) && !TextUtils.isEmpty(param.LIZJ)) {
                Object objEvaluate = ((ArgbEvaluator) this.LIZJ.getValue()).evaluate(param.LIZIZ, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(param.LIZ)), Integer.valueOf(LIZIZ()));
                Intrinsics.checkNotNull(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
                final int iIntValue = ((Integer) objEvaluate).intValue();
                final int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(param.LIZJ);
                this.LJIIZILJ = param;
                this.LJIJJ = iIntValue;
                this.LJIJJLI = iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
                this.LJIJ = iIntValue;
                this.LJIJI = iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
                this.LJFF = iIntValue;
                RecyclerView recyclerView = param.LIZLLL;
                if (recyclerView != null && !recyclerView.canScrollVertically(-1)) {
                    LJ(iIntValue, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, param.LJ.getHeight(), param.LJ);
                }
                TimonTransmit.android_view_View_post(param.LJ, new Runnable() { // from class: X.0hip
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int iIntValue2;
                        Integer value;
                        int height = param.LJ.getHeight();
                        if (height > 0) {
                            MixSearchChangeColorManager mixSearchChangeColorManager = this;
                            if (mixSearchChangeColorManager.LJIIJJI == null) {
                                mixSearchChangeColorManager.LJIIJJI = ContextCompat.getDrawable(mixSearchChangeColorManager.LIZ, R.drawable.__res_0x7f0853e5);
                            }
                            MixSearchChangeColorManager mixSearchChangeColorManager2 = this;
                            Drawable drawable = mixSearchChangeColorManager2.LJIIJJI;
                            if (drawable != null) {
                                C1219170hiq c1219170hiq = param;
                                int i = iIntValue;
                                int i2 = iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
                                if (drawable instanceof LayerDrawable) {
                                    Intrinsics.checkNotNull(drawable, "null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
                                    Drawable drawable2 = ((LayerDrawable) drawable).getDrawable(1);
                                    if (drawable2 != null && (drawable2 instanceof GradientDrawable)) {
                                        mixSearchChangeColorManager2.LJIILIIL = (GradientDrawable) drawable2;
                                        Integer value2 = ((SearchIntermediateViewModel) mixSearchChangeColorManager2.LJ.getValue()).tl1().getValue();
                                        if (value2 != null) {
                                            iIntValue2 = value2.intValue();
                                        } else {
                                            iIntValue2 = 0;
                                        }
                                        if (iIntValue2 == C1165780gKj.LIZIZ && (value = ((SearchIntermediateViewModel) mixSearchChangeColorManager2.LJ.getValue()).yl1().getValue()) != null && value.intValue() == 0) {
                                            mixSearchChangeColorManager2.LJ(i, i2, height, c1219170hiq.LJ);
                                        } else {
                                            mixSearchChangeColorManager2.LJ(mixSearchChangeColorManager2.LIZIZ(), mixSearchChangeColorManager2.LIZIZ(), height, c1219170hiq.LJ);
                                        }
                                    }
                                }
                            }
                            C1219190his.LIZ(this.LIZ).Yk1(this.LJIIJJI, null);
                        }
                    }
                });
                C1167800gNz c1167800gNzLIZ = C1219190his.LIZ(this.LIZ);
                ViewPager.OnPageChangeListener onPageChangeListener = (ViewPager.OnPageChangeListener) this.LJIIIIZZ.getValue();
                c1167800gNzLIZ.getClass();
                EventBusWrapper.post(new C1162450gFM(true, onPageChangeListener));
                RecyclerView recyclerView2 = param.LIZLLL;
                if (recyclerView2 != null) {
                    recyclerView2.removeOnScrollListener((RecyclerView.OnScrollListener) this.LJIIIZ.getValue());
                }
                RecyclerView recyclerView3 = param.LIZLLL;
                if (recyclerView3 != null) {
                    recyclerView3.addOnScrollListener((RecyclerView.OnScrollListener) this.LJIIIZ.getValue());
                }
                ((SearchIntermediateViewModel) this.LJ.getValue()).yl1().observe(this.LIZ, (Observer) this.LJIIJ.getValue());
                return;
            }
            return;
        }
        C1219190his.LIZ(this.LIZ).Zk1(false);
    }

    public MixSearchChangeColorManager(FragmentActivity activity, Function0<Boolean> needChangeBgColor) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(needChangeBgColor, "needChangeBgColor");
        this.LIZ = activity;
        this.LIZIZ = needChangeBgColor;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(232));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 165));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 164));
        this.LJFF = -1;
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(185));
        this.LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(186));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 163));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 162));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 161));
        this.LJIILJJIL = -1;
        this.LJIILL = new int[2];
        this.LJIJ = -1;
        this.LJIJI = -1;
        this.LJIJJ = LIZIZ();
        this.LJIJJLI = LIZIZ();
    }

    public final void LJ(int i, int i2, int i3, View view) {
        if (i3 <= 0) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, this.LJIILL);
        float fIntValue = ((i3 + this.LJIILL[1]) * 1.0f) / ((Number) this.LJI.getValue()).intValue();
        GradientDrawable gradientDrawable = this.LJIILIIL;
        if (gradientDrawable != null) {
            gradientDrawable.setSize(((Number) this.LJII.getValue()).intValue(), ((Number) this.LJI.getValue()).intValue());
            gradientDrawable.setColors(new int[]{i, i2, LIZIZ()});
            gradientDrawable.setGradientCenter(fIntValue, fIntValue);
        }
    }
}
