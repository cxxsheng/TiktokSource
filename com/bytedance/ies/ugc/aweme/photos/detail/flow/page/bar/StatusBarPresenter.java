package com.bytedance.ies.ugc.aweme.photos.detail.flow.page.bar;

import X.AbstractC1071370dsS;
import X.AbstractC21647719h2;
import X.C1072340du1;
import X.C550890LcK;
import X.C550900LcL;
import X.C565630M0g;
import X.C867303Ki;
import Y.AObserverS236S0100000_2;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.vm.LargeScreenPageVM;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes18.dex */
public final class StatusBarPresenter extends AbstractC1071370dsS {
    public final OwnerViewModelLazy h = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(LargeScreenPageVM.class), new ALambdaS855S0100000_24(this, 101), null);

    @Override // X.AbstractC1077990e38
    public final void LJJIIZ() {
        int statusBarHeight = StatusBarUtil.getStatusBarHeight();
        C1072340du1.LJ(LJJII(R.id.jje), statusBarHeight);
        C550890LcK c550890LcKLIZ = C550900LcL.LIZ(getContext());
        if (c550890LcKLIZ != null) {
            c550890LcKLIZ.d = statusBarHeight;
        }
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() {
        FragmentActivity fragmentActivity;
        LifecycleOwner lifecycleOwnerLJJIJIIJIL = LJJIJIIJIL();
        if ((lifecycleOwnerLJJIJIIJIL instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) lifecycleOwnerLJJIJIIJIL) != null) {
            AbstractC21647719h2.w.getClass();
            C565630M0g.LIZ(fragmentActivity).ul1(getOwner(), new AObserverS236S0100000_2(fragmentActivity, 34));
            ((LargeScreenPageVM) this.h.getValue()).e.LIZLLL(getOwner(), new C867303Ki(new ALambdaS908S0100000_24(this, 48)));
        }
    }
}
