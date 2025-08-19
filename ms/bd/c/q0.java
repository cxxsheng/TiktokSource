package ms.bd.c;

import android.content.Context;

/* loaded from: classes3.dex */
public final class q0 {
    public static final q0 b = new q0();
    public Context a;

    public static q0 a() {
        return b;
    }

    public final void a(Context context) {
        this.a = context != null ? context.getApplicationContext() : null;
    }

    public final Context b() {
        return this.a;
    }
}
