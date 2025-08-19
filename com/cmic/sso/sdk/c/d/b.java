package com.cmic.sso.sdk.c.d;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes36.dex */
public class b {
    public int a;
    public Map<String, List<String>> b;
    public String c;

    public int a() {
        return this.a;
    }

    public String c() {
        String str = this.c;
        if (str == null) {
            return "";
        }
        return str;
    }

    public Map<String, List<String>> b() {
        Map<String, List<String>> map = this.b;
        if (map == null) {
            return new HashMap();
        }
        return map;
    }

    public boolean d() {
        int i = this.a;
        if (i != 302 && i != 301) {
            return false;
        }
        return true;
    }

    public b(int i, Map<String, List<String>> map, String str) {
        this.a = i;
        this.b = map;
        this.c = str;
    }
}
