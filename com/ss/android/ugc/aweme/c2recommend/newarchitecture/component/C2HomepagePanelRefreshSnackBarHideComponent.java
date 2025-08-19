package com.ss.android.ugc.aweme.c2recommend.newarchitecture.component;

import X.C0MEN;
import X.C1168004ap;
import X.C1B8J;
import X.C855740Xar;
import android.os.Bundle;
import android.view.View;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class C2HomepagePanelRefreshSnackBarHideComponent extends C1B8J {
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 273));

    @Override // X.C1B8J
    public final void setUserVisibleHint(boolean z) {
        if (!z) {
            C855740Xar.LIZ.getClass();
            C855740Xar.LJFF();
        }
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        NextLiveData<Boolean> nextLiveData;
        NextLiveData<Boolean> nextLiveData2;
        Intrinsics.checkNotNullParameter(view, "view");
        C0MEN c0men = (C0MEN) this.b.getValue();
        if (c0men != null && (nextLiveData2 = c0men.d) != null) {
            nextLiveData2.observe(LJIILIIL().getFragment().getViewLifecycleOwner(), new C1168004ap(new ALambdaS930S0100000_46(this, 135)));
        }
        C0MEN c0men2 = (C0MEN) this.b.getValue();
        if (c0men2 != null && (nextLiveData = c0men2.c) != null) {
            nextLiveData.observe(LJIILIIL().getFragment().getViewLifecycleOwner(), new C1168004ap(new ALambdaS930S0100000_46(this, 136)));
        }
    }
}
