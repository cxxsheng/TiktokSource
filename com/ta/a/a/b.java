package com.ta.a.a;

import android.text.TextUtils;
import com.ta.a.c.f;
import com.ta.a.c.g;

/* loaded from: classes3.dex */
public class b {
    public static String b(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return new String(com.ta.utdid2.a.a.a.encode(f.b(str.getBytes()), 2), "UTF-8");
        } catch (Exception e) {
            g.a("", e, new Object[0]);
            return "";
        }
    }
}
