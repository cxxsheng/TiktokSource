package com.xiaomi.push;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class ar {
    public int a;

    /* renamed from: a, reason: collision with other field name */
    public String f228a;

    /* renamed from: a, reason: collision with other field name */
    public Map<String, String> f229a = new HashMap();

    public String a() {
        return this.f228a;
    }

    public String toString() {
        return String.format("resCode = %1$d, headers = %2$s, response = %3$s", Integer.valueOf(this.a), this.f229a.toString(), this.f228a);
    }
}
