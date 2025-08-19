package com.ss.android.ugc.aweme.search.model;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

/* loaded from: classes15.dex */
public final class GlobalDoodleViewModel extends ViewModel {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(529));

    public final NextLiveData<GlobalDoodleConfig> Yk1() {
        return (NextLiveData) this.a.getValue();
    }
}
