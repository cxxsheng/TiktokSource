package com.google.common.base;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.concurrent.TimeUnit;

/* loaded from: classes39.dex */
public final class Suppliers {

    public interface SupplierFunction<T> extends Function<Supplier<T>, T> {
    }

    /* loaded from: classes24.dex */
    public static class SupplierOfInstance<T> implements Supplier<T>, Serializable {
        public static final long serialVersionUID = 0;
        public final T instance;

        @Override // com.google.common.base.Supplier
        public T get() {
            return this.instance;
        }

        public int hashCode() {
            return Objects.hashCode(this.instance);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Suppliers.ofInstance(");
            sb.append(this.instance);
            sb.append(")");
            return StringBuilderCache.release(sb);
        }

        public SupplierOfInstance(T t2) {
            this.instance = t2;
        }

        public boolean equals(Object obj) {
            if (obj instanceof SupplierOfInstance) {
                return Objects.equal(this.instance, ((SupplierOfInstance) obj).instance);
            }
            return false;
        }
    }

    public static <T> Function<Supplier<T>, T> supplierFunction() {
        return SupplierFunctionImpl.INSTANCE;
    }

    public static class SupplierComposition<F, T> implements Supplier<T>, Serializable {
        public static final long serialVersionUID = 0;
        public final Function<? super F, T> function;
        public final Supplier<F> supplier;

        @Override // com.google.common.base.Supplier
        public T get() {
            return this.function.apply(this.supplier.get());
        }

        public int hashCode() {
            return Objects.hashCode(this.function, this.supplier);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Suppliers.compose(");
            sb.append(this.function);
            sb.append(", ");
            sb.append(this.supplier);
            sb.append(")");
            return StringBuilderCache.release(sb);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof SupplierComposition)) {
                return false;
            }
            SupplierComposition supplierComposition = (SupplierComposition) obj;
            if (!this.function.equals(supplierComposition.function) || !this.supplier.equals(supplierComposition.supplier)) {
                return false;
            }
            return true;
        }

        public SupplierComposition(Function<? super F, T> function, Supplier<F> supplier) {
            this.function = function;
            this.supplier = supplier;
        }
    }

    /* loaded from: classes2.dex */
    public static class ThreadSafeSupplier<T> implements Supplier<T>, Serializable {
        public static final long serialVersionUID = 0;
        public final Supplier<T> delegate;

        @Override // com.google.common.base.Supplier
        public T get() {
            T t2;
            synchronized (this.delegate) {
                t2 = this.delegate.get();
            }
            return t2;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Suppliers.synchronizedSupplier(");
            sb.append(this.delegate);
            sb.append(")");
            return StringBuilderCache.release(sb);
        }

        public ThreadSafeSupplier(Supplier<T> supplier) {
            this.delegate = supplier;
        }
    }

    /* loaded from: classes24.dex */
    public static class MemoizingSupplier<T> implements Supplier<T>, Serializable {
        public static final long serialVersionUID = 0;
        public final Supplier<T> delegate;
        public volatile transient boolean initialized;
        public transient T value;

        @Override // com.google.common.base.Supplier
        public T get() {
            if (!this.initialized) {
                synchronized (this) {
                    if (!this.initialized) {
                        T t2 = this.delegate.get();
                        this.value = t2;
                        this.initialized = true;
                        return t2;
                    }
                }
            }
            return this.value;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Suppliers.memoize(");
            sb.append(this.delegate);
            sb.append(")");
            return StringBuilderCache.release(sb);
        }

        public MemoizingSupplier(Supplier<T> supplier) {
            Preconditions.checkNotNull(supplier);
            this.delegate = supplier;
        }
    }

    /* loaded from: classes24.dex */
    public static class NonSerializableMemoizingSupplier<T> implements Supplier<T> {
        public volatile Supplier<T> delegate;
        public volatile boolean initialized;
        public T value;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Suppliers.memoize(");
            sb.append(this.delegate);
            sb.append(")");
            return StringBuilderCache.release(sb);
        }

        @Override // com.google.common.base.Supplier
        public T get() {
            if (!this.initialized) {
                synchronized (this) {
                    if (!this.initialized) {
                        T t2 = this.delegate.get();
                        this.value = t2;
                        this.initialized = true;
                        this.delegate = null;
                        return t2;
                    }
                }
            }
            return this.value;
        }

        public NonSerializableMemoizingSupplier(Supplier<T> supplier) {
            Preconditions.checkNotNull(supplier);
            this.delegate = supplier;
        }
    }

    public static class ExpiringMemoizingSupplier<T> implements Supplier<T>, Serializable {
        public static final long serialVersionUID = 0;
        public final Supplier<T> delegate;
        public final long durationNanos;
        public volatile transient long expirationNanos;
        public volatile transient T value;

        @Override // com.google.common.base.Supplier
        public T get() {
            long j = this.expirationNanos;
            long jSystemNanoTime = Platform.systemNanoTime();
            if (j == 0 || jSystemNanoTime - j >= 0) {
                synchronized (this) {
                    if (j == this.expirationNanos) {
                        T t2 = this.delegate.get();
                        this.value = t2;
                        long j2 = jSystemNanoTime + this.durationNanos;
                        if (j2 == 0) {
                            j2 = 1;
                        }
                        this.expirationNanos = j2;
                        return t2;
                    }
                }
            }
            return this.value;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Suppliers.memoizeWithExpiration(");
            sb.append(this.delegate);
            sb.append(", ");
            sb.append(this.durationNanos);
            sb.append(", NANOS)");
            return StringBuilderCache.release(sb);
        }

        public ExpiringMemoizingSupplier(Supplier<T> supplier, long j, TimeUnit timeUnit) {
            boolean z;
            Preconditions.checkNotNull(supplier);
            this.delegate = supplier;
            this.durationNanos = timeUnit.toNanos(j);
            if (j > 0) {
                z = true;
            } else {
                z = false;
            }
            Preconditions.checkArgument(z);
        }
    }

    public enum SupplierFunctionImpl implements SupplierFunction<Object> {
        INSTANCE;

        @Override // java.lang.Enum
        public String toString() {
            return "Suppliers.supplierFunction()";
        }

        @Override // com.google.common.base.Function
        public Object apply(Supplier<Object> supplier) {
            return supplier.get();
        }
    }

    public static <T> Supplier<T> ofInstance(T t2) {
        return new SupplierOfInstance(t2);
    }

    public static <T> Supplier<T> synchronizedSupplier(Supplier<T> supplier) {
        Preconditions.checkNotNull(supplier);
        return new ThreadSafeSupplier(supplier);
    }

    public static <T> Supplier<T> memoize(Supplier<T> supplier) {
        if (!(supplier instanceof NonSerializableMemoizingSupplier) && !(supplier instanceof MemoizingSupplier)) {
            if (supplier instanceof Serializable) {
                return new MemoizingSupplier(supplier);
            }
            return new NonSerializableMemoizingSupplier(supplier);
        }
        return supplier;
    }

    public static <F, T> Supplier<T> compose(Function<? super F, T> function, Supplier<F> supplier) {
        Preconditions.checkNotNull(function);
        Preconditions.checkNotNull(supplier);
        return new SupplierComposition(function, supplier);
    }

    public static <T> Supplier<T> memoizeWithExpiration(Supplier<T> supplier, long j, TimeUnit timeUnit) {
        return new ExpiringMemoizingSupplier(supplier, j, timeUnit);
    }
}
