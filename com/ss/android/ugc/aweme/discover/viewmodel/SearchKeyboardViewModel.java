package com.ss.android.ugc.aweme.discover.viewmodel;

import androidx.lifecycle.ViewModel;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;

/* loaded from: classes16.dex */
public final class SearchKeyboardViewModel extends ViewModel {
    public long a;
    public String b = "unknown";
    public String c = "unknown";
    public final NextLiveData<Integer> d = new NextLiveData<>();
    public final NextLiveData<Integer> e = new NextLiveData<>();
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(742));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(740));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(741));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(739));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(421));

    public final NextLiveData<Boolean> Yk1() {
        return (NextLiveData) this.h.getValue();
    }
}
