package com.vivo.push.f;

import android.content.Context;
import com.vivo.push.util.ContextDelegate;

/* loaded from: classes3.dex */
public final class b {
    public static volatile b c;
    public a a;
    public Context b;

    public static synchronized b a() {
        if (c == null) {
            c = new b();
        }
        return c;
    }

    public final synchronized a a(Context context) {
        a aVar = this.a;
        if (aVar != null) {
            return aVar;
        }
        if (context == null) {
            return null;
        }
        Context context2 = ContextDelegate.getContext(context.getApplicationContext());
        this.b = context2;
        this.a = new c(context2);
        return this.a;
    }
}
