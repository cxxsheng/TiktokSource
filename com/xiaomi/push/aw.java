package com.xiaomi.push;

import java.util.LinkedList;

/* loaded from: classes3.dex */
public class aw {
    public LinkedList<a> a = new LinkedList<>();

    public static class a {
        public static final aw a = new aw();

        /* renamed from: a, reason: collision with other field name */
        public int f234a;

        /* renamed from: a, reason: collision with other field name */
        public Object f235a;

        /* renamed from: a, reason: collision with other field name */
        public String f236a;

        public a(int i, Object obj) {
            this.f234a = i;
            this.f235a = obj;
        }
    }

    public static aw a() {
        return a.a;
    }

    /* renamed from: a, reason: collision with other method in class */
    public synchronized int m1233a() {
        return this.a.size();
    }

    /* renamed from: a, reason: collision with other method in class */
    private void m1232a() {
        if (this.a.size() > 100) {
            this.a.removeFirst();
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public synchronized LinkedList<a> m1234a() {
        LinkedList<a> linkedList;
        linkedList = this.a;
        this.a = new LinkedList<>();
        return linkedList;
    }

    public synchronized void a(Object obj) {
        this.a.add(new a(0, obj));
        m1232a();
    }
}
