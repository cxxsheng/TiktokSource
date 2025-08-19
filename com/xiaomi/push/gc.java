package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class gc {
    public static volatile gc a;

    /* renamed from: a, reason: collision with other field name */
    public final Context f590a;

    /* renamed from: a, reason: collision with other field name */
    public Map<String, gd> f591a = new HashMap();

    /* renamed from: a, reason: collision with other method in class */
    public Map<String, gd> m1534a() {
        return this.f591a;
    }

    public gd a() {
        gd gdVar = this.f591a.get("UPLOADER_PUSH_CHANNEL");
        if (gdVar != null) {
            return gdVar;
        }
        gd gdVar2 = this.f591a.get("UPLOADER_HTTP");
        if (gdVar2 != null) {
            return gdVar2;
        }
        return null;
    }

    public gc(Context context) {
        this.f590a = context;
    }

    public static gc a(Context context) {
        if (context == null) {
            com.xiaomi.channel.commonutils.logger.b.d("[TinyDataManager]:mContext is null, TinyDataManager.getInstance(Context) failed.");
            return null;
        }
        if (a == null) {
            synchronized (gc.class) {
                if (a == null) {
                    a = new gc(context);
                }
            }
        }
        return a;
    }

    public void a(gd gdVar, String str) {
        if (gdVar == null) {
            com.xiaomi.channel.commonutils.logger.b.d("[TinyDataManager]: please do not add null mUploader to TinyDataManager.");
        } else if (TextUtils.isEmpty(str)) {
            com.xiaomi.channel.commonutils.logger.b.d("[TinyDataManager]: can not add a provider from unkown resource.");
        } else {
            m1534a().put(str, gdVar);
        }
    }

    public boolean a(gi giVar, String str) {
        if (TextUtils.isEmpty(str)) {
            com.xiaomi.channel.commonutils.logger.b.m1119a("pkgName is null or empty, upload ClientUploadDataItem failed.");
            return false;
        }
        if (com.xiaomi.push.service.az.a(giVar, false)) {
            return false;
        }
        if (TextUtils.isEmpty(giVar.d())) {
            giVar.f(com.xiaomi.push.service.az.a());
        }
        giVar.g(str);
        com.xiaomi.push.service.ba.a(this.f590a, giVar);
        return true;
    }
}
