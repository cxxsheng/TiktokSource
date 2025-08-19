package com.xiaomi.push;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class dn {

    public static final class a extends e {
        public int a;

        /* renamed from: a, reason: collision with other field name */
        public boolean f367a;
        public int b;

        /* renamed from: b, reason: collision with other field name */
        public boolean f368b;

        /* renamed from: c, reason: collision with other field name */
        public boolean f369c;
        public boolean d;
        public boolean e;
        public boolean f;

        /* renamed from: a, reason: collision with other field name */
        public List<String> f366a = Collections.emptyList();
        public int c = -1;

        /* renamed from: a, reason: collision with other method in class */
        public List<String> m1349a() {
            return this.f366a;
        }

        /* renamed from: b, reason: collision with other method in class */
        public boolean m1351b() {
            return this.f369c;
        }

        public int c() {
            return this.a;
        }

        public int d() {
            return this.b;
        }

        /* renamed from: e, reason: collision with other method in class */
        public boolean m1354e() {
            return this.f;
        }

        public boolean f() {
            return this.e;
        }

        /* renamed from: a, reason: collision with other method in class */
        public boolean m1350a() {
            return this.f367a;
        }

        /* renamed from: c, reason: collision with other method in class */
        public boolean m1352c() {
            return this.f368b;
        }

        /* renamed from: d, reason: collision with other method in class */
        public boolean m1353d() {
            return this.d;
        }

        public int e() {
            return this.f366a.size();
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.c < 0) {
                b();
            }
            return this.c;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iA;
            int iA2 = 0;
            if (m1350a()) {
                iA = c.b(1, c());
            } else {
                iA = 0;
            }
            if (m1352c()) {
                iA += c.a(2, m1351b());
            }
            if (m1353d()) {
                iA += c.a(3, d());
            }
            if (f()) {
                iA += c.a(4, m1354e());
            }
            Iterator<String> it = m1349a().iterator();
            while (it.hasNext()) {
                iA2 += c.a(it.next());
            }
            int size = iA + iA2 + m1349a().size();
            this.c = size;
            return size;
        }

        public a b(int i) {
            this.d = true;
            this.b = i;
            return this;
        }

        public static a b(b bVar) throws d {
            a aVar = new a();
            aVar.a(bVar);
            return aVar;
        }

        @Override // com.xiaomi.push.e
        public /* bridge */ /* synthetic */ e a(b bVar) throws d {
            a(bVar);
            return this;
        }

        public static a a(byte[] bArr) throws d {
            a aVar = new a();
            aVar.a(bArr);
            return aVar;
        }

        public a b(boolean z) {
            this.e = true;
            this.f = z;
            return this;
        }

        public a a(String str) {
            if (str != null) {
                if (this.f366a.isEmpty()) {
                    this.f366a = new ArrayList();
                }
                this.f366a.add(str);
                return this;
            }
            throw null;
        }

        public a a(int i) {
            this.f367a = true;
            this.a = i;
            return this;
        }

        public a a(boolean z) {
            this.f368b = true;
            this.f369c = z;
            return this;
        }

        @Override // com.xiaomi.push.e
        public a a(b bVar) throws d {
            while (true) {
                int iM1237a = bVar.m1237a();
                if (iM1237a != 0) {
                    if (iM1237a != 8) {
                        if (iM1237a != 16) {
                            if (iM1237a != 24) {
                                if (iM1237a != 32) {
                                    if (iM1237a != 42) {
                                        if (!a(bVar, iM1237a)) {
                                            return this;
                                        }
                                    } else {
                                        a(bVar.m1240a());
                                    }
                                } else {
                                    b(bVar.m1243a());
                                }
                            } else {
                                b(bVar.m1246b());
                            }
                        } else {
                            a(bVar.m1243a());
                        }
                    } else {
                        a(bVar.c());
                    }
                } else {
                    return this;
                }
            }
        }

        @Override // com.xiaomi.push.e
        public void a(c cVar) throws IOException {
            if (m1350a()) {
                cVar.m1285b(1, c());
            }
            if (m1352c()) {
                cVar.m1277a(2, m1351b());
            }
            if (m1353d()) {
                cVar.m1272a(3, d());
            }
            if (f()) {
                cVar.m1277a(4, m1354e());
            }
            Iterator<String> it = m1349a().iterator();
            while (it.hasNext()) {
                cVar.m1276a(5, it.next());
            }
        }
    }
}
