package com.xiaomi.push;

/* loaded from: classes3.dex */
public enum gk {
    MISC_CONFIG(1),
    PLUGIN_CONFIG(2);


    /* renamed from: a, reason: collision with other field name */
    public final int f616a;

    public int a() {
        return this.f616a;
    }

    public static gk a(int i) {
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            return PLUGIN_CONFIG;
        }
        return MISC_CONFIG;
    }

    gk(int i) {
        this.f616a = i;
    }
}
