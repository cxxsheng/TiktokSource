package com.xiaomi.push;

import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import java.io.IOException;

/* renamed from: com.xiaomi.push.do, reason: invalid class name */
/* loaded from: classes3.dex */
public final class Cdo {

    /* renamed from: com.xiaomi.push.do$a */
    public static final class a extends com.xiaomi.push.e {
        public int a;

        /* renamed from: a, reason: collision with other field name */
        public long f370a;

        /* renamed from: a, reason: collision with other field name */
        public boolean f372a;

        /* renamed from: b, reason: collision with other field name */
        public long f373b;

        /* renamed from: b, reason: collision with other field name */
        public boolean f375b;
        public int c;

        /* renamed from: c, reason: collision with other field name */
        public long f376c;

        /* renamed from: c, reason: collision with other field name */
        public boolean f378c;
        public int d;

        /* renamed from: d, reason: collision with other field name */
        public boolean f380d;

        /* renamed from: e, reason: collision with other field name */
        public boolean f382e;

        /* renamed from: f, reason: collision with other field name */
        public boolean f383f;
        public boolean g;
        public boolean h;
        public boolean i;
        public boolean j;
        public boolean k;
        public boolean l;

        /* renamed from: m, reason: collision with root package name */
        public boolean f14214m;

        /* renamed from: a, reason: collision with other field name */
        public String f371a = "";

        /* renamed from: b, reason: collision with other field name */
        public String f374b = "";

        /* renamed from: c, reason: collision with other field name */
        public String f377c = "";

        /* renamed from: d, reason: collision with other field name */
        public String f379d = "";

        /* renamed from: e, reason: collision with other field name */
        public String f381e = "";
        public int b = 1;
        public String f = "";
        public int e = -1;

        /* renamed from: a, reason: collision with other method in class */
        public String m1357a() {
            return this.f371a;
        }

        /* renamed from: b, reason: collision with other method in class */
        public String m1360b() {
            return this.f374b;
        }

        public int c() {
            return this.a;
        }

        /* renamed from: d, reason: collision with other method in class */
        public String m1365d() {
            return this.f379d;
        }

        /* renamed from: e, reason: collision with other method in class */
        public String m1367e() {
            return this.f381e;
        }

        /* renamed from: f, reason: collision with other method in class */
        public String m1369f() {
            return this.f;
        }

        public boolean g() {
            return this.g;
        }

        public boolean h() {
            return this.h;
        }

        public boolean i() {
            return this.i;
        }

        public boolean j() {
            return this.j;
        }

        public boolean k() {
            return this.k;
        }

        public boolean l() {
            return this.l;
        }

        public boolean m() {
            return this.f14214m;
        }

        @Override // com.xiaomi.push.e
        public a a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            while (true) {
                int iM1237a = bVar.m1237a();
                switch (iM1237a) {
                    case 0:
                        return this;
                    case 8:
                        a(bVar.m1246b());
                        break;
                    case 16:
                        a(bVar.m1247b());
                        break;
                    case 26:
                        a(bVar.m1240a());
                        break;
                    case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                        b(bVar.m1240a());
                        break;
                    case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                        c(bVar.m1240a());
                        break;
                    case 50:
                        d(bVar.m1240a());
                        break;
                    case 58:
                        e(bVar.m1240a());
                        break;
                    case 64:
                        b(bVar.m1246b());
                        break;
                    case 72:
                        c(bVar.m1246b());
                        break;
                    case 80:
                        d(bVar.m1246b());
                        break;
                    case 90:
                        f(bVar.m1240a());
                        break;
                    case BalanceExecutionNormalHighType0.ID /* 96 */:
                        b(bVar.m1247b());
                        break;
                    case 104:
                        c(bVar.m1247b());
                        break;
                    default:
                        if (!a(bVar, iM1237a)) {
                            return this;
                        }
                        break;
                }
            }
        }

        /* renamed from: a, reason: collision with other method in class */
        public boolean m1358a() {
            return this.f372a;
        }

        /* renamed from: b, reason: collision with other method in class */
        public boolean m1361b() {
            return this.f375b;
        }

        /* renamed from: c, reason: collision with other method in class */
        public boolean m1364c() {
            return this.f378c;
        }

        public int d() {
            return this.b;
        }

        public int e() {
            return this.c;
        }

        public int f() {
            return this.d;
        }

        /* renamed from: a, reason: collision with other method in class */
        public long m1355a() {
            return this.f370a;
        }

        /* renamed from: b, reason: collision with other method in class */
        public long m1359b() {
            return this.f373b;
        }

        /* renamed from: c, reason: collision with other method in class */
        public String m1363c() {
            return this.f377c;
        }

        /* renamed from: d, reason: collision with other method in class */
        public boolean m1366d() {
            return this.f380d;
        }

        /* renamed from: e, reason: collision with other method in class */
        public boolean m1368e() {
            return this.f382e;
        }

        /* renamed from: f, reason: collision with other method in class */
        public boolean m1370f() {
            return this.f383f;
        }

        /* renamed from: c, reason: collision with other method in class */
        public long m1362c() {
            return this.f376c;
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.e < 0) {
                b();
            }
            return this.e;
        }

        /* renamed from: a, reason: collision with other method in class */
        public a m1356a() {
            this.f383f = false;
            this.f379d = "";
            return this;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iB = 0;
            if (m1358a()) {
                iB = 0 + com.xiaomi.push.c.a(1, c());
            }
            if (m1361b()) {
                iB += com.xiaomi.push.c.b(2, m1355a());
            }
            if (m1364c()) {
                iB += com.xiaomi.push.c.a(3, m1357a());
            }
            if (m1366d()) {
                iB += com.xiaomi.push.c.a(4, m1360b());
            }
            if (m1368e()) {
                iB += com.xiaomi.push.c.a(5, m1363c());
            }
            if (m1370f()) {
                iB += com.xiaomi.push.c.a(6, m1365d());
            }
            if (g()) {
                iB += com.xiaomi.push.c.a(7, m1367e());
            }
            if (h()) {
                iB += com.xiaomi.push.c.a(8, d());
            }
            if (i()) {
                iB += com.xiaomi.push.c.a(9, e());
            }
            if (j()) {
                iB += com.xiaomi.push.c.a(10, f());
            }
            if (k()) {
                iB += com.xiaomi.push.c.a(11, m1369f());
            }
            if (l()) {
                iB += com.xiaomi.push.c.b(12, m1359b());
            }
            if (m()) {
                iB += com.xiaomi.push.c.b(13, m1362c());
            }
            this.e = iB;
            return iB;
        }

        @Override // com.xiaomi.push.e
        public /* bridge */ /* synthetic */ com.xiaomi.push.e a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            a(bVar);
            return this;
        }

        public a b(String str) {
            this.f380d = true;
            this.f374b = str;
            return this;
        }

        public a d(int i) {
            this.j = true;
            this.d = i;
            return this;
        }

        public a e(String str) {
            this.g = true;
            this.f381e = str;
            return this;
        }

        public a f(String str) {
            this.k = true;
            this.f = str;
            return this;
        }

        public a b(int i) {
            this.h = true;
            this.b = i;
            return this;
        }

        public a c(String str) {
            this.f382e = true;
            this.f377c = str;
            return this;
        }

        public a d(String str) {
            this.f383f = true;
            this.f379d = str;
            return this;
        }

        public a b(long j) {
            this.l = true;
            this.f373b = j;
            return this;
        }

        public a c(int i) {
            this.i = true;
            this.c = i;
            return this;
        }

        public a a(String str) {
            this.f378c = true;
            this.f371a = str;
            return this;
        }

        public a c(long j) {
            this.f14214m = true;
            this.f376c = j;
            return this;
        }

        public a a(int i) {
            this.f372a = true;
            this.a = i;
            return this;
        }

        public a a(long j) {
            this.f375b = true;
            this.f370a = j;
            return this;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) throws IOException {
            if (m1358a()) {
                cVar.m1272a(1, c());
            }
            if (m1361b()) {
                cVar.m1286b(2, m1355a());
            }
            if (m1364c()) {
                cVar.m1276a(3, m1357a());
            }
            if (m1366d()) {
                cVar.m1276a(4, m1360b());
            }
            if (m1368e()) {
                cVar.m1276a(5, m1363c());
            }
            if (m1370f()) {
                cVar.m1276a(6, m1365d());
            }
            if (g()) {
                cVar.m1276a(7, m1367e());
            }
            if (h()) {
                cVar.m1272a(8, d());
            }
            if (i()) {
                cVar.m1272a(9, e());
            }
            if (j()) {
                cVar.m1272a(10, f());
            }
            if (k()) {
                cVar.m1276a(11, m1369f());
            }
            if (l()) {
                cVar.m1286b(12, m1359b());
            }
            if (m()) {
                cVar.m1286b(13, m1362c());
            }
        }
    }

    /* renamed from: com.xiaomi.push.do$b */
    public static final class b extends com.xiaomi.push.e {
        public int a;

        /* renamed from: a, reason: collision with other field name */
        public boolean f384a;
        public int b;

        /* renamed from: b, reason: collision with other field name */
        public boolean f385b;
        public int c;

        /* renamed from: c, reason: collision with other field name */
        public boolean f386c;
        public int d = -1;

        /* renamed from: d, reason: collision with other field name */
        public boolean f387d;
        public boolean e;

        /* renamed from: a, reason: collision with other method in class */
        public boolean m1371a() {
            return this.f385b;
        }

        /* renamed from: b, reason: collision with other method in class */
        public boolean m1372b() {
            return this.f384a;
        }

        public int c() {
            return this.a;
        }

        public int d() {
            return this.b;
        }

        public int e() {
            return this.c;
        }

        /* renamed from: c, reason: collision with other method in class */
        public boolean m1373c() {
            return this.f386c;
        }

        /* renamed from: d, reason: collision with other method in class */
        public boolean m1374d() {
            return this.f387d;
        }

        /* renamed from: e, reason: collision with other method in class */
        public boolean m1375e() {
            return this.e;
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.d < 0) {
                b();
            }
            return this.d;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iA = 0;
            if (m1372b()) {
                iA = 0 + com.xiaomi.push.c.a(1, m1371a());
            }
            if (m1373c()) {
                iA += com.xiaomi.push.c.a(3, c());
            }
            if (m1374d()) {
                iA += com.xiaomi.push.c.a(4, d());
            }
            if (m1375e()) {
                iA += com.xiaomi.push.c.a(5, e());
            }
            this.d = iA;
            return iA;
        }

        @Override // com.xiaomi.push.e
        public /* bridge */ /* synthetic */ com.xiaomi.push.e a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            a(bVar);
            return this;
        }

        public b b(int i) {
            this.f387d = true;
            this.b = i;
            return this;
        }

        public static b a(byte[] bArr) throws com.xiaomi.push.d {
            b bVar = new b();
            bVar.a(bArr);
            return bVar;
        }

        public b c(int i) {
            this.e = true;
            this.c = i;
            return this;
        }

        public b a(int i) {
            this.f386c = true;
            this.a = i;
            return this;
        }

        public b a(boolean z) {
            this.f384a = true;
            this.f385b = z;
            return this;
        }

        @Override // com.xiaomi.push.e
        public b a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            while (true) {
                int iM1237a = bVar.m1237a();
                if (iM1237a != 0) {
                    if (iM1237a != 8) {
                        if (iM1237a != 24) {
                            if (iM1237a != 32) {
                                if (iM1237a != 40) {
                                    if (!a(bVar, iM1237a)) {
                                        return this;
                                    }
                                } else {
                                    c(bVar.m1246b());
                                }
                            } else {
                                b(bVar.m1246b());
                            }
                        } else {
                            a(bVar.m1246b());
                        }
                    } else {
                        a(bVar.m1243a());
                    }
                } else {
                    return this;
                }
            }
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) throws IOException {
            if (m1372b()) {
                cVar.m1277a(1, m1371a());
            }
            if (m1373c()) {
                cVar.m1272a(3, c());
            }
            if (m1374d()) {
                cVar.m1272a(4, d());
            }
            if (m1375e()) {
                cVar.m1272a(5, e());
            }
        }
    }

    /* renamed from: com.xiaomi.push.do$c */
    public static final class c extends com.xiaomi.push.e {

        /* renamed from: a, reason: collision with other field name */
        public boolean f389a;

        /* renamed from: b, reason: collision with other field name */
        public boolean f390b;

        /* renamed from: c, reason: collision with other field name */
        public boolean f391c;

        /* renamed from: d, reason: collision with other field name */
        public boolean f392d;

        /* renamed from: e, reason: collision with other field name */
        public boolean f393e;

        /* renamed from: f, reason: collision with other field name */
        public boolean f394f;

        /* renamed from: a, reason: collision with other field name */
        public String f388a = "";
        public String b = "";
        public String c = "";
        public String d = "";
        public String e = "";
        public String f = "";
        public int a = -1;

        /* renamed from: a, reason: collision with other method in class */
        public String m1376a() {
            return this.f388a;
        }

        /* renamed from: b, reason: collision with other method in class */
        public String m1378b() {
            return this.b;
        }

        public String c() {
            return this.c;
        }

        public String d() {
            return this.d;
        }

        public String e() {
            return this.e;
        }

        public String f() {
            return this.f;
        }

        /* renamed from: a, reason: collision with other method in class */
        public boolean m1377a() {
            return this.f389a;
        }

        /* renamed from: b, reason: collision with other method in class */
        public boolean m1379b() {
            return this.f390b;
        }

        /* renamed from: c, reason: collision with other method in class */
        public boolean m1380c() {
            return this.f391c;
        }

        /* renamed from: d, reason: collision with other method in class */
        public boolean m1381d() {
            return this.f392d;
        }

        /* renamed from: e, reason: collision with other method in class */
        public boolean m1382e() {
            return this.f393e;
        }

        /* renamed from: f, reason: collision with other method in class */
        public boolean m1383f() {
            return this.f394f;
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.a < 0) {
                b();
            }
            return this.a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iA = 0;
            if (m1377a()) {
                iA = 0 + com.xiaomi.push.c.a(1, m1376a());
            }
            if (m1379b()) {
                iA += com.xiaomi.push.c.a(2, m1378b());
            }
            if (m1380c()) {
                iA += com.xiaomi.push.c.a(3, c());
            }
            if (m1381d()) {
                iA += com.xiaomi.push.c.a(4, d());
            }
            if (m1382e()) {
                iA += com.xiaomi.push.c.a(5, e());
            }
            if (m1383f()) {
                iA += com.xiaomi.push.c.a(6, f());
            }
            this.a = iA;
            return iA;
        }

        @Override // com.xiaomi.push.e
        public /* bridge */ /* synthetic */ com.xiaomi.push.e a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            a(bVar);
            return this;
        }

        public c b(String str) {
            this.f390b = true;
            this.b = str;
            return this;
        }

        public c c(String str) {
            this.f391c = true;
            this.c = str;
            return this;
        }

        public c d(String str) {
            this.f392d = true;
            this.d = str;
            return this;
        }

        public c e(String str) {
            this.f393e = true;
            this.e = str;
            return this;
        }

        public c f(String str) {
            this.f394f = true;
            this.f = str;
            return this;
        }

        public c a(String str) {
            this.f389a = true;
            this.f388a = str;
            return this;
        }

        @Override // com.xiaomi.push.e
        public c a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            while (true) {
                int iM1237a = bVar.m1237a();
                if (iM1237a != 0) {
                    if (iM1237a != 10) {
                        if (iM1237a != 18) {
                            if (iM1237a != 26) {
                                if (iM1237a != 34) {
                                    if (iM1237a != 42) {
                                        if (iM1237a != 50) {
                                            if (!a(bVar, iM1237a)) {
                                                return this;
                                            }
                                        } else {
                                            f(bVar.m1240a());
                                        }
                                    } else {
                                        e(bVar.m1240a());
                                    }
                                } else {
                                    d(bVar.m1240a());
                                }
                            } else {
                                c(bVar.m1240a());
                            }
                        } else {
                            b(bVar.m1240a());
                        }
                    } else {
                        a(bVar.m1240a());
                    }
                } else {
                    return this;
                }
            }
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) throws IOException {
            if (m1377a()) {
                cVar.m1276a(1, m1376a());
            }
            if (m1379b()) {
                cVar.m1276a(2, m1378b());
            }
            if (m1380c()) {
                cVar.m1276a(3, c());
            }
            if (m1381d()) {
                cVar.m1276a(4, d());
            }
            if (m1382e()) {
                cVar.m1276a(5, e());
            }
            if (m1383f()) {
                cVar.m1276a(6, f());
            }
        }
    }

    /* renamed from: com.xiaomi.push.do$d */
    public static final class d extends com.xiaomi.push.e {

        /* renamed from: a, reason: collision with other field name */
        public boolean f396a;

        /* renamed from: b, reason: collision with other field name */
        public boolean f397b;

        /* renamed from: c, reason: collision with other field name */
        public boolean f398c;
        public boolean d;
        public boolean e;

        /* renamed from: a, reason: collision with other field name */
        public String f395a = "";
        public String b = "";
        public String c = "";
        public int a = -1;

        /* renamed from: a, reason: collision with other method in class */
        public String m1384a() {
            return this.f395a;
        }

        /* renamed from: b, reason: collision with other method in class */
        public String m1386b() {
            return this.b;
        }

        /* renamed from: c, reason: collision with other method in class */
        public boolean m1388c() {
            return this.f398c;
        }

        public boolean d() {
            return this.d;
        }

        public boolean e() {
            return this.e;
        }

        /* renamed from: a, reason: collision with other method in class */
        public boolean m1385a() {
            return this.f397b;
        }

        /* renamed from: b, reason: collision with other method in class */
        public boolean m1387b() {
            return this.f396a;
        }

        public String c() {
            return this.c;
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.a < 0) {
                b();
            }
            return this.a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iA = 0;
            if (m1387b()) {
                iA = 0 + com.xiaomi.push.c.a(1, m1385a());
            }
            if (m1388c()) {
                iA += com.xiaomi.push.c.a(2, m1384a());
            }
            if (d()) {
                iA += com.xiaomi.push.c.a(3, m1386b());
            }
            if (e()) {
                iA += com.xiaomi.push.c.a(4, c());
            }
            this.a = iA;
            return iA;
        }

        @Override // com.xiaomi.push.e
        public /* bridge */ /* synthetic */ com.xiaomi.push.e a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            a(bVar);
            return this;
        }

        public d b(String str) {
            this.d = true;
            this.b = str;
            return this;
        }

        public d c(String str) {
            this.e = true;
            this.c = str;
            return this;
        }

        public static d a(byte[] bArr) throws com.xiaomi.push.d {
            d dVar = new d();
            dVar.a(bArr);
            return dVar;
        }

        public d a(String str) {
            this.f398c = true;
            this.f395a = str;
            return this;
        }

        public d a(boolean z) {
            this.f396a = true;
            this.f397b = z;
            return this;
        }

        @Override // com.xiaomi.push.e
        public d a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            while (true) {
                int iM1237a = bVar.m1237a();
                if (iM1237a != 0) {
                    if (iM1237a != 8) {
                        if (iM1237a != 18) {
                            if (iM1237a != 26) {
                                if (iM1237a != 34) {
                                    if (!a(bVar, iM1237a)) {
                                        return this;
                                    }
                                } else {
                                    c(bVar.m1240a());
                                }
                            } else {
                                b(bVar.m1240a());
                            }
                        } else {
                            a(bVar.m1240a());
                        }
                    } else {
                        a(bVar.m1243a());
                    }
                } else {
                    return this;
                }
            }
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) throws IOException {
            if (m1387b()) {
                cVar.m1277a(1, m1385a());
            }
            if (m1388c()) {
                cVar.m1276a(2, m1384a());
            }
            if (d()) {
                cVar.m1276a(3, m1386b());
            }
            if (e()) {
                cVar.m1276a(4, c());
            }
        }
    }

    /* renamed from: com.xiaomi.push.do$e */
    public static final class e extends com.xiaomi.push.e {
        public int a;

        /* renamed from: a, reason: collision with other field name */
        public com.xiaomi.push.a f399a;

        /* renamed from: a, reason: collision with other field name */
        public b f400a;

        /* renamed from: a, reason: collision with other field name */
        public boolean f402a;
        public int b;

        /* renamed from: b, reason: collision with other field name */
        public com.xiaomi.push.a f403b;

        /* renamed from: b, reason: collision with other field name */
        public boolean f405b;
        public int c;

        /* renamed from: c, reason: collision with other field name */
        public boolean f407c;
        public int d;

        /* renamed from: d, reason: collision with other field name */
        public boolean f409d;
        public int e;

        /* renamed from: e, reason: collision with other field name */
        public boolean f411e;

        /* renamed from: f, reason: collision with other field name */
        public boolean f412f;
        public boolean g;
        public boolean h;
        public boolean i;
        public boolean j;
        public boolean k;
        public boolean l;

        /* renamed from: m, reason: collision with root package name */
        public boolean f14215m;

        /* renamed from: a, reason: collision with other field name */
        public String f401a = "";

        /* renamed from: b, reason: collision with other field name */
        public String f404b = "";

        /* renamed from: c, reason: collision with other field name */
        public String f406c = "";

        /* renamed from: d, reason: collision with other field name */
        public String f408d = "";

        /* renamed from: e, reason: collision with other field name */
        public String f410e = "";
        public String f = "";

        /* renamed from: a, reason: collision with other method in class */
        public String m1391a() {
            return this.f401a;
        }

        /* renamed from: b, reason: collision with other method in class */
        public com.xiaomi.push.a m1393b() {
            return this.f403b;
        }

        /* renamed from: c, reason: collision with other method in class */
        public String m1396c() {
            return this.f406c;
        }

        /* renamed from: d, reason: collision with other method in class */
        public String m1398d() {
            return this.f408d;
        }

        /* renamed from: e, reason: collision with other method in class */
        public String m1400e() {
            return this.f410e;
        }

        /* renamed from: f, reason: collision with other method in class */
        public String m1402f() {
            return this.f;
        }

        public boolean g() {
            return this.g;
        }

        public boolean h() {
            return this.h;
        }

        public boolean i() {
            return this.i;
        }

        public boolean j() {
            return this.j;
        }

        public boolean k() {
            return this.k;
        }

        public boolean l() {
            return this.l;
        }

        public boolean m() {
            return this.f14215m;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) throws IOException {
            if (m1392a()) {
                cVar.m1285b(1, c());
            }
            if (m1395b()) {
                cVar.m1276a(2, m1391a());
            }
            if (m1397c()) {
                cVar.m1276a(3, m1394b());
            }
            if (m1399d()) {
                cVar.m1276a(4, m1396c());
            }
            if (m1401e()) {
                cVar.m1272a(5, d());
            }
            if (m1403f()) {
                cVar.m1276a(6, m1398d());
            }
            if (g()) {
                cVar.m1276a(7, m1400e());
            }
            if (h()) {
                cVar.m1276a(8, m1402f());
            }
            if (i()) {
                cVar.m1275a(9, (com.xiaomi.push.e) m1390a());
            }
            if (j()) {
                cVar.m1272a(10, e());
            }
            if (k()) {
                cVar.m1274a(11, m1389a());
            }
            if (l()) {
                cVar.m1274a(12, m1393b());
            }
            if (m()) {
                cVar.m1272a(13, f());
            }
        }

        @Override // com.xiaomi.push.e
        public e a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            while (true) {
                int iM1237a = bVar.m1237a();
                switch (iM1237a) {
                    case 0:
                        return this;
                    case 8:
                        a(bVar.c());
                        break;
                    case 18:
                        a(bVar.m1240a());
                        break;
                    case 26:
                        b(bVar.m1240a());
                        break;
                    case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                        c(bVar.m1240a());
                        break;
                    case 40:
                        b(bVar.m1246b());
                        break;
                    case 50:
                        d(bVar.m1240a());
                        break;
                    case 58:
                        e(bVar.m1240a());
                        break;
                    case 66:
                        f(bVar.m1240a());
                        break;
                    case 74:
                        b bVar2 = new b();
                        bVar.a(bVar2);
                        a(bVar2);
                        break;
                    case 80:
                        c(bVar.m1246b());
                        break;
                    case 90:
                        a(bVar.m1239a());
                        break;
                    case 98:
                        b(bVar.m1239a());
                        break;
                    case 104:
                        d(bVar.m1246b());
                        break;
                    default:
                        if (!a(bVar, iM1237a)) {
                            return this;
                        }
                        break;
                }
            }
        }

        /* renamed from: a, reason: collision with other method in class */
        public boolean m1392a() {
            return this.f402a;
        }

        /* renamed from: b, reason: collision with other method in class */
        public String m1394b() {
            return this.f404b;
        }

        public int c() {
            return this.a;
        }

        public int d() {
            return this.b;
        }

        public int e() {
            return this.c;
        }

        public int f() {
            return this.d;
        }

        /* renamed from: a, reason: collision with other method in class */
        public com.xiaomi.push.a m1389a() {
            return this.f399a;
        }

        /* renamed from: b, reason: collision with other method in class */
        public boolean m1395b() {
            return this.f405b;
        }

        /* renamed from: c, reason: collision with other method in class */
        public boolean m1397c() {
            return this.f407c;
        }

        /* renamed from: d, reason: collision with other method in class */
        public boolean m1399d() {
            return this.f409d;
        }

        /* renamed from: e, reason: collision with other method in class */
        public boolean m1401e() {
            return this.f411e;
        }

        /* renamed from: f, reason: collision with other method in class */
        public boolean m1403f() {
            return this.f412f;
        }

        public e() {
            com.xiaomi.push.a aVar = com.xiaomi.push.a.a;
            this.f399a = aVar;
            this.f403b = aVar;
            this.e = -1;
        }

        /* renamed from: a, reason: collision with other method in class */
        public b m1390a() {
            return this.f400a;
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.e < 0) {
                b();
            }
            return this.e;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iA = 0;
            if (m1392a()) {
                iA = 0 + com.xiaomi.push.c.b(1, c());
            }
            if (m1395b()) {
                iA += com.xiaomi.push.c.a(2, m1391a());
            }
            if (m1397c()) {
                iA += com.xiaomi.push.c.a(3, m1394b());
            }
            if (m1399d()) {
                iA += com.xiaomi.push.c.a(4, m1396c());
            }
            if (m1401e()) {
                iA += com.xiaomi.push.c.a(5, d());
            }
            if (m1403f()) {
                iA += com.xiaomi.push.c.a(6, m1398d());
            }
            if (g()) {
                iA += com.xiaomi.push.c.a(7, m1400e());
            }
            if (h()) {
                iA += com.xiaomi.push.c.a(8, m1402f());
            }
            if (i()) {
                iA += com.xiaomi.push.c.a(9, (com.xiaomi.push.e) m1390a());
            }
            if (j()) {
                iA += com.xiaomi.push.c.a(10, e());
            }
            if (k()) {
                iA += com.xiaomi.push.c.a(11, m1389a());
            }
            if (l()) {
                iA += com.xiaomi.push.c.a(12, m1393b());
            }
            if (m()) {
                iA += com.xiaomi.push.c.a(13, f());
            }
            this.e = iA;
            return iA;
        }

        public e b(int i) {
            this.f411e = true;
            this.b = i;
            return this;
        }

        public e c(String str) {
            this.f409d = true;
            this.f406c = str;
            return this;
        }

        public e d(String str) {
            this.f412f = true;
            this.f408d = str;
            return this;
        }

        public e e(String str) {
            this.g = true;
            this.f410e = str;
            return this;
        }

        public e f(String str) {
            this.h = true;
            this.f = str;
            return this;
        }

        @Override // com.xiaomi.push.e
        public /* bridge */ /* synthetic */ com.xiaomi.push.e a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            a(bVar);
            return this;
        }

        public e b(String str) {
            this.f407c = true;
            this.f404b = str;
            return this;
        }

        public e c(int i) {
            this.j = true;
            this.c = i;
            return this;
        }

        public e d(int i) {
            this.f14215m = true;
            this.d = i;
            return this;
        }

        public e a(b bVar) {
            if (bVar != null) {
                this.i = true;
                this.f400a = bVar;
                return this;
            }
            throw null;
        }

        public e b(com.xiaomi.push.a aVar) {
            this.l = true;
            this.f403b = aVar;
            return this;
        }

        public e a(int i) {
            this.f402a = true;
            this.a = i;
            return this;
        }

        public e a(com.xiaomi.push.a aVar) {
            this.k = true;
            this.f399a = aVar;
            return this;
        }

        public e a(String str) {
            this.f405b = true;
            this.f401a = str;
            return this;
        }
    }

    /* renamed from: com.xiaomi.push.do$f */
    public static final class f extends com.xiaomi.push.e {

        /* renamed from: a, reason: collision with other field name */
        public b f413a;

        /* renamed from: a, reason: collision with other field name */
        public boolean f415a;

        /* renamed from: b, reason: collision with other field name */
        public boolean f416b;
        public boolean c;

        /* renamed from: a, reason: collision with other field name */
        public String f414a = "";
        public String b = "";
        public int a = -1;

        /* renamed from: a, reason: collision with other method in class */
        public b m1404a() {
            return this.f413a;
        }

        /* renamed from: b, reason: collision with other method in class */
        public String m1407b() {
            return this.b;
        }

        public boolean c() {
            return this.c;
        }

        /* renamed from: a, reason: collision with other method in class */
        public String m1405a() {
            return this.f414a;
        }

        /* renamed from: b, reason: collision with other method in class */
        public boolean m1408b() {
            return this.f416b;
        }

        /* renamed from: a, reason: collision with other method in class */
        public boolean m1406a() {
            return this.f415a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iA = 0;
            if (m1406a()) {
                iA = 0 + com.xiaomi.push.c.a(1, m1405a());
            }
            if (m1408b()) {
                iA += com.xiaomi.push.c.a(2, m1407b());
            }
            if (c()) {
                iA += com.xiaomi.push.c.a(3, (com.xiaomi.push.e) m1404a());
            }
            this.a = iA;
            return iA;
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.a < 0) {
                b();
            }
            return this.a;
        }

        public f b(String str) {
            this.f416b = true;
            this.b = str;
            return this;
        }

        @Override // com.xiaomi.push.e
        public /* bridge */ /* synthetic */ com.xiaomi.push.e a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            a(bVar);
            return this;
        }

        public static f a(byte[] bArr) throws com.xiaomi.push.d {
            f fVar = new f();
            fVar.a(bArr);
            return fVar;
        }

        public f a(b bVar) {
            if (bVar != null) {
                this.c = true;
                this.f413a = bVar;
                return this;
            }
            throw null;
        }

        public f a(String str) {
            this.f415a = true;
            this.f414a = str;
            return this;
        }

        @Override // com.xiaomi.push.e
        public f a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            while (true) {
                int iM1237a = bVar.m1237a();
                if (iM1237a != 0) {
                    if (iM1237a != 10) {
                        if (iM1237a != 18) {
                            if (iM1237a != 26) {
                                if (!a(bVar, iM1237a)) {
                                    return this;
                                }
                            } else {
                                b bVar2 = new b();
                                bVar.a(bVar2);
                                a(bVar2);
                            }
                        } else {
                            b(bVar.m1240a());
                        }
                    } else {
                        a(bVar.m1240a());
                    }
                } else {
                    return this;
                }
            }
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) throws IOException {
            if (m1406a()) {
                cVar.m1276a(1, m1405a());
            }
            if (m1408b()) {
                cVar.m1276a(2, m1407b());
            }
            if (c()) {
                cVar.m1275a(3, (com.xiaomi.push.e) m1404a());
            }
        }
    }

    /* renamed from: com.xiaomi.push.do$g */
    public static final class g extends com.xiaomi.push.e {

        /* renamed from: a, reason: collision with other field name */
        public boolean f418a;

        /* renamed from: b, reason: collision with other field name */
        public boolean f419b;

        /* renamed from: c, reason: collision with other field name */
        public boolean f420c;

        /* renamed from: a, reason: collision with other field name */
        public String f417a = "";
        public String b = "";
        public String c = "";
        public int a = -1;

        /* renamed from: a, reason: collision with other method in class */
        public String m1409a() {
            return this.f417a;
        }

        /* renamed from: b, reason: collision with other method in class */
        public String m1411b() {
            return this.b;
        }

        /* renamed from: c, reason: collision with other method in class */
        public boolean m1413c() {
            return this.f420c;
        }

        /* renamed from: a, reason: collision with other method in class */
        public boolean m1410a() {
            return this.f418a;
        }

        /* renamed from: b, reason: collision with other method in class */
        public boolean m1412b() {
            return this.f419b;
        }

        public String c() {
            return this.c;
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.a < 0) {
                b();
            }
            return this.a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iA = 0;
            if (m1410a()) {
                iA = 0 + com.xiaomi.push.c.a(1, m1409a());
            }
            if (m1412b()) {
                iA += com.xiaomi.push.c.a(2, m1411b());
            }
            if (m1413c()) {
                iA += com.xiaomi.push.c.a(3, c());
            }
            this.a = iA;
            return iA;
        }

        @Override // com.xiaomi.push.e
        public /* bridge */ /* synthetic */ com.xiaomi.push.e a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            a(bVar);
            return this;
        }

        public g b(String str) {
            this.f419b = true;
            this.b = str;
            return this;
        }

        public g c(String str) {
            this.f420c = true;
            this.c = str;
            return this;
        }

        public static g a(byte[] bArr) throws com.xiaomi.push.d {
            g gVar = new g();
            gVar.a(bArr);
            return gVar;
        }

        public g a(String str) {
            this.f418a = true;
            this.f417a = str;
            return this;
        }

        @Override // com.xiaomi.push.e
        public g a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            while (true) {
                int iM1237a = bVar.m1237a();
                if (iM1237a != 0) {
                    if (iM1237a != 10) {
                        if (iM1237a != 18) {
                            if (iM1237a != 26) {
                                if (!a(bVar, iM1237a)) {
                                    return this;
                                }
                            } else {
                                c(bVar.m1240a());
                            }
                        } else {
                            b(bVar.m1240a());
                        }
                    } else {
                        a(bVar.m1240a());
                    }
                } else {
                    return this;
                }
            }
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) throws IOException {
            if (m1410a()) {
                cVar.m1276a(1, m1409a());
            }
            if (m1412b()) {
                cVar.m1276a(2, m1411b());
            }
            if (m1413c()) {
                cVar.m1276a(3, c());
            }
        }
    }

    /* renamed from: com.xiaomi.push.do$h */
    public static final class h extends com.xiaomi.push.e {
        public int a;

        /* renamed from: a, reason: collision with other field name */
        public boolean f422a;

        /* renamed from: b, reason: collision with other field name */
        public boolean f423b;

        /* renamed from: a, reason: collision with other field name */
        public String f421a = "";
        public int b = -1;

        /* renamed from: a, reason: collision with other method in class */
        public String m1414a() {
            return this.f421a;
        }

        /* renamed from: b, reason: collision with other method in class */
        public boolean m1416b() {
            return this.f423b;
        }

        public int c() {
            return this.a;
        }

        /* renamed from: a, reason: collision with other method in class */
        public boolean m1415a() {
            return this.f422a;
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.b < 0) {
                b();
            }
            return this.b;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iA = 0;
            if (m1415a()) {
                iA = 0 + com.xiaomi.push.c.a(1, c());
            }
            if (m1416b()) {
                iA += com.xiaomi.push.c.a(2, m1414a());
            }
            this.b = iA;
            return iA;
        }

        @Override // com.xiaomi.push.e
        public /* bridge */ /* synthetic */ com.xiaomi.push.e a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            a(bVar);
            return this;
        }

        public static h a(byte[] bArr) throws com.xiaomi.push.d {
            h hVar = new h();
            hVar.a(bArr);
            return hVar;
        }

        public h a(String str) {
            this.f423b = true;
            this.f421a = str;
            return this;
        }

        public h a(int i) {
            this.f422a = true;
            this.a = i;
            return this;
        }

        @Override // com.xiaomi.push.e
        public h a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            while (true) {
                int iM1237a = bVar.m1237a();
                if (iM1237a != 0) {
                    if (iM1237a != 8) {
                        if (iM1237a != 18) {
                            if (!a(bVar, iM1237a)) {
                                return this;
                            }
                        } else {
                            a(bVar.m1240a());
                        }
                    } else {
                        a(bVar.m1246b());
                    }
                } else {
                    return this;
                }
            }
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) throws IOException {
            if (m1415a()) {
                cVar.m1272a(1, c());
            }
            if (m1416b()) {
                cVar.m1276a(2, m1414a());
            }
        }
    }

    /* renamed from: com.xiaomi.push.do$i */
    public static final class i extends com.xiaomi.push.e {

        /* renamed from: a, reason: collision with other field name */
        public boolean f425a;

        /* renamed from: a, reason: collision with other field name */
        public com.xiaomi.push.a f424a = com.xiaomi.push.a.a;
        public int a = -1;

        /* renamed from: a, reason: collision with other method in class */
        public com.xiaomi.push.a m1417a() {
            return this.f424a;
        }

        /* renamed from: a, reason: collision with other method in class */
        public boolean m1418a() {
            return this.f425a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iA = 0;
            if (m1418a()) {
                iA = 0 + com.xiaomi.push.c.a(1, m1417a());
            }
            this.a = iA;
            return iA;
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.a < 0) {
                b();
            }
            return this.a;
        }

        @Override // com.xiaomi.push.e
        public /* bridge */ /* synthetic */ com.xiaomi.push.e a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            a(bVar);
            return this;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) throws IOException {
            if (m1418a()) {
                cVar.m1274a(1, m1417a());
            }
        }

        public static i a(byte[] bArr) throws com.xiaomi.push.d {
            i iVar = new i();
            iVar.a(bArr);
            return iVar;
        }

        public i a(com.xiaomi.push.a aVar) {
            this.f425a = true;
            this.f424a = aVar;
            return this;
        }

        @Override // com.xiaomi.push.e
        public i a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            while (true) {
                int iM1237a = bVar.m1237a();
                if (iM1237a != 0) {
                    if (iM1237a != 10) {
                        if (!a(bVar, iM1237a)) {
                            return this;
                        }
                    } else {
                        a(bVar.m1239a());
                    }
                } else {
                    return this;
                }
            }
        }
    }

    /* renamed from: com.xiaomi.push.do$j */
    public static final class j extends com.xiaomi.push.e {

        /* renamed from: a, reason: collision with other field name */
        public b f427a;

        /* renamed from: a, reason: collision with other field name */
        public boolean f428a;
        public boolean b;

        /* renamed from: a, reason: collision with other field name */
        public com.xiaomi.push.a f426a = com.xiaomi.push.a.a;
        public int a = -1;

        /* renamed from: a, reason: collision with other method in class */
        public b m1420a() {
            return this.f427a;
        }

        /* renamed from: b, reason: collision with other method in class */
        public boolean m1422b() {
            return this.b;
        }

        /* renamed from: a, reason: collision with other method in class */
        public com.xiaomi.push.a m1419a() {
            return this.f426a;
        }

        /* renamed from: a, reason: collision with other method in class */
        public boolean m1421a() {
            return this.f428a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iA = 0;
            if (m1421a()) {
                iA = 0 + com.xiaomi.push.c.a(1, m1419a());
            }
            if (m1422b()) {
                iA += com.xiaomi.push.c.a(2, (com.xiaomi.push.e) m1420a());
            }
            this.a = iA;
            return iA;
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.a < 0) {
                b();
            }
            return this.a;
        }

        @Override // com.xiaomi.push.e
        public /* bridge */ /* synthetic */ com.xiaomi.push.e a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            a(bVar);
            return this;
        }

        public static j a(byte[] bArr) throws com.xiaomi.push.d {
            j jVar = new j();
            jVar.a(bArr);
            return jVar;
        }

        public j a(b bVar) {
            if (bVar != null) {
                this.b = true;
                this.f427a = bVar;
                return this;
            }
            throw null;
        }

        public j a(com.xiaomi.push.a aVar) {
            this.f428a = true;
            this.f426a = aVar;
            return this;
        }

        @Override // com.xiaomi.push.e
        public j a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            while (true) {
                int iM1237a = bVar.m1237a();
                if (iM1237a != 0) {
                    if (iM1237a != 10) {
                        if (iM1237a != 18) {
                            if (!a(bVar, iM1237a)) {
                                return this;
                            }
                        } else {
                            b bVar2 = new b();
                            bVar.a(bVar2);
                            a(bVar2);
                        }
                    } else {
                        a(bVar.m1239a());
                    }
                } else {
                    return this;
                }
            }
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) throws IOException {
            if (m1421a()) {
                cVar.m1274a(1, m1419a());
            }
            if (m1422b()) {
                cVar.m1275a(2, (com.xiaomi.push.e) m1420a());
            }
        }
    }

    /* renamed from: com.xiaomi.push.do$k */
    public static final class k extends com.xiaomi.push.e {
        public int a;

        /* renamed from: a, reason: collision with other field name */
        public long f429a;

        /* renamed from: a, reason: collision with other field name */
        public boolean f431a;

        /* renamed from: b, reason: collision with other field name */
        public long f432b;

        /* renamed from: b, reason: collision with other field name */
        public boolean f434b;
        public boolean c;
        public boolean d;
        public boolean e;
        public boolean f;
        public boolean g;

        /* renamed from: a, reason: collision with other field name */
        public String f430a = "";

        /* renamed from: b, reason: collision with other field name */
        public String f433b = "";
        public int b = -1;

        /* renamed from: a, reason: collision with other method in class */
        public String m1424a() {
            return this.f430a;
        }

        /* renamed from: b, reason: collision with other method in class */
        public String m1427b() {
            return this.f433b;
        }

        public int c() {
            return this.a;
        }

        public boolean d() {
            return this.d;
        }

        public boolean e() {
            return this.f;
        }

        public boolean f() {
            return this.e;
        }

        public boolean g() {
            return this.g;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) throws IOException {
            if (m1425a()) {
                cVar.m1276a(1, m1424a());
            }
            if (m1428b()) {
                cVar.m1276a(2, m1427b());
            }
            if (m1429c()) {
                cVar.m1273a(3, m1423a());
            }
            if (d()) {
                cVar.m1273a(4, m1426b());
            }
            if (f()) {
                cVar.m1277a(5, e());
            }
            if (g()) {
                cVar.m1272a(6, c());
            }
        }

        @Override // com.xiaomi.push.e
        public k a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            while (true) {
                int iM1237a = bVar.m1237a();
                if (iM1237a == 0) {
                    return this;
                }
                if (iM1237a == 10) {
                    a(bVar.m1240a());
                } else if (iM1237a == 18) {
                    b(bVar.m1240a());
                } else if (iM1237a == 24) {
                    a(bVar.m1238a());
                } else if (iM1237a == 32) {
                    b(bVar.m1238a());
                } else if (iM1237a == 40) {
                    a(bVar.m1243a());
                } else if (iM1237a != 48) {
                    if (!a(bVar, iM1237a)) {
                        return this;
                    }
                } else {
                    a(bVar.m1246b());
                }
            }
        }

        /* renamed from: a, reason: collision with other method in class */
        public boolean m1425a() {
            return this.f431a;
        }

        /* renamed from: b, reason: collision with other method in class */
        public boolean m1428b() {
            return this.f434b;
        }

        /* renamed from: c, reason: collision with other method in class */
        public boolean m1429c() {
            return this.c;
        }

        /* renamed from: a, reason: collision with other method in class */
        public long m1423a() {
            return this.f429a;
        }

        /* renamed from: b, reason: collision with other method in class */
        public long m1426b() {
            return this.f432b;
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.b < 0) {
                b();
            }
            return this.b;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iA = 0;
            if (m1425a()) {
                iA = 0 + com.xiaomi.push.c.a(1, m1424a());
            }
            if (m1428b()) {
                iA += com.xiaomi.push.c.a(2, m1427b());
            }
            if (m1429c()) {
                iA += com.xiaomi.push.c.a(3, m1423a());
            }
            if (d()) {
                iA += com.xiaomi.push.c.a(4, m1426b());
            }
            if (f()) {
                iA += com.xiaomi.push.c.a(5, e());
            }
            if (g()) {
                iA += com.xiaomi.push.c.a(6, c());
            }
            this.b = iA;
            return iA;
        }

        @Override // com.xiaomi.push.e
        public /* bridge */ /* synthetic */ com.xiaomi.push.e a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            a(bVar);
            return this;
        }

        public k b(String str) {
            this.f434b = true;
            this.f433b = str;
            return this;
        }

        public static k a(byte[] bArr) throws com.xiaomi.push.d {
            k kVar = new k();
            kVar.a(bArr);
            return kVar;
        }

        public k b(long j) {
            this.d = true;
            this.f432b = j;
            return this;
        }

        public k a(int i) {
            this.g = true;
            this.a = i;
            return this;
        }

        public k a(boolean z) {
            this.e = true;
            this.f = z;
            return this;
        }

        public k a(String str) {
            this.f431a = true;
            this.f430a = str;
            return this;
        }

        public k a(long j) {
            this.c = true;
            this.f429a = j;
            return this;
        }
    }
}
