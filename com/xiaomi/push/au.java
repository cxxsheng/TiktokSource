package com.xiaomi.push;

import android.net.NetworkInfo;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public class au {
    public final NetworkInfo a;

    /* renamed from: a, reason: collision with other field name */
    public final ConcurrentHashMap<String, Object> f232a = new ConcurrentHashMap<>();

    public int a() {
        return ((Integer) a("getType")).intValue();
    }

    public int b() {
        return ((Integer) a("getSubtype")).intValue();
    }

    /* renamed from: a, reason: collision with other method in class */
    public NetworkInfo.DetailedState m1226a() {
        return (NetworkInfo.DetailedState) a("getDetailedState");
    }

    /* renamed from: b, reason: collision with other method in class */
    public String m1230b() {
        return (String) a("getSubtypeName");
    }

    /* renamed from: a, reason: collision with other method in class */
    public String m1228a() {
        return (String) a("getTypeName");
    }

    /* renamed from: a, reason: collision with other method in class */
    public NetworkInfo.State m1227a() {
        return (NetworkInfo.State) a("getState");
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m1229a() {
        return ((Boolean) a("isConnected")).booleanValue();
    }

    public au(NetworkInfo networkInfo) {
        this.a = networkInfo;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private <T> T a(java.lang.String r3) {
        /*
            r2 = this;
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> r0 = r2.f232a
            boolean r0 = r0.containsKey(r3)
            if (r0 != 0) goto Laf
            monitor-enter(r3)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> r0 = r2.f232a     // Catch: java.lang.Throwable -> Lac
            boolean r0 = r0.contains(r3)     // Catch: java.lang.Throwable -> Lac
            if (r0 != 0) goto Laa
            int r0 = r3.hashCode()     // Catch: java.lang.Throwable -> Lac
            switch(r0) {
                case -830707388: goto L55;
                case -75106384: goto L4b;
                case -66906641: goto L41;
                case 599209215: goto L37;
                case 711698955: goto L2d;
                case 1401392731: goto L23;
                case 1965583067: goto L19;
                default: goto L18;
            }     // Catch: java.lang.Throwable -> Lac
        L18:
            goto L5e
        L19:
            java.lang.String r0 = "getState"
            boolean r0 = r3.equals(r0)     // Catch: java.lang.Throwable -> Lac
            if (r0 == 0) goto L5e
            r0 = 5
            goto L61
        L23:
            java.lang.String r0 = "getTypeName"
            boolean r0 = r3.equals(r0)     // Catch: java.lang.Throwable -> Lac
            if (r0 == 0) goto L5e
            r0 = 1
            goto L61
        L2d:
            java.lang.String r0 = "getDetailedState"
            boolean r0 = r3.equals(r0)     // Catch: java.lang.Throwable -> Lac
            if (r0 == 0) goto L5e
            r0 = 6
            goto L61
        L37:
            java.lang.String r0 = "isConnected"
            boolean r0 = r3.equals(r0)     // Catch: java.lang.Throwable -> Lac
            if (r0 == 0) goto L5e
            r0 = 4
            goto L61
        L41:
            java.lang.String r0 = "getSubtypeName"
            boolean r0 = r3.equals(r0)     // Catch: java.lang.Throwable -> Lac
            if (r0 == 0) goto L5e
            r0 = 3
            goto L61
        L4b:
            java.lang.String r0 = "getType"
            boolean r0 = r3.equals(r0)     // Catch: java.lang.Throwable -> Lac
            if (r0 == 0) goto L5e
            r0 = 0
            goto L61
        L55:
            java.lang.String r0 = "getSubtype"
            boolean r0 = r3.equals(r0)     // Catch: java.lang.Throwable -> Lac
            if (r0 == 0) goto L5e
            goto L60
        L5e:
            r0 = -1
            goto L61
        L60:
            r0 = 2
        L61:
            switch(r0) {
                case 0: goto L9a;
                case 1: goto L93;
                case 2: goto L88;
                case 3: goto L81;
                case 4: goto L76;
                case 5: goto L6f;
                case 6: goto L68;
                default: goto L64;
            }     // Catch: java.lang.Throwable -> Lac
        L64:
            r1 = 0
        L65:
            if (r1 == 0) goto Laa
            goto La5
        L68:
            android.net.NetworkInfo r0 = r2.a     // Catch: java.lang.Throwable -> Lac
            android.net.NetworkInfo$DetailedState r1 = r0.getDetailedState()     // Catch: java.lang.Throwable -> Lac
            goto L65
        L6f:
            android.net.NetworkInfo r0 = r2.a     // Catch: java.lang.Throwable -> Lac
            android.net.NetworkInfo$State r1 = r0.getState()     // Catch: java.lang.Throwable -> Lac
            goto L65
        L76:
            android.net.NetworkInfo r0 = r2.a     // Catch: java.lang.Throwable -> Lac
            boolean r0 = r0.isConnected()     // Catch: java.lang.Throwable -> Lac
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Throwable -> Lac
            goto L65
        L81:
            android.net.NetworkInfo r0 = r2.a     // Catch: java.lang.Throwable -> Lac
            java.lang.String r1 = r0.getSubtypeName()     // Catch: java.lang.Throwable -> Lac
            goto L65
        L88:
            android.net.NetworkInfo r0 = r2.a     // Catch: java.lang.Throwable -> Lac
            int r0 = r0.getSubtype()     // Catch: java.lang.Throwable -> Lac
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> Lac
            goto L65
        L93:
            android.net.NetworkInfo r0 = r2.a     // Catch: java.lang.Throwable -> Lac
            java.lang.String r1 = r0.getTypeName()     // Catch: java.lang.Throwable -> Lac
            goto L65
        L9a:
            android.net.NetworkInfo r0 = r2.a     // Catch: java.lang.Throwable -> Lac
            int r0 = r0.getType()     // Catch: java.lang.Throwable -> Lac
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> Lac
            goto L65
        La5:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> r0 = r2.f232a     // Catch: java.lang.Throwable -> Lac
            r0.put(r3, r1)     // Catch: java.lang.Throwable -> Lac
        Laa:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> Lac
            goto Laf
        Lac:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> Lac
            throw r0
        Laf:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> r0 = r2.f232a
            java.lang.Object r0 = r0.get(r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.au.a(java.lang.String):java.lang.Object");
    }
}
