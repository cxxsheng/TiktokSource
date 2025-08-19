package com.ss.android.ugc.aweme.helper.ambient;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

/* loaded from: classes20.dex */
public final class SearchTabStatusViewModel extends ViewModel {
    public TabInfo c;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(386));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(387));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(483));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(484));

    public final NextLiveData<Boolean> Yk1() {
        return (NextLiveData) this.d.getValue();
    }

    public final NextLiveData<TabInfo> Zk1() {
        return (NextLiveData) this.b.getValue();
    }
}
