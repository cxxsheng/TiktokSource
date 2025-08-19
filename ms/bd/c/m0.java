package ms.bd.c;

import java.util.Locale;

/* loaded from: classes48.dex */
public final class m0 implements Cloneable {
    public long a;
    public long b;
    public long c;
    public long d;
    public a e = new a();
    public long f;

    public static class a {
        public float a;
        public float b;

        public final String toString() {
            return String.format(Locale.US, (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "e4f5bf", new byte[]{49, 120, 68, 71, 17, 52, 40, 68, 49}), Float.valueOf(this.a), Float.valueOf(this.b));
        }
    }

    static {
        com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "13b42e", new byte[0]);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final m0 clone() {
        try {
            return (m0) super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new AssertionError();
        }
    }

    public final String toString() {
        this.e.getClass();
        Locale locale = Locale.US;
        String str = (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "c92395", new byte[]{55, 63, 13, 2, 2, 110, 37, 28, 47, 38, 118, 119, 4, 84});
        Object[] objArr = new Object[5];
        objArr[0] = Long.valueOf(this.a);
        objArr[1] = Long.valueOf(this.b);
        objArr[2] = Long.valueOf(this.c);
        long j = this.d;
        objArr[3] = Long.valueOf(j != 0 ? this.f - j : 0L);
        objArr[4] = this.e;
        return String.format(locale, str, objArr);
    }
}
