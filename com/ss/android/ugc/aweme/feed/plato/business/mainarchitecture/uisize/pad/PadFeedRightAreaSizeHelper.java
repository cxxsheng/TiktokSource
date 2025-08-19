package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.pad;

import X.AbstractC814770Vqy;
import X.C2265751DfW;
import X.C805640VcF;
import X.C807040VeV;
import X.C807250Veq;
import X.C814700Vqr;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.view.ViewGroupKt;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.dux.indicator.IndicatorExternalsKt;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.im.infra.utils.LayoutParamsExtKt;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.pad.exp.FeedLargeScreenAdaption;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.pad.PadFeedRightAreaSizeHelper;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.pad.managers.PadUISizeChangeFrom;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.utils.UiSizeChangeExtKt;
import com.ss.android.ugc.aweme.feed.quick.helper.uisize.FeedRightMenu;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS34S0001000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes13.dex */
public final class PadFeedRightAreaSizeHelper {
    public static final C814700Vqr LIZ = new AbstractC814770Vqy() { // from class: X.0Vqr
        public final ArrayList<Integer> LIZ = new ArrayList<>();

        @Override // X.AbstractC814770Vqy
        public final void LJIIIZ(View root) {
            ViewGroup viewGroup;
            Intrinsics.checkNotNullParameter(root, "root");
            if ((root instanceof ViewGroup) && (viewGroup = (ViewGroup) root) != null) {
                Iterator<View> it = new C814740Vqv(viewGroup).iterator();
                while (true) {
                    C814710Vqs c814710Vqs = (C814710Vqs) it;
                    if (c814710Vqs.hasNext()) {
                        View view = (View) c814710Vqs.next();
                        if (view.getId() == R.id.pr2 || view.getId() == R.id.vac) {
                            View viewLJIIZILJ = UiSizeChangeExtKt.LJIIZILJ(R.id._4ld_res_0x7f0ac674, view);
                            if (viewLJIIZILJ != null) {
                                viewLJIIZILJ.setPivotX(0.0f);
                                viewLJIIZILJ.setPivotY(0.0f);
                                viewLJIIZILJ.setScaleX(1.0f);
                                viewLJIIZILJ.setScaleY(1.0f);
                            }
                            View viewLJIIZILJ2 = UiSizeChangeExtKt.LJIIZILJ(R.id._4ld_res_0x7f0ac674, view);
                            UiSizeChangeExtKt.LJIIJJI(viewLJIIZILJ2, null, Float.valueOf(51.0f), 1);
                            Float fValueOf = Float.valueOf(3.0f);
                            UiSizeChangeExtKt.LJ(viewLJIIZILJ2, null, null, null, fValueOf);
                            UiSizeChangeExtKt.LJIIIIZZ(viewLJIIZILJ2, null, null, null, fValueOf);
                            UiSizeChangeExtKt.LJIILL(viewLJIIZILJ2);
                            UiSizeChangeExtKt.LJIILLIIL(viewLJIIZILJ2);
                            if (viewLJIIZILJ2 != null) {
                                ViewGroup.LayoutParams layoutParams = viewLJIIZILJ2.getLayoutParams();
                                layoutParams.width = -1;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJIIZILJ2, layoutParams);
                            }
                            View viewLJIIZILJ3 = UiSizeChangeExtKt.LJIIZILJ(R.id.v_3, view);
                            UiSizeChangeExtKt.LJIIJJI(viewLJIIZILJ3, Float.valueOf(61.0f), null, 2);
                            UiSizeChangeExtKt.LJ(viewLJIIZILJ3, Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f));
                            UiSizeChangeExtKt.LJIILL(viewLJIIZILJ3);
                        }
                    } else {
                        return;
                    }
                }
            }
        }

        @Override // X.AbstractC814770Vqy
        public final void LJIIJ(View root) {
            ViewGroup viewGroup;
            Intrinsics.checkNotNullParameter(root, "root");
            if ((root instanceof ViewGroup) && (viewGroup = (ViewGroup) root) != null) {
                Iterator<View> it = new C814750Vqw(viewGroup).iterator();
                while (true) {
                    C814720Vqt c814720Vqt = (C814720Vqt) it;
                    if (c814720Vqt.hasNext()) {
                        View view = (View) c814720Vqt.next();
                        if (view.getId() == R.id.pr2 || view.getId() == R.id.vac) {
                            View viewLJIIZILJ = UiSizeChangeExtKt.LJIIZILJ(R.id._4ld_res_0x7f0ac674, view);
                            if (viewLJIIZILJ != null) {
                                viewLJIIZILJ.setPivotX(0.0f);
                                viewLJIIZILJ.setPivotY(0.0f);
                                viewLJIIZILJ.setScaleX(1.0f);
                                viewLJIIZILJ.setScaleY(1.0f);
                            }
                            View viewLJIIZILJ2 = UiSizeChangeExtKt.LJIIZILJ(R.id._4ld_res_0x7f0ac674, view);
                            UiSizeChangeExtKt.LJIIJJI(viewLJIIZILJ2, null, Float.valueOf(49.0f), 1);
                            Float fValueOf = Float.valueOf(3.0f);
                            UiSizeChangeExtKt.LJ(viewLJIIZILJ2, null, null, null, fValueOf);
                            UiSizeChangeExtKt.LJIIIIZZ(viewLJIIZILJ2, null, null, null, fValueOf);
                            UiSizeChangeExtKt.LJIILL(viewLJIIZILJ2);
                            UiSizeChangeExtKt.LJIILLIIL(viewLJIIZILJ2);
                            if (viewLJIIZILJ2 != null) {
                                ViewGroup.LayoutParams layoutParams = viewLJIIZILJ2.getLayoutParams();
                                layoutParams.width = -1;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJIIZILJ2, layoutParams);
                            }
                            View viewLJIIZILJ3 = UiSizeChangeExtKt.LJIIZILJ(R.id.v_3, view);
                            UiSizeChangeExtKt.LJIIJJI(viewLJIIZILJ3, Float.valueOf(61.0f), null, 2);
                            UiSizeChangeExtKt.LJ(viewLJIIZILJ3, Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f));
                            UiSizeChangeExtKt.LJIILL(viewLJIIZILJ3);
                        }
                    } else {
                        return;
                    }
                }
            }
        }

        @Override // X.AbstractC814770Vqy
        public final void LIZLLL(PadUISizeChangeFrom from, View root) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            Intrinsics.checkNotNullParameter(from, "from");
            Intrinsics.checkNotNullParameter(root, "root");
            if (from == PadUISizeChangeFrom.ROOT_CREATED && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.v_3)) != null) {
                IndicatorExternalsKt.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, -2);
                LayoutParamsExtKt.setLayoutMarginRight(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                if (FeedLargeScreenAdaption.LIZ()) {
                    UiSizeChangeExtKt.LJIJ(UiSizeChangeExtKt.LJIIZILJ(R.id.be6, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById));
                }
            }
        }

        @Override // X.AbstractC814770Vqy
        public final void LJIIJJI(View root, C807250Veq safeAreaWithHeight) {
            ViewGroup viewGroup;
            Intrinsics.checkNotNullParameter(root, "root");
            Intrinsics.checkNotNullParameter(safeAreaWithHeight, "safeAreaWithHeight");
            if ((root instanceof ViewGroup) && (viewGroup = (ViewGroup) root) != null) {
                Iterator<View> it = new C814760Vqx(viewGroup).iterator();
                while (true) {
                    C814730Vqu c814730Vqu = (C814730Vqu) it;
                    if (c814730Vqu.hasNext()) {
                        View view = (View) c814730Vqu.next();
                        if (view.getId() == R.id.pr2 || view.getId() == R.id.vac) {
                            float f = safeAreaWithHeight.LIZIZ / 418.0f;
                            View viewLJIIZILJ = UiSizeChangeExtKt.LJIIZILJ(R.id._4ld_res_0x7f0ac674, view);
                            UiSizeChangeExtKt.LJIIJJI(viewLJIIZILJ, null, Float.valueOf(49.0f), 1);
                            UiSizeChangeExtKt.LJ(viewLJIIZILJ, null, null, null, Float.valueOf(3.0f));
                            UiSizeChangeExtKt.LJIIIIZZ(viewLJIIZILJ, null, null, null, Float.valueOf(3.0f));
                            UiSizeChangeExtKt.LJIILL(viewLJIIZILJ);
                            UiSizeChangeExtKt.LJIILLIIL(viewLJIIZILJ);
                            if (viewLJIIZILJ != null) {
                                ViewGroup.LayoutParams layoutParams = viewLJIIZILJ.getLayoutParams();
                                layoutParams.width = -1;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJIIZILJ, layoutParams);
                            }
                            View viewLJIIZILJ2 = UiSizeChangeExtKt.LJIIZILJ(R.id.v_3, view);
                            UiSizeChangeExtKt.LJIIJJI(viewLJIIZILJ2, Float.valueOf(61.0f), null, 2);
                            UiSizeChangeExtKt.LJ(viewLJIIZILJ2, Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f));
                            UiSizeChangeExtKt.LJIILL(viewLJIIZILJ2);
                            View viewLJIIZILJ3 = UiSizeChangeExtKt.LJIIZILJ(R.id._4ld_res_0x7f0ac674, view);
                            if (viewLJIIZILJ3 != null) {
                                DuxWindowAdaptManager.INSTANCE.getClass();
                                viewLJIIZILJ3.setPivotX(DuxWindowAdaptManager.LJI(null).LIZJ);
                                viewLJIIZILJ3.setPivotY(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 49, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                viewLJIIZILJ3.setScaleX(f);
                                viewLJIIZILJ3.setScaleY(f);
                            }
                        }
                    } else {
                        return;
                    }
                }
            }
        }

        @Override // X.AbstractC814770Vqy
        public final void LJIIL(PadUISizeChangeFrom from, View root, View view, C807250Veq c807250Veq) {
            ViewGroup viewGroup;
            LinearLayout linearLayout;
            Intrinsics.checkNotNullParameter(from, "from");
            Intrinsics.checkNotNullParameter(root, "root");
            if (!this.LIZ.contains(Integer.valueOf(root.hashCode()))) {
                this.LIZ.add(Integer.valueOf(root.hashCode()));
                ArrayList<Integer> arrayListLIZ = C2265751DfW.LIZIZ.LIZ();
                if (arrayListLIZ != null && !arrayListLIZ.isEmpty()) {
                    View viewLJIIZILJ = UiSizeChangeExtKt.LJIIZILJ(R.id.v_3, root);
                    if ((viewLJIIZILJ instanceof ViewGroup) && (viewGroup = (ViewGroup) viewLJIIZILJ) != null) {
                        if ((viewGroup instanceof LinearLayout) && (linearLayout = (LinearLayout) viewGroup) != null) {
                            linearLayout.setGravity(81);
                        }
                        for (View view2 : ViewGroupKt.getChildren(viewGroup)) {
                            if (!arrayListLIZ.contains(Integer.valueOf(view2.getId()))) {
                                view2.setVisibility(8);
                            }
                        }
                    }
                }
            }
            super.LJIIL(from, root, view, c807250Veq);
        }
    };
    public static final ConcurrentHashMap<Integer, ArrayList<WeakReference<View>>> LIZIZ = new ConcurrentHashMap<>();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(602));

    @JvmStatic
    public static final boolean LIZLLL() {
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        C805640VcF.LIZ(new ALambdaS850S0100000_19(booleanRef, 441), null, null, null);
        return booleanRef.element;
    }

    public static void LIZ(View view, C807250Veq c807250Veq) {
        LIZ.LIZJ(PadUISizeChangeFrom.ROOT_CREATED, view, null, c807250Veq);
        for (FeedRightMenu feedRightMenu : ((Map) LIZJ.getValue()).keySet()) {
            C807040VeV.LIZ.getClass();
            C807040VeV.LIZ(feedRightMenu, view, null, c807250Veq);
        }
    }

    public static void LIZJ(int i, C807250Veq c807250Veq) {
        ArrayList<WeakReference<View>> arrayList = LIZIZ.get(Integer.valueOf(i));
        if (arrayList != null) {
            Iterator<WeakReference<View>> it = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                WeakReference<View> next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                View view = next.get();
                if (view != null) {
                    LIZ(view, c807250Veq);
                }
            }
        }
    }

    @JvmStatic
    public static final void LIZIZ(FragmentActivity context, LifecycleOwner lifecycleOwner, View feedRoot) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(feedRoot, "feedRoot");
        C2265751DfW c2265751DfW = C2265751DfW.LIZIZ;
        LIZ(feedRoot, c2265751DfW.LIZLLL(context));
        final int iHashCode = lifecycleOwner.hashCode();
        ConcurrentHashMap<Integer, ArrayList<WeakReference<View>>> concurrentHashMap = LIZIZ;
        if (!concurrentHashMap.containsKey(Integer.valueOf(iHashCode))) {
            lifecycleOwner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0Uua
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    ConcurrentHashMap<Integer, ArrayList<WeakReference<View>>> concurrentHashMap2 = PadFeedRightAreaSizeHelper.LIZIZ;
                    if (concurrentHashMap2.containsKey(Integer.valueOf(iHashCode))) {
                        concurrentHashMap2.remove(Integer.valueOf(iHashCode));
                    }
                }
            });
        }
        if (concurrentHashMap.get(Integer.valueOf(iHashCode)) == null) {
            concurrentHashMap.put(Integer.valueOf(iHashCode), new ArrayList<>());
        }
        ArrayList<WeakReference<View>> arrayList = concurrentHashMap.get(Integer.valueOf(iHashCode));
        if (arrayList != null) {
            arrayList.add(new WeakReference<>(feedRoot));
        }
        c2265751DfW.LJI(context, lifecycleOwner, new ALambdaS34S0001000_19(iHashCode, 23));
    }
}
