package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;

/* loaded from: classes3.dex */
public class am implements ah {
    public static volatile am a;

    /* renamed from: a, reason: collision with other field name */
    public int f218a = al.a;

    /* renamed from: a, reason: collision with other field name */
    public ah f219a;

    private String a(String str) {
        return str == null ? "" : str;
    }

    public void a() {
    }

    public String b() {
        return null;
    }

    public String c() {
        return null;
    }

    public String d() {
        return null;
    }

    @Override // com.xiaomi.push.ah
    /* renamed from: a */
    public boolean mo1211a() {
        return this.f219a.mo1211a();
    }

    @Override // com.xiaomi.push.ah
    /* renamed from: a */
    public String mo1210a() {
        return a(this.f219a.mo1210a());
    }

    public am(Context context) {
        this.f219a = al.a(context);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create id manager is: ");
        sb.append(this.f218a);
        com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
    }

    public static am a(Context context) {
        if (a == null) {
            synchronized (am.class) {
                if (a == null) {
                    a = new am(context.getApplicationContext());
                }
            }
        }
        return a;
    }

    public void a(Map<String, String> map) {
        if (map == null) {
            return;
        }
        String strB = b();
        if (!TextUtils.isEmpty(strB)) {
            map.put("udid", strB);
        }
        String strMo1210a = mo1210a();
        if (!TextUtils.isEmpty(strMo1210a)) {
            map.put("oaid", strMo1210a);
        }
        String strC = c();
        if (!TextUtils.isEmpty(strC)) {
            map.put("vaid", strC);
        }
        String strD = d();
        if (!TextUtils.isEmpty(strD)) {
            map.put("aaid", strD);
        }
        map.put("oaid_type", String.valueOf(this.f218a));
    }
}
