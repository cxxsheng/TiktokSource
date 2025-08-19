package com.vivo.push.restructure;

import android.content.Context;
import com.vivo.push.k;
import com.vivo.push.restructure.a.a.d;
import com.vivo.push.restructure.b.b;
import com.vivo.push.restructure.b.f;
import com.vivo.push.util.y;
import com.vivo.push.z;

/* loaded from: classes43.dex */
public final class a {
    public Context a;
    public com.vivo.push.restructure.c.a b;
    public d c;
    public com.vivo.push.restructure.b.a d;
    public b e;
    public com.vivo.push.c.a f;
    public k g;

    /* renamed from: com.vivo.push.restructure.a$a, reason: collision with other inner class name */
    public static class C0479a {
        public static a a = new a(0);
    }

    public static a a() {
        return C0479a.a;
    }

    public final com.vivo.push.restructure.c.a c() {
        return this.b;
    }

    public final d d() {
        return this.c;
    }

    public final b f() {
        return this.e;
    }

    public final com.vivo.push.c.a g() {
        return this.f;
    }

    public final k h() {
        return this.g;
    }

    public a() {
    }

    public final synchronized Context b() {
        return this.a;
    }

    public final synchronized com.vivo.push.restructure.b.a e() {
        return this.d;
    }

    public /* synthetic */ a(byte b) {
        this();
    }

    public final synchronized void a(Context context) {
        if (context == null) {
            return;
        }
        if (this.a == null) {
            this.a = context;
            com.vivo.push.restructure.b.d dVar = new com.vivo.push.restructure.b.d(new y(context));
            this.d = dVar;
            this.b = new com.vivo.push.restructure.c.b(dVar);
            this.c = new d();
            this.e = new f();
            com.vivo.push.c.a aVar = new com.vivo.push.c.a(context);
            this.f = aVar;
            this.g = new z(aVar, e());
        }
    }
}
