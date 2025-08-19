package rx.internal.util;

import X.C1H3D;
import X.C1H4I;
import X.C1H6P;
import X.C1H7D;
import X.C1H7H;
import X.C1H7I;
import X.C1H7N;
import X.C2215181Bg9;
import X.C2356691H6y;
import X.InterfaceC1358280lLD;
import X.InterfaceC2214731BfQ;
import X.InterfaceC2347871Gog;
import X.InterfaceC2356021H4j;
import java.util.List;
import java.util.concurrent.TimeUnit;
import rx.Notification;
import rx.Observable;
import rx.Scheduler;
import rx.exceptions.OnErrorNotImplementedException;
import rx.functions.Func0;
import rx.internal.util.InternalObservableUtils;
import rx.internal.util.UtilityFunctions;

/* loaded from: classes48.dex */
public enum InternalObservableUtils {
    ;

    public static final C1H7I LONG_COUNTER = new InterfaceC1358280lLD<Long, Object, Long>() { // from class: X.1H7I
        @Override // X.InterfaceC1358280lLD
        public final Long call(Long l, Object obj) {
            return Long.valueOf(l.longValue() + 1);
        }
    };
    public static final C1H7N OBJECT_EQUALS = new InterfaceC1358280lLD<Object, Object, Boolean>() { // from class: X.1H7N
        @Override // X.InterfaceC1358280lLD
        public final Boolean call(Object obj, Object obj2) {
            boolean z;
            if (obj == obj2 || (obj != null && obj.equals(obj2))) {
                z = true;
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    };
    public static final C1H6P TO_ARRAY = new InterfaceC2214731BfQ<List<? extends Observable<?>>, Observable<?>[]>() { // from class: X.1H6P
        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object[], rx.Observable<?>[]] */
        @Override // X.InterfaceC2214731BfQ
        public final Observable<?>[] call(List<? extends Observable<?>> list) {
            List<? extends Observable<?>> list2 = list;
            return list2.toArray(new Observable[list2.size()]);
        }
    };
    public static final C2215181Bg9 RETURNS_VOID = new InterfaceC2214731BfQ<Object, Void>() { // from class: X.1Bg9
        @Override // X.InterfaceC2214731BfQ
        public final /* bridge */ /* synthetic */ Void call(Object obj) {
            return null;
        }
    };
    public static final C1H7H COUNTER = new InterfaceC1358280lLD<Integer, Object, Integer>() { // from class: X.1H7H
        @Override // X.InterfaceC1358280lLD
        public final Integer call(Integer num, Object obj) {
            return Integer.valueOf(num.intValue() + 1);
        }
    };
    public static final C2356691H6y ERROR_EXTRACTOR = new InterfaceC2214731BfQ<Notification<?>, Throwable>() { // from class: X.1H6y
        @Override // X.InterfaceC2214731BfQ
        public final Throwable call(Notification<?> notification) {
            return notification.LIZIZ;
        }
    };
    public static final C1H4I<Throwable> ERROR_NOT_IMPLEMENTED = new C1H4I<Throwable>() { // from class: X.1H4N
        @Override // X.C1H4I
        public final void call(Throwable th) {
            throw new OnErrorNotImplementedException(th);
        }
    };
    public static final InterfaceC2356021H4j<Boolean, Object> IS_EMPTY = new C1H3D(UtilityFunctions.AlwaysTrue.INSTANCE, true);

    /* loaded from: classes43.dex */
    public static final class IsInstanceOfFunc1 implements InterfaceC2214731BfQ<Object, Boolean> {
        public final Class<?> a;

        public IsInstanceOfFunc1(Class<?> cls) {
            this.a = cls;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // X.InterfaceC2214731BfQ
        public Boolean call(Object obj) {
            return Boolean.valueOf(this.a.isInstance(obj));
        }
    }

    public static <T, R> InterfaceC1358280lLD<R, T, R> createCollectorCaller(final InterfaceC2347871Gog<R, ? super T> interfaceC2347871Gog) {
        return new InterfaceC1358280lLD<R, T, R>(interfaceC2347871Gog) { // from class: X.1H6h
            public final InterfaceC2347871Gog<R, ? super T> a;

            {
                this.a = interfaceC2347871Gog;
            }

            @Override // X.InterfaceC1358280lLD
            public final R call(R r, T t2) {
                this.a.getClass();
                return r;
            }
        };
    }

    public static InterfaceC2214731BfQ<Observable<? extends Notification<?>>, Observable<?>> createRepeatDematerializer(final InterfaceC2214731BfQ<? super Observable<? extends Void>, ? extends Observable<?>> interfaceC2214731BfQ) {
        return new InterfaceC2214731BfQ<Observable<? extends Notification<?>>, Observable<?>>(interfaceC2214731BfQ) { // from class: X.1H5z
            public final InterfaceC2214731BfQ<? super Observable<? extends Void>, ? extends Observable<?>> a;

            {
                this.a = interfaceC2214731BfQ;
            }

            @Override // X.InterfaceC2214731BfQ
            public final Observable<?> call(Observable<? extends Notification<?>> observable) {
                return this.a.call(observable.map(InternalObservableUtils.RETURNS_VOID));
            }
        };
    }

    public static <T> Func0<C1H7D<T>> createReplaySupplier(final Observable<T> observable) {
        return new Func0<C1H7D<T>>(observable) { // from class: X.1H6G
            public final Observable<T> a;

            @Override // rx.functions.Func0, java.util.concurrent.Callable
            public final Object call() {
                return this.a.replay();
            }

            {
                this.a = observable;
            }
        };
    }

    public static InterfaceC2214731BfQ<Observable<? extends Notification<?>>, Observable<?>> createRetryDematerializer(final InterfaceC2214731BfQ<? super Observable<? extends Throwable>, ? extends Observable<?>> interfaceC2214731BfQ) {
        return new InterfaceC2214731BfQ<Observable<? extends Notification<?>>, Observable<?>>(interfaceC2214731BfQ) { // from class: X.1H60
            public final InterfaceC2214731BfQ<? super Observable<? extends Throwable>, ? extends Observable<?>> a;

            {
                this.a = interfaceC2214731BfQ;
            }

            @Override // X.InterfaceC2214731BfQ
            public final Observable<?> call(Observable<? extends Notification<?>> observable) {
                return this.a.call(observable.map(InternalObservableUtils.ERROR_EXTRACTOR));
            }
        };
    }

    public static InterfaceC2214731BfQ<Object, Boolean> equalsWith(final Object obj) {
        return new InterfaceC2214731BfQ<Object, Boolean>(obj) { // from class: X.1Bg8
            public final Object a;

            {
                this.a = obj;
            }

            @Override // X.InterfaceC2214731BfQ
            public final Boolean call(Object obj2) {
                boolean z;
                Object obj3 = this.a;
                if (obj2 == obj3 || (obj2 != null && obj2.equals(obj3))) {
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        };
    }

    public static InterfaceC2214731BfQ<Object, Boolean> isInstanceOf(Class<?> cls) {
        return new IsInstanceOfFunc1(cls);
    }

    public static <T, R> InterfaceC2214731BfQ<Observable<T>, Observable<R>> createReplaySelectorAndObserveOn(final InterfaceC2214731BfQ<? super Observable<T>, ? extends Observable<R>> interfaceC2214731BfQ, final Scheduler scheduler) {
        return new InterfaceC2214731BfQ<Observable<T>, Observable<R>>(interfaceC2214731BfQ, scheduler) { // from class: X.1H5x
            public final InterfaceC2214731BfQ<? super Observable<T>, ? extends Observable<R>> a;
            public final Scheduler b;

            @Override // X.InterfaceC2214731BfQ
            public final Object call(Object obj) {
                return this.a.call(obj).observeOn(this.b);
            }

            {
                this.a = interfaceC2214731BfQ;
                this.b = scheduler;
            }
        };
    }

    public static <T> Func0<C1H7D<T>> createReplaySupplier(final Observable<T> observable, final int i) {
        return new Func0<C1H7D<T>>(observable, i) { // from class: X.1H6M
            public final Observable<T> a;
            public final int b;

            @Override // rx.functions.Func0, java.util.concurrent.Callable
            public final Object call() {
                return this.a.replay(this.b);
            }

            {
                this.a = observable;
                this.b = i;
            }
        };
    }

    public static <T> Func0<C1H7D<T>> createReplaySupplier(final Observable<T> observable, final long j, final TimeUnit timeUnit, final Scheduler scheduler) {
        return new Func0<C1H7D<T>>(j, timeUnit, observable, scheduler) { // from class: X.1H62
            public final TimeUnit a;
            public final Observable<T> b;
            public final long c;
            public final Scheduler d;

            @Override // rx.functions.Func0, java.util.concurrent.Callable
            public final Object call() {
                return this.b.replay(this.c, this.a, this.d);
            }

            {
                this.a = timeUnit;
                this.b = observable;
                this.c = j;
                this.d = scheduler;
            }
        };
    }

    public static <T> Func0<C1H7D<T>> createReplaySupplier(final Observable<T> observable, final int i, final long j, final TimeUnit timeUnit, final Scheduler scheduler) {
        return new Func0<C1H7D<T>>(observable, i, j, timeUnit, scheduler) { // from class: X.1H5l
            public final long a;
            public final TimeUnit b;
            public final Scheduler c;
            public final int d;
            public final Observable<T> e;

            @Override // rx.functions.Func0, java.util.concurrent.Callable
            public final Object call() {
                return this.e.replay(this.d, this.a, this.b, this.c);
            }

            {
                this.a = j;
                this.b = timeUnit;
                this.c = scheduler;
                this.d = i;
                this.e = observable;
            }
        };
    }
}
