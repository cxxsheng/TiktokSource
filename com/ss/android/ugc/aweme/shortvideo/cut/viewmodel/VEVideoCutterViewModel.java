package com.ss.android.ugc.aweme.shortvideo.cut.viewmodel;

import X.C2181751AKc;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class VEVideoCutterViewModel extends ViewModel {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(942));

    public final void Yk1(C2181751AKc value) {
        Intrinsics.checkNotNullParameter(value, "value");
        ((LiveData) this.a.getValue()).setValue(value);
    }
}
