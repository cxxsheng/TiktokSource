package com.ss.android.ugc.aweme.homepage.tab.top;

import X.C2210071BVa;
import X.C2210101BVd;
import Y.ACallableS137S0200000_44;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.FlippableViewPager;
import com.ss.android.ugc.aweme.homepage.ui.titlebar.MainTitleBar;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes42.dex */
public final class PadMultiTabsContainer extends C2210071BVa {
    public static final int LJJIII = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 52, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final TransmitHandler LJJIIJ;
    public static final Lazy<Boolean> LJJIIJZLJL;
    public static final Lazy<Boolean> LJJIIZ;
    public MainTitleBar LJIJJ;
    public ViewGroup LJJ;
    public boolean LJJIFFI;
    public int LJIJJLI = -1;
    public int LJIL = LJJIII;
    public final Lazy LJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 803));
    public final Function1<Integer, Unit> LJJII = new ALambdaS930S0100000_46(this, 488);

    @Override // X.C2210071BVa, X.InterfaceC2210131BVg
    public final void onDestroy() {
        MainTitleBar mainTitleBarLJIJJLI = LJIJJLI(LJIIL());
        if (mainTitleBarLJIJJLI != null) {
            Function1<Integer, Unit> observer = this.LJJII;
            Intrinsics.checkNotNullParameter(observer, "observer");
            mainTitleBarLJIJJLI.f10401t.remove(observer);
        }
        super.onDestroy();
    }

    @Override // X.C2210071BVa
    public final int LJIIJJI() {
        if (IPadCommonServiceDelegate.INSTANCE.LJJIJIIJIL()) {
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            Context context = LJIIL().getContext();
            if (!(context instanceof FragmentActivity)) {
                context = null;
            }
            duxWindowAdaptManager.getClass();
            return DuxWindowAdaptManager.LJII(context).LIZJ;
        }
        return C2210101BVd.LIZIZ();
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PadMultiTabsContainer_<clinit>_mainHandler");
        LJJIIJ = transmitHandler;
        LJJIIJZLJL = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(338));
        LJJIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(337));
    }

    @Override // X.C2210071BVa
    public final void LJIILJJIL(boolean z) {
        if (!LJJIIJZLJL.getValue().booleanValue() && !LJJIIZ.getValue().booleanValue()) {
            super.LJIILJJIL(z);
        }
    }

    public final MainTitleBar LJIJJLI(View view) {
        MainTitleBar mainTitleBar = this.LJIJJ;
        if (mainTitleBar != null) {
            return mainTitleBar;
        }
        if (view instanceof MainTitleBar) {
            MainTitleBar mainTitleBar2 = (MainTitleBar) view;
            this.LJIJJ = mainTitleBar2;
            return mainTitleBar2;
        }
        Object parent = view.getParent();
        if (parent instanceof View) {
            return LJIJJLI((View) parent);
        }
        return null;
    }

    public final void LJIL(int i) {
        int width;
        super.LJIJJ(i);
        if (this.LJJ == null) {
            this.LJJ = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIJ(), R.id._00d_res_0x7f0aafa1);
        }
        ViewGroup viewGroup = this.LJJ;
        if (viewGroup != null && (width = viewGroup.getWidth()) > LJJIII) {
            this.LJIL = width;
        }
    }

    @Override // X.C2210071BVa, X.InterfaceC2210131BVg
    public final void setViewPager(FlippableViewPager viewPager) {
        MainTitleBar mainTitleBarLJIJJLI;
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        super.setViewPager(viewPager);
        Context context = viewPager.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Task.callInBackground(new ACallableS137S0200000_44(context, this, 8));
        if (LJIIZILJ() && (mainTitleBarLJIJJLI = LJIJJLI(LJIIL())) != null) {
            Function1<Integer, Unit> observer = this.LJJII;
            Intrinsics.checkNotNullParameter(observer, "observer");
            if (!mainTitleBarLJIJJLI.f10401t.contains(observer)) {
                mainTitleBarLJIJJLI.f10401t.add(observer);
            }
        }
    }

    @Override // X.C2210071BVa
    public final void LJIJJ(int i) {
        FragmentActivity fragmentActivity;
        Float fValueOf;
        Context context = LJIIL().getContext();
        FragmentActivity fragmentActivity2 = null;
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        if (fragmentActivity != null) {
            MutableLiveData<Float> mutableLiveDataLJIIIIZZ = IPadMultiScreenDelegate.INSTANCE.LJIIIIZZ(fragmentActivity);
            if (mutableLiveDataLJIIIIZZ != null) {
                fValueOf = mutableLiveDataLJIIIIZZ.getValue();
            } else {
                fValueOf = null;
            }
        } else {
            fValueOf = Float.valueOf(0.0f);
        }
        if (this.LJJIFFI) {
            IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
            Context context2 = LJIIL().getContext();
            if (context2 instanceof FragmentActivity) {
                fragmentActivity2 = (FragmentActivity) context2;
            }
            if ((iPadMultiScreenDelegate.isMultiSplitScreenOpen(fragmentActivity2) || Intrinsics.areEqual(fValueOf, 1.0f)) && iPadMultiScreenDelegate.LIZLLL(C2210101BVd.LIZIZ(), C2210101BVd.LIZ()) && (fragmentActivity == null || !Intrinsics.areEqual(fValueOf, 0.0f))) {
                return;
            }
        }
        LJIL(i);
    }
}
