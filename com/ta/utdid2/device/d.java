package com.ta.utdid2.device;

import com.ta.a.c.g;

/* loaded from: classes3.dex */
public class d {
    public static boolean a(com.ta.a.b.a aVar) {
        String str;
        try {
            str = new String(aVar.data, "UTF-8");
        } catch (Exception e) {
            str = "";
            g.m1044a("", e);
        }
        if (!com.ta.a.b.a.a(str, aVar.f82a)) {
            return false;
        }
        return b.a(b.a(str).d);
    }
}
