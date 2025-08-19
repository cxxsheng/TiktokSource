package com.xiaomi.push;

/* loaded from: classes49.dex */
public class ic {
    public static int a = Integer.MAX_VALUE;

    public static void a(hz hzVar, byte b) {
        a(hzVar, b, a);
    }

    public static void a(hz hzVar, byte b, int i) throws ht {
        if (i > 0) {
            int i2 = 0;
            switch (b) {
                case 2:
                    hzVar.mo1688a();
                    return;
                case 3:
                    hzVar.a();
                    return;
                case 4:
                    hzVar.mo1675a();
                    return;
                case 5:
                case 7:
                case 9:
                default:
                    return;
                case 6:
                    hzVar.mo1685a();
                    return;
                case 8:
                    hzVar.mo1676a();
                    return;
                case 10:
                    hzVar.mo1677a();
                    return;
                case 11:
                    hzVar.mo1684a();
                    return;
                case 12:
                    hzVar.mo1682a();
                    while (true) {
                        byte b2 = hzVar.mo1678a().a;
                        if (b2 == 0) {
                            hzVar.f();
                            return;
                        } else {
                            a(hzVar, b2, i - 1);
                            hzVar.g();
                        }
                    }
                case 13:
                    hy hyVarMo1680a = hzVar.mo1680a();
                    while (i2 < hyVarMo1680a.f933a) {
                        int i3 = i - 1;
                        a(hzVar, hyVarMo1680a.a, i3);
                        a(hzVar, hyVarMo1680a.b, i3);
                        i2++;
                    }
                    hzVar.h();
                    return;
                case 14:
                    id idVarMo1681a = hzVar.mo1681a();
                    while (i2 < idVarMo1681a.f937a) {
                        a(hzVar, idVarMo1681a.a, i - 1);
                        i2++;
                    }
                    hzVar.j();
                    return;
                case 15:
                    hx hxVarMo1679a = hzVar.mo1679a();
                    while (i2 < hxVarMo1679a.f932a) {
                        a(hzVar, hxVarMo1679a.a, i - 1);
                        i2++;
                    }
                    hzVar.i();
                    return;
            }
        } else {
            throw new ht("Maximum skip depth exceeded");
        }
    }
}
