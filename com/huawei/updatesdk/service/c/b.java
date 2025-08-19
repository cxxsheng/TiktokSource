package com.huawei.updatesdk.service.c;

import com.huawei.updatesdk.service.c.c;
import java.io.Serializable;
import java.util.Comparator;

/* loaded from: classes3.dex */
public class b implements Serializable, Comparator<b> {
    public int a;
    public boolean c;
    public String d;
    public String e;
    public c.a b = c.a.NOT_HANDLER;
    public c.b f = c.b.INSTALL;
    public int g = -1;

    public b() {
    }

    public b(String str, String str2) {
        b(str2);
        a(str);
    }

    @Override // java.util.Comparator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(b bVar, b bVar2) {
        return (!bVar.a() && bVar.b() > bVar2.b()) ? 1 : -1;
    }

    public void a(int i) {
        this.a = i;
    }

    public void a(c.a aVar) {
        this.b = (c.a) com.huawei.updatesdk.service.e.a.a(aVar);
    }

    public void a(c.b bVar) {
        this.f = bVar;
    }

    public void a(String str) {
        this.d = str;
    }

    public void a(boolean z) {
        this.c = z;
    }

    public boolean a() {
        return b() == -1;
    }

    public int b() {
        return this.a;
    }

    public void b(int i) {
        this.g = i;
    }

    public void b(String str) {
        this.e = str;
    }

    public String c() {
        return this.d;
    }

    public String d() {
        return this.e;
    }

    public c.b e() {
        return this.f;
    }

    public int f() {
        return this.g;
    }
}
