package com.bytedance.jedi.model.guava.cache;

import X.AbstractC328510CnW;
import X.C212727186o;
import X.C318460CTp;
import X.InterfaceC2333681GGl;
import X.InterfaceC337630D5i;
import com.bytedance.jedi.model.guava.cache.LocalCache;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import java.util.logging.Logger;

/* loaded from: classes47.dex */
public final class CacheBuilder<K, V> {
    public static final C318460CTp LJII = new AbstractC328510CnW() { // from class: X.0CTp
        @Override // X.AbstractC328510CnW
        public final long LIZ() {
            return 0L;
        }
    };
    public final int LIZ = -1;
    public final int LIZIZ = -1;
    public long LIZJ = -1;
    public final long LIZLLL = -1;
    public final long LJ = -1;
    public final long LJFF = -1;
    public final long LJI = -1;

    public static CacheBuilder<Object, Object> newBuilder() {
        return new CacheBuilder<>();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes53.dex */
    public static final class NullListener implements InterfaceC337630D5i<Object, Object> {
        public static final /* synthetic */ NullListener[] $VALUES;
        public static final NullListener INSTANCE;

        @Override // X.InterfaceC337630D5i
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
    /* loaded from: classes53.dex */
    public static final class OneWeigher implements InterfaceC2333681GGl<Object, Object> {
        public static final /* synthetic */ OneWeigher[] $VALUES;
        public static final OneWeigher INSTANCE;

        @Override // X.InterfaceC2333681GGl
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

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0CTp] */
    static {
        Logger.getLogger(CacheBuilder.class.getName());
    }

    public <K1 extends K, V1 extends V> Cache<K1, V1> build() {
        boolean z;
        boolean z2 = true;
        if (this.LIZLLL == -1) {
            z = true;
        } else {
            z = false;
        }
        C212727186o.LIZIZ(z, "maximumWeight requires weigher");
        if (this.LJI != -1) {
            z2 = false;
        }
        C212727186o.LIZIZ(z2, "refreshAfterWrite requires a LoadingCache");
        return new LocalCache.LocalManualCache(this);
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X.1GGv] */
    public final String toString() {
        final String str = "CacheBuilder";
        ?? r4 = new Object(str) { // from class: X.1GGv
            public final String LIZ;
            public final C2333791GGw LIZIZ;
            public C2333791GGw LIZJ;

            public final String toString() {
                StringBuilder sb = new StringBuilder(32);
                sb.append(this.LIZ);
                sb.append('{');
                C2333791GGw c2333791GGw = this.LIZIZ.LIZJ;
                String str2 = "";
                while (c2333791GGw != null) {
                    Object obj = c2333791GGw.LIZIZ;
                    sb.append(str2);
                    String str3 = c2333791GGw.LIZ;
                    if (str3 != null) {
                        sb.append(str3);
                        sb.append('=');
                    }
                    if (obj != null && obj.getClass().isArray()) {
                        String strDeepToString = Arrays.deepToString(new Object[]{obj});
                        sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                    } else {
                        sb.append(obj);
                    }
                    c2333791GGw = c2333791GGw.LIZJ;
                    str2 = ", ";
                }
                sb.append('}');
                return sb.toString();
            }

            {
                C2333791GGw c2333791GGw = new C2333791GGw();
                this.LIZIZ = c2333791GGw;
                this.LIZJ = c2333791GGw;
                this.LIZ = str;
            }

            public final void LIZ(Object obj, String str2) {
                C2333791GGw c2333791GGw = new C2333791GGw();
                this.LIZJ.LIZJ = c2333791GGw;
                this.LIZJ = c2333791GGw;
                c2333791GGw.LIZIZ = obj;
                c2333791GGw.LIZ = str2;
            }
        };
        int i = this.LIZ;
        if (i != -1) {
            r4.LIZ(String.valueOf(i), "initialCapacity");
        }
        int i2 = this.LIZIZ;
        if (i2 != -1) {
            r4.LIZ(String.valueOf(i2), "concurrencyLevel");
        }
        long j = this.LIZJ;
        if (j != -1) {
            r4.LIZ(String.valueOf(j), "maximumSize");
        }
        long j2 = this.LIZLLL;
        if (j2 != -1) {
            r4.LIZ(String.valueOf(j2), "maximumWeight");
        }
        if (this.LJ != -1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LJ);
            sb.append("ns");
            r4.LIZ(StringBuilderCache.release(sb), "expireAfterWrite");
        }
        if (this.LJFF != -1) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.LJFF);
            sb2.append("ns");
            r4.LIZ(StringBuilderCache.release(sb2), "expireAfterAccess");
        }
        return r4.toString();
    }

    public CacheBuilder<K, V> maximumSize(long j) {
        boolean z;
        boolean z2;
        long j2 = this.LIZJ;
        if (j2 == -1) {
            z = true;
        } else {
            z = false;
        }
        C212727186o.LIZJ(z, "maximum size was already set to %s", j2);
        long j3 = this.LIZLLL;
        if (j3 == -1) {
            z2 = true;
        } else {
            z2 = false;
        }
        C212727186o.LIZJ(z2, "maximum weight was already set to %s", j3);
        if (j >= 0) {
            this.LIZJ = j;
            return this;
        }
        throw new IllegalArgumentException("maximum size must not be negative");
    }
}
