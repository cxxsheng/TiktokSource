package com.huawei.hms.kit.awareness.barrier.internal.type;

/* loaded from: classes43.dex */
public final class c {
    public static boolean a(int i) {
        return i == 2 || i == 3 || i == 4;
    }

    public static String b(int i) {
        return i != 2 ? i != 3 ? i != 4 ? "unknown" : "keeping" : "ending" : "beginning";
    }
}
