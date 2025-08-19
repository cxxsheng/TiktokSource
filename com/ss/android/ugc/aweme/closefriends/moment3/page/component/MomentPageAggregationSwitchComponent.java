package com.ss.android.ugc.aweme.closefriends.moment3.page.component;

import X.AbstractC1403370mVw;
import X.C03L7;
import X.C1405340mZ7;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentPageAggregationSwitchComponent extends AbstractC1403370mVw {
    @Override // X.AbstractC1403370mVw, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onCreate(Bundle bundle) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentPageAggregationSwitchComponent(C1405340mZ7 mExtHelper) {
        super(mExtHelper);
        Intrinsics.checkNotNullParameter(mExtHelper, "mExtHelper");
    }

    @Override // X.AbstractC1403370mVw
    public final void LLI(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        LJIILIIL().ds().observe(lifecycleOwner, new C03L7(new ALambdaS913S0100000_29(this, 224)));
        LJJLI().LIZLLL().observe(lifecycleOwner(), new C03L7(new ALambdaS913S0100000_29(this, 225)));
    }

    @Override // X.AbstractC1403370mVw, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
    }
}
