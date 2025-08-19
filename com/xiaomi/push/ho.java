package com.xiaomi.push;

import android.app.NotificationChannel;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.xiaomi.push.Cif;
import com.xiaomi.push.hv;

/* loaded from: classes3.dex */
public class ho {
    public static <T extends hp<T, ?>> byte[] a(T t2) {
        if (t2 == null) {
            return null;
        }
        try {
            return new hu(new hv.a()).a(t2);
        } catch (ht e) {
            com.xiaomi.channel.commonutils.logger.b.a("convertThriftObjectToBytes catch TException.", e);
            return null;
        }
    }

    public static short a(Context context, String str) {
        return m1671a(context, str, (String) null);
    }

    public static <T extends hp<T, ?>> void a(T t2, byte[] bArr) {
        if (bArr != null) {
            new hs(new Cif.a(true, true, bArr.length)).a(t2, bArr);
            return;
        }
        throw new ht("the message byte is empty.");
    }

    public static short a(Context context, ha haVar) {
        String str;
        gr grVarM1604a = haVar.m1604a();
        if (grVarM1604a != null && grVarM1604a.m1571a() != null) {
            str = grVarM1604a.m1571a().get("channel_id");
        } else {
            str = null;
        }
        return m1671a(context, haVar.f757b, str);
    }

    public static int a(Context context, String str, String str2) {
        com.xiaomi.push.service.af afVarA;
        NotificationChannel notificationChannelM1760a;
        if (Build.VERSION.SDK_INT >= 26 && context != null && !TextUtils.isEmpty(str) && (afVarA = com.xiaomi.push.service.af.a(context, str)) != null && (notificationChannelM1760a = afVarA.m1760a(afVarA.m1763a(str2))) != null) {
            if (notificationChannelM1760a.getImportance() != 0) {
                return 32;
            }
            return 64;
        }
        return 0;
    }

    /* renamed from: a, reason: collision with other method in class */
    public static short m1671a(Context context, String str, String str2) {
        int i;
        int i2;
        int i3 = 0;
        int iA = g.a(context, str, false).a();
        if (ac.b(context)) {
            i = 4;
        } else {
            i = 0;
        }
        int i4 = iA + i;
        if (ac.a(context)) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        int i5 = i4 + i2;
        if (com.xiaomi.push.service.af.m1758a(context)) {
            i3 = 16;
        }
        return (short) (i5 + i3 + a(context, str, str2));
    }
}
