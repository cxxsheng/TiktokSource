package com.ss.android.ugc.aweme.openplatform.cardmanagement.peview;

import X.AbstractC2274651Dts;
import X.C059R;
import X.C059S;
import X.C05YL;
import X.C0B5U;
import X.C0BD5;
import X.C0BOG;
import X.C0BON;
import X.C0GZI;
import X.C0XH9;
import X.C1383550lzy;
import X.C1390300mAr;
import X.C290550BKg;
import X.C682030QiM;
import X.InterfaceC2276231DwQ;
import X.InterfaceC290560BKh;
import Y.ACListenerS46S0100000_9;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.dux.interpolator.EaseOutInterpolator;
import com.bytedance.dux.toast.PopupToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.openplatform.cardmanagement.ProductionViewModel;
import com.ss.android.ugc.aweme.openplatform.cardmanagement.mixed.VideoMixedView;
import com.ss.android.ugc.aweme.openplatform.cardmanagement.model.SelectSource;
import com.ss.android.ugc.aweme.openplatform.cardmanagement.peview.PreviewRootScene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS521S0200000_49;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public final class PreviewRootScene extends AbstractC2274651Dts implements C0XH9<C0BOG> {
    public ProductionViewModel a;
    public C1390300mAr d;
    public int b = -1;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 600));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 189));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 187));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 188));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 599));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 366));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 186));
    public boolean k = true;

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<C0BOG> list, boolean z) {
    }

    @Override // X.C0XH9
    public final void onLoadMoreResult(List<C0BOG> list, boolean z) {
    }

    @Override // X.C0XH9
    public final void onRefreshResult(List<C0BOG> list, boolean z) {
    }

    @Override // X.C0XH9
    public final void showLoadEmpty() {
    }

    @Override // X.C0XH9
    public final void showLoadError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
    }

    @Override // X.C0XH9
    public final void showLoading() {
    }

    public final VideoMixedView LLJJIJIIJIL() {
        return (VideoMixedView) this.e.getValue();
    }

    public final ViewPager getViewPager() {
        return (ViewPager) this.c.getValue();
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    public static void LLJJIJIL(final View view, final boolean z) {
        TimeInterpolator easeOutInterpolator;
        float f;
        AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: X.04XJ
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (z) {
                    return;
                }
                view.setVisibility(4);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (!z) {
                    return;
                }
                view.setVisibility(0);
            }
        };
        ViewPropertyAnimator duration = view.animate().setDuration(300L);
        if (z) {
            easeOutInterpolator = new C1383550lzy();
        } else {
            easeOutInterpolator = new EaseOutInterpolator();
        }
        ViewPropertyAnimator interpolator = duration.setInterpolator(easeOutInterpolator);
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        interpolator.alpha(f).setListener(animatorListenerAdapter).start();
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.1EJC] */
    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        int iIntValue;
        int iIntValue2;
        Intrinsics.checkNotNullParameter(view, "view");
        Activity activityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(activityRequireActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.a = (ProductionViewModel) ViewModelProviders.of((FragmentActivity) activityRequireActivity).get(ProductionViewModel.class);
        super.onViewCreated(view, bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0ph_res_0x7f0aadd5);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.h.getValue(), new ACListenerS46S0100000_9(this, 11));
        ProductionViewModel productionViewModel = this.a;
        ProductionViewModel productionViewModel2 = null;
        if (productionViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            productionViewModel = null;
        }
        this.d = new C1390300mAr(this, productionViewModel.Yk1().f, new C05YL() { // from class: X.1EJC
            @Override // X.C05YL
            public final void LIZ() {
                final PreviewRootScene previewRootScene = this.LIZ;
                previewRootScene.k = !previewRootScene.k;
                TimonTransmit.android_view_View_post(previewRootScene.LLJJIJIIJIL(), new Runnable() { // from class: X.1EJI
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        PreviewRootScene.LLJJIJIL(previewRootScene.LLJJIJIIJIL(), previewRootScene.k);
                    }
                });
                TimonTransmit.android_view_View_post((View) previewRootScene.f.getValue(), new Runnable() { // from class: X.1EJG
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        PreviewRootScene.LLJJIJIL((View) previewRootScene.f.getValue(), previewRootScene.k);
                    }
                });
                TimonTransmit.android_view_View_post((View) previewRootScene.g.getValue(), new Runnable() { // from class: X.1EJH
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        PreviewRootScene.LLJJIJIL((View) previewRootScene.g.getValue(), !previewRootScene.k);
                    }
                });
                if (previewRootScene.k) {
                    ((ImageView) previewRootScene.h.getValue()).setImageResource(R.drawable.__res_0x7f084ae1);
                } else {
                    ImageView imageView = (ImageView) previewRootScene.h.getValue();
                    Activity activityRequireActivity2 = previewRootScene.requireActivity();
                    Intrinsics.checkNotNullExpressionValue(activityRequireActivity2, "requireActivity(...)");
                    imageView.setImageDrawable(C12ZW.LIZLLL(activityRequireActivity2, R.drawable.__res_0x7f084ae1));
                }
                if (previewRootScene.k) {
                    previewRootScene.requireActivity().getWindow().setStatusBarColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(previewRootScene.requireActivity().getResources(), R.color.BGPrimary));
                    Window window = previewRootScene.requireActivity().getWindow();
                    if (window != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(previewRootScene.getResources(), R.color.BGPrimary));
                        return;
                    }
                    return;
                }
                previewRootScene.requireActivity().getWindow().setStatusBarColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#000000"));
                Window window2 = previewRootScene.requireActivity().getWindow();
                if (window2 == null) {
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#000000"));
            }
        });
        getViewPager().setAdapter(this.d);
        ProductionViewModel productionViewModel3 = this.a;
        if (productionViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            productionViewModel3 = null;
        }
        Integer value = productionViewModel3.s.getValue();
        if (value != null) {
            iIntValue = value.intValue();
        } else {
            iIntValue = -1;
        }
        boolean z = false;
        if (iIntValue > -1) {
            ViewPager viewPager = getViewPager();
            ProductionViewModel productionViewModel4 = this.a;
            if (productionViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                productionViewModel4 = null;
            }
            Integer value2 = productionViewModel4.s.getValue();
            if (value2 != null) {
                iIntValue2 = value2.intValue();
            } else {
                iIntValue2 = -1;
            }
            viewPager.setCurrentItem(iIntValue2, false);
        }
        getViewPager().addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.1EJB
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                C1390300mAr c1390300mAr;
                if (i == 1) {
                    PreviewRootScene previewRootScene = this.a;
                    previewRootScene.b = previewRootScene.getViewPager().getCurrentItem();
                    return;
                }
                if (i != 0) {
                    return;
                }
                int currentItem = this.a.getViewPager().getCurrentItem();
                PreviewRootScene previewRootScene2 = this.a;
                int i2 = previewRootScene2.b;
                if (currentItem != i2 || (c1390300mAr = previewRootScene2.d) == null) {
                    return;
                }
                Object obj = ((LinkedHashMap) c1390300mAr.c).get(Integer.valueOf(i2));
                if (obj == null) {
                    obj = null;
                }
                C1EJJ c1ejj = (C1EJJ) obj;
                if (c1ejj == null) {
                    return;
                }
                c1ejj.LJIIL();
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                ProductionViewModel productionViewModel5 = this.a.a;
                ProductionViewModel productionViewModel6 = null;
                if (productionViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    productionViewModel5 = null;
                }
                productionViewModel5.s.postValue(Integer.valueOf(i));
                ProductionViewModel productionViewModel7 = this.a.a;
                if (productionViewModel7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    productionViewModel7 = null;
                }
                if (i > ((ArrayList) productionViewModel7.Yk1().f).size() - 3) {
                    ProductionViewModel productionViewModel8 = this.a.a;
                    if (productionViewModel8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    } else {
                        productionViewModel6 = productionViewModel8;
                    }
                    if (productionViewModel6.Yk1().h) {
                        ((C2244551CmQ) this.a.i.getValue()).sendRequest(4);
                    }
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
                C1390300mAr c1390300mAr;
                int currentItem = this.a.getViewPager().getCurrentItem();
                PreviewRootScene previewRootScene = this.a;
                int i3 = previewRootScene.b;
                if (currentItem == i3 && i2 > 0 && (c1390300mAr = previewRootScene.d) != null) {
                    Object obj = ((LinkedHashMap) c1390300mAr.c).get(Integer.valueOf(i3));
                    if (obj == null) {
                        obj = null;
                    }
                    C1EJJ c1ejj = (C1EJJ) obj;
                    if (c1ejj != null) {
                        c1ejj.LJIJI();
                    }
                }
            }
        });
        ProductionViewModel productionViewModel5 = this.a;
        if (productionViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            productionViewModel5 = null;
        }
        final C0BD5 c0bd5 = new C0BD5(productionViewModel5.al1());
        c0bd5.c = 1;
        c0bd5.b = new C0B5U() { // from class: X.1EJ9
            @Override // X.C0B5U
            public final void LIZ(C0BOG previewVideo) throws Resources.NotFoundException {
                Intrinsics.checkNotNullParameter(previewVideo, "previewVideo");
                ProductionViewModel productionViewModel6 = this.LIZ.a;
                ProductionViewModel productionViewModel7 = null;
                if (productionViewModel6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    productionViewModel6 = null;
                }
                List<C0BOG> list = productionViewModel6.Yk1().f;
                PreviewRootScene previewRootScene = this.LIZ;
                Iterator it = ((ArrayList) list).iterator();
                int i = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    if (Intrinsics.areEqual(((C0BOG) next).LIZ(), previewVideo.LIZ())) {
                        ProductionViewModel productionViewModel8 = previewRootScene.a;
                        if (productionViewModel8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        } else {
                            productionViewModel7 = productionViewModel8;
                        }
                        productionViewModel7.s.setValue(Integer.valueOf(i));
                        previewRootScene.getViewPager().setCurrentItem(i, false);
                        return;
                    }
                    i = i2;
                }
            }
        };
        LLJJIJIIJIL().setMode(1);
        VideoMixedView videoMixedViewLLJJIJIIJIL = LLJJIJIIJIL();
        ProductionViewModel productionViewModel6 = this.a;
        if (productionViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            productionViewModel6 = null;
        }
        int size = productionViewModel6.al1().LIZIZ.size();
        ProductionViewModel productionViewModel7 = this.a;
        if (productionViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            productionViewModel7 = null;
        }
        if (productionViewModel7.Zk1() > -1) {
            z = true;
        }
        videoMixedViewLLJJIJIIJIL.LIZ(size, z);
        LLJJIJIIJIL().setSelectListener(new C059R() { // from class: X.1EJD
            @Override // X.C059R
            public final void LIZ(boolean z2) {
                int iIntValue3;
                ProductionViewModel productionViewModel8 = this.LIZ.a;
                ProductionViewModel productionViewModel9 = null;
                if (productionViewModel8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    productionViewModel8 = null;
                }
                List<C0BOG> list = productionViewModel8.Yk1().f;
                ProductionViewModel productionViewModel10 = this.LIZ.a;
                if (productionViewModel10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    productionViewModel10 = null;
                }
                Integer value3 = productionViewModel10.s.getValue();
                if (value3 != null) {
                    iIntValue3 = value3.intValue();
                } else {
                    iIntValue3 = -1;
                }
                C0BOG c0bog = (C0BOG) CollectionsKt___CollectionsKt.getOrNull(list, iIntValue3);
                if (c0bog != null) {
                    PreviewRootScene previewRootScene = this.LIZ;
                    if (z2) {
                        ProductionViewModel productionViewModel11 = previewRootScene.a;
                        if (productionViewModel11 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            productionViewModel11 = null;
                        }
                        productionViewModel11.al1().LIZ(c0bog, SelectSource.PreviewRootSource);
                    } else {
                        ProductionViewModel productionViewModel12 = previewRootScene.a;
                        if (productionViewModel12 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            productionViewModel12 = null;
                        }
                        productionViewModel12.al1().LIZIZ(c0bog, SelectSource.PreviewRootSource);
                    }
                }
                C0BD5 c0bd52 = c0bd5;
                ProductionViewModel productionViewModel13 = this.LIZ.a;
                if (productionViewModel13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    productionViewModel9 = productionViewModel13;
                }
                c0bd52.LLLLIL(productionViewModel9.Zk1());
            }
        });
        LLJJIJIIJIL().setConfirmListener(new C059S() { // from class: X.0lii
            @Override // X.C059S
            public final void onClick(int i) {
                ProductionViewModel productionViewModel8 = null;
                if (i != 1) {
                    if (i == 3) {
                        PopupToast popupToast = (PopupToast) this.LIZ.j.getValue();
                        ProductionViewModel productionViewModel9 = this.LIZ.a;
                        if (productionViewModel9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        } else {
                            productionViewModel8 = productionViewModel9;
                        }
                        PopupToast.LIZJ(popupToast, productionViewModel8.l, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, 0, 10);
                        return;
                    }
                    return;
                }
                ProductionViewModel productionViewModel10 = this.LIZ.a;
                if (productionViewModel10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    productionViewModel10 = null;
                }
                Activity activityRequireActivity2 = this.LIZ.requireActivity();
                Intrinsics.checkNotNullExpressionValue(activityRequireActivity2, "requireActivity(...)");
                productionViewModel10.fl1(activityRequireActivity2);
                ProductionViewModel productionViewModel11 = this.LIZ.a;
                if (productionViewModel11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    productionViewModel8 = productionViewModel11;
                }
                productionViewModel8.bl1("dysdk_video_manage_click", AFLambdaS387S0000000_29.get$arr$(159));
            }
        });
        ProductionViewModel productionViewModel8 = this.a;
        if (productionViewModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            productionViewModel8 = null;
        }
        productionViewModel8.f11473m.observe(this, new C0GZI(new ALambdaS933S0100000_49(this, 220)));
        RecyclerView selectRecyclerView = LLJJIJIIJIL().getSelectRecyclerView();
        selectRecyclerView.setAdapter(c0bd5);
        ProductionViewModel productionViewModel9 = this.a;
        if (productionViewModel9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            productionViewModel9 = null;
        }
        int iZk1 = productionViewModel9.Zk1();
        c0bd5.LLLLIL(iZk1);
        if (iZk1 >= 0) {
            ProductionViewModel productionViewModel10 = this.a;
            if (productionViewModel10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                productionViewModel10 = null;
            }
            if (iZk1 < productionViewModel10.al1().LIZIZ.size()) {
                LLJJIJIIJIL().getSelectRecyclerView().scrollToPosition(iZk1);
            }
        }
        ProductionViewModel productionViewModel11 = this.a;
        if (productionViewModel11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            productionViewModel11 = null;
        }
        productionViewModel11.s.observe(this, new C0GZI(new ALambdaS521S0200000_49(this, c0bd5, 37)));
        new ItemTouchHelper(new C0BON(c0bd5)).attachToRecyclerView(selectRecyclerView);
        ProductionViewModel productionViewModel12 = this.a;
        if (productionViewModel12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            productionViewModel2 = productionViewModel12;
        }
        C290550BKg c290550BKgAl1 = productionViewModel2.al1();
        InterfaceC290560BKh interfaceC290560BKh = new InterfaceC290560BKh() { // from class: X.1EJE
            @Override // X.C0BOO
            public final void LIZJ(SelectSource source) {
                Intrinsics.checkNotNullParameter(source, "source");
            }

            @Override // X.C0BOO
            public final void LJ(SelectSource source) {
                Intrinsics.checkNotNullParameter(source, "source");
            }

            @Override // X.InterfaceC290560BKh
            public final void LIZ(C0BOG openVideo, SelectSource source) {
                boolean z2;
                Intrinsics.checkNotNullParameter(openVideo, "openVideo");
                Intrinsics.checkNotNullParameter(source, "source");
                VideoMixedView videoMixedViewLLJJIJIIJIL2 = this.LIZ.LLJJIJIIJIL();
                ProductionViewModel productionViewModel13 = this.LIZ.a;
                ProductionViewModel productionViewModel14 = null;
                if (productionViewModel13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    productionViewModel13 = null;
                }
                int size2 = productionViewModel13.al1().LIZIZ.size();
                ProductionViewModel productionViewModel15 = this.LIZ.a;
                if (productionViewModel15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    productionViewModel14 = productionViewModel15;
                }
                if (productionViewModel14.Zk1() > -1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                videoMixedViewLLJJIJIIJIL2.LIZ(size2, z2);
            }

            @Override // X.InterfaceC290560BKh
            public final void LIZLLL(C0BOG openVideo, SelectSource source) {
                boolean z2;
                Intrinsics.checkNotNullParameter(openVideo, "openVideo");
                Intrinsics.checkNotNullParameter(source, "source");
                VideoMixedView videoMixedViewLLJJIJIIJIL2 = this.LIZ.LLJJIJIIJIL();
                ProductionViewModel productionViewModel13 = this.LIZ.a;
                ProductionViewModel productionViewModel14 = null;
                if (productionViewModel13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    productionViewModel13 = null;
                }
                int size2 = productionViewModel13.al1().LIZIZ.size();
                ProductionViewModel productionViewModel15 = this.LIZ.a;
                if (productionViewModel15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    productionViewModel14 = productionViewModel15;
                }
                if (productionViewModel14.Zk1() > -1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                videoMixedViewLLJJIJIIJIL2.LIZ(size2, z2);
            }

            @Override // X.C0BOO
            public final void LIZIZ(int i, int i2, SelectSource source) {
                Intrinsics.checkNotNullParameter(source, "source");
                c0bd5.notifyItemMoved(i, i2);
            }
        };
        c290550BKgAl1.getClass();
        c290550BKgAl1.LIZJ.add(interfaceC290560BKh);
        C682030QiM.LIZIZ(this).LLJJJ(this, new InterfaceC2276231DwQ() { // from class: X.1EJA
            @Override // X.InterfaceC2276231DwQ
            public final boolean onBackPressed() {
                ProductionViewModel productionViewModel13 = this.a.a;
                if (productionViewModel13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    productionViewModel13 = null;
                }
                productionViewModel13.s.postValue(-1);
                return false;
            }
        });
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final /* bridge */ /* synthetic */ View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2742, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
