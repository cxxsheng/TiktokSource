package com.xiaomi.push;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.push.ad;

/* loaded from: classes3.dex */
public class dj {
    public static volatile dj a;

    /* renamed from: a, reason: collision with other field name */
    public Context f361a;

    /* renamed from: a, reason: collision with other field name */
    public a f362a;

    public interface a {
        void a();
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m1344a() {
        ad.a(this.f361a).a(new Runnable() { // from class: com.xiaomi.push.dj.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                dj.this.b();
            }
        });
    }

    private boolean a() {
        Application application;
        try {
            Context context = this.f361a;
            if (context instanceof Application) {
                application = (Application) context;
            } else {
                application = (Application) context.getApplicationContext();
            }
            application.registerActivityLifecycleCallbacks(new dd(this.f361a, String.valueOf(System.currentTimeMillis() / 1000)));
            return true;
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        a aVar;
        ad adVarA = ad.a(this.f361a);
        com.xiaomi.push.service.ah ahVarA = com.xiaomi.push.service.ah.a(this.f361a);
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(this.f361a, "mipush_extra", 0);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = sharedPreferences.getLong("first_try_ts", jCurrentTimeMillis);
        if (j == jCurrentTimeMillis) {
            sharedPreferences.edit().putLong("first_try_ts", jCurrentTimeMillis).commit();
        }
        if (Math.abs(jCurrentTimeMillis - j) < 172800000) {
            return;
        }
        a(ahVarA, adVarA, false);
        if (ahVarA.a(gj.StorageCollectionSwitch.a(), true)) {
            int iA = a(ahVarA.a(gj.StorageCollectionFrequency.a(), 86400));
            adVarA.a(new dl(this.f361a, iA), iA, 0);
        }
        if (j.m1703a(this.f361a) && (aVar = this.f362a) != null) {
            aVar.a();
        }
        if (ahVarA.a(gj.ActivityTSSwitch.a(), false)) {
            a();
        }
        a(ahVarA, adVarA, true);
    }

    public dj(Context context) {
        this.f361a = context;
    }

    public static int a(int i) {
        return Math.max(60, i);
    }

    public static dj a(Context context) {
        if (a == null) {
            synchronized (dj.class) {
                if (a == null) {
                    a = new dj(context);
                }
            }
        }
        return a;
    }

    private void a(com.xiaomi.push.service.ah ahVar, ad adVar, boolean z) {
        if (ahVar.a(gj.UploadSwitch.a(), true)) {
            dm dmVar = new dm(this.f361a);
            if (z) {
                adVar.a((ad.a) dmVar, a(ahVar.a(gj.UploadFrequency.a(), 86400)));
            } else {
                adVar.m1204a((ad.a) dmVar);
            }
        }
    }
}
