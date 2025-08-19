package com.xiaomi.push.service;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import com.xiaomi.push.g;
import com.xiaomi.push.service.ag;

/* loaded from: classes3.dex */
public class a {
    public static final SparseArray<ag.a<String, String, String>> a = new SparseArray<ag.a<String, String, String>>(6) { // from class: com.xiaomi.push.service.a.1
        {
            put(1, ag.g);
            put(2, ag.f);
            put(4, ag.e);
            put(8, ag.b);
            put(16, ag.c);
            put(32, ag.h);
        }
    };

    public static Bundle a(String str) {
        return ag.a(com.xiaomi.push.q.m1712a(), str, (String) null);
    }

    public static int a(String str, int i) {
        return ag.a(com.xiaomi.push.q.m1712a(), str, null, a.get(i));
    }

    public static int a(Context context, String str) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = 0;
        if (context != null && !TextUtils.isEmpty(str)) {
            g.b bVarA = com.xiaomi.push.g.a(context, str, true);
            if (bVarA == g.b.ALLOWED) {
                i5 = 1;
            } else if (bVarA == g.b.NOT_ALLOWED) {
                i5 = 2;
            }
            int i6 = 32;
            int i7 = 8;
            if (ag.a()) {
                Bundle bundleA = a(str);
                ag.a<String, String, String> aVar = ag.g;
                if (bundleA.containsKey(aVar.c)) {
                    if (bundleA.getBoolean(aVar.c)) {
                        i7 = 4;
                    }
                    i5 |= i7;
                }
                ag.a<String, String, String> aVar2 = ag.e;
                if (bundleA.containsKey(aVar2.c)) {
                    if (bundleA.getBoolean(aVar2.c)) {
                        i6 = 16;
                    }
                    i5 |= i6;
                }
                ag.a<String, String, String> aVar3 = ag.f;
                if (bundleA.containsKey(aVar3.c)) {
                    if (bundleA.getBoolean(aVar3.c)) {
                        i4 = 64;
                    } else {
                        i4 = 128;
                    }
                    i5 |= i4;
                }
                ag.a<String, String, String> aVar4 = ag.b;
                if (bundleA.containsKey(aVar4.c)) {
                    if (bundleA.getBoolean(aVar4.c)) {
                        i3 = 256;
                    } else {
                        i3 = 512;
                    }
                    i5 |= i3;
                }
                ag.a<String, String, String> aVar5 = ag.c;
                if (bundleA.containsKey(aVar5.c)) {
                    if (bundleA.getBoolean(aVar5.c)) {
                        i2 = 1024;
                    } else {
                        i2 = 2048;
                    }
                    i5 |= i2;
                }
                ag.a<String, String, String> aVar6 = ag.h;
                if (bundleA.containsKey(aVar6.c)) {
                    if (bundleA.getBoolean(aVar6.c)) {
                        i = 4096;
                    } else {
                        i = 8192;
                    }
                    return i5 | i;
                }
                return i5;
            }
            int iA = a(str, 1);
            if (iA == 1) {
                i5 |= 4;
            } else if (iA == 0) {
                i5 |= 8;
            }
            int iA2 = a(str, 4);
            if (iA2 == 1) {
                i5 |= 16;
            } else if (iA2 == 0) {
                i5 |= 32;
            }
            int iA3 = a(str, 2);
            if (iA3 == 1) {
                i5 |= 64;
            } else if (iA3 == 0) {
                i5 |= 128;
            }
            int iA4 = a(str, 8);
            if (iA4 == 1) {
                i5 |= 256;
            } else if (iA4 == 0) {
                i5 |= 512;
            }
            int iA5 = a(str, 16);
            if (iA5 == 1) {
                i5 |= 1024;
            } else if (iA5 == 0) {
                i5 |= 2048;
            }
            int iA6 = a(str, 32);
            if (iA6 == 1) {
                return i5 | 4096;
            }
            if (iA6 != 0) {
                return i5;
            }
            return i5 | 8192;
        }
        com.xiaomi.channel.commonutils.logger.b.m1119a("context | packageName must not be null");
        return 0;
    }
}
