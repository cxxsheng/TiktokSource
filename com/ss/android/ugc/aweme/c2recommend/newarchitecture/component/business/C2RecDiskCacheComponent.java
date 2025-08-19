package com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business;

import X.C0ME3;
import X.C1229730hzs;
import X.C1B8J;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleOwnerKt;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes24.dex */
public final class C2RecDiskCacheComponent extends C1B8J {
    public boolean b = true;

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        LifecycleOwnerKt.getLifecycleScope(LJIILIIL().getFragment()).launchWhenCreated(new C2RecDiskCacheComponent$onViewCreated$1(this, null));
        C0ME3 c0me3LJIILIIL = LJIILIIL();
        c0me3LJIILIIL.WE0(Reflection.getOrCreateKotlinClass(C1229730hzs.class), c0me3LJIILIIL.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS913S0100000_29(this, 112));
    }
}
