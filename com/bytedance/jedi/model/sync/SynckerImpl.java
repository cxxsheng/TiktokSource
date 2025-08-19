package com.bytedance.jedi.model.sync;

import X.C15F7;
import X.C15F9;
import X.C15FA;
import X.InterfaceC350890DiW;
import X.InterfaceC351220Dj3;
import Y.AConsumerS129S0100000_42;
import Y.AFunctionS474S0100000_42;
import com.bytedance.jedi.model.util.Schedulers;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class SynckerImpl<K, V, K1, V1> {
    public static final /* synthetic */ int LIZLLL = 0;
    public final InterfaceC351220Dj3<K, V> LIZ;
    public final InterfaceC351220Dj3<K1, V1> LIZIZ;
    public final C15F9<K, V, K1, V1> LIZJ;

    /* JADX WARN: Type inference failed for: r1v8, types: [X.15FA] */
    public final C15FA LIZ() {
        InterfaceC351220Dj3<K, V> interfaceC351220Dj3 = this.LIZ;
        Intrinsics.checkNotNull(interfaceC351220Dj3, "null cannot be cast to non-null type com.bytedance.jedi.model.traceable.ITraceableObserved<kotlin.Pair<K of com.bytedance.jedi.model.sync.SynckerImpl.sync$lambda$0, V of com.bytedance.jedi.model.sync.SynckerImpl.sync$lambda$0?>>");
        Observable observableLIZLLL = ((InterfaceC350890DiW) interfaceC351220Dj3).LIZLLL();
        Lazy lazy = Schedulers.LIZ;
        Scheduler defaultScheduler = (Scheduler) Schedulers.LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(defaultScheduler, "defaultScheduler");
        Observable observableObserveOn = observableLIZLLL.observeOn(defaultScheduler);
        final ALambdaS891S0100000_7 aLambdaS891S0100000_7 = new ALambdaS891S0100000_7(this, (SynckerImpl<Object, Object, Object, Object>) MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
        Disposable it = observableObserveOn.filter(new Predicate() { // from class: X.15FE
            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                Function1 tmp0 = aLambdaS891S0100000_7;
                Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
                return ((Boolean) tmp0.invoke(obj)).booleanValue();
            }
        }).flatMap(new AFunctionS474S0100000_42(new ALambdaS926S0100000_42(this, (SynckerImpl<Object, Object, Object, Object>) 116), 8)).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS891S0100000_7(this, (SynckerImpl<Object, Object, Object, Object>) MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID), 25), new AConsumerS129S0100000_42((Function1) SynckerImpl$sync$5.INSTANCE, 26));
        Intrinsics.checkNotNullExpressionValue(it, "it");
        return new ISyncReceipt(it) { // from class: X.15FA
            public final Disposable a;

            @Override // com.bytedance.jedi.model.sync.ISyncReceipt
            public final void release() {
                if (!this.a.isDisposed()) {
                    this.a.dispose();
                }
            }

            {
                Intrinsics.checkNotNullParameter(it, "disposable");
                this.a = it;
            }
        };
    }

    public static final class BatchSyncTransformer<V, K1, V1> implements ObservableTransformer<V, Pair<? extends K1, ? extends V1>> {
        public final InterfaceC351220Dj3<K1, V1> a;
        public final C15F9<?, V, K1, V1> b;

        @Override // io.reactivex.ObservableTransformer
        public final ObservableSource<Pair<K1, V1>> apply(Observable<V> upstream) {
            Intrinsics.checkNotNullParameter(upstream, "upstream");
            if (this.b instanceof C15F7) {
                Observable observableFlatMap = upstream.flatMapIterable(new AFunctionS474S0100000_42(new ALambdaS926S0100000_42((BatchSyncTransformer) this, 111), 9)).flatMap(new AFunctionS474S0100000_42(new ALambdaS926S0100000_42((BatchSyncTransformer) this, 112), 10));
                Intrinsics.checkNotNullExpressionValue(observableFlatMap, "V, K1, V1>(\n        priv…)\n            }\n        }");
                return observableFlatMap;
            }
            throw new RuntimeException();
        }

        public BatchSyncTransformer(InterfaceC351220Dj3<K1, V1> to, C15F9<?, V, K1, V1> mergeStrategy) {
            Intrinsics.checkNotNullParameter(to, "to");
            Intrinsics.checkNotNullParameter(mergeStrategy, "mergeStrategy");
            this.a = to;
            this.b = mergeStrategy;
        }
    }

    public static final class SyncTransformer<K, V, K1, V1> implements ObservableTransformer<Pair<? extends K, ? extends V>, Pair<? extends K1, ? extends V1>> {
        public final InterfaceC351220Dj3<K1, V1> a;
        public final C15F9<K, V, K1, V1> b;

        @Override // io.reactivex.ObservableTransformer
        public final ObservableSource<Pair<K1, V1>> apply(Observable<Pair<K, V>> upstream) {
            Intrinsics.checkNotNullParameter(upstream, "upstream");
            Observable<R> observableFlatMap = upstream.flatMap(new AFunctionS474S0100000_42(new ALambdaS926S0100000_42((SyncTransformer) this, 115), 12));
            final AFLambdaS377S0000000_19 aFLambdaS377S0000000_19 = AFLambdaS377S0000000_19.get$arr$(114);
            Observable observableFilter = observableFlatMap.filter(new Predicate() { // from class: X.15FF
                @Override // io.reactivex.functions.Predicate
                public final boolean test(Object obj) {
                    Function1 tmp0 = aFLambdaS377S0000000_19;
                    Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
                    return ((Boolean) tmp0.invoke(obj)).booleanValue();
                }
            });
            Intrinsics.checkNotNullExpressionValue(observableFilter, "K, V, K1, V1>(\n        p…cond != null }\n\n        }");
            return observableFilter;
        }

        public SyncTransformer(InterfaceC351220Dj3<K1, V1> to, C15F9<K, V, K1, V1> mergeStrategy) {
            Intrinsics.checkNotNullParameter(to, "to");
            Intrinsics.checkNotNullParameter(mergeStrategy, "mergeStrategy");
            this.a = to;
            this.b = mergeStrategy;
        }
    }

    public SynckerImpl(InterfaceC351220Dj3<K, V> from, InterfaceC351220Dj3<K1, V1> to, C15F9<K, V, K1, V1> strategy) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        this.LIZ = from;
        this.LIZIZ = to;
        this.LIZJ = strategy;
    }
}
