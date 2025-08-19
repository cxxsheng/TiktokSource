package com.ss.android.ugc.aweme.search.visualsearch.fragment.holder;

import X.C1194790h5W;
import X.C1195150h66;
import X.C1195190h6A;
import X.C1195710h70;
import X.C837900WnB;
import X.C850710XIs;
import X.InterfaceC1194750h5S;
import Y.AObjectS164S0100000_26;
import Y.AUListenerS223S0200000_26;
import android.animation.ValueAnimator;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.search.visualsearch.VisualSearchBehavior;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VisualSearchScrollPanelHeightExp;
import com.ss.android.ugc.aweme.search.visualsearch.fragment.VisualSearchResultMainFragment;
import com.ss.android.ugc.aweme.search.visualsearch.fragment.holder.ScrollBackgroundHolder;
import com.ss.android.ugc.aweme.search.visualsearch.helper.SearchVisualPageRatioHelper;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchResultViewModel;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchViewModel;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes20.dex */
public abstract class ScrollBackgroundHolder implements InterfaceC1194750h5S {
    public VisualSearchBehavior<?> LIZ;
    public Fragment LIZJ;
    public RelativeLayout LIZLLL;
    public ImageView LJ;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public int LJIIL;
    public VisualSearchViewModel LJIILIIL;
    public VisualSearchResultViewModel LJIILJJIL;
    public int LJIIZILJ;
    public float LJIJ;
    public volatile boolean LJJI;
    public boolean LJJIFFI;
    public RectF LJJIIJ;
    public RectF LJJIIJZLJL;
    public boolean LJJIIZ;
    public String LIZIZ = "vision_general";
    public float LJFF = 1.0f;
    public IntRange LJIIIZ = new IntRange(0, 0);
    public IntRange LJIIJ = new IntRange(0, 0);
    public IntRange LJIIJJI = new IntRange(0, 0);
    public final float LJIILL = C850710XIs.LIZIZ(20);
    public final Lazy LJIILLIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(397));
    public final Lazy LJIJI = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1043));
    public final Lazy LJIJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1044));
    public final Lazy LJIJJLI = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1047));
    public final Lazy LJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1046));
    public final Lazy LJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1045));
    public int LJJII = -1;
    public final float LJJIII = C850710XIs.LIZIZ(22);
    public boolean LJJIIZI = true;
    public final AObjectS164S0100000_26 LJJIJ = new AObjectS164S0100000_26(this, 195);
    public final AObjectS164S0100000_26 LJJIJIIJI = new AObjectS164S0100000_26(this, 196);

    @Override // X.InterfaceC1194750h5S
    public final void LIZLLL() {
    }

    public abstract void LJIILLIIL(Bitmap bitmap);

    public void LJIJI(boolean z) {
    }

    @Override // X.InterfaceC1194750h5S
    public void onDestroy() {
    }

    @Override // X.InterfaceC1194750h5S
    public final void LJII() {
        this.LJIIIZ = this.LJIIJ;
        this.LJI = this.LJIIIIZZ;
    }

    public final float LJIIL() {
        return ((Number) this.LJIJI.getValue()).floatValue();
    }

    public void LJIIIIZZ() {
        VisualSearchResultViewModel visualSearchResultViewModel;
        MutableLiveData mutableLiveDataDl1;
        Fragment fragment = this.LIZJ;
        if (fragment != null && (visualSearchResultViewModel = this.LJIILJJIL) != null && (mutableLiveDataDl1 = visualSearchResultViewModel.dl1(this.LIZIZ)) != null) {
            mutableLiveDataDl1.observe(fragment.getViewLifecycleOwner(), this.LJJIJ);
        }
    }

    @Override // X.InterfaceC1194750h5S
    public void detach() {
        MutableLiveData mutableLiveDataDl1;
        VisualSearchResultViewModel visualSearchResultViewModel = this.LJIILJJIL;
        if (visualSearchResultViewModel != null && (mutableLiveDataDl1 = visualSearchResultViewModel.dl1(this.LIZIZ)) != null) {
            mutableLiveDataDl1.removeObserver(this.LJJIJ);
        }
    }

    public final float LJIIIZ() throws Resources.NotFoundException {
        int iLIZIZ;
        FragmentActivity activity;
        FragmentActivity activity2;
        Resources resources;
        Fragment fragment = this.LIZJ;
        if (fragment != null && (activity2 = fragment.getActivity()) != null && (resources = activity2.getResources()) != null) {
            iLIZIZ = resources.getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
        } else {
            iLIZIZ = (int) C850710XIs.LIZIZ(64);
        }
        int i = this.LJIIZILJ;
        Fragment fragment2 = this.LIZJ;
        if (fragment2 != null) {
            activity = fragment2.getActivity();
        } else {
            activity = null;
        }
        float fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(iLIZIZ, i - ((ScreenUtils.getScreenWidth(activity) * 9) / 16));
        float f = VisualSearchResultMainFragment.p1;
        return fCoerceAtLeast - VisualSearchResultMainFragment.p1;
    }

    @Override // X.InterfaceC1194750h5S
    public final void LJI() {
        MutableLiveData<Bitmap> mutableLiveData;
        Bitmap value;
        IntRange intRange;
        IntRange intRange2;
        float f = this.LJIJ - this.LJIILL;
        float f2 = this.LJIIZILJ - f;
        double dIntValue = this.LJIIZILJ - (((r1 + ((Number) this.LJIILLIIL.getValue()).intValue()) * 0.2d) - this.LJIILL);
        VisualSearchResultViewModel visualSearchResultViewModel = this.LJIILJJIL;
        if (visualSearchResultViewModel != null && (mutableLiveData = visualSearchResultViewModel.b) != null && (value = mutableLiveData.getValue()) != null) {
            float height = value.getHeight() * this.LJFF;
            if (f2 > height) {
                this.LJIIIIZZ = false;
                intRange = new IntRange(0, (int) (f2 - height));
            } else {
                this.LJIIIIZZ = true;
                intRange = new IntRange((int) (f2 - height), 0);
            }
            this.LJIIJ = intRange;
            double d = height;
            if (dIntValue > d) {
                this.LJII = false;
                intRange2 = new IntRange(0, (int) (dIntValue - d));
            } else {
                this.LJII = true;
                intRange2 = new IntRange((int) (dIntValue - d), 0);
            }
            this.LJIIJJI = intRange2;
            this.LJJIFFI = true;
        }
    }

    @Override // X.InterfaceC1194750h5S
    public final void LJ(VisualSearchBehavior<?> visualSearchBehavior) {
        this.LIZ = visualSearchBehavior;
    }

    @Override // X.InterfaceC1194750h5S
    public void LIZIZ(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
    }

    public final int LJIILIIL(int i) {
        if (i < this.LJIIJJI.getFirst()) {
            return this.LJIIJJI.getFirst();
        }
        if (i > this.LJIIJJI.getLast()) {
            return this.LJIIJJI.getLast();
        }
        return i;
    }

    public final int LJIILJJIL(int i) {
        if (i < this.LJIIJ.getFirst()) {
            return this.LJIIJ.getFirst();
        }
        if (i > this.LJIIJ.getLast()) {
            return this.LJIIJ.getLast();
        }
        return i;
    }

    public void LJIIZILJ(int i) {
        Integer numValueOf;
        boolean z;
        VisualSearchBehavior<?> visualSearchBehavior = this.LIZ;
        if (visualSearchBehavior != null) {
            numValueOf = Integer.valueOf(visualSearchBehavior.k);
        } else {
            numValueOf = null;
        }
        VisualSearchBehavior<?> visualSearchBehavior2 = this.LIZ;
        if (visualSearchBehavior2 != null) {
            z = visualSearchBehavior2.j;
        } else {
            z = true;
        }
        LJIIJ(i, z, numValueOf);
    }

    public final void LJIJ(int i) {
        RelativeLayout.LayoutParams layoutParams;
        RelativeLayout relativeLayout = this.LIZLLL;
        ViewGroup.LayoutParams layoutParams2 = null;
        if (relativeLayout != null) {
            layoutParams2 = relativeLayout.getLayoutParams();
        }
        if ((layoutParams2 instanceof RelativeLayout.LayoutParams) && (layoutParams = (RelativeLayout.LayoutParams) layoutParams2) != null) {
            layoutParams.topMargin = i;
            RelativeLayout relativeLayout2 = this.LIZLLL;
            if (relativeLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout2, layoutParams);
            }
        }
    }

    @Override // X.InterfaceC1194750h5S
    public final void onConfigurationChanged(Configuration newConfig) {
        ViewTreeObserver viewTreeObserver;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        RelativeLayout relativeLayout = this.LIZLLL;
        if (relativeLayout != null) {
            viewTreeObserver = relativeLayout.getViewTreeObserver();
        } else {
            viewTreeObserver = null;
        }
        if (VisualSearchScrollPanelHeightExp.LIZ() && viewTreeObserver != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0h7A
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    FragmentActivity activity;
                    ViewTreeObserver viewTreeObserver2;
                    RelativeLayout relativeLayout2 = this.a.LIZLLL;
                    if (relativeLayout2 != null && (viewTreeObserver2 = relativeLayout2.getViewTreeObserver()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver2, this);
                    }
                    ScrollBackgroundHolder scrollBackgroundHolder = this.a;
                    boolean z = SearchVisualPageRatioHelper.LIZ;
                    Fragment fragment = scrollBackgroundHolder.LIZJ;
                    if (fragment != null) {
                        activity = fragment.getActivity();
                    } else {
                        activity = null;
                    }
                    scrollBackgroundHolder.LJIIZILJ = C1195190h6A.LIZIZ(activity);
                    ScrollBackgroundHolder scrollBackgroundHolder2 = this.a;
                    scrollBackgroundHolder2.LJIJ = scrollBackgroundHolder2.LJIIIZ();
                    this.a.LJI();
                    this.a.LJII();
                }
            });
        }
    }

    @Override // X.InterfaceC1194750h5S
    public final void LJFF(int i) {
        int i2;
        RelativeLayout.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        RelativeLayout.LayoutParams layoutParams3;
        int i3 = this.LJJII;
        ViewGroup.LayoutParams layoutParams4 = null;
        if (i3 == 4) {
            if (i != 4) {
                RelativeLayout relativeLayout = this.LIZLLL;
                if (relativeLayout != null) {
                    layoutParams2 = relativeLayout.getLayoutParams();
                } else {
                    layoutParams2 = null;
                }
                if ((layoutParams2 instanceof RelativeLayout.LayoutParams) && (layoutParams3 = (RelativeLayout.LayoutParams) layoutParams2) != null) {
                    layoutParams3.bottomMargin = (int) (((this.LJIIZILJ + ((Number) this.LJIILLIIL.getValue()).intValue()) * 0.2d) - this.LJIILL);
                    RelativeLayout relativeLayout2 = this.LIZLLL;
                    if (relativeLayout2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout2, layoutParams3);
                    }
                    this.LJIIIZ = this.LJIIJJI;
                    this.LJI = this.LJII;
                }
                if (i != 3 && i != 4 && i != 5) {
                    return;
                }
            }
        } else if (i3 == 4 || i != 4) {
            if (i != 3) {
                return;
            }
        } else {
            LJII();
        }
        RelativeLayout relativeLayout3 = this.LIZLLL;
        if (relativeLayout3 != null) {
            layoutParams4 = relativeLayout3.getLayoutParams();
        }
        if ((layoutParams4 instanceof RelativeLayout.LayoutParams) && (layoutParams = (RelativeLayout.LayoutParams) layoutParams4) != null) {
            i2 = layoutParams.topMargin;
        } else {
            i2 = 0;
        }
        this.LJIIL = i2;
        this.LJJII = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1194750h5S
    public final void LIZJ(float f) {
        Integer num;
        boolean z;
        int iLJIILIIL;
        int iFloatValue;
        MutableLiveData mutableLiveDataDl1;
        VisualSearchResultViewModel visualSearchResultViewModel = this.LJIILJJIL;
        if (visualSearchResultViewModel != null && (mutableLiveDataDl1 = visualSearchResultViewModel.dl1(this.LIZIZ)) != null) {
            num = (Integer) mutableLiveDataDl1.getValue();
        } else {
            num = null;
        }
        int i = this.LJJII;
        if (i == -1) {
            double d = f;
            if (d >= -1.5d && f <= 0.0f) {
                float fLJIIJJI = LJIIJJI(LJIIL(), num, this.LJIIIIZZ);
                LJIJ((int) ((((Number) this.LJIJJ.getValue()).floatValue() - LJIIL()) + ((LJIILJJIL((int) (((Number) this.LJIJJLI.getValue()).floatValue() - fLJIIJJI)) - r1) * ((d + 1.5d) / 1.5d))));
                return;
            }
            return;
        }
        if (i == 4) {
            float fLJIIJJI2 = LJIIJJI(LJIIL(), num, this.LJII);
            int i2 = this.LJIIL;
            if (f >= -1.0f && f <= 0.0f) {
                LJIJ((int) (i2 + ((LJIILIIL((int) (((Number) this.LJIL.getValue()).floatValue() - fLJIIJJI2)) - i2) * (-f))));
                return;
            } else {
                if (f < 0.0f || f > 1.0f) {
                    return;
                }
                LJIJ((int) (i2 + ((((int) (((Number) this.LJJ.getValue()).floatValue() - fLJIIJJI2)) - i2) * f)));
                return;
            }
        }
        float fLJIIJJI3 = LJIIJJI(LJIIL(), num, this.LJII);
        int iLJIILJJIL = LJIILJJIL((int) (((Number) this.LJIJJLI.getValue()).floatValue() - LJIIJJI(LJIIL(), num, this.LJIIIIZZ)));
        double d2 = f;
        if (0.0d <= d2 && d2 <= 1.0d) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            float f2 = 1 - f;
            if (this.LJJII == 5) {
                iFloatValue = (int) (((Number) this.LJJ.getValue()).floatValue() - fLJIIJJI3);
            } else {
                iFloatValue = this.LJIIL;
            }
            LJIJ((int) (iFloatValue + ((iLJIILJJIL - iFloatValue) * f2)));
            return;
        }
        if (f < -1.0f || f >= 0.0f) {
            return;
        }
        float f3 = -f;
        if (this.LJJII == 5) {
            iLJIILIIL = this.LJIIL;
        } else {
            iLJIILIIL = LJIILIIL((int) (((Number) this.LJIL.getValue()).floatValue() - fLJIIJJI3));
        }
        LJIJ((int) (iLJIILJJIL + ((iLJIILIIL - iLJIILJJIL) * f3)));
    }

    public final float LJIIJJI(float f, Integer num, boolean z) {
        VisualSearchResultViewModel visualSearchResultViewModel;
        List<C1195150h66> value;
        C1195150h66 c1195150h66;
        C1195710h70 c1195710h70LIZIZ;
        if (z && num != null && (visualSearchResultViewModel = this.LJIILJJIL) != null && (value = visualSearchResultViewModel.hl1(this.LIZIZ).getValue()) != null && (c1195150h66 = (C1195150h66) CollectionsKt___CollectionsKt.getOrNull(value, num.intValue())) != null && (c1195710h70LIZIZ = c1195150h66.LIZIZ()) != null) {
            return (c1195710h70LIZIZ.LJ() + c1195710h70LIZIZ.LIZLLL()) * f;
        }
        return f;
    }

    public void LJIILL(Fragment fragment, final RelativeLayout relativeLayout, ImageView imageView) {
        MutableLiveData<Bitmap> mutableLiveData;
        MutableLiveData mutableLiveDataDl1;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (relativeLayout == null || imageView == null) {
            return;
        }
        this.LIZJ = fragment;
        final FragmentActivity activity = fragment.getActivity();
        if (activity == null) {
            return;
        }
        boolean z = SearchVisualPageRatioHelper.LIZ;
        this.LJIIZILJ = C1195190h6A.LIZIZ(activity);
        this.LJIJ = LJIIIZ();
        this.LJIILIIL = C1194790h5W.LIZ(activity);
        this.LJIILJJIL = C837900WnB.LIZ(activity);
        this.LIZLLL = relativeLayout;
        this.LJ = imageView;
        LJIJI(false);
        VisualSearchResultViewModel visualSearchResultViewModel = this.LJIILJJIL;
        if (visualSearchResultViewModel != null && (mutableLiveDataDl1 = visualSearchResultViewModel.dl1(this.LIZIZ)) != null) {
            mutableLiveDataDl1.observe(fragment.getViewLifecycleOwner(), this.LJJIJ);
        }
        VisualSearchResultViewModel visualSearchResultViewModel2 = this.LJIILJJIL;
        if (visualSearchResultViewModel2 != null && (mutableLiveData = visualSearchResultViewModel2.b) != null) {
            mutableLiveData.observe(fragment.getViewLifecycleOwner(), this.LJJIJIIJI);
        }
        if (!this.LJJIFFI) {
            ViewTreeObserver viewTreeObserver = relativeLayout.getViewTreeObserver();
            if (VisualSearchScrollPanelHeightExp.LIZ() && viewTreeObserver != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0h7B
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        ViewTreeObserver viewTreeObserver2 = relativeLayout.getViewTreeObserver();
                        if (viewTreeObserver2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver2, this);
                        }
                        ScrollBackgroundHolder scrollBackgroundHolder = this;
                        boolean z2 = SearchVisualPageRatioHelper.LIZ;
                        scrollBackgroundHolder.LJIIZILJ = C1195190h6A.LIZIZ(activity);
                        ScrollBackgroundHolder scrollBackgroundHolder2 = this;
                        scrollBackgroundHolder2.LJIJ = scrollBackgroundHolder2.LJIIIZ();
                        this.LJI();
                        this.LJII();
                    }
                });
            } else {
                LJI();
                LJII();
            }
        }
    }

    public void LJIIJ(int i, boolean z, Integer num) {
        RelativeLayout.LayoutParams layoutParams;
        float fLJIIJJI;
        int iLJIILIIL;
        RelativeLayout relativeLayout = this.LIZLLL;
        ViewGroup.LayoutParams layoutParams2 = null;
        if (relativeLayout != null) {
            layoutParams2 = relativeLayout.getLayoutParams();
        }
        if ((layoutParams2 instanceof RelativeLayout.LayoutParams) && (layoutParams = (RelativeLayout.LayoutParams) layoutParams2) != null) {
            float fLJIIL = LJIIL();
            float f = layoutParams.topMargin;
            if (num != null) {
                if (num.intValue() == 4) {
                    iLJIILIIL = LJIILJJIL((int) (((this.LJIIZILJ - (this.LJIJ + VisualSearchResultMainFragment.p1)) / 2) - LJIIJJI(fLJIIL, Integer.valueOf(i), this.LJIIIIZZ)));
                } else if (num.intValue() == 3) {
                    fLJIIJJI = 0.0f - LJIIJJI(fLJIIL, Integer.valueOf(i), true);
                } else {
                    if (num.intValue() == 5) {
                        iLJIILIIL = LJIILIIL((int) (((this.LJIIZILJ - (((r1 + ((Number) this.LJIILLIIL.getValue()).intValue()) * 0.2f) + VisualSearchResultMainFragment.p1)) / 2) - LJIIJJI(fLJIIL, Integer.valueOf(i), this.LJII)));
                    }
                    fLJIIJJI = f;
                }
                fLJIIJJI = iLJIILIIL;
            } else {
                fLJIIJJI = f;
            }
            if (fLJIIJJI != f) {
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, fLJIIJJI);
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS223S0200000_26(layoutParams, this, 7));
                valueAnimatorOfFloat.setDuration(200L);
                valueAnimatorOfFloat.start();
            }
        }
    }

    @Override // X.InterfaceC1194750h5S
    public final void LIZ(Fragment fragment, RelativeLayout relativeLayout, ImageView imageView, boolean z) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (!this.LJJI) {
            this.LJJIIZ = z;
            LJIILL(fragment, relativeLayout, imageView);
            this.LJJI = true;
            LJIIIIZZ();
            return;
        }
        LJIIIIZZ();
    }
}
