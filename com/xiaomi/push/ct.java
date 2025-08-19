package com.xiaomi.push;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes3.dex */
public class ct {
    public int a;

    /* renamed from: a, reason: collision with other field name */
    public long f319a;
    public int b;

    /* renamed from: b, reason: collision with other field name */
    public long f320b;
    public int c;

    /* renamed from: c, reason: collision with other field name */
    public long f321c;
    public int d;

    /* renamed from: d, reason: collision with other field name */
    public long f322d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;

    public int e() {
        return this.e;
    }

    public int f() {
        return this.f;
    }

    public int g() {
        return this.g;
    }

    public int h() {
        return this.h;
    }

    public int i() {
        return this.i;
    }

    public int j() {
        return this.j;
    }

    public int a() {
        return this.a;
    }

    public int b() {
        return this.b;
    }

    public int c() {
        return this.c;
    }

    public int d() {
        return this.d;
    }

    /* renamed from: a, reason: collision with other method in class */
    public long m1328a() {
        return this.f319a;
    }

    /* renamed from: b, reason: collision with other method in class */
    public long m1329b() {
        return this.f320b;
    }

    /* renamed from: c, reason: collision with other method in class */
    public long m1330c() {
        return this.f321c;
    }

    /* renamed from: d, reason: collision with other method in class */
    public long m1331d() {
        return this.f322d;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PowerStatsModel{offUpCount=");
        sb.append(this.a);
        sb.append(", offDownCount=");
        sb.append(this.b);
        sb.append(", offPingCount=");
        sb.append(this.c);
        sb.append(", offPongCount=");
        sb.append(this.d);
        sb.append(", offDuration=");
        sb.append(this.f319a);
        sb.append(", onUpCount=");
        sb.append(this.e);
        sb.append(", onDownCount=");
        sb.append(this.f);
        sb.append(", onPingCount=");
        sb.append(this.g);
        sb.append(", onPongCount=");
        sb.append(this.h);
        sb.append(", onDuration=");
        sb.append(this.f320b);
        sb.append(", startTime=");
        sb.append(this.f321c);
        sb.append(", endTime=");
        sb.append(this.f322d);
        sb.append(", xmsfVc=");
        sb.append(this.i);
        sb.append(", androidVc=");
        sb.append(this.j);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void a(long j) {
        this.f319a = j;
    }

    public void b(long j) {
        this.f320b = j;
    }

    public void c(long j) {
        this.f321c = j;
    }

    public void d(long j) {
        this.f322d = j;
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

    public void h(int i) {
        this.h = i;
    }

    public void i(int i) {
        this.i = i;
    }

    public void j(int i) {
        this.j = i;
    }

    public void a(int i) {
        this.a = i;
    }

    public void b(int i) {
        this.b = i;
    }

    public void c(int i) {
        this.c = i;
    }

    public void d(int i) {
        this.d = i;
    }
}
