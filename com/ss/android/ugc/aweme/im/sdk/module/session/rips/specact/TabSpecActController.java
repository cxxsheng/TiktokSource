package com.ss.android.ugc.aweme.im.sdk.module.session.rips.specact;

import X.C1867360yaJ;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.specact.legacy.SpecActServiceImpl;
import com.ss.android.ugc.aweme.specact.mesentra.PullExtendLayout;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class TabSpecActController extends C1867360yaJ {
    @Override // X.C1867360yaJ, X.C1866680yZD, X.InterfaceC1866130yYK
    public final boolean LIZJ(View fragmentRootView, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(fragmentRootView, "fragmentRootView");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        boolean zLIZJ = super.LIZJ(fragmentRootView, lifecycleOwner);
        PullExtendLayout pullExtendLayout = this.a;
        if (pullExtendLayout != null) {
            SpecActServiceImpl.LJIILJJIL().LJ(pullExtendLayout);
            pullExtendLayout.setHideGuideBubbleView(new ALambdaS867S0100000_36(this, 641));
        }
        return zLIZJ;
    }
}
