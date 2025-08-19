package com.bytedance.android.window.shop.home.presenter;

import android.app.Activity;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.host.api.split.IECPadSplitService;
import com.bytedance.android.ec.sdk.helper.ECBaseHostService;
import com.bytedance.android.window.shop.home.ECWindowDialogFragment;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes7.dex */
public abstract class AbsECWindowPresenter extends QPresenter {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 638));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 637));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 634));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 635));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 136));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 135));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 636));

    public final boolean V() {
        return a0().Yk1();
    }

    public final int W() {
        return ((Number) this.c.getValue()).intValue();
    }

    public final ECWindowDialogFragment X() {
        return (ECWindowDialogFragment) this.d.getValue();
    }

    public final int Y() {
        return ((Number) this.g.getValue()).intValue();
    }

    public final int Z() {
        return ((Number) this.e.getValue()).intValue();
    }

    public final ECWindowViewModel a0() {
        return (ECWindowViewModel) this.a.getValue();
    }

    public final LifecycleOwner d0() {
        ECWindowDialogFragment eCWindowDialogFragmentX = X();
        if (eCWindowDialogFragmentX == null) {
            return ECQuickUtilKt.lifecycleOwnerSafe(getQContext());
        }
        return eCWindowDialogFragmentX;
    }

    public final int e0() {
        return Y() - Z();
    }

    public float U() {
        if (!V()) {
            return 1.0f;
        }
        if (a0().w.getValue() != null) {
            return RangesKt___RangesKt.coerceAtMost(Math.abs(r0.getFirst().intValue()) / e0(), 1.0f);
        }
        return 0.0f;
    }

    public final boolean b0() {
        ECWindowDialogFragment eCWindowDialogFragmentX = X();
        if (eCWindowDialogFragmentX != null) {
            return eCWindowDialogFragmentX.isRemoving();
        }
        Activity activityFindActivity = ECUIExtensionsKt.findActivity(getQContext().context());
        if (activityFindActivity != null && activityFindActivity.isFinishing()) {
            return true;
        }
        return false;
    }

    public final View f0() {
        View view = getView();
        while (view.getId() != 16908290 && (view.getParent() instanceof View)) {
            Object parent = view.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
            view = (View) parent;
        }
        return view;
    }

    public final boolean isFullScreen() {
        if (!a0().il1()) {
            return true;
        }
        Integer value = a0().e.getValue();
        if (value != null && value.intValue() == 2 && U() > 0.75f) {
            return true;
        }
        return false;
    }

    public final void T() {
        ECBaseHostService eCBaseHostService;
        IECPadSplitService padSplitService;
        if (a0().i.isSplitStyle() && (padSplitService = (eCBaseHostService = ECBaseHostService.INSTANCE).getPadSplitService()) != null) {
            QContext qContext = getQContext();
            FragmentActivity fragmentActivityFindFragmentActivity = ECUIExtensionsKt.findFragmentActivity(qContext.context());
            if (!(fragmentActivityFindFragmentActivity instanceof FragmentActivity) || fragmentActivityFindFragmentActivity == null) {
                fragmentActivityFindFragmentActivity = qContext.activity();
            }
            if (padSplitService.LIZJ(fragmentActivityFindFragmentActivity)) {
                IECPadSplitService padSplitService2 = eCBaseHostService.getPadSplitService();
                if (padSplitService2 != null) {
                    QContext qContext2 = getQContext();
                    FragmentActivity fragmentActivityFindFragmentActivity2 = ECUIExtensionsKt.findFragmentActivity(qContext2.context());
                    if (!(fragmentActivityFindFragmentActivity2 instanceof FragmentActivity) || fragmentActivityFindFragmentActivity2 == null) {
                        fragmentActivityFindFragmentActivity2 = qContext2.activity();
                    }
                    padSplitService2.LIZIZ(fragmentActivityFindFragmentActivity2, null);
                    return;
                }
                return;
            }
        }
        if (a0().i.isCroppedStyle()) {
            ECWindowDialogFragment eCWindowDialogFragmentX = X();
            if (eCWindowDialogFragmentX == null) {
                return;
            }
            eCWindowDialogFragmentX.dismissAllowingStateLoss();
            return;
        }
        QContext qContext3 = getQContext();
        FragmentActivity fragmentActivityFindFragmentActivity3 = ECUIExtensionsKt.findFragmentActivity(qContext3.context());
        if (!(fragmentActivityFindFragmentActivity3 instanceof FragmentActivity) || fragmentActivityFindFragmentActivity3 == null) {
            fragmentActivityFindFragmentActivity3 = qContext3.activity();
        }
        fragmentActivityFindFragmentActivity3.finish();
    }

    public float i0(int i) {
        Pair<Integer, Integer> value = a0().w.getValue();
        if (value != null) {
            int iAbs = Math.abs(value.getFirst().intValue());
            if (V()) {
                if (iAbs > e0()) {
                    iAbs -= e0();
                } else {
                    iAbs = 0;
                }
            }
            return RangesKt___RangesKt.coerceAtMost(iAbs / i, 1.0f);
        }
        return 0.0f;
    }

    public static boolean c0(float f, float f2) {
        if (Math.abs(Math.abs(f) - Math.abs(f2)) < 1.0E-6f) {
            return true;
        }
        return false;
    }
}
