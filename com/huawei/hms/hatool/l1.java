package com.huawei.hms.hatool;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;

/* loaded from: classes3.dex */
public abstract class l1 {
    public static j1 a;

    public static synchronized j1 a() {
        if (a == null) {
            a = o1.c().b();
        }
        return a;
    }

    public static void a(int i, String str, LinkedHashMap<String, String> linkedHashMap) {
        if (a() == null || !w0.b().a()) {
            return;
        }
        if (i == 1 || i == 0) {
            a.a(i, str, linkedHashMap);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Data type no longer collects range.type: ");
        sb.append(i);
        y.d("hmsSdk", StringBuilderCache.release(sb));
    }

    public static void a(Context context, String str, String str2) {
        if (a() != null) {
            a.a(context, str, str2);
        }
    }

    public static boolean b() {
        return o1.c().a();
    }

    public static void c() {
        if (a() == null || !w0.b().a()) {
            return;
        }
        a.a(-1);
    }
}
