package com.bytedance.jedi.model.guava.base;

import X.C186Y;
import X.InterfaceC500070JcY;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.Arrays;

/* loaded from: classes39.dex */
public abstract class Equivalence<T> {
    public abstract boolean doEquivalent(T t2, T t3);

    public abstract int doHash(T t2);

    public static final class Equals extends Equivalence<Object> implements Serializable {
        public static final Equals INSTANCE = new Equals();
        public static final long serialVersionUID = 1;

        private Object readResolve() {
            return INSTANCE;
        }

        @Override // com.bytedance.jedi.model.guava.base.Equivalence
        public int doHash(Object obj) {
            return obj.hashCode();
        }

        @Override // com.bytedance.jedi.model.guava.base.Equivalence
        public boolean doEquivalent(Object obj, Object obj2) {
            return obj.equals(obj2);
        }
    }

    public static final class Identity extends Equivalence<Object> implements Serializable {
        public static final Identity INSTANCE = new Identity();
        public static final long serialVersionUID = 1;

        @Override // com.bytedance.jedi.model.guava.base.Equivalence
        public boolean doEquivalent(Object obj, Object obj2) {
            return false;
        }

        private Object readResolve() {
            return INSTANCE;
        }

        @Override // com.bytedance.jedi.model.guava.base.Equivalence
        public int doHash(Object obj) {
            return System.identityHashCode(obj);
        }
    }

    public static final class Wrapper<T> implements Serializable {
        public static final long serialVersionUID = 0;
        public final Equivalence<? super T> equivalence;
        public final T reference;

        public Wrapper() {
            throw null;
        }

        public T get() {
            return this.reference;
        }

        public int hashCode() {
            return this.equivalence.hash(this.reference);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.equivalence);
            sb.append(".wrap(");
            sb.append(this.reference);
            sb.append(")");
            return StringBuilderCache.release(sb);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof Wrapper) {
                Wrapper wrapper = (Wrapper) obj;
                if (this.equivalence.equals(wrapper.equivalence)) {
                    return this.equivalence.equivalent(this.reference, wrapper.reference);
                }
                return false;
            }
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Wrapper(Equivalence equivalence, Object obj, C186Y c186y) {
            equivalence.getClass();
            this.equivalence = equivalence;
            this.reference = obj;
        }
    }

    public static Equivalence<Object> equals() {
        return Equals.INSTANCE;
    }

    public static Equivalence<Object> identity() {
        return Identity.INSTANCE;
    }

    public static final class EquivalentToPredicate<T> implements InterfaceC500070JcY<T>, Serializable {
        public static final long serialVersionUID = 0;
        public final Equivalence<T> equivalence;
        public final T target;

        public int hashCode() {
            return Arrays.hashCode(new Object[]{this.equivalence, this.target});
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.equivalence);
            sb.append(".equivalentTo(");
            sb.append(this.target);
            sb.append(")");
            return StringBuilderCache.release(sb);
        }

        public boolean apply(T t2) {
            return this.equivalence.equivalent(t2, this.target);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof EquivalentToPredicate)) {
                return false;
            }
            EquivalentToPredicate equivalentToPredicate = (EquivalentToPredicate) obj;
            if (this.equivalence.equals(equivalentToPredicate.equivalence)) {
                T t2 = this.target;
                T t3 = equivalentToPredicate.target;
                if (t2 == t3 || (t2 != null && t2.equals(t3))) {
                    return true;
                }
                return false;
            }
            return false;
        }

        public EquivalentToPredicate(Equivalence<T> equivalence, T t2) {
            equivalence.getClass();
            this.equivalence = equivalence;
            this.target = t2;
        }
    }

    public final InterfaceC500070JcY<T> equivalentTo(T t2) {
        return new EquivalentToPredicate(this, t2);
    }

    public final <S extends T> Wrapper<S> wrap(S s) {
        return new Wrapper<>(this, s, null);
    }

    public final int hash(T t2) {
        if (t2 == null) {
            return 0;
        }
        return doHash(t2);
    }

    public final boolean equivalent(T t2, T t3) {
        if (t2 == t3) {
            return true;
        }
        if (t2 != null && t3 != null) {
            return doEquivalent(t2, t3);
        }
        return false;
    }
}
