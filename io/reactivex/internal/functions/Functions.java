package io.reactivex.internal.functions;

import X.C1365170lWK;
import X.C1630040sPX;
import X.C1632070sSo;
import X.C1632080sSp;
import X.C1632110sSs;
import X.C1632120sSt;
import X.C1632140sSv;
import X.C1632180sSz;
import X.C925940a5t;
import X.C934070aJ0;
import X.CallableC1632130sSu;
import X.InterfaceC1632300sTB;
import X.RunnableC1281440jLH;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.exceptions.OnErrorNotImplementedException;
import io.reactivex.functions.Action;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Callable;

/* loaded from: classes27.dex */
public final class Functions {
    public static final C1632120sSt LIZ = new Function<Object, Object>() { // from class: X.0sSt
        @Override // io.reactivex.functions.Function
        public final Object apply(Object obj) {
            return obj;
        }

        public final String toString() {
            return "IdentityFunction";
        }
    };
    public static final RunnableC1281440jLH LIZIZ = new Runnable() { // from class: X.0jLH
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
        }

        public final String toString() {
            return "EmptyRunnable";
        }
    };
    public static final C934070aJ0 LIZJ = new Action() { // from class: X.0aJ0
        @Override // io.reactivex.functions.Action
        public final void run() {
        }

        public final String toString() {
            return "EmptyAction";
        }
    };
    public static final C925940a5t LIZLLL = new Consumer<Object>() { // from class: X.0a5t
        @Override // io.reactivex.functions.Consumer
        public final void accept(Object obj) {
        }

        public final String toString() {
            return "EmptyConsumer";
        }
    };
    public static final C1632070sSo LJ = new Consumer<Throwable>() { // from class: X.0sSo
        @Override // io.reactivex.functions.Consumer
        public final void accept(Throwable th) {
            RxJavaPlugins.LIZJ(th);
        }
    };
    public static final C1630040sPX LJFF = new Consumer<Throwable>() { // from class: X.0sPX
        @Override // io.reactivex.functions.Consumer
        public final void accept(Throwable th) {
            RxJavaPlugins.LIZJ(new OnErrorNotImplementedException(th));
        }
    };
    public static final C1632180sSz LJI = new InterfaceC1632300sTB() { // from class: X.0sSz
    };
    public static final C1632140sSv LJII = new Predicate<Object>() { // from class: X.0sSv
        @Override // io.reactivex.functions.Predicate
        public final boolean test(Object obj) {
            return true;
        }
    };
    public static final C1632110sSs LJIIIIZZ = new Predicate<Object>() { // from class: X.0sSs
        @Override // io.reactivex.functions.Predicate
        public final boolean test(Object obj) {
            return false;
        }
    };
    public static final CallableC1632130sSu LJIIIZ = new Callable<Object>() { // from class: X.0sSu
        @Override // java.util.concurrent.Callable
        public final Object call() {
            return null;
        }
    };
    public static final C1632080sSp LJIIJ = new Comparator<Object>() { // from class: X.0sSp
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ((Comparable) obj).compareTo(obj2);
        }
    };

    public static <T> Comparator<T> LIZ() {
        return NaturalComparator.INSTANCE;
    }

    public static <T> Callable<Set<T>> createHashSet() {
        return HashSetCallable.INSTANCE;
    }

    public static <T> Function<T, T> identity() {
        return LIZ;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes12.dex */
    public static final class HashSetCallable implements Callable<Set<Object>> {
        public static final /* synthetic */ HashSetCallable[] $VALUES;
        public static final HashSetCallable INSTANCE;

        static {
            HashSetCallable hashSetCallable = new HashSetCallable();
            INSTANCE = hashSetCallable;
            $VALUES = new HashSetCallable[]{hashSetCallable};
        }

        public static HashSetCallable[] values() {
            return (HashSetCallable[]) $VALUES.clone();
        }

        @Override // java.util.concurrent.Callable
        public Set<Object> call() {
            return new HashSet();
        }

        public static HashSetCallable valueOf(String str) {
            return (HashSetCallable) Enum.valueOf(HashSetCallable.class, str);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes21.dex */
    public static final class NaturalComparator implements Comparator<Object> {
        public static final /* synthetic */ NaturalComparator[] $VALUES;
        public static final NaturalComparator INSTANCE;

        static {
            NaturalComparator naturalComparator = new NaturalComparator();
            INSTANCE = naturalComparator;
            $VALUES = new NaturalComparator[]{naturalComparator};
        }

        public static NaturalComparator[] values() {
            return (NaturalComparator[]) $VALUES.clone();
        }

        public static NaturalComparator valueOf(String str) {
            return (NaturalComparator) Enum.valueOf(NaturalComparator.class, str);
        }

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            return ((Comparable) obj).compareTo(obj2);
        }
    }

    public Functions() {
        throw new IllegalStateException("No instances!");
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0lWK] */
    public static C1365170lWK LIZIZ(final BiFunction biFunction) {
        ObjectHelper.requireNonNull(biFunction, "f is null");
        return new Function<Object[], R>(biFunction) { // from class: X.0lWK
            public final BiFunction<? super T1, ? super T2, ? extends R> a;

            {
                this.a = biFunction;
            }

            @Override // io.reactivex.functions.Function
            public final Object apply(Object[] objArr) {
                Object[] objArr2 = objArr;
                if (objArr2.length == 2) {
                    return this.a.apply(objArr2[0], objArr2[1]);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Array of size 2 expected but got ");
                sb.append(objArr2.length);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
        };
    }
}
