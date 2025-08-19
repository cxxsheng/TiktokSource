package io.reactivex.internal.operators.observable;

import X.AbstractC359310Dw6;
import X.C1632780sTx;
import X.C1633220sUf;
import X.C19882812k3;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes27.dex */
public final class ObservableGroupBy<T, K, V> extends AbstractObservableWithUpstream<T, AbstractC359310Dw6<K, V>> {
    public final Function<? super T, ? extends K> a;
    public final Function<? super T, ? extends V> b;
    public final int c;
    public final boolean d;

    public static final class GroupByObserver<T, K, V> extends AtomicInteger implements Observer<T>, Disposable {
        public static final Object NULL_KEY = new Object();
        public static final long serialVersionUID = -3688291656102519502L;
        public final int bufferSize;
        public final boolean delayError;
        public final Observer<? super AbstractC359310Dw6<K, V>> downstream;
        public final Function<? super T, ? extends K> keySelector;
        public Disposable upstream;
        public final Function<? super T, ? extends V> valueSelector;
        public final AtomicBoolean cancelled = new AtomicBoolean();
        public final Map<Object, C1633220sUf<K, V>> groups = new ConcurrentHashMap();

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.cancelled.get();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (this.cancelled.compareAndSet(false, true) && decrementAndGet() == 0) {
                this.upstream.dispose();
            }
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            ArrayList arrayList = new ArrayList(this.groups.values());
            this.groups.clear();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((C1633220sUf) it.next()).b.onComplete();
            }
            this.downstream.onComplete();
        }

        @Override // io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            if (DisposableHelper.validate(this.upstream, disposable)) {
                this.upstream = disposable;
                this.downstream.onSubscribe(this);
            }
        }

        public void cancel(K k) {
            if (k == null) {
                k = (K) NULL_KEY;
            }
            this.groups.remove(k);
            if (decrementAndGet() == 0) {
                this.upstream.dispose();
            }
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            ArrayList arrayList = new ArrayList(this.groups.values());
            this.groups.clear();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((C1633220sUf) it.next()).b.onError(th);
            }
            this.downstream.onError(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(T t2) throws Throwable {
            Object obj;
            try {
                K kApply = this.keySelector.apply(t2);
                if (kApply != null) {
                    obj = kApply;
                } else {
                    obj = NULL_KEY;
                }
                C1633220sUf<K, V> c1633220sUf = this.groups.get(obj);
                if (c1633220sUf == null) {
                    if (this.cancelled.get()) {
                        return;
                    }
                    c1633220sUf = new C1633220sUf<>(kApply, new State(this.bufferSize, this, kApply, this.delayError));
                    this.groups.put(obj, c1633220sUf);
                    getAndIncrement();
                    this.downstream.onNext(c1633220sUf);
                }
                try {
                    V vApply = this.valueSelector.apply(t2);
                    ObjectHelper.requireNonNull(vApply, "The value supplied is null");
                    c1633220sUf.b.onNext(vApply);
                } catch (Throwable th) {
                    C19882812k3.LIZ(th);
                    this.upstream.dispose();
                    onError(th);
                }
            } catch (Throwable th2) {
                C19882812k3.LIZ(th2);
                this.upstream.dispose();
                onError(th2);
            }
        }

        public GroupByObserver(Observer<? super AbstractC359310Dw6<K, V>> observer, Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2, int i, boolean z) {
            this.downstream = observer;
            this.keySelector = function;
            this.valueSelector = function2;
            this.bufferSize = i;
            this.delayError = z;
            lazySet(1);
        }
    }

    public static final class State<T, K> extends AtomicInteger implements Disposable, ObservableSource<T> {
        public static final long serialVersionUID = -3852313036005250360L;
        public final boolean delayError;
        public volatile boolean done;
        public Throwable error;
        public final K key;
        public final GroupByObserver<?, K, T> parent;
        public final C1632780sTx<T> queue;
        public final AtomicBoolean cancelled = new AtomicBoolean();
        public final AtomicBoolean once = new AtomicBoolean();
        public final AtomicReference<Observer<? super T>> actual = new AtomicReference<>();

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.cancelled.get();
        }

        public void onComplete() {
            this.done = true;
            drain();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (this.cancelled.compareAndSet(false, true) && getAndIncrement() == 0) {
                this.actual.lazySet(null);
                this.parent.cancel(this.key);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
        
            if (checkTerminated(r0, r1, r4, r5) == false) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0025, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0026, code lost:
        
            if (r1 != false) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0028, code lost:
        
            r4.onNext(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x002c, code lost:
        
            r1 = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x002e, code lost:
        
            r3 = addAndGet(-r3);
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0033, code lost:
        
            if (r3 != 0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0035, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0036, code lost:
        
            if (r4 != null) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:6:0x0014, code lost:
        
            if (r4 != null) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
        
            r0 = r7.done;
            r2 = r6.poll();
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x001c, code lost:
        
            if (r2 != null) goto L15;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x001e, code lost:
        
            r1 = true;
         */
        /* JADX WARN: Path cross not found for [B:24:?, B:16:0x002e], limit reached: 25 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0036 -> B:7:0x0016). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void drain() {
            /*
                r7 = this;
                int r0 = r7.getAndIncrement()
                if (r0 == 0) goto L7
                return
            L7:
                X.0sTx<T> r6 = r7.queue
                boolean r5 = r7.delayError
                java.util.concurrent.atomic.AtomicReference<io.reactivex.Observer<? super T>> r0 = r7.actual
                java.lang.Object r4 = r0.get()
                io.reactivex.Observer r4 = (io.reactivex.Observer) r4
                r3 = 1
            L14:
                if (r4 == 0) goto L2e
            L16:
                boolean r0 = r7.done
                java.lang.Object r2 = r6.poll()
                if (r2 != 0) goto L2c
                r1 = 1
            L1f:
                boolean r0 = r7.checkTerminated(r0, r1, r4, r5)
                if (r0 == 0) goto L26
                return
            L26:
                if (r1 != 0) goto L2e
                r4.onNext(r2)
                goto L16
            L2c:
                r1 = 0
                goto L1f
            L2e:
                int r0 = -r3
                int r3 = r7.addAndGet(r0)
                if (r3 != 0) goto L36
                return
            L36:
                if (r4 != 0) goto L16
                java.util.concurrent.atomic.AtomicReference<io.reactivex.Observer<? super T>> r0 = r7.actual
                java.lang.Object r4 = r0.get()
                io.reactivex.Observer r4 = (io.reactivex.Observer) r4
                goto L14
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableGroupBy.State.drain():void");
        }

        public void onError(Throwable th) {
            this.error = th;
            this.done = true;
            drain();
        }

        public void onNext(T t2) {
            this.queue.offer(t2);
            drain();
        }

        @Override // io.reactivex.ObservableSource
        public void subscribe(Observer<? super T> observer) {
            if (this.once.compareAndSet(false, true)) {
                observer.onSubscribe(this);
                this.actual.lazySet(observer);
                if (this.cancelled.get()) {
                    this.actual.lazySet(null);
                    return;
                } else {
                    drain();
                    return;
                }
            }
            EmptyDisposable.error(new IllegalStateException("Only one Observer allowed!"), observer);
        }

        public State(int i, GroupByObserver<?, K, T> groupByObserver, K k, boolean z) {
            this.queue = new C1632780sTx<>(i);
            this.parent = groupByObserver;
            this.key = k;
            this.delayError = z;
        }

        public boolean checkTerminated(boolean z, boolean z2, Observer<? super T> observer, boolean z3) {
            if (this.cancelled.get()) {
                this.queue.clear();
                this.parent.cancel(this.key);
                this.actual.lazySet(null);
                return true;
            }
            if (z) {
                if (z3) {
                    if (z2) {
                        Throwable th = this.error;
                        this.actual.lazySet(null);
                        if (th != null) {
                            observer.onError(th);
                            return true;
                        }
                        observer.onComplete();
                        return true;
                    }
                    return false;
                }
                Throwable th2 = this.error;
                if (th2 != null) {
                    this.queue.clear();
                    this.actual.lazySet(null);
                    observer.onError(th2);
                    return true;
                }
                if (z2) {
                    this.actual.lazySet(null);
                    observer.onComplete();
                    return true;
                }
                return false;
            }
            return false;
        }
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super AbstractC359310Dw6<K, V>> observer) {
        this.source.subscribe(new GroupByObserver(observer, this.a, this.b, this.c, this.d));
    }

    public ObservableGroupBy(ObservableSource<T> observableSource, Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2, int i, boolean z) {
        super(observableSource);
        this.a = function;
        this.b = function2;
        this.c = i;
        this.d = z;
    }
}
