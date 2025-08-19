package com.ss.android.ugc.aweme.ml.video.channel.component;

import X.C1B6Z;
import X.InterfaceC2203521B5v;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleOwnerKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class TabGuideComponent extends C1B6Z {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabGuideComponent(InterfaceC2203521B5v context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.C1B6Z
    public final void LJIJJLI(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        LifecycleOwnerKt.getLifecycleScope(LJI()).launchWhenResumed(new TabGuideComponent$onViewCreated$1(view, null));
    }
}
