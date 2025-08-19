package com.xiaomi.push;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.push.dy;

/* loaded from: classes3.dex */
public class dz implements dy.a {
    public volatile long a;

    /* renamed from: a, reason: collision with other field name */
    public PendingIntent f452a;

    /* renamed from: a, reason: collision with other field name */
    public Context f453a;

    @Override // com.xiaomi.push.dy.a
    /* renamed from: a */
    public boolean mo1446a() {
        if (this.a != 0) {
            return true;
        }
        return false;
    }

    @Override // com.xiaomi.push.dy.a
    public void a() {
        if (this.f452a != null) {
            try {
                ((AlarmManager) this.f453a.getSystemService("alarm")).cancel(this.f452a);
            } catch (Exception unused) {
            } catch (Throwable th) {
                this.f452a = null;
                com.xiaomi.channel.commonutils.logger.b.c("[Alarm] unregister timer");
                this.a = 0L;
                throw th;
            }
            this.f452a = null;
            com.xiaomi.channel.commonutils.logger.b.c("[Alarm] unregister timer");
            this.a = 0L;
        }
        this.a = 0L;
    }

    public dz(Context context) {
        this.f453a = context;
    }

    @Override // com.xiaomi.push.dy.a
    public void a(boolean z) {
        long jM1802a = com.xiaomi.push.service.m.a(this.f453a).m1802a();
        if (!z) {
            if (this.a == 0) {
                return;
            }
        } else {
            a();
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (!z && this.a != 0) {
            if (this.a <= jElapsedRealtime) {
                this.a += jM1802a;
                if (this.a < jElapsedRealtime) {
                    this.a = jElapsedRealtime + jM1802a;
                }
            }
        } else {
            this.a = jElapsedRealtime + (jM1802a - (jElapsedRealtime % jM1802a));
        }
        Intent intent = new Intent(com.xiaomi.push.service.an.q);
        intent.setPackage(this.f453a.getPackageName());
        a(intent, this.a);
    }

    public void a(Intent intent, long j) {
        AlarmManager alarmManager = (AlarmManager) this.f453a.getSystemService("alarm");
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            this.f452a = PendingIntent.getBroadcast(this.f453a, 0, intent, com.huawei.updatesdk.service.appmgr.bean.a.PARSE_IS_REMOVABLE_PREINSTALLED_APK);
        } else {
            this.f452a = PendingIntent.getBroadcast(this.f453a, 0, intent, 0);
        }
        if (i >= 31 && !j.m1703a(this.f453a)) {
            alarmManager.set(2, j, this.f452a);
        } else {
            av.a((Object) alarmManager, "setExactAndAllowWhileIdle", 2, Long.valueOf(j), this.f452a);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[Alarm] register timer ");
        sb.append(j);
        com.xiaomi.channel.commonutils.logger.b.c(StringBuilderCache.release(sb));
    }

    private void a(AlarmManager alarmManager, long j, PendingIntent pendingIntent) {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(AlarmManager.class.getMethod("setExact", Integer.TYPE, Long.TYPE, PendingIntent.class), alarmManager, new Object[]{2, Long.valueOf(j), pendingIntent});
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[Alarm] invoke setExact method meet error. ");
            sb.append(e);
            com.xiaomi.channel.commonutils.logger.b.d(StringBuilderCache.release(sb));
        }
    }
}
