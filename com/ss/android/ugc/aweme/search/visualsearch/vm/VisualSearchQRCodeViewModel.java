package com.ss.android.ugc.aweme.search.visualsearch.vm;

import androidx.lifecycle.ViewModel;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;

/* loaded from: classes16.dex */
public final class VisualSearchQRCodeViewModel extends ViewModel {
    public static final /* synthetic */ int b = 0;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(980));

    public final NextLiveData<Boolean> Yk1() {
        return (NextLiveData) this.a.getValue();
    }
}
