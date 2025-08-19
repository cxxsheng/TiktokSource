package com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business;

import X.C1B63;
import X.C1B8J;
import Y.ASListenerS6S0100000_13;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2AcViewModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShowGuideComponent extends C1B8J {
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 149));

    @Override // X.C1B8J
    public final void LJJ() {
        QLiveData<Boolean> qLiveData;
        C2AcViewModel c2AcViewModel = (C2AcViewModel) this.b.getValue();
        if (c2AcViewModel != null && (qLiveData = c2AcViewModel.g) != null) {
            qLiveData.setValue(Boolean.FALSE);
        }
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(view, "view");
        C1B63 c1b63 = LJIILIIL().getViewContext().LIZ;
        if (c1b63 != null && (recyclerView = c1b63.getRecyclerView()) != null) {
            recyclerView.addOnScrollListener(new ASListenerS6S0100000_13(this, 1));
        }
    }
}
