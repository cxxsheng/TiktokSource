package com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business;

import X.C1B2O;
import X.C1B8J;
import Y.ACallableS400S0100000_13;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import bolts.Task;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public abstract class AbsHotStartRefreshComponent extends C1B8J {
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 72));

    public abstract String LJJIIJZLJL();

    public abstract void LJJIJ();

    public static boolean LJJIIZI() {
        String strCurrentShowTab;
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            strCurrentShowTab = topTabAbility.currentShowTab(true);
        } else {
            strCurrentShowTab = null;
        }
        return Intrinsics.areEqual(strCurrentShowTab, "homepage_square");
    }

    public final void LJJIJIIJI() {
        C1B2O c1b2o;
        Fragment fragment = LJIILIIL().getFragment();
        if ((fragment instanceof C1B2O) && (c1b2o = (C1B2O) fragment) != null) {
            c1b2o.nf(true);
        }
        Task.call(new ACallableS400S0100000_13(this, 3), Task.BACKGROUND_EXECUTOR);
    }

    @Override // X.C1B8J
    public void LJJIII(View view, Bundle bundle) {
        LifecycleCoroutineScope lifecycleScope;
        Intrinsics.checkNotNullParameter(view, "view");
        Fragment fragment = LJIILIIL().getFragment();
        if (fragment != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(fragment)) != null) {
            lifecycleScope.launchWhenResumed(new AbsHotStartRefreshComponent$onViewCreated$1(this, null));
        }
    }
}
