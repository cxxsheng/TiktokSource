package com.bytedance.jedi.model.traceable;

import X.AbstractC359300Dw5;
import X.C1636730saK;
import X.InterfaceC350890DiW;
import X.InterfaceC350920DiZ;
import Y.AConsumerS95S0100000_7;
import com.jakewharton.rxrelay2.PublishRelay;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.Observable;
import io.reactivex.Observer;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class TraceableObservedImpl<K, V> implements InterfaceC350890DiW<Pair<? extends K, ? extends V>> {
    public final WeakReference<ITracePoint<Pair<K, V>>> LIZ;
    public final Lazy LIZIZ;

    @Override // X.InterfaceC350890DiW
    public final Observable<InterfaceC350920DiZ<Pair<K, V>>> LIZLLL() {
        Observable<InterfaceC350920DiZ<Pair<K, V>>> observableDoOnNext = ((Observable) this.LIZIZ.getValue()).doOnNext(new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(this, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE), 106));
        Intrinsics.checkNotNullExpressionValue(observableDoOnNext, "override fun observeTrac….get()!!)\n        }\n    }");
        return observableDoOnNext;
    }

    public TraceableObservedImpl(ITracePoint<Pair<K, V>> point) {
        Intrinsics.checkNotNullParameter(point, "point");
        this.LIZ = new WeakReference<>(point);
        this.LIZIZ = LazyKt__LazyJVMKt.lazy((TraceableObservedImpl$subject$2) new Function0<AbstractC359300Dw5<InterfaceC350920DiZ<Pair<? extends K, ? extends V>>>>() { // from class: com.bytedance.jedi.model.traceable.TraceableObservedImpl$subject$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                PublishRelay publishRelay = new PublishRelay();
                if (!(publishRelay instanceof C1636730saK)) {
                    return new AbstractC359300Dw5<T>(publishRelay) { // from class: X.0saK
                        public final AbstractC359300Dw5<T> a;
                        public boolean b;
                        public C1636740saL<T> c;

                        public final void LIZJ() {
                            C1636740saL<T> c1636740saL;
                            while (true) {
                                synchronized (this) {
                                    c1636740saL = this.c;
                                    if (c1636740saL == null) {
                                        this.b = false;
                                        return;
                                    }
                                    this.c = null;
                                }
                                AbstractC359300Dw5<T> abstractC359300Dw5 = this.a;
                                int i = c1636740saL.LIZ;
                                for (Object[] objArr = c1636740saL.LIZIZ; objArr != null; objArr = objArr[i]) {
                                    for (int i2 = 0; i2 < i; i2++) {
                                        Object[] objArr2 = objArr[i2];
                                        if (objArr2 == null) {
                                            break;
                                        }
                                        abstractC359300Dw5.accept(objArr2);
                                    }
                                }
                            }
                        }

                        {
                            this.a = publishRelay;
                        }

                        @Override // io.reactivex.Observable
                        public final void subscribeActual(Observer<? super T> observer) {
                            this.a.subscribe(observer);
                        }

                        @Override // X.AbstractC359300Dw5, io.reactivex.functions.Consumer
                        public final void accept(T t2) {
                            synchronized (this) {
                                if (this.b) {
                                    C1636740saL<T> c1636740saL = this.c;
                                    if (c1636740saL == null) {
                                        c1636740saL = new C1636740saL<>();
                                        this.c = c1636740saL;
                                    }
                                    int i = c1636740saL.LIZ;
                                    int i2 = c1636740saL.LIZLLL;
                                    if (i2 == i) {
                                        Object[] objArr = new Object[i + 1];
                                        c1636740saL.LIZJ[i] = objArr;
                                        c1636740saL.LIZJ = objArr;
                                        i2 = 0;
                                    }
                                    c1636740saL.LIZJ[i2] = t2;
                                    c1636740saL.LIZLLL = i2 + 1;
                                    return;
                                }
                                this.b = true;
                                this.a.accept(t2);
                                LIZJ();
                            }
                        }
                    };
                }
                return publishRelay;
            }
        });
    }

    @Override // X.InterfaceC350890DiW
    public final void LIZ(InterfaceC350920DiZ<Pair<K, V>> traceable) {
        Intrinsics.checkNotNullParameter(traceable, "traceable");
        ((AbstractC359300Dw5) this.LIZIZ.getValue()).accept(traceable);
    }
}
