package com.ss.android.ugc.aweme.discover.model;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PopWindowViewModel extends ViewModel {
    public final Lazy popWindowStatus$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS300S0000000_4.get$arr$(268));

    public final NextLiveData<Boolean> Yk1() {
        return (NextLiveData) this.popWindowStatus$delegate.getValue();
    }

    public final void Zk1(boolean z) {
        if (!Intrinsics.areEqual(Yk1().getValue(), Boolean.valueOf(z))) {
            Yk1().setValue(Boolean.valueOf(z));
        }
    }
}
