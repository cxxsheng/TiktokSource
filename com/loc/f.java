package com.loc;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.Messenger;

/* loaded from: classes41.dex */
public final class f {
    public e a;
    public Context b;
    public Messenger c;

    public f(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.b = applicationContext;
        this.a = new e(applicationContext);
    }

    public final IBinder a(Intent intent) {
        this.a.b(intent);
        this.a.a(intent);
        Messenger messenger = new Messenger(this.a.b());
        this.c = messenger;
        return messenger.getBinder();
    }

    public final void a() {
        try {
            e.e();
            this.a.j = gd.b();
            this.a.k = gd.a();
            this.a.a();
        } catch (Throwable th) {
            fv.a(th, "ApsServiceCore", "onCreate");
        }
    }

    public final int b() {
        e eVar = this.a;
        return (eVar == null || eVar.n.isSelfStartServiceEnable()) ? 3 : 2;
    }

    public final void c() {
        try {
            e eVar = this.a;
            if (eVar != null) {
                eVar.b().sendEmptyMessage(11);
            }
        } catch (Throwable th) {
            fv.a(th, "ApsServiceCore", "onDestroy");
        }
    }
}
