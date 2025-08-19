package com.ss.android.ugc.aweme.helper.ambient;

import X.C1177870geE;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchBackgroundScrollViewModel extends ViewModel {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(384));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(385));

    public final void Yk1(C1177870geE scrollStatus) {
        Intrinsics.checkNotNullParameter(scrollStatus, "scrollStatus");
        if (!Intrinsics.areEqual(((LiveData) this.b.getValue()).getValue(), scrollStatus)) {
            ((LiveData) this.b.getValue()).setValue(scrollStatus);
        }
    }
}
