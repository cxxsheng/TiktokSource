package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component;

import X.C1B8J;
import android.os.Bundle;
import android.view.View;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.page.FirstFetchMode;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes6.dex */
public final class C2FirstFetchComponent extends C1B8J {
    public boolean b;

    @Override // X.C1B8J
    public final void LJJIIJ(boolean z) {
        if (LJIILIIL().getArguments().LIZ.LIZIZ.LIZ.LIZ == FirstFetchMode.ON_RESUMED && z && !this.b) {
            this.b = true;
            ((C2FeedComponent) LJIILIIL().N20(Reflection.getOrCreateKotlinClass(C2FeedComponent.class))).LJJIIJZLJL();
        }
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (LJIILIIL().getArguments().LIZ.LIZIZ.LIZ.LIZ == FirstFetchMode.ON_VIEW_CREATED) {
            ((C2FeedComponent) LJIILIIL().N20(Reflection.getOrCreateKotlinClass(C2FeedComponent.class))).LJJIIJZLJL();
        }
    }
}
