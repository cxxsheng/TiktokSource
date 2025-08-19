package ms.bd.c;

/* loaded from: classes3.dex */
public final class v1 {
    public static volatile v1 c;
    public int a = 0;
    public Throwable b = null;

    public static v1 a() {
        if (c == null) {
            synchronized (v1.class) {
                if (c == null) {
                    c = new v1();
                }
            }
        }
        return c;
    }

    public final synchronized Throwable b() {
        return this.b;
    }

    public final synchronized void c() {
        if (this.b == null) {
            int i = this.a;
            this.a = i + 1;
            if (i >= 30) {
                this.a = 0;
                this.b = new Throwable();
            }
        }
    }
}
