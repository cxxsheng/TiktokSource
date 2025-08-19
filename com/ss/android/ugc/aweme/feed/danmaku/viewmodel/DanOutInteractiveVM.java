package com.ss.android.ugc.aweme.feed.danmaku.viewmodel;

import X.InterfaceC2038207rt;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

/* loaded from: classes45.dex */
public final class DanOutInteractiveVM extends ViewModel implements InterfaceC2038207rt {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(346));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(347));

    public final QLiveData<Integer> Yk1() {
        return (QLiveData) this.b.getValue();
    }

    @Override // X.InterfaceC2038207rt
    public final QLiveData<Boolean> pi1() {
        return (QLiveData) this.a.getValue();
    }
}
