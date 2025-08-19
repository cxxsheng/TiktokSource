package com.xiaomi.push;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes3.dex */
public class cn {
    public int a;

    /* renamed from: a, reason: collision with other field name */
    public long f305a;

    /* renamed from: a, reason: collision with other field name */
    public String f306a;
    public int b;

    /* renamed from: b, reason: collision with other field name */
    public long f307b;

    /* renamed from: b, reason: collision with other field name */
    public String f308b;
    public int c;

    /* renamed from: c, reason: collision with other field name */
    public long f309c;
    public int d;

    /* renamed from: d, reason: collision with other field name */
    public long f310d;
    public int e;
    public int f;
    public int g;

    /* renamed from: b, reason: collision with other method in class */
    public String m1320b() {
        return this.f308b;
    }

    public int e() {
        return this.e;
    }

    public int f() {
        return this.f;
    }

    public int g() {
        return this.g;
    }

    public int c() {
        return this.c;
    }

    public int d() {
        return this.d;
    }

    /* renamed from: a, reason: collision with other method in class */
    public String m1318a() {
        return this.f306a;
    }

    /* renamed from: c, reason: collision with other method in class */
    public long m1321c() {
        return this.f309c;
    }

    /* renamed from: d, reason: collision with other method in class */
    public long m1322d() {
        return this.f310d;
    }

    public int a() {
        return this.a;
    }

    public int b() {
        return this.b;
    }

    /* renamed from: a, reason: collision with other method in class */
    public long m1317a() {
        return this.f305a;
    }

    /* renamed from: b, reason: collision with other method in class */
    public long m1319b() {
        return this.f307b;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DisconnectStatsModel{count=");
        sb.append(this.a);
        sb.append(", host='");
        sb.append(this.f306a);
        sb.append('\'');
        sb.append(", netState=");
        sb.append(this.b);
        sb.append(", reason=");
        sb.append(this.c);
        sb.append(", pingInterval=");
        sb.append(this.f305a);
        sb.append(", netType=");
        sb.append(this.d);
        sb.append(", wifiDigest='");
        sb.append(this.f308b);
        sb.append('\'');
        sb.append(", connectedNetType=");
        sb.append(this.e);
        sb.append(", duration=");
        sb.append(this.f307b);
        sb.append(", disconnectionTime=");
        sb.append(this.f309c);
        sb.append(", reconnectionTime=");
        sb.append(this.f310d);
        sb.append(", xmsfVc=");
        sb.append(this.f);
        sb.append(", androidVc=");
        sb.append(this.g);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void a(long j) {
        this.f305a = j;
    }

    public void c(long j) {
        this.f309c = j;
    }

    public void d(long j) {
        this.f310d = j;
    }

    public void e(int i) {
        this.e = i;
    }

    public void f(int i) {
        this.f = i;
    }

    public void g(int i) {
        this.g = i;
    }

    public void a(int i) {
        this.a = i;
    }

    public void b(long j) {
        this.f307b = j;
    }

    public void c(int i) {
        this.c = i;
    }

    public void d(int i) {
        this.d = i;
    }

    public void a(String str) {
        this.f306a = str;
    }

    public void b(int i) {
        this.b = i;
    }

    public void b(String str) {
        this.f308b = str;
    }
}
