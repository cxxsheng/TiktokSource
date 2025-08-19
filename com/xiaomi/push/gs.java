package com.xiaomi.push;

/* loaded from: classes3.dex */
public enum gs {
    RegIdExpired(0),
    PackageUnregistered(1),
    Init(2);


    /* renamed from: a, reason: collision with other field name */
    public final int f676a;

    public int a() {
        return this.f676a;
    }

    public static gs a(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return null;
                }
                return Init;
            }
            return PackageUnregistered;
        }
        return RegIdExpired;
    }

    gs(int i) {
        this.f676a = i;
    }
}
