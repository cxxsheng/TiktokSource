package com.xiaomi.push;

/* loaded from: classes3.dex */
public enum gl {
    INT(1),
    LONG(2),
    STRING(3),
    BOOLEAN(4);


    /* renamed from: a, reason: collision with other field name */
    public final int f618a;

    public static gl a(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return null;
                    }
                    return BOOLEAN;
                }
                return STRING;
            }
            return LONG;
        }
        return INT;
    }

    gl(int i) {
        this.f618a = i;
    }
}
