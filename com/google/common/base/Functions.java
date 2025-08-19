package com.google.common.base;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes39.dex */
public final class Functions {

    /* loaded from: classes22.dex */
    public enum IdentityFunction implements Function<Object, Object> {
        INSTANCE;

        @Override // com.google.common.base.Function
        public Object apply(Object obj) {
            return obj;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Functions.identity()";
        }
    }

    public static <E> Function<E, E> identity() {
        return IdentityFunction.INSTANCE;
    }

    public static Function<Object, String> toStringFunction() {
        return ToStringFunction.INSTANCE;
    }

    public static class FunctionForMapNoDefault<K, V> implements Function<K, V>, Serializable {
        public static final long serialVersionUID = 0;
        public final Map<K, V> map;

        public int hashCode() {
            return this.map.hashCode();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Functions.forMap(");
            sb.append(this.map);
            sb.append(")");
            return StringBuilderCache.release(sb);
        }

        public FunctionForMapNoDefault(Map<K, V> map) {
            Preconditions.checkNotNull(map);
            this.map = map;
        }

        @Override // com.google.common.base.Function
        public V apply(K k) {
            boolean z;
            V v = this.map.get(k);
            if (v == null && !this.map.containsKey(k)) {
                z = false;
            } else {
                z = true;
            }
            Preconditions.checkArgument(z, "Key '%s' not present in map", k);
            return v;
        }

        @Override // com.google.common.base.Function
        public boolean equals(Object obj) {
            if (obj instanceof FunctionForMapNoDefault) {
                return this.map.equals(((FunctionForMapNoDefault) obj).map);
            }
            return false;
        }
    }

    public static class PredicateFunction<T> implements Function<T, Boolean>, Serializable {
        public static final long serialVersionUID = 0;
        public final Predicate<T> predicate;

        public int hashCode() {
            return this.predicate.hashCode();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Functions.forPredicate(");
            sb.append(this.predicate);
            sb.append(")");
            return StringBuilderCache.release(sb);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.base.Function
        public /* bridge */ /* synthetic */ Boolean apply(Object obj) {
            return apply((PredicateFunction<T>) obj);
        }

        public PredicateFunction(Predicate<T> predicate) {
            Preconditions.checkNotNull(predicate);
            this.predicate = predicate;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.common.base.Function
        public Boolean apply(T t2) {
            return Boolean.valueOf(this.predicate.apply(t2));
        }

        @Override // com.google.common.base.Function
        public boolean equals(Object obj) {
            if (obj instanceof PredicateFunction) {
                return this.predicate.equals(((PredicateFunction) obj).predicate);
            }
            return false;
        }
    }

    public static class SupplierFunction<T> implements Function<Object, T>, Serializable {
        public static final long serialVersionUID = 0;
        public final Supplier<T> supplier;

        public int hashCode() {
            return this.supplier.hashCode();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Functions.forSupplier(");
            sb.append(this.supplier);
            sb.append(")");
            return StringBuilderCache.release(sb);
        }

        @Override // com.google.common.base.Function
        public T apply(Object obj) {
            return this.supplier.get();
        }

        public SupplierFunction(Supplier<T> supplier) {
            Preconditions.checkNotNull(supplier);
            this.supplier = supplier;
        }

        @Override // com.google.common.base.Function
        public boolean equals(Object obj) {
            if (obj instanceof SupplierFunction) {
                return this.supplier.equals(((SupplierFunction) obj).supplier);
            }
            return false;
        }
    }

    public static class ConstantFunction<E> implements Function<Object, E>, Serializable {
        public static final long serialVersionUID = 0;
        public final E value;

        public int hashCode() {
            E e = this.value;
            if (e == null) {
                return 0;
            }
            return e.hashCode();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Functions.constant(");
            sb.append(this.value);
            sb.append(")");
            return StringBuilderCache.release(sb);
        }

        @Override // com.google.common.base.Function
        public E apply(Object obj) {
            return this.value;
        }

        public ConstantFunction(E e) {
            this.value = e;
        }

        @Override // com.google.common.base.Function
        public boolean equals(Object obj) {
            if (obj instanceof ConstantFunction) {
                return Objects.equal(this.value, ((ConstantFunction) obj).value);
            }
            return false;
        }
    }

    public static class FunctionComposition<A, B, C> implements Function<A, C>, Serializable {
        public static final long serialVersionUID = 0;
        public final Function<A, ? extends B> f;
        public final Function<B, C> g;

        public int hashCode() {
            return this.f.hashCode() ^ this.g.hashCode();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.g);
            sb.append("(");
            sb.append(this.f);
            sb.append(")");
            return StringBuilderCache.release(sb);
        }

        @Override // com.google.common.base.Function
        public C apply(A a) {
            return (C) this.g.apply(this.f.apply(a));
        }

        @Override // com.google.common.base.Function
        public boolean equals(Object obj) {
            if (!(obj instanceof FunctionComposition)) {
                return false;
            }
            FunctionComposition functionComposition = (FunctionComposition) obj;
            if (!this.f.equals(functionComposition.f) || !this.g.equals(functionComposition.g)) {
                return false;
            }
            return true;
        }

        public FunctionComposition(Function<B, C> function, Function<A, ? extends B> function2) {
            Preconditions.checkNotNull(function);
            this.g = function;
            Preconditions.checkNotNull(function2);
            this.f = function2;
        }
    }

    public static class ForMapWithDefault<K, V> implements Function<K, V>, Serializable {
        public static final long serialVersionUID = 0;
        public final V defaultValue;
        public final Map<K, ? extends V> map;

        public int hashCode() {
            return Objects.hashCode(this.map, this.defaultValue);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Functions.forMap(");
            sb.append(this.map);
            sb.append(", defaultValue=");
            sb.append(this.defaultValue);
            sb.append(")");
            return StringBuilderCache.release(sb);
        }

        @Override // com.google.common.base.Function
        public V apply(K k) {
            V v = this.map.get(k);
            if (v == null && !this.map.containsKey(k)) {
                return this.defaultValue;
            }
            return v;
        }

        @Override // com.google.common.base.Function
        public boolean equals(Object obj) {
            if (!(obj instanceof ForMapWithDefault)) {
                return false;
            }
            ForMapWithDefault forMapWithDefault = (ForMapWithDefault) obj;
            if (!this.map.equals(forMapWithDefault.map) || !Objects.equal(this.defaultValue, forMapWithDefault.defaultValue)) {
                return false;
            }
            return true;
        }

        public ForMapWithDefault(Map<K, ? extends V> map, V v) {
            Preconditions.checkNotNull(map);
            this.map = map;
            this.defaultValue = v;
        }
    }

    public static <E> Function<Object, E> constant(E e) {
        return new ConstantFunction(e);
    }

    public static <T> Function<T, Boolean> forPredicate(Predicate<T> predicate) {
        return new PredicateFunction(predicate);
    }

    public static <T> Function<Object, T> forSupplier(Supplier<T> supplier) {
        return new SupplierFunction(supplier);
    }

    /* loaded from: classes22.dex */
    public enum ToStringFunction implements Function<Object, String> {
        INSTANCE;

        @Override // java.lang.Enum
        public String toString() {
            return "Functions.toStringFunction()";
        }

        @Override // com.google.common.base.Function
        public String apply(Object obj) {
            Preconditions.checkNotNull(obj);
            return obj.toString();
        }
    }

    public static <K, V> Function<K, V> forMap(Map<K, V> map) {
        return new FunctionForMapNoDefault(map);
    }

    public static <A, B, C> Function<A, C> compose(Function<B, C> function, Function<A, ? extends B> function2) {
        return new FunctionComposition(function, function2);
    }

    public static <K, V> Function<K, V> forMap(Map<K, ? extends V> map, V v) {
        return new ForMapWithDefault(map, v);
    }
}
