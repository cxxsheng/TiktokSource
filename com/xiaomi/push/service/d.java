package com.xiaomi.push.service;

import android.app.Notification;
import android.content.Context;
import android.os.SystemClock;
import android.service.notification.StatusBarNotification;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes3.dex */
public class d {
    public static List<a> a = new CopyOnWriteArrayList();

    public static void a() {
        for (int size = a.size() - 1; size >= 0; size--) {
            a aVar = a.get(size);
            if (SystemClock.elapsedRealtime() - aVar.f1075a > 5000) {
                a.remove(aVar);
            }
        }
        if (a.size() > 10) {
            a.remove(0);
        }
    }

    public static void a(a aVar) {
        a.add(aVar);
        a();
    }

    public static void a(Context context, StatusBarNotification statusBarNotification, int i) {
        if (com.xiaomi.push.j.m1703a(context) && i > 0 && statusBarNotification != null) {
            a(new a(statusBarNotification.getKey(), SystemClock.elapsedRealtime(), i, ag.m1769a(statusBarNotification.getNotification())));
        }
    }

    public static class a {
        public final int a;

        /* renamed from: a, reason: collision with other field name */
        public final long f1075a;

        /* renamed from: a, reason: collision with other field name */
        public final String f1076a;

        /* renamed from: a, reason: collision with other field name */
        public final Notification.Action[] f1077a;

        public a(String str, long j, int i, Notification.Action[] actionArr) {
            this.f1076a = str;
            this.f1075a = j;
            this.a = i;
            this.f1077a = actionArr;
        }
    }
}
