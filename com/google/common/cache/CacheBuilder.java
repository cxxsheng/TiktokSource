package com.google.common.cache;

import X.C212757187s;
import X.C2333641GGh;
import X.InterfaceC2333601GGd;
import X.InterfaceC2333611GGe;
import X.InterfaceC2333631GGg;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.base.Ascii;
import com.google.common.base.Equivalence;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import com.google.common.base.Ticker;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.LocalCache;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes47.dex */
public final class CacheBuilder<K, V> {
    public static final Supplier<? extends InterfaceC2333611GGe> LJIILLIIL = Suppliers.ofInstance(new InterfaceC2333611GGe() { // from class: X.1GGf
        @Override // X.InterfaceC2333611GGe
        public final void LIZ(int i) {
        }

        @Override // X.InterfaceC2333611GGe
        public final void LIZJ() {
        }

        @Override // X.InterfaceC2333611GGe
        public final void LIZLLL(long j) {
        }

        @Override // X.InterfaceC2333611GGe
        public final void LJ(int i) {
        }

        @Override // X.InterfaceC2333611GGe
        public final void LJFF(long j) {
        }

        @Override // X.InterfaceC2333611GGe
        public final C212757187s LIZIZ() {
            return CacheBuilder.LJIIZILJ;
        }
    });
    public static final C212757187s LJIIZILJ = new C212757187s(0, 0, 0, 0, 0, 0);
    public static final C2333641GGh LJIJ = new Ticker() { // from class: X.1GGh
        @Override // com.google.common.base.Ticker
        public final long read() {
            return 0L;
        }
    };
    public static final Logger LJIJI = Logger.getLogger(CacheBuilder.class.getName());
    public InterfaceC2333631GGg<? super K, ? super V> LJFF;
    public LocalCache.Strength LJI;
    public LocalCache.Strength LJII;
    public Equivalence<Object> LJIIJJI;
    public Equivalence<Object> LJIIL;
    public InterfaceC2333601GGd<? super K, ? super V> LJIILIIL;
    public Ticker LJIILJJIL;
    public boolean LIZ = true;
    public final int LIZIZ = -1;
    public int LIZJ = -1;
    public long LIZLLL = -1;
    public long LJ = -1;
    public long LJIIIIZZ = -1;
    public long LJIIIZ = -1;
    public final long LJIIJ = -1;
    public final Supplier<? extends InterfaceC2333611GGe> LJIILL = LJIILLIIL;

    public static CacheBuilder<Object, Object> newBuilder() {
        return new CacheBuilder<>();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class NullListener implements InterfaceC2333601GGd<Object, Object> {
        public static final /* synthetic */ NullListener[] $VALUES;
        public static final NullListener INSTANCE;

        @Override // X.InterfaceC2333601GGd
        public void onRemoval(RemovalNotification<Object, Object> removalNotification) {
        }

        static {
            NullListener nullListener = new NullListener();
            INSTANCE = nullListener;
            $VALUES = new NullListener[]{nullListener};
        }

        public static NullListener[] values() {
            return (NullListener[]) $VALUES.clone();
        }

        public static NullListener valueOf(String str) {
            return (NullListener) Enum.valueOf(NullListener.class, str);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class OneWeigher implements InterfaceC2333631GGg<Object, Object> {
        public static final /* synthetic */ OneWeigher[] $VALUES;
        public static final OneWeigher INSTANCE;

        @Override // X.InterfaceC2333631GGg
        public int weigh(Object obj, Object obj2) {
            return 1;
        }

        static {
            OneWeigher oneWeigher = new OneWeigher();
            INSTANCE = oneWeigher;
            $VALUES = new OneWeigher[]{oneWeigher};
        }

        public static OneWeigher[] values() {
            return (OneWeigher[]) $VALUES.clone();
        }

        public static OneWeigher valueOf(String str) {
            return (OneWeigher) Enum.valueOf(OneWeigher.class, str);
        }
    }

    public final void LIZLLL() {
        boolean z;
        LocalCache.Strength strength = LocalCache.Strength.WEAK;
        LocalCache.Strength strength2 = this.LJII;
        if (strength2 == null) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkState(z, "Value strength was already set to %s", strength2);
        Preconditions.checkNotNull(strength);
        this.LJII = strength;
    }

    public <K1 extends K, V1 extends V> Cache<K1, V1> build() {
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (this.LJFF == null) {
            if (this.LJ == -1) {
                z2 = true;
            } else {
                z2 = false;
            }
            Preconditions.checkState(z2, "maximumWeight requires weigher");
        } else if (this.LIZ) {
            if (this.LJ != -1) {
                z = true;
            } else {
                z = false;
            }
            Preconditions.checkState(z, "weigher requires maximumWeight");
        } else if (this.LJ == -1) {
            LJIJI.log(Level.WARNING, "ignoring weigher specified without maximumWeight");
        }
        if (this.LJIIJ == -1) {
            z3 = true;
        }
        Preconditions.checkState(z3, "refreshAfterWrite requires a LoadingCache");
        return new LocalCache.LocalManualCache(this);
    }

    public final String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        int i = this.LIZIZ;
        if (i != -1) {
            stringHelper.add("initialCapacity", i);
        }
        int i2 = this.LIZJ;
        if (i2 != -1) {
            stringHelper.add("concurrencyLevel", i2);
        }
        long j = this.LIZLLL;
        if (j != -1) {
            stringHelper.add("maximumSize", j);
        }
        long j2 = this.LJ;
        if (j2 != -1) {
            stringHelper.add("maximumWeight", j2);
        }
        if (this.LJIIIIZZ != -1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LJIIIIZZ);
            sb.append("ns");
            stringHelper.add("expireAfterWrite", StringBuilderCache.release(sb));
        }
        if (this.LJIIIZ != -1) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.LJIIIZ);
            sb2.append("ns");
            stringHelper.add("expireAfterAccess", StringBuilderCache.release(sb2));
        }
        LocalCache.Strength strength = this.LJI;
        if (strength != null) {
            stringHelper.add("keyStrength", Ascii.toLowerCase(strength.toString()));
        }
        LocalCache.Strength strength2 = this.LJII;
        if (strength2 != null) {
            stringHelper.add("valueStrength", Ascii.toLowerCase(strength2.toString()));
        }
        if (this.LJIIJJI != null) {
            stringHelper.addValue("keyEquivalence");
        }
        if (this.LJIIL != null) {
            stringHelper.addValue("valueEquivalence");
        }
        if (this.LJIILIIL != null) {
            stringHelper.addValue("removalListener");
        }
        return stringHelper.toString();
    }

    public final void LIZ(int i) {
        boolean z;
        int i2 = this.LIZJ;
        boolean z2 = true;
        if (i2 == -1) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkState(z, "concurrency level was already set to %s", i2);
        if (i <= 0) {
            z2 = false;
        }
        Preconditions.checkArgument(z2);
        this.LIZJ = i;
    }

    public final void LIZJ(InterfaceC2333601GGd interfaceC2333601GGd) {
        boolean z;
        if (this.LJIILIIL == null) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkState(z);
        Preconditions.checkNotNull(interfaceC2333601GGd);
        this.LJIILIIL = interfaceC2333601GGd;
    }

    public CacheBuilder<K, V> maximumSize(long j) {
        boolean z;
        boolean z2;
        boolean z3;
        long j2 = this.LIZLLL;
        boolean z4 = true;
        if (j2 == -1) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkState(z, "maximum size was already set to %s", j2);
        long j3 = this.LJ;
        if (j3 == -1) {
            z2 = true;
        } else {
            z2 = false;
        }
        Preconditions.checkState(z2, "maximum weight was already set to %s", j3);
        if (this.LJFF == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        Preconditions.checkState(z3, "maximum size can not be combined with weigher");
        if (j < 0) {
            z4 = false;
        }
        Preconditions.checkArgument(z4, "maximum size must not be negative");
        this.LIZLLL = j;
        return this;
    }

    public final void LIZIZ(long j, TimeUnit timeUnit) {
        boolean z;
        long j2 = this.LJIIIZ;
        boolean z2 = true;
        if (j2 == -1) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkState(z, "expireAfterAccess was already set to %s ns", j2);
        if (j < 0) {
            z2 = false;
        }
        Preconditions.checkArgument(z2, "duration cannot be negative: %s %s", j, timeUnit);
        this.LJIIIZ = timeUnit.toNanos(j);
    }
}
