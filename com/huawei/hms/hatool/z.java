package com.huawei.hms.hatool;

import O.O;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes3.dex */
public class z {
    public boolean a = false;
    public int b = 4;

    public static String a() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FormalHASDK_2.2.0.313");
        sb.append(k1.a());
        return StringBuilderCache.release(sb);
    }

    public void a(int i) {
        System.lineSeparator();
        System.lineSeparator();
        a();
        System.lineSeparator();
        this.b = i;
        this.a = true;
    }

    public void a(int i, String str, String str2) {
    }

    public void b(int i, String str, String str2) {
        new StringBuilder();
        a(i, "FormalHASDK", O.C(str, "=> ", str2));
    }

    public boolean b(int i) {
        return this.a && i >= this.b;
    }
}
