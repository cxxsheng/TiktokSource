package com.xiaomi.push;

import androidx.core.view.MotionEventCompat;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes49.dex */
public class he implements hp<he, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public int f781a;

    /* renamed from: a, reason: collision with other field name */
    public long f782a;

    /* renamed from: a, reason: collision with other field name */
    public gs f783a;

    /* renamed from: a, reason: collision with other field name */
    public gt f784a;

    /* renamed from: a, reason: collision with other field name */
    public String f785a;

    /* renamed from: a, reason: collision with other field name */
    public Map<String, String> f787a;

    /* renamed from: b, reason: collision with other field name */
    public int f789b;

    /* renamed from: b, reason: collision with other field name */
    public long f790b;

    /* renamed from: b, reason: collision with other field name */
    public String f791b;

    /* renamed from: c, reason: collision with other field name */
    public int f793c;

    /* renamed from: c, reason: collision with other field name */
    public String f794c;

    /* renamed from: d, reason: collision with other field name */
    public String f796d;

    /* renamed from: e, reason: collision with other field name */
    public String f797e;

    /* renamed from: f, reason: collision with other field name */
    public String f798f;

    /* renamed from: g, reason: collision with other field name */
    public String f799g;

    /* renamed from: h, reason: collision with other field name */
    public String f800h;

    /* renamed from: i, reason: collision with other field name */
    public String f801i;

    /* renamed from: j, reason: collision with other field name */
    public String f802j;

    /* renamed from: k, reason: collision with other field name */
    public String f803k;

    /* renamed from: l, reason: collision with other field name */
    public String f804l;

    /* renamed from: m, reason: collision with other field name */
    public String f805m;

    /* renamed from: n, reason: collision with other field name */
    public String f806n;

    /* renamed from: o, reason: collision with other field name */
    public String f807o;

    /* renamed from: p, reason: collision with other field name */
    public String f808p;

    /* renamed from: q, reason: collision with other field name */
    public String f809q;

    /* renamed from: r, reason: collision with other field name */
    public String f810r;

    /* renamed from: a, reason: collision with other field name */
    public static final ie f780a = new ie("XmPushActionRegistration");
    public static final hw a = new hw("", (byte) 11, 1);
    public static final hw b = new hw("", (byte) 12, 2);
    public static final hw c = new hw("", (byte) 11, 3);
    public static final hw d = new hw("", (byte) 11, 4);
    public static final hw e = new hw("", (byte) 11, 5);
    public static final hw f = new hw("", (byte) 11, 6);
    public static final hw g = new hw("", (byte) 11, 7);
    public static final hw h = new hw("", (byte) 11, 8);
    public static final hw i = new hw("", (byte) 11, 9);
    public static final hw j = new hw("", (byte) 11, 10);
    public static final hw k = new hw("", (byte) 11, 11);
    public static final hw l = new hw("", (byte) 11, 12);

    /* renamed from: m, reason: collision with root package name */
    public static final hw f14246m = new hw("", (byte) 8, 13);
    public static final hw n = new hw("", (byte) 8, 14);
    public static final hw o = new hw("", (byte) 11, 15);
    public static final hw p = new hw("", (byte) 11, 16);
    public static final hw q = new hw("", (byte) 11, 17);
    public static final hw r = new hw("", (byte) 11, 18);
    public static final hw s = new hw("", (byte) 8, 19);

    /* renamed from: t, reason: collision with root package name */
    public static final hw f14247t = new hw("", (byte) 8, 20);
    public static final hw u = new hw("", (byte) 2, 21);
    public static final hw v = new hw("", (byte) 10, 22);
    public static final hw w = new hw("", (byte) 10, 23);
    public static final hw x = new hw("", (byte) 11, 24);
    public static final hw y = new hw("", (byte) 11, 25);
    public static final hw z = new hw("", (byte) 2, 26);
    public static final hw A = new hw("", (byte) 13, 100);
    public static final hw B = new hw("", (byte) 2, 101);
    public static final hw C = new hw("", (byte) 11, 102);

    /* renamed from: a, reason: collision with other field name */
    public BitSet f786a = new BitSet(8);

    /* renamed from: a, reason: collision with other field name */
    public boolean f788a = true;

    /* renamed from: c, reason: collision with other field name */
    public boolean f795c = false;

    /* renamed from: b, reason: collision with other field name */
    public boolean f792b = false;

    public int hashCode() {
        return 0;
    }

    public String a() {
        return this.f791b;
    }

    public String b() {
        return this.f794c;
    }

    public String c() {
        return this.f798f;
    }

    @Override // com.xiaomi.push.hp
    public void a(hz hzVar) throws ia {
        hzVar.mo1682a();
        while (true) {
            hw hwVarMo1678a = hzVar.mo1678a();
            byte b2 = hwVarMo1678a.a;
            if (b2 != 0) {
                short s2 = hwVarMo1678a.f931a;
                switch (s2) {
                    case 1:
                        if (b2 == 11) {
                            this.f785a = hzVar.mo1683a();
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 2:
                        if (b2 == 12) {
                            gt gtVar = new gt();
                            this.f784a = gtVar;
                            gtVar.a(hzVar);
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 3:
                        if (b2 == 11) {
                            this.f791b = hzVar.mo1683a();
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 4:
                        if (b2 == 11) {
                            this.f794c = hzVar.mo1683a();
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 5:
                        if (b2 == 11) {
                            this.f796d = hzVar.mo1683a();
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 6:
                        if (b2 == 11) {
                            this.f797e = hzVar.mo1683a();
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 7:
                        if (b2 == 11) {
                            this.f798f = hzVar.mo1683a();
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 8:
                        if (b2 == 11) {
                            this.f799g = hzVar.mo1683a();
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 9:
                        if (b2 == 11) {
                            this.f800h = hzVar.mo1683a();
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 10:
                        if (b2 == 11) {
                            this.f801i = hzVar.mo1683a();
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 11:
                        if (b2 == 11) {
                            this.f802j = hzVar.mo1683a();
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 12:
                        if (b2 == 11) {
                            this.f803k = hzVar.mo1683a();
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 13:
                        if (b2 == 8) {
                            this.f781a = hzVar.mo1676a();
                            a(true);
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 14:
                        if (b2 == 8) {
                            this.f789b = hzVar.mo1676a();
                            b(true);
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 15:
                        if (b2 == 11) {
                            this.f804l = hzVar.mo1683a();
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 16:
                        if (b2 == 11) {
                            this.f805m = hzVar.mo1683a();
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                        if (b2 == 11) {
                            this.f806n = hzVar.mo1683a();
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 18:
                        if (b2 == 11) {
                            this.f807o = hzVar.mo1683a();
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 19:
                        if (b2 == 8) {
                            this.f793c = hzVar.mo1676a();
                            c(true);
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 20:
                        if (b2 == 8) {
                            this.f783a = gs.a(hzVar.mo1676a());
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 21:
                        if (b2 == 2) {
                            this.f788a = hzVar.mo1688a();
                            d(true);
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case MotionEventCompat.AXIS_GAS /* 22 */:
                        if (b2 == 10) {
                            this.f782a = hzVar.mo1677a();
                            e(true);
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case MotionEventCompat.AXIS_BRAKE /* 23 */:
                        if (b2 == 10) {
                            this.f790b = hzVar.mo1677a();
                            f(true);
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 24:
                        if (b2 == 11) {
                            this.f808p = hzVar.mo1683a();
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case MotionEventCompat.AXIS_TILT /* 25 */:
                        if (b2 == 11) {
                            this.f809q = hzVar.mo1683a();
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 26:
                        if (b2 == 2) {
                            this.f792b = hzVar.mo1688a();
                            g(true);
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    default:
                        switch (s2) {
                            case 100:
                                if (b2 == 13) {
                                    hy hyVarMo1680a = hzVar.mo1680a();
                                    this.f787a = new HashMap(hyVarMo1680a.f933a * 2);
                                    for (int i2 = 0; i2 < hyVarMo1680a.f933a; i2++) {
                                        this.f787a.put(hzVar.mo1683a(), hzVar.mo1683a());
                                    }
                                    hzVar.h();
                                    break;
                                } else {
                                    ic.a(hzVar, b2);
                                    break;
                                }
                            case 101:
                                if (b2 == 2) {
                                    this.f795c = hzVar.mo1688a();
                                    h(true);
                                    break;
                                } else {
                                    ic.a(hzVar, b2);
                                    break;
                                }
                            case 102:
                                if (b2 == 11) {
                                    this.f810r = hzVar.mo1683a();
                                    break;
                                } else {
                                    ic.a(hzVar, b2);
                                    break;
                                }
                            default:
                                ic.a(hzVar, b2);
                                break;
                        }
                }
                hzVar.g();
            } else {
                hzVar.f();
                m1629a();
                return;
            }
        }
    }

    public boolean A() {
        if (this.f787a != null) {
            return true;
        }
        return false;
    }

    public boolean B() {
        return this.f786a.get(7);
    }

    public boolean C() {
        if (this.f810r != null) {
            return true;
        }
        return false;
    }

    public boolean i() {
        if (this.f800h != null) {
            return true;
        }
        return false;
    }

    public boolean j() {
        if (this.f801i != null) {
            return true;
        }
        return false;
    }

    public boolean k() {
        if (this.f802j != null) {
            return true;
        }
        return false;
    }

    public boolean l() {
        if (this.f803k != null) {
            return true;
        }
        return false;
    }

    public boolean m() {
        return this.f786a.get(0);
    }

    public boolean n() {
        return this.f786a.get(1);
    }

    public boolean o() {
        if (this.f804l != null) {
            return true;
        }
        return false;
    }

    public boolean p() {
        if (this.f805m != null) {
            return true;
        }
        return false;
    }

    public boolean q() {
        if (this.f806n != null) {
            return true;
        }
        return false;
    }

    public boolean r() {
        if (this.f807o != null) {
            return true;
        }
        return false;
    }

    public boolean s() {
        return this.f786a.get(2);
    }

    public boolean t() {
        if (this.f783a != null) {
            return true;
        }
        return false;
    }

    public boolean u() {
        return this.f786a.get(3);
    }

    public boolean v() {
        return this.f786a.get(4);
    }

    public boolean w() {
        return this.f786a.get(5);
    }

    public boolean x() {
        if (this.f808p != null) {
            return true;
        }
        return false;
    }

    public boolean y() {
        if (this.f809q != null) {
            return true;
        }
        return false;
    }

    public boolean z() {
        return this.f786a.get(6);
    }

    public boolean d() {
        if (this.f794c != null) {
            return true;
        }
        return false;
    }

    public boolean e() {
        if (this.f796d != null) {
            return true;
        }
        return false;
    }

    public boolean f() {
        if (this.f797e != null) {
            return true;
        }
        return false;
    }

    public boolean g() {
        if (this.f798f != null) {
            return true;
        }
        return false;
    }

    public boolean h() {
        if (this.f799g != null) {
            return true;
        }
        return false;
    }

    /* renamed from: b, reason: collision with other method in class */
    public boolean m1632b() {
        if (this.f784a != null) {
            return true;
        }
        return false;
    }

    /* renamed from: c, reason: collision with other method in class */
    public boolean m1633c() {
        if (this.f791b != null) {
            return true;
        }
        return false;
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m1630a() {
        if (this.f785a != null) {
            return true;
        }
        return false;
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m1629a() throws ia {
        if (this.f791b != null) {
            if (this.f794c != null) {
                if (this.f798f != null) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Required field 'token' was not present! Struct: ");
                sb.append(toString());
                throw new ia(StringBuilderCache.release(sb));
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Required field 'appId' was not present! Struct: ");
            sb2.append(toString());
            throw new ia(StringBuilderCache.release(sb2));
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Required field 'id' was not present! Struct: ");
        sb3.append(toString());
        throw new ia(StringBuilderCache.release(sb3));
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 708
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.he.toString():java.lang.String");
    }

    public he d(String str) {
        this.f797e = str;
        return this;
    }

    public he e(String str) {
        this.f798f = str;
        return this;
    }

    public he f(String str) {
        this.f799g = str;
        return this;
    }

    public he g(String str) {
        this.f800h = str;
        return this;
    }

    public he h(String str) {
        this.f803k = str;
        return this;
    }

    public he i(String str) {
        this.f807o = str;
        return this;
    }

    public he a(String str) {
        this.f791b = str;
        return this;
    }

    public he b(String str) {
        this.f794c = str;
        return this;
    }

    public he c(String str) {
        this.f796d = str;
        return this;
    }

    public void d(boolean z2) {
        this.f786a.set(3, z2);
    }

    public void e(boolean z2) {
        this.f786a.set(4, z2);
    }

    public void f(boolean z2) {
        this.f786a.set(5, z2);
    }

    public void g(boolean z2) {
        this.f786a.set(6, z2);
    }

    public void h(boolean z2) {
        this.f786a.set(7, z2);
    }

    public he a(gs gsVar) {
        this.f783a = gsVar;
        return this;
    }

    public he b(int i2) {
        this.f789b = i2;
        b(true);
        return this;
    }

    public he c(int i2) {
        this.f793c = i2;
        c(true);
        return this;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof he)) {
            return false;
        }
        return m1631a((he) obj);
    }

    public he a(int i2) {
        this.f781a = i2;
        a(true);
        return this;
    }

    public void b(boolean z2) {
        this.f786a.set(1, z2);
    }

    public void c(boolean z2) {
        this.f786a.set(2, z2);
    }

    public void a(boolean z2) {
        this.f786a.set(0, z2);
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x012f  */
    /* renamed from: a, reason: collision with other method in class */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean m1631a(com.xiaomi.push.he r7) {
        /*
            Method dump skipped, instructions count: 732
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.he.m1631a(com.xiaomi.push.he):boolean");
    }

    @Override // com.xiaomi.push.hp
    public void b(hz hzVar) throws ia {
        m1629a();
        hzVar.a(f780a);
        if (this.f785a != null && m1630a()) {
            hzVar.a(a);
            hzVar.a(this.f785a);
            hzVar.b();
        }
        if (this.f784a != null && m1632b()) {
            hzVar.a(b);
            this.f784a.b(hzVar);
            hzVar.b();
        }
        if (this.f791b != null) {
            hzVar.a(c);
            hzVar.a(this.f791b);
            hzVar.b();
        }
        if (this.f794c != null) {
            hzVar.a(d);
            hzVar.a(this.f794c);
            hzVar.b();
        }
        if (this.f796d != null && e()) {
            hzVar.a(e);
            hzVar.a(this.f796d);
            hzVar.b();
        }
        if (this.f797e != null && f()) {
            hzVar.a(f);
            hzVar.a(this.f797e);
            hzVar.b();
        }
        if (this.f798f != null) {
            hzVar.a(g);
            hzVar.a(this.f798f);
            hzVar.b();
        }
        if (this.f799g != null && h()) {
            hzVar.a(h);
            hzVar.a(this.f799g);
            hzVar.b();
        }
        if (this.f800h != null && i()) {
            hzVar.a(i);
            hzVar.a(this.f800h);
            hzVar.b();
        }
        if (this.f801i != null && j()) {
            hzVar.a(j);
            hzVar.a(this.f801i);
            hzVar.b();
        }
        if (this.f802j != null && k()) {
            hzVar.a(k);
            hzVar.a(this.f802j);
            hzVar.b();
        }
        if (this.f803k != null && l()) {
            hzVar.a(l);
            hzVar.a(this.f803k);
            hzVar.b();
        }
        if (m()) {
            hzVar.a(f14246m);
            hzVar.mo1687a(this.f781a);
            hzVar.b();
        }
        if (n()) {
            hzVar.a(n);
            hzVar.mo1687a(this.f789b);
            hzVar.b();
        }
        if (this.f804l != null && o()) {
            hzVar.a(o);
            hzVar.a(this.f804l);
            hzVar.b();
        }
        if (this.f805m != null && p()) {
            hzVar.a(p);
            hzVar.a(this.f805m);
            hzVar.b();
        }
        if (this.f806n != null && q()) {
            hzVar.a(q);
            hzVar.a(this.f806n);
            hzVar.b();
        }
        if (this.f807o != null && r()) {
            hzVar.a(r);
            hzVar.a(this.f807o);
            hzVar.b();
        }
        if (s()) {
            hzVar.a(s);
            hzVar.mo1687a(this.f793c);
            hzVar.b();
        }
        if (this.f783a != null && t()) {
            hzVar.a(f14247t);
            hzVar.mo1687a(this.f783a.a());
            hzVar.b();
        }
        if (u()) {
            hzVar.a(u);
            hzVar.a(this.f788a);
            hzVar.b();
        }
        if (v()) {
            hzVar.a(v);
            hzVar.a(this.f782a);
            hzVar.b();
        }
        if (w()) {
            hzVar.a(w);
            hzVar.a(this.f790b);
            hzVar.b();
        }
        if (this.f808p != null && x()) {
            hzVar.a(x);
            hzVar.a(this.f808p);
            hzVar.b();
        }
        if (this.f809q != null && y()) {
            hzVar.a(y);
            hzVar.a(this.f809q);
            hzVar.b();
        }
        if (z()) {
            hzVar.a(z);
            hzVar.a(this.f792b);
            hzVar.b();
        }
        if (this.f787a != null && A()) {
            hzVar.a(A);
            hzVar.a(new hy((byte) 11, (byte) 11, this.f787a.size()));
            for (Map.Entry<String, String> entry : this.f787a.entrySet()) {
                hzVar.a(entry.getKey());
                hzVar.a(entry.getValue());
            }
            hzVar.d();
            hzVar.b();
        }
        if (B()) {
            hzVar.a(B);
            hzVar.a(this.f795c);
            hzVar.b();
        }
        if (this.f810r != null && C()) {
            hzVar.a(C);
            hzVar.a(this.f810r);
            hzVar.b();
        }
        hzVar.c();
        hzVar.mo1686a();
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(he heVar) {
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int iA6;
        int iA7;
        int iA8;
        int iA9;
        int iA10;
        int iA11;
        int iA12;
        int iA13;
        int iA14;
        int iA15;
        int iA16;
        int iA17;
        int iA18;
        int iA19;
        int iA20;
        int iA21;
        int iA22;
        int iA23;
        int iA24;
        int iA25;
        int iA26;
        int iA27;
        int iA28;
        int iA29;
        if (!getClass().equals(heVar.getClass())) {
            return getClass().getName().compareTo(heVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m1630a()).compareTo(Boolean.valueOf(heVar.m1630a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m1630a() && (iA29 = hq.a(this.f785a, heVar.f785a)) != 0) {
            return iA29;
        }
        int iCompareTo2 = Boolean.valueOf(m1632b()).compareTo(Boolean.valueOf(heVar.m1632b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m1632b() && (iA28 = hq.a(this.f784a, heVar.f784a)) != 0) {
            return iA28;
        }
        int iCompareTo3 = Boolean.valueOf(m1633c()).compareTo(Boolean.valueOf(heVar.m1633c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m1633c() && (iA27 = hq.a(this.f791b, heVar.f791b)) != 0) {
            return iA27;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(heVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA26 = hq.a(this.f794c, heVar.f794c)) != 0) {
            return iA26;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(heVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA25 = hq.a(this.f796d, heVar.f796d)) != 0) {
            return iA25;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(heVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA24 = hq.a(this.f797e, heVar.f797e)) != 0) {
            return iA24;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(heVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA23 = hq.a(this.f798f, heVar.f798f)) != 0) {
            return iA23;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(heVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA22 = hq.a(this.f799g, heVar.f799g)) != 0) {
            return iA22;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(heVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA21 = hq.a(this.f800h, heVar.f800h)) != 0) {
            return iA21;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(heVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (j() && (iA20 = hq.a(this.f801i, heVar.f801i)) != 0) {
            return iA20;
        }
        int iCompareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(heVar.k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (k() && (iA19 = hq.a(this.f802j, heVar.f802j)) != 0) {
            return iA19;
        }
        int iCompareTo12 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(heVar.l()));
        if (iCompareTo12 != 0) {
            return iCompareTo12;
        }
        if (l() && (iA18 = hq.a(this.f803k, heVar.f803k)) != 0) {
            return iA18;
        }
        int iCompareTo13 = Boolean.valueOf(m()).compareTo(Boolean.valueOf(heVar.m()));
        if (iCompareTo13 != 0) {
            return iCompareTo13;
        }
        if (m() && (iA17 = hq.a(this.f781a, heVar.f781a)) != 0) {
            return iA17;
        }
        int iCompareTo14 = Boolean.valueOf(n()).compareTo(Boolean.valueOf(heVar.n()));
        if (iCompareTo14 != 0) {
            return iCompareTo14;
        }
        if (n() && (iA16 = hq.a(this.f789b, heVar.f789b)) != 0) {
            return iA16;
        }
        int iCompareTo15 = Boolean.valueOf(o()).compareTo(Boolean.valueOf(heVar.o()));
        if (iCompareTo15 != 0) {
            return iCompareTo15;
        }
        if (o() && (iA15 = hq.a(this.f804l, heVar.f804l)) != 0) {
            return iA15;
        }
        int iCompareTo16 = Boolean.valueOf(p()).compareTo(Boolean.valueOf(heVar.p()));
        if (iCompareTo16 != 0) {
            return iCompareTo16;
        }
        if (p() && (iA14 = hq.a(this.f805m, heVar.f805m)) != 0) {
            return iA14;
        }
        int iCompareTo17 = Boolean.valueOf(q()).compareTo(Boolean.valueOf(heVar.q()));
        if (iCompareTo17 != 0) {
            return iCompareTo17;
        }
        if (q() && (iA13 = hq.a(this.f806n, heVar.f806n)) != 0) {
            return iA13;
        }
        int iCompareTo18 = Boolean.valueOf(r()).compareTo(Boolean.valueOf(heVar.r()));
        if (iCompareTo18 != 0) {
            return iCompareTo18;
        }
        if (r() && (iA12 = hq.a(this.f807o, heVar.f807o)) != 0) {
            return iA12;
        }
        int iCompareTo19 = Boolean.valueOf(s()).compareTo(Boolean.valueOf(heVar.s()));
        if (iCompareTo19 != 0) {
            return iCompareTo19;
        }
        if (s() && (iA11 = hq.a(this.f793c, heVar.f793c)) != 0) {
            return iA11;
        }
        int iCompareTo20 = Boolean.valueOf(t()).compareTo(Boolean.valueOf(heVar.t()));
        if (iCompareTo20 != 0) {
            return iCompareTo20;
        }
        if (t() && (iA10 = hq.a(this.f783a, heVar.f783a)) != 0) {
            return iA10;
        }
        int iCompareTo21 = Boolean.valueOf(u()).compareTo(Boolean.valueOf(heVar.u()));
        if (iCompareTo21 != 0) {
            return iCompareTo21;
        }
        if (u() && (iA9 = hq.a(this.f788a, heVar.f788a)) != 0) {
            return iA9;
        }
        int iCompareTo22 = Boolean.valueOf(v()).compareTo(Boolean.valueOf(heVar.v()));
        if (iCompareTo22 != 0) {
            return iCompareTo22;
        }
        if (v() && (iA8 = hq.a(this.f782a, heVar.f782a)) != 0) {
            return iA8;
        }
        int iCompareTo23 = Boolean.valueOf(w()).compareTo(Boolean.valueOf(heVar.w()));
        if (iCompareTo23 != 0) {
            return iCompareTo23;
        }
        if (w() && (iA7 = hq.a(this.f790b, heVar.f790b)) != 0) {
            return iA7;
        }
        int iCompareTo24 = Boolean.valueOf(x()).compareTo(Boolean.valueOf(heVar.x()));
        if (iCompareTo24 != 0) {
            return iCompareTo24;
        }
        if (x() && (iA6 = hq.a(this.f808p, heVar.f808p)) != 0) {
            return iA6;
        }
        int iCompareTo25 = Boolean.valueOf(y()).compareTo(Boolean.valueOf(heVar.y()));
        if (iCompareTo25 != 0) {
            return iCompareTo25;
        }
        if (y() && (iA5 = hq.a(this.f809q, heVar.f809q)) != 0) {
            return iA5;
        }
        int iCompareTo26 = Boolean.valueOf(z()).compareTo(Boolean.valueOf(heVar.z()));
        if (iCompareTo26 != 0) {
            return iCompareTo26;
        }
        if (z() && (iA4 = hq.a(this.f792b, heVar.f792b)) != 0) {
            return iA4;
        }
        int iCompareTo27 = Boolean.valueOf(A()).compareTo(Boolean.valueOf(heVar.A()));
        if (iCompareTo27 != 0) {
            return iCompareTo27;
        }
        if (A() && (iA3 = hq.a(this.f787a, heVar.f787a)) != 0) {
            return iA3;
        }
        int iCompareTo28 = Boolean.valueOf(B()).compareTo(Boolean.valueOf(heVar.B()));
        if (iCompareTo28 != 0) {
            return iCompareTo28;
        }
        if (B() && (iA2 = hq.a(this.f795c, heVar.f795c)) != 0) {
            return iA2;
        }
        int iCompareTo29 = Boolean.valueOf(C()).compareTo(Boolean.valueOf(heVar.C()));
        if (iCompareTo29 != 0) {
            return iCompareTo29;
        }
        if (C() && (iA = hq.a(this.f810r, heVar.f810r)) != 0) {
            return iA;
        }
        return 0;
    }
}
