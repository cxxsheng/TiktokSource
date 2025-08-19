package io.reactivex.internal.operators.flowable;

import X.AbstractC1632210sT2;
import X.AbstractC1632900sU9;
import X.C1632400sTL;
import X.C1632780sTx;
import X.C1632890sU8;
import X.C19882812k3;
import X.InterfaceC1630820sQn;
import X.InterfaceC1631510sRu;
import io.reactivex.Flowable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.EmptyComponent;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

/* loaded from: classes27.dex */
public final class FlowableGroupBy<T, K, V> extends AbstractC1632210sT2<T, AbstractC1632900sU9<K, V>> {
    public final Function<? super T, ? extends K> c;
    public final Function<? super T, ? extends V> d;
    public final int e;
    public final boolean f;
    public final Function<? super Consumer<Object>, ? extends Map<K, Object>> g;

    public static final class GroupBySubscriber<T, K, V> extends BasicIntQueueSubscription<AbstractC1632900sU9<K, V>> implements InterfaceC1630820sQn<T> {
        public static final Object NULL_KEY = new Object();
        public static final long serialVersionUID = -3688291656102519502L;
        public final int bufferSize;
        public final boolean delayError;
        public boolean done;
        public final InterfaceC1631510sRu<? super AbstractC1632900sU9<K, V>> downstream;
        public Throwable error;
        public final Queue<C1632890sU8<K, V>> evictedGroups;
        public volatile boolean finished;
        public final Map<Object, C1632890sU8<K, V>> groups;
        public final Function<? super T, ? extends K> keySelector;
        public boolean outputFused;
        public final C1632780sTx<AbstractC1632900sU9<K, V>> queue;
        public Subscription upstream;
        public final Function<? super T, ? extends V> valueSelector;
        public final AtomicBoolean cancelled = new AtomicBoolean();
        public final AtomicLong requested = new AtomicLong();
        public final AtomicInteger groupCount = new AtomicInteger(1);

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, X.InterfaceC1630070sPa
        public void clear() {
            this.queue.clear();
        }

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, X.InterfaceC1630070sPa
        public boolean isEmpty() {
            return this.queue.isEmpty();
        }

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, X.InterfaceC1630070sPa
        public AbstractC1632900sU9<K, V> poll() {
            return this.queue.poll();
        }

        public final void LIZ() {
            if (this.evictedGroups != null) {
                int i = 0;
                while (true) {
                    C1632890sU8<K, V> c1632890sU8Poll = this.evictedGroups.poll();
                    if (c1632890sU8Poll == null) {
                        break;
                    }
                    c1632890sU8Poll.c.onComplete();
                    i++;
                }
                if (i != 0) {
                    this.groupCount.addAndGet(-i);
                }
            }
        }

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, org.reactivestreams.Subscription
        public void cancel() {
            if (this.cancelled.compareAndSet(false, true)) {
                LIZ();
                if (this.groupCount.decrementAndGet() == 0) {
                    this.upstream.cancel();
                }
            }
        }

        public void drain() {
            if (getAndIncrement() != 0) {
                return;
            }
            if (this.outputFused) {
                drainFused();
            } else {
                drainNormal();
            }
        }

        public void drainFused() {
            Throwable th;
            C1632780sTx<AbstractC1632900sU9<K, V>> c1632780sTx = this.queue;
            InterfaceC1631510sRu<? super AbstractC1632900sU9<K, V>> interfaceC1631510sRu = this.downstream;
            int iAddAndGet = 1;
            while (!this.cancelled.get()) {
                boolean z = this.finished;
                if (z && !this.delayError && (th = this.error) != null) {
                    c1632780sTx.clear();
                    interfaceC1631510sRu.onError(th);
                    return;
                }
                interfaceC1631510sRu.onNext(null);
                if (z) {
                    Throwable th2 = this.error;
                    if (th2 != null) {
                        interfaceC1631510sRu.onError(th2);
                        return;
                    } else {
                        interfaceC1631510sRu.onComplete();
                        return;
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
            c1632780sTx.clear();
        }

        @Override // X.InterfaceC1631510sRu
        public void onComplete() {
            if (!this.done) {
                Iterator<C1632890sU8<K, V>> it = this.groups.values().iterator();
                while (it.hasNext()) {
                    it.next().c.onComplete();
                }
                this.groups.clear();
                Queue<C1632890sU8<K, V>> queue = this.evictedGroups;
                if (queue != null) {
                    queue.clear();
                }
                this.done = true;
                this.finished = true;
                drain();
            }
        }

        public void drainNormal() {
            boolean z;
            C1632780sTx<AbstractC1632900sU9<K, V>> c1632780sTx = this.queue;
            InterfaceC1631510sRu<? super AbstractC1632900sU9<K, V>> interfaceC1631510sRu = this.downstream;
            int iAddAndGet = 1;
            do {
                long j = this.requested.get();
                long j2 = 0;
                while (true) {
                    if (j2 != j) {
                        boolean z2 = this.finished;
                        AbstractC1632900sU9<K, V> abstractC1632900sU9Poll = c1632780sTx.poll();
                        if (abstractC1632900sU9Poll == null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (checkTerminated(z2, z, interfaceC1631510sRu, c1632780sTx)) {
                            return;
                        }
                        if (z) {
                            break;
                        }
                        interfaceC1631510sRu.onNext(abstractC1632900sU9Poll);
                        j2++;
                    } else if (checkTerminated(this.finished, c1632780sTx.isEmpty(), interfaceC1631510sRu, c1632780sTx)) {
                        return;
                    }
                }
                if (j2 != 0) {
                    if (j != Long.MAX_VALUE) {
                        this.requested.addAndGet(-j2);
                    }
                    this.upstream.request(j2);
                }
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, org.reactivestreams.Subscription
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                C1632400sTL.LIZ(this.requested, j);
                drain();
            }
        }

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, X.InterfaceC1632100sSr
        public int requestFusion(int i) {
            if ((i & 2) != 0) {
                this.outputFused = true;
                return 2;
            }
            return 0;
        }

        @Override // X.InterfaceC1630820sQn, X.InterfaceC1631510sRu
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                this.downstream.onSubscribe(this);
                subscription.request(this.bufferSize);
            }
        }

        public void cancel(K k) {
            if (k == null) {
                k = (K) NULL_KEY;
            }
            this.groups.remove(k);
            if (this.groupCount.decrementAndGet() == 0) {
                this.upstream.cancel();
                if (getAndIncrement() == 0) {
                    this.queue.clear();
                }
            }
        }

        @Override // X.InterfaceC1631510sRu
        public void onError(Throwable th) {
            if (this.done) {
                RxJavaPlugins.LIZJ(th);
                return;
            }
            this.done = true;
            Iterator<C1632890sU8<K, V>> it = this.groups.values().iterator();
            while (it.hasNext()) {
                it.next().c.onError(th);
            }
            this.groups.clear();
            Queue<C1632890sU8<K, V>> queue = this.evictedGroups;
            if (queue != null) {
                queue.clear();
            }
            this.error = th;
            this.finished = true;
            drain();
        }

        @Override // X.InterfaceC1631510sRu
        public void onNext(T t2) throws Throwable {
            Object obj;
            boolean z;
            if (this.done) {
                return;
            }
            C1632780sTx<AbstractC1632900sU9<K, V>> c1632780sTx = this.queue;
            try {
                K kApply = this.keySelector.apply(t2);
                if (kApply != null) {
                    obj = kApply;
                } else {
                    obj = NULL_KEY;
                }
                C1632890sU8<K, V> c1632890sU8 = this.groups.get(obj);
                if (c1632890sU8 == null) {
                    if (this.cancelled.get()) {
                        return;
                    }
                    int i = this.bufferSize;
                    boolean z2 = this.delayError;
                    int i2 = C1632890sU8.d;
                    c1632890sU8 = new C1632890sU8<>(kApply, new State(i, this, kApply, z2));
                    this.groups.put(obj, c1632890sU8);
                    this.groupCount.getAndIncrement();
                    z = true;
                } else {
                    z = false;
                }
                try {
                    V vApply = this.valueSelector.apply(t2);
                    ObjectHelper.requireNonNull(vApply, "The valueSelector returned null");
                    c1632890sU8.c.onNext(vApply);
                    LIZ();
                    if (z) {
                        c1632780sTx.offer(c1632890sU8);
                        drain();
                    }
                } catch (Throwable th) {
                    C19882812k3.LIZ(th);
                    this.upstream.cancel();
                    onError(th);
                }
            } catch (Throwable th2) {
                C19882812k3.LIZ(th2);
                this.upstream.cancel();
                onError(th2);
            }
        }

        public boolean checkTerminated(boolean z, boolean z2, InterfaceC1631510sRu<?> interfaceC1631510sRu, C1632780sTx<?> c1632780sTx) {
            if (this.cancelled.get()) {
                c1632780sTx.clear();
                return true;
            }
            if (this.delayError) {
                if (z && z2) {
                    Throwable th = this.error;
                    if (th != null) {
                        interfaceC1631510sRu.onError(th);
                        return true;
                    }
                    interfaceC1631510sRu.onComplete();
                    return true;
                }
                return false;
            }
            if (z) {
                Throwable th2 = this.error;
                if (th2 != null) {
                    c1632780sTx.clear();
                    interfaceC1631510sRu.onError(th2);
                    return true;
                }
                if (z2) {
                    interfaceC1631510sRu.onComplete();
                    return true;
                }
                return false;
            }
            return false;
        }

        public GroupBySubscriber(InterfaceC1631510sRu<? super AbstractC1632900sU9<K, V>> interfaceC1631510sRu, Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2, int i, boolean z, Map<Object, C1632890sU8<K, V>> map, Queue<C1632890sU8<K, V>> queue) {
            this.downstream = interfaceC1631510sRu;
            this.keySelector = function;
            this.valueSelector = function2;
            this.bufferSize = i;
            this.delayError = z;
            this.groups = map;
            this.evictedGroups = queue;
            this.queue = new C1632780sTx<>(i);
        }
    }

    public static final class State<T, K> extends BasicIntQueueSubscription<T> implements Publisher<T> {
        public static final long serialVersionUID = -3852313036005250360L;
        public final boolean delayError;
        public volatile boolean done;
        public Throwable error;
        public final K key;
        public boolean outputFused;
        public final GroupBySubscriber<?, K, T> parent;
        public int produced;
        public final C1632780sTx<T> queue;
        public final AtomicLong requested = new AtomicLong();
        public final AtomicBoolean cancelled = new AtomicBoolean();
        public final AtomicReference<InterfaceC1631510sRu<? super T>> actual = new AtomicReference<>();
        public final AtomicBoolean once = new AtomicBoolean();

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, X.InterfaceC1630070sPa
        public void clear() {
            this.queue.clear();
        }

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, X.InterfaceC1630070sPa
        public boolean isEmpty() {
            return this.queue.isEmpty();
        }

        public void onComplete() {
            this.done = true;
            drain();
        }

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, org.reactivestreams.Subscription
        public void cancel() {
            if (this.cancelled.compareAndSet(false, true)) {
                this.parent.cancel(this.key);
            }
        }

        public void drain() {
            if (getAndIncrement() != 0) {
                return;
            }
            if (this.outputFused) {
                drainFused();
            } else {
                drainNormal();
            }
        }

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, X.InterfaceC1630070sPa
        public T poll() {
            T tPoll = this.queue.poll();
            if (tPoll != null) {
                this.produced++;
                return tPoll;
            }
            int i = this.produced;
            if (i != 0) {
                this.produced = 0;
                this.parent.upstream.request(i);
                return null;
            }
            return null;
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x001f, code lost:
        
            if (r5.delayError != false) goto L16;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0021, code lost:
        
            r0 = r5.error;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0023, code lost:
        
            if (r0 == null) goto L16;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0025, code lost:
        
            r4.clear();
            r3.onError(r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x002b, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x002c, code lost:
        
            r3.onNext(null);
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0030, code lost:
        
            if (r1 == false) goto L22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0032, code lost:
        
            r0 = r5.error;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0034, code lost:
        
            if (r0 == null) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0036, code lost:
        
            r3.onError(r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0039, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x003a, code lost:
        
            r2 = addAndGet(-r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x003f, code lost:
        
            if (r2 != 0) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0041, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0042, code lost:
        
            if (r3 != null) goto L4;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x004d, code lost:
        
            r3.onComplete();
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x0050, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:3:0x000b, code lost:
        
            if (r3 != null) goto L4;
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
        
            if (r5.cancelled.get() == false) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:6:0x0015, code lost:
        
            r4.clear();
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x0018, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
        
            r1 = r5.done;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
        
            if (r1 == false) goto L16;
         */
        /* JADX WARN: Path cross not found for [B:4:0x000d, B:22:0x003a], limit reached: 33 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0042 -> B:4:0x000d). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void drainFused() {
            /*
                r5 = this;
                X.0sTx<T> r4 = r5.queue
                java.util.concurrent.atomic.AtomicReference<X.0sRu<? super T>> r0 = r5.actual
                java.lang.Object r3 = r0.get()
                X.0sRu r3 = (X.InterfaceC1631510sRu) r3
                r2 = 1
            Lb:
                if (r3 == 0) goto L3a
            Ld:
                java.util.concurrent.atomic.AtomicBoolean r0 = r5.cancelled
                boolean r0 = r0.get()
                if (r0 == 0) goto L19
                r4.clear()
                return
            L19:
                boolean r1 = r5.done
                if (r1 == 0) goto L2c
                boolean r0 = r5.delayError
                if (r0 != 0) goto L2c
                java.lang.Throwable r0 = r5.error
                if (r0 == 0) goto L2c
                r4.clear()
                r3.onError(r0)
                return
            L2c:
                r0 = 0
                r3.onNext(r0)
                if (r1 == 0) goto L3a
                java.lang.Throwable r0 = r5.error
                if (r0 == 0) goto L4d
                r3.onError(r0)
                return
            L3a:
                int r0 = -r2
                int r2 = r5.addAndGet(r0)
                if (r2 != 0) goto L42
                return
            L42:
                if (r3 != 0) goto Ld
                java.util.concurrent.atomic.AtomicReference<X.0sRu<? super T>> r0 = r5.actual
                java.lang.Object r3 = r0.get()
                X.0sRu r3 = (X.InterfaceC1631510sRu) r3
                goto Lb
            L4d:
                r3.onComplete()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableGroupBy.State.drainFused():void");
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x002a, code lost:
        
            if (checkTerminated(r0, r1, r8, r6) == false) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x002c, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x002d, code lost:
        
            if (r1 != false) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
        
            r8.onNext(r4);
            r2 = r2 + 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0036, code lost:
        
            r1 = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0042, code lost:
        
            if (checkTerminated(r13.done, r7.isEmpty(), r8, r6) == false) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0044, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0047, code lost:
        
            if (r2 == 0) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0050, code lost:
        
            if (r11 == Long.MAX_VALUE) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0052, code lost:
        
            r13.requested.addAndGet(-r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0058, code lost:
        
            r13.parent.upstream.request(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x005f, code lost:
        
            r5 = addAndGet(-r5);
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0064, code lost:
        
            if (r5 != 0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0066, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x0067, code lost:
        
            if (r8 != null) goto L4;
         */
        /* JADX WARN: Code restructure failed: missing block: B:3:0x000d, code lost:
        
            if (r8 != null) goto L4;
         */
        /* JADX WARN: Code restructure failed: missing block: B:4:0x000f, code lost:
        
            r11 = r13.requested.get();
            r2 = 0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:6:0x001b, code lost:
        
            if (r2 == r11) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x001d, code lost:
        
            r0 = r13.done;
            r4 = r7.poll();
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0023, code lost:
        
            if (r4 != null) goto L15;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x0025, code lost:
        
            r1 = true;
         */
        /* JADX WARN: Path cross not found for [B:4:0x000f, B:25:0x005f], limit reached: 35 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0067 -> B:4:0x000f). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void drainNormal() {
            /*
                r13 = this;
                X.0sTx<T> r7 = r13.queue
                boolean r6 = r13.delayError
                java.util.concurrent.atomic.AtomicReference<X.0sRu<? super T>> r0 = r13.actual
                java.lang.Object r8 = r0.get()
                X.0sRu r8 = (X.InterfaceC1631510sRu) r8
                r5 = 1
            Ld:
                if (r8 == 0) goto L5f
            Lf:
                java.util.concurrent.atomic.AtomicLong r0 = r13.requested
                long r11 = r0.get()
                r9 = 0
                r2 = 0
            L19:
                int r0 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
                if (r0 == 0) goto L38
                boolean r0 = r13.done
                java.lang.Object r4 = r7.poll()
                if (r4 != 0) goto L36
                r1 = 1
            L26:
                boolean r0 = r13.checkTerminated(r0, r1, r8, r6)
                if (r0 == 0) goto L2d
                return
            L2d:
                if (r1 != 0) goto L45
                r8.onNext(r4)
                r0 = 1
                long r2 = r2 + r0
                goto L19
            L36:
                r1 = 0
                goto L26
            L38:
                boolean r1 = r13.done
                boolean r0 = r7.isEmpty()
                boolean r0 = r13.checkTerminated(r1, r0, r8, r6)
                if (r0 == 0) goto L45
                return
            L45:
                int r0 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
                if (r0 == 0) goto L5f
                r9 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                int r0 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
                if (r0 == 0) goto L58
                java.util.concurrent.atomic.AtomicLong r4 = r13.requested
                long r0 = -r2
                r4.addAndGet(r0)
            L58:
                io.reactivex.internal.operators.flowable.FlowableGroupBy$GroupBySubscriber<?, K, T> r0 = r13.parent
                org.reactivestreams.Subscription r0 = r0.upstream
                r0.request(r2)
            L5f:
                int r0 = -r5
                int r5 = r13.addAndGet(r0)
                if (r5 != 0) goto L67
                return
            L67:
                if (r8 != 0) goto Lf
                java.util.concurrent.atomic.AtomicReference<X.0sRu<? super T>> r0 = r13.actual
                java.lang.Object r8 = r0.get()
                X.0sRu r8 = (X.InterfaceC1631510sRu) r8
                goto Ld
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableGroupBy.State.drainNormal():void");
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

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, org.reactivestreams.Subscription
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                C1632400sTL.LIZ(this.requested, j);
                drain();
            }
        }

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, X.InterfaceC1632100sSr
        public int requestFusion(int i) {
            if ((i & 2) != 0) {
                this.outputFused = true;
                return 2;
            }
            return 0;
        }

        @Override // org.reactivestreams.Publisher
        public void subscribe(InterfaceC1631510sRu<? super T> interfaceC1631510sRu) {
            if (this.once.compareAndSet(false, true)) {
                interfaceC1631510sRu.onSubscribe(this);
                this.actual.lazySet(interfaceC1631510sRu);
                drain();
                return;
            }
            EmptySubscription.error(new IllegalStateException("Only one Subscriber allowed!"), interfaceC1631510sRu);
        }

        public State(int i, GroupBySubscriber<?, K, T> groupBySubscriber, K k, boolean z) {
            this.queue = new C1632780sTx<>(i);
            this.parent = groupBySubscriber;
            this.key = k;
            this.delayError = z;
        }

        public boolean checkTerminated(boolean z, boolean z2, InterfaceC1631510sRu<? super T> interfaceC1631510sRu, boolean z3) {
            if (this.cancelled.get()) {
                this.queue.clear();
                return true;
            }
            if (z) {
                if (z3) {
                    if (z2) {
                        Throwable th = this.error;
                        if (th != null) {
                            interfaceC1631510sRu.onError(th);
                            return true;
                        }
                        interfaceC1631510sRu.onComplete();
                        return true;
                    }
                    return false;
                }
                Throwable th2 = this.error;
                if (th2 != null) {
                    this.queue.clear();
                    interfaceC1631510sRu.onError(th2);
                    return true;
                }
                if (z2) {
                    interfaceC1631510sRu.onComplete();
                    return true;
                }
                return false;
            }
            return false;
        }
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0038: INVOKE (r2 I:X.0sRu), (r0 I:org.reactivestreams.Subscription) INTERFACE call: X.0sRu.onSubscribe(org.reactivestreams.Subscription):void A[MD:(org.reactivestreams.Subscription):void (m)] (LINE:17039416), block:B:10:0x0033 */
    @Override // io.reactivex.Flowable
    public final void LJJIJL(InterfaceC1631510sRu<? super AbstractC1632900sU9<K, V>> interfaceC1631510sRu) throws Throwable {
        InterfaceC1631510sRu interfaceC1631510sRuOnSubscribe;
        final ConcurrentLinkedQueue concurrentLinkedQueue;
        Map<K, Object> mapApply;
        try {
            if (this.g == null) {
                mapApply = new ConcurrentHashMap<>();
                concurrentLinkedQueue = null;
            } else {
                concurrentLinkedQueue = new ConcurrentLinkedQueue();
                mapApply = this.g.apply(new Consumer<C1632890sU8<K, V>>(concurrentLinkedQueue) { // from class: X.0sU7
                    public final Queue<C1632890sU8<K, V>> a;

                    {
                        this.a = concurrentLinkedQueue;
                    }

                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj) {
                        this.a.offer(obj);
                    }
                });
            }
            this.b.LJJIJIL(new GroupBySubscriber(interfaceC1631510sRu, this.c, this.d, this.e, this.f, mapApply, concurrentLinkedQueue));
        } catch (Exception e) {
            C19882812k3.LIZ(e);
            interfaceC1631510sRuOnSubscribe.onSubscribe(EmptyComponent.INSTANCE);
            interfaceC1631510sRuOnSubscribe.onError(e);
        }
    }

    public FlowableGroupBy(Flowable flowable, Function function, Function function2, int i) {
        super(flowable);
        this.c = function;
        this.d = function2;
        this.e = i;
        this.f = false;
        this.g = null;
    }
}
