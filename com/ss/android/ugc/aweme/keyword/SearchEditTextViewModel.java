package com.ss.android.ugc.aweme.keyword;

import androidx.lifecycle.ViewModel;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

/* loaded from: classes15.dex */
public final class SearchEditTextViewModel extends ViewModel {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(385));

    public final NextLiveData<String> Yk1() {
        return (NextLiveData) this.a.getValue();
    }
}
