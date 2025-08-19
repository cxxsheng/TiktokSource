package com.ss.android.ugc.aweme.base.vm;

import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import java.util.LinkedHashSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

/* loaded from: classes15.dex */
public final class SearchActivityListenViewChangeVm extends QViewModel {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(36));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(35));

    public final QLiveData<LinkedHashSet<String>> Yk1() {
        return (QLiveData) this.b.getValue();
    }
}
