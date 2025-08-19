package com.google.common.collect;

import X.C185E;
import X.C212698185l;
import X.C212699185m;
import com.amap.api.col.s.cj;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.math.IntMath;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes39.dex */
public abstract class Ordering<T> implements Comparator<T> {
    @Override // java.util.Comparator
    public abstract int compare(T t2, T t3);

    public static Ordering<Object> allEqual() {
        return AllEqualOrdering.INSTANCE;
    }

    public static Ordering<Object> arbitrary() {
        return C212699185m.LIZ;
    }

    public static <C extends Comparable> Ordering<C> natural() {
        return NaturalOrdering.INSTANCE;
    }

    public static Ordering<Object> usingToString() {
        return UsingToStringOrdering.INSTANCE;
    }

    public <S extends T> Ordering<Iterable<S>> lexicographical() {
        return new LexicographicalOrdering(this);
    }

    public <S extends T> Ordering<S> nullsFirst() {
        return new NullsFirstOrdering(this);
    }

    public <S extends T> Ordering<S> nullsLast() {
        return new NullsLastOrdering(this);
    }

    public <T2 extends T> Ordering<Map.Entry<T2, ?>> onKeys() {
        return (Ordering<Map.Entry<T2, ?>>) onResultOf(Maps.EntryFunction.KEY);
    }

    public <S extends T> Ordering<S> reverse() {
        return new ReverseOrdering(this);
    }

    public static <T> Ordering<T> compound(Iterable<? extends Comparator<? super T>> iterable) {
        return new CompoundOrdering(iterable);
    }

    public static <T> Ordering<T> explicit(List<T> list) {
        return new ExplicitOrdering(list);
    }

    public static <T> Ordering<T> from(Ordering<T> ordering) {
        Preconditions.checkNotNull(ordering);
        return ordering;
    }

    public <E extends T> ImmutableList<E> immutableSortedCopy(Iterable<E> iterable) {
        return ImmutableList.sortedCopyOf(this, iterable);
    }

    public <F> Ordering<F> onResultOf(Function<F, ? extends T> function) {
        return new ByFunctionOrdering(function, this);
    }

    public static <T> Ordering<T> from(Comparator<T> comparator) {
        if (comparator instanceof Ordering) {
            return (Ordering) comparator;
        }
        return new ComparatorOrdering(comparator);
    }

    public <U extends T> Ordering<U> compound(Comparator<? super U> comparator) {
        Preconditions.checkNotNull(comparator);
        return new CompoundOrdering(this, comparator);
    }

    public <E extends T> E max(Iterable<E> iterable) {
        return (E) max(iterable.iterator());
    }

    public <E extends T> E min(Iterable<E> iterable) {
        return (E) min(iterable.iterator());
    }

    public static class IncomparableValueException extends ClassCastException {
        public static final long serialVersionUID = 0;
        public final Object value;

        /* JADX WARN: Illegal instructions before constructor call */
        public IncomparableValueException(Object obj) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Cannot compare value: ");
            sb.append(obj);
            super(StringBuilderCache.release(sb));
            this.value = obj;
        }
    }

    public boolean isOrdered(Iterable<? extends T> iterable) {
        Iterator<? extends T> it = iterable.iterator();
        if (it.hasNext()) {
            T next = it.next();
            while (it.hasNext()) {
                T next2 = it.next();
                if (compare(next, next2) > 0) {
                    return false;
                }
                next = next2;
            }
            return true;
        }
        return true;
    }

    public boolean isStrictlyOrdered(Iterable<? extends T> iterable) {
        Iterator<? extends T> it = iterable.iterator();
        if (it.hasNext()) {
            T next = it.next();
            while (it.hasNext()) {
                T next2 = it.next();
                if (compare(next, next2) >= 0) {
                    return false;
                }
                next = next2;
            }
            return true;
        }
        return true;
    }

    public <E extends T> E max(Iterator<E> it) {
        E next = it.next();
        while (it.hasNext()) {
            next = (E) max(next, it.next());
        }
        return next;
    }

    public <E extends T> E min(Iterator<E> it) {
        E next = it.next();
        while (it.hasNext()) {
            next = (E) min(next, it.next());
        }
        return next;
    }

    public <E extends T> List<E> sortedCopy(Iterable<E> iterable) {
        Collection arrayList;
        if (iterable instanceof Collection) {
            arrayList = (Collection) iterable;
        } else {
            Iterator<E> it = iterable.iterator();
            arrayList = new ArrayList();
            Iterators.LIZ(arrayList, it);
        }
        Object[] array = arrayList.toArray();
        Arrays.sort(array, this);
        return Lists.newArrayList(Arrays.asList(array));
    }

    public int binarySearch(List<? extends T> list, T t2) {
        return Collections.binarySearch(list, t2, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <E extends T> E max(E e, E e2) {
        if (compare(e, e2) < 0) {
            return e2;
        }
        return e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <E extends T> E min(E e, E e2) {
        if (compare(e, e2) > 0) {
            return e2;
        }
        return e;
    }

    public static <T> Ordering<T> explicit(T t2, T... tArr) {
        return explicit(new Lists.OnePlusArrayList(t2, tArr));
    }

    public <E extends T> List<E> greatestOf(Iterable<E> iterable, int i) {
        return reverse().leastOf(iterable, i);
    }

    public <E extends T> List<E> greatestOf(Iterator<E> it, int i) {
        return reverse().leastOf(it, i);
    }

    public <E extends T> List<E> leastOf(Iterable<E> iterable, int i) {
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            if (collection.size() <= i * 2) {
                Object[] array = collection.toArray();
                Arrays.sort(array, this);
                if (array.length > i) {
                    array = Arrays.copyOf(array, i);
                }
                return Collections.unmodifiableList(Arrays.asList(array));
            }
        }
        return leastOf(iterable.iterator(), i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <E extends T> List<E> leastOf(Iterator<E> it, int i) {
        Preconditions.checkNotNull(it);
        C185E.LIZIZ(i, cj.k);
        if (i != 0 && it.hasNext()) {
            if (i >= 1073741823) {
                ArrayList arrayList = new ArrayList();
                Iterators.LIZ(arrayList, it);
                Collections.sort(arrayList, this);
                if (arrayList.size() > i) {
                    arrayList.subList(i, arrayList.size()).clear();
                }
                arrayList.trimToSize();
                return Collections.unmodifiableList(arrayList);
            }
            C212698185l c212698185l = new C212698185l(i, this);
            while (true) {
                int iMax = 0;
                if (!it.hasNext()) {
                    break;
                }
                E next = it.next();
                int i2 = c212698185l.LIZ;
                if (i2 != 0) {
                    int i3 = c212698185l.LIZLLL;
                    if (i3 == 0) {
                        c212698185l.LIZJ[0] = next;
                        c212698185l.LJ = next;
                        c212698185l.LIZLLL = 1;
                    } else if (i3 < i2) {
                        T[] tArr = c212698185l.LIZJ;
                        c212698185l.LIZLLL = i3 + 1;
                        tArr[i3] = next;
                        if (c212698185l.LIZIZ.compare(next, c212698185l.LJ) > 0) {
                            c212698185l.LJ = next;
                        }
                    } else if (c212698185l.LIZIZ.compare(next, c212698185l.LJ) < 0) {
                        T[] tArr2 = c212698185l.LIZJ;
                        int i4 = c212698185l.LIZLLL;
                        int i5 = i4 + 1;
                        c212698185l.LIZLLL = i5;
                        tArr2[i4] = next;
                        int i6 = c212698185l.LIZ * 2;
                        if (i5 == i6) {
                            int i7 = i6 - 1;
                            int iLIZIZ = IntMath.LIZIZ(i7, RoundingMode.CEILING) * 3;
                            int i8 = 0;
                            int i9 = 0;
                            while (true) {
                                if (iMax >= i7) {
                                    break;
                                }
                                int i10 = ((iMax + i7) + 1) >>> 1;
                                T[] tArr3 = c212698185l.LIZJ;
                                T t2 = tArr3[i10];
                                tArr3[i10] = tArr3[i7];
                                int i11 = iMax;
                                for (int i12 = iMax; i12 < i7; i12++) {
                                    if (c212698185l.LIZIZ.compare(c212698185l.LIZJ[i12], t2) < 0) {
                                        T[] tArr4 = c212698185l.LIZJ;
                                        T t3 = tArr4[i11];
                                        tArr4[i11] = tArr4[i12];
                                        tArr4[i12] = t3;
                                        i11++;
                                    }
                                }
                                T[] tArr5 = c212698185l.LIZJ;
                                tArr5[i7] = tArr5[i11];
                                tArr5[i11] = t2;
                                int i13 = c212698185l.LIZ;
                                if (i11 > i13) {
                                    i7 = i11 - 1;
                                } else {
                                    if (i11 >= i13) {
                                        break;
                                    }
                                    iMax = Math.max(i11, iMax + 1);
                                    i9 = i11;
                                }
                                i8++;
                                if (i8 >= iLIZIZ) {
                                    Arrays.sort(c212698185l.LIZJ, iMax, i7, c212698185l.LIZIZ);
                                    break;
                                }
                            }
                            c212698185l.LIZLLL = c212698185l.LIZ;
                            c212698185l.LJ = c212698185l.LIZJ[i9];
                            while (true) {
                                i9++;
                                if (i9 < c212698185l.LIZ) {
                                    if (c212698185l.LIZIZ.compare(c212698185l.LIZJ[i9], c212698185l.LJ) > 0) {
                                        c212698185l.LJ = c212698185l.LIZJ[i9];
                                    }
                                }
                            }
                        }
                    }
                }
            }
            Arrays.sort(c212698185l.LIZJ, 0, c212698185l.LIZLLL, c212698185l.LIZIZ);
            int i14 = c212698185l.LIZLLL;
            int i15 = c212698185l.LIZ;
            if (i14 > i15) {
                T[] tArr6 = c212698185l.LIZJ;
                Arrays.fill(tArr6, i15, tArr6.length, (Object) null);
                int i16 = c212698185l.LIZ;
                c212698185l.LIZLLL = i16;
                c212698185l.LJ = c212698185l.LIZJ[i16 - 1];
            }
            return Collections.unmodifiableList(Arrays.asList(Arrays.copyOf(c212698185l.LIZJ, c212698185l.LIZLLL)));
        }
        return Collections.emptyList();
    }

    public <E extends T> E max(E e, E e2, E e3, E... eArr) {
        E e4 = (E) max(max(e, e2), e3);
        for (E e5 : eArr) {
            e4 = (E) max(e4, e5);
        }
        return e4;
    }

    public <E extends T> E min(E e, E e2, E e3, E... eArr) {
        E e4 = (E) min(min(e, e2), e3);
        for (E e5 : eArr) {
            e4 = (E) min(e4, e5);
        }
        return e4;
    }
}
