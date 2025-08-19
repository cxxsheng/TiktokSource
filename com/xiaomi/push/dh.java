package com.xiaomi.push;

import android.content.Context;
import android.os.Build;

/* loaded from: classes3.dex */
public class dh {
    public static void a(byte[] bArr) {
        if (bArr.length >= 2) {
            bArr[0] = 99;
            bArr[1] = 100;
        }
    }

    public static byte[] b(String str, byte[] bArr) {
        byte[] bArrM1235a = ax.m1235a(str);
        try {
            a(bArrM1235a);
            return h.b(bArrM1235a, bArr);
        } catch (Exception unused) {
            return null;
        }
    }

    public static byte[] a(String str, byte[] bArr) {
        byte[] bArrM1235a = ax.m1235a(str);
        try {
            a(bArrM1235a);
            return h.a(bArrM1235a, bArr);
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean a(Context context, String str, long j) {
        if (!com.xiaomi.push.service.ah.a(context).a(gj.DCJobMutualSwitch.a(), false)) {
            return false;
        }
        if ((Build.VERSION.SDK_INT >= 29 && context.getApplicationInfo().targetSdkVersion >= 29) || ab.a(context, str, j)) {
            return false;
        }
        return true;
    }
}
