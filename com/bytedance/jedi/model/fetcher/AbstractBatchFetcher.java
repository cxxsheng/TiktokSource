package com.bytedance.jedi.model.fetcher;

import X.InterfaceC350900DiX;
import Y.AConsumerS95S0100000_7;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public abstract class AbstractBatchFetcher<K, V, RESP> implements InterfaceC350900DiX<K, V, RESP> {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7((AbstractBatchFetcher) this, 1060));

    public abstract Observable<RESP> LIZ();

    @Override // X.InterfaceC350900DiX
    public final Observable<RESP> request() {
        Observable<RESP> observable = LIZ();
        Intrinsics.checkNotNullParameter(observable, "observable");
        Observable<RESP> observableDoOnNext = observable.doOnNext(new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(this, (InterfaceC350900DiX<Object, Object, Object>) MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR), 105));
        Intrinsics.checkNotNullExpressionValue(observableDoOnNext, "K, V, RESP> IBatchFetche….second))\n        }\n    }");
        return observableDoOnNext;
    }
}
