package com.xiaomi.push.service;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Base64;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.xiaomi.push.ha;
import com.xiaomi.push.hf;
import com.xiaomi.push.ho;
import com.xiaomi.push.ht;

/* loaded from: classes3.dex */
public class l {
    public static hf a(ha haVar) {
        byte[] bArrM1610a = haVar.m1610a();
        hf hfVar = new hf();
        try {
            ho.a(hfVar, bArrM1610a);
            return hfVar;
        } catch (ht unused) {
            return null;
        }
    }

    public static byte[] a(byte[] bArr, String str) {
        if (TextUtils.isEmpty(str)) {
            com.xiaomi.channel.commonutils.logger.b.m1119a("secret is empty, return null");
            return null;
        }
        try {
            return com.xiaomi.push.h.b(com.xiaomi.push.ax.m1235a(str), bArr);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a("encryption error. ", e);
            return null;
        }
    }

    public static byte[] b(byte[] bArr, String str) {
        if (TextUtils.isEmpty(str)) {
            com.xiaomi.channel.commonutils.logger.b.m1119a("secret is empty, return null");
            return null;
        }
        try {
            return com.xiaomi.push.h.a(com.xiaomi.push.ax.m1235a(str), bArr);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a("dencryption error. ", e);
            return null;
        }
    }

    public static void a(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        String stringExtra = intent.getStringExtra("ext_fcm_container_buffer");
        String stringExtra2 = intent.getStringExtra("mipush_app_package");
        if (!TextUtils.isEmpty(stringExtra) && !TextUtils.isEmpty(stringExtra2)) {
            try {
                byte[] bArrB = b(Base64.decode(stringExtra, 2), KevaSpAopHook.getSharedPreferences(context, "mipush_apps_scrt", 0).getString(stringExtra2, null));
                if (bArrB != null) {
                    x.m1832a(context, u.a(bArrB), bArrB);
                } else {
                    com.xiaomi.channel.commonutils.logger.b.m1119a("notify fcm notification error ：dencrypt failed");
                }
            } catch (Throwable th) {
                com.xiaomi.channel.commonutils.logger.b.a("notify fcm notification error ", th);
            }
        }
    }

    public static void a(Context context, String str, String str2) {
        if (context != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            KevaSpAopHook.getSharedPreferences(context, "mipush_apps_scrt", 0).edit().putString(str, str2).apply();
        }
    }
}
