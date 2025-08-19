package com.ss.android.ugc.aweme.miniluna.repo;

import X.C102S;
import Y.ACallableS3S0200100_12;
import Y.AConsumerS99S0100000_12;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.dsp.common.utils.RxJavaExtensionKt;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class DailyMixLocalDataStore {
    public static Disposable LIZIZ;
    public static final DailyMixLocalDataStore LIZ = new DailyMixLocalDataStore();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(324));

    public final synchronized void LIZ(List<? extends IPlayable> originalData) {
        Intrinsics.checkNotNullParameter(originalData, "originalData");
        long jLIZIZ = C102S.LIZIZ() / 86400;
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(String.valueOf(jLIZIZ));
        Disposable disposable = LIZIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        Observable observableFromCallable = Observable.fromCallable(new ACallableS3S0200100_12(listMutableListOf, originalData, jLIZIZ, 1));
        Intrinsics.checkNotNullExpressionValue(observableFromCallable, "fromCallable(...)");
        LIZIZ = RxJavaExtensionKt.LJ(observableFromCallable).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12(listMutableListOf, (List<String>) 591), 67), new AConsumerS99S0100000_12((Function1) AFLambdaS365S0000000_12.get$arr$(526), 67));
    }
}
