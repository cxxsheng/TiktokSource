package com.vivo.push.h;

import java.util.ArrayList;

/* loaded from: classes43.dex */
public final class a {
    public static String[] a = {"com.vivo.pushservice", "com.vivo.pushdemo.test", "com.vivo.sdk.test"};
    public ArrayList<String> b;

    /* renamed from: com.vivo.push.h.a$a, reason: collision with other inner class name */
    public static class C0478a {
        public static a a = new a(0);
    }

    public static a a() {
        return C0478a.a;
    }

    public a() {
        this.b = new ArrayList<>();
    }

    public final boolean b() {
        ArrayList<String> arrayList = this.b;
        if (arrayList != null && arrayList.size() != 0) {
            return true;
        }
        return false;
    }

    public /* synthetic */ a(byte b) {
        this();
    }
}
