package com.ss.android.ugc.aweme.discover.commodity.kiwifruit;

import X.C1216940hfF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.view.NestedAppbarLayout;
import com.ss.android.ugc.aweme.discover.commodity.view.NestedCoordinatorLayout;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public abstract class KiwiFruitViewBinding {
    public final Lazy bottomSheet$delegate;
    public final Lazy kiwiAppBar$delegate;
    public final Lazy kiwiAppBarLine$delegate;
    public final Lazy kiwiAppBarRound$delegate;
    public final Lazy kiwiInnerContainer$delegate;
    public final Lazy kiwiLoadingView$delegate;
    public final Lazy kiwiMask$delegate;
    public final Lazy kiwiTip$delegate;
    public final Lazy kiwiTipText$delegate;
    public View mKiwiRootView;
    public final Function0<View> rootView;

    public final Function0<View> getRootView() {
        return this.rootView;
    }

    public final boolean viewIsInitialized() {
        if (this.mKiwiRootView != null) {
            return true;
        }
        return false;
    }

    public final NestedCoordinatorLayout getBottomSheet() {
        Object value = this.bottomSheet$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (NestedCoordinatorLayout) value;
    }

    public final NestedAppbarLayout getKiwiAppBar() {
        return (NestedAppbarLayout) this.kiwiAppBar$delegate.getValue();
    }

    public final View getKiwiAppBarLine() {
        return (View) this.kiwiAppBarLine$delegate.getValue();
    }

    public final View getKiwiAppBarRound() {
        return (View) this.kiwiAppBarRound$delegate.getValue();
    }

    public final View getKiwiInnerContainer() {
        return (View) this.kiwiInnerContainer$delegate.getValue();
    }

    public final View getKiwiLoadingView() {
        Object value = this.kiwiLoadingView$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final View getKiwiMask() {
        return (View) this.kiwiMask$delegate.getValue();
    }

    public final View getKiwiTip() {
        return (View) this.kiwiTip$delegate.getValue();
    }

    public final TextView getKiwiTipText() {
        return (TextView) this.kiwiTipText$delegate.getValue();
    }

    public final View getMKiwiRootView() {
        View view = this.mKiwiRootView;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mKiwiRootView");
        return null;
    }

    public final View getKiwiRootView() {
        View mKiwiRootView = null;
        try {
            if (this.mKiwiRootView != null) {
                mKiwiRootView = getMKiwiRootView();
                return mKiwiRootView;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.com5.kiw1.kiw7", "gkiwroov", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return mKiwiRootView;
    }

    public final View getLoadingView() {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView.invoke(), R.id.lwo), R.id.ga__res_0x7f0a2d33);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.com5.kiw1.kiw7", "getLoadingView", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public KiwiFruitViewBinding() {
        ALambdaS857S0100000_26 aLambdaS857S0100000_26 = new ALambdaS857S0100000_26(this, 98);
        this.rootView = aLambdaS857S0100000_26;
        this.bottomSheet$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 96));
        this.kiwiAppBar$delegate = C1216940hfF.LIZ(R.id.nxo, aLambdaS857S0100000_26);
        this.kiwiMask$delegate = C1216940hfF.LIZ(R.id.nxn, aLambdaS857S0100000_26);
        this.kiwiAppBarRound$delegate = C1216940hfF.LIZ(R.id.w31, aLambdaS857S0100000_26);
        this.kiwiAppBarLine$delegate = C1216940hfF.LIZ(R.id.w30, aLambdaS857S0100000_26);
        this.kiwiTip$delegate = C1216940hfF.LIZ(R.id.nxj, aLambdaS857S0100000_26);
        this.kiwiTipText$delegate = C1216940hfF.LIZ(R.id.nxk, aLambdaS857S0100000_26);
        this.kiwiInnerContainer$delegate = C1216940hfF.LIZ(R.id.nxm, aLambdaS857S0100000_26);
        this.kiwiLoadingView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 97));
    }

    public final void setMKiwiRootView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.mKiwiRootView = view;
    }
}
