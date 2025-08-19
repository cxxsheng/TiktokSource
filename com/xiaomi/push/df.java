package com.xiaomi.push;

/* loaded from: classes3.dex */
public class df {
    public static volatile df a;

    /* renamed from: a, reason: collision with other field name */
    public de f359a;

    /* renamed from: a, reason: collision with other method in class */
    public de m1343a() {
        return this.f359a;
    }

    public static df a() {
        if (a == null) {
            synchronized (df.class) {
                if (a == null) {
                    a = new df();
                }
            }
        }
        return a;
    }

    public void a(de deVar) {
        this.f359a = deVar;
    }
}
