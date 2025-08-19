package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class p {
    public static volatile p a;

    /* renamed from: a, reason: collision with other field name */
    public Context f163a;

    /* renamed from: a, reason: collision with other field name */
    public List<n> f164a = new ArrayList();

    public p(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f163a = applicationContext;
        if (applicationContext == null) {
            this.f163a = context;
        }
    }

    public static p a(Context context) {
        if (a == null) {
            synchronized (p.class) {
                if (a == null) {
                    a = new p(context);
                }
            }
        }
        return a;
    }

    public void c(String str) {
        synchronized (this.f164a) {
            n nVar = new n();
            nVar.f161a = str;
            if (this.f164a.contains(nVar)) {
                this.f164a.remove(nVar);
            }
        }
    }

    public int a(String str) {
        synchronized (this.f164a) {
            n nVar = new n();
            nVar.f161a = str;
            if (this.f164a.contains(nVar)) {
                for (n nVar2 : this.f164a) {
                    if (nVar2.equals(nVar)) {
                        return nVar2.a;
                    }
                }
            }
            return 0;
        }
    }

    public void b(String str) {
        synchronized (this.f164a) {
            n nVar = new n();
            nVar.f161a = str;
            if (this.f164a.contains(nVar)) {
                Iterator<n> it = this.f164a.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    n next = it.next();
                    if (nVar.equals(next)) {
                        nVar = next;
                        break;
                    }
                }
            }
            nVar.a++;
            this.f164a.remove(nVar);
            this.f164a.add(nVar);
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m1177a(String str) {
        synchronized (this.f164a) {
            n nVar = new n();
            nVar.f161a = str;
            if (this.f164a.contains(nVar)) {
                return true;
            }
            return false;
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m1176a(String str) {
        synchronized (this.f164a) {
            n nVar = new n();
            nVar.a = 0;
            nVar.f161a = str;
            if (this.f164a.contains(nVar)) {
                this.f164a.remove(nVar);
            }
            this.f164a.add(nVar);
        }
    }

    public synchronized String a(v vVar) {
        return KevaSpAopHook.getSharedPreferences(this.f163a, "mipush_extra", 0).getString(vVar.name(), "");
    }

    public synchronized void a(v vVar, String str) {
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(this.f163a, "mipush_extra", 0);
        sharedPreferences.edit().putString(vVar.name(), str).apply();
    }
}
