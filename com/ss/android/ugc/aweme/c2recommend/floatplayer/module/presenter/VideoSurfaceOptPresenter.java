package com.ss.android.ugc.aweme.c2recommend.floatplayer.module.presenter;

import X.AbstractC2204171B8i;
import X.C0MFC;
import X.C1167904ao;
import X.C569170MDw;
import android.view.View;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class VideoSurfaceOptPresenter extends AbstractC2204171B8i {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 111));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 112));

    @Override // X.AbstractC2204171B8i
    public final void onCardViewCreated(View itemView) {
        NextLiveData<C0MFC> nextLiveData;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        C569170MDw c569170MDw = (C569170MDw) this.a.getValue();
        if (c569170MDw != null && (nextLiveData = c569170MDw.a) != null) {
            nextLiveData.observe(getPageContext().getFragment().getViewLifecycleOwner(), new C1167904ao(new ALambdaS917S0100000_33(this, 169)));
        }
    }
}
