package com.loc;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.location.AMapLocation;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class j {
    public static fm b;
    public static ba e;
    public static long g;
    public String a;
    public fm c;
    public fm d;
    public long f;
    public boolean h;
    public Context i;

    public j(Context context) {
        this.i = context.getApplicationContext();
    }

    private void e() {
        if (b == null || gd.b() - g > 180000) {
            fm fmVarF = f();
            g = gd.b();
            if (fmVarF == null || !gd.a(fmVarF.a())) {
                return;
            }
            b = fmVarF;
        }
    }

    private fm f() {
        fm fmVar;
        ba baVar;
        byte[] bArrB;
        byte[] bArrB2;
        String str = null;
        if (this.i == null) {
            return null;
        }
        a();
        try {
            baVar = e;
        } catch (Throwable th) {
            th = th;
            fmVar = null;
        }
        if (baVar == null) {
            return null;
        }
        List listA = baVar.a("_id=1", fm.class);
        if (listA == null || listA.size() <= 0) {
            fmVar = null;
        } else {
            fmVar = (fm) listA.get(0);
            try {
                byte[] bArrB3 = q.b(fmVar.c());
                String str2 = (bArrB3 == null || bArrB3.length <= 0 || (bArrB = fk.b(bArrB3, this.a)) == null || bArrB.length <= 0) ? null : new String(bArrB, "UTF-8");
                byte[] bArrB4 = q.b(fmVar.b());
                if (bArrB4 != null && bArrB4.length > 0 && (bArrB2 = fk.b(bArrB4, this.a)) != null && bArrB2.length > 0) {
                    str = new String(bArrB2, "UTF-8");
                }
                fmVar.a(str);
                str = str2;
            } catch (Throwable th2) {
                th = th2;
                fv.a(th, "LastLocationManager", "readLastFix");
                return fmVar;
            }
        }
        if (!TextUtils.isEmpty(str)) {
            AMapLocation aMapLocation = new AMapLocation("");
            fv.a(aMapLocation, new JSONObject(str));
            if (gd.b(aMapLocation)) {
                fmVar.a(aMapLocation);
                return fmVar;
            }
        }
        return fmVar;
    }

    public final AMapLocation a(AMapLocation aMapLocation, String str, long j) {
        boolean zA;
        if (aMapLocation == null) {
            return aMapLocation;
        }
        if (aMapLocation.getErrorCode() != 0 && aMapLocation.getLocationType() != 1 && aMapLocation.getErrorCode() != 7) {
            try {
                e();
                fm fmVar = b;
                if (fmVar == null || fmVar.a() == null) {
                    return aMapLocation;
                }
                if (TextUtils.isEmpty(str)) {
                    long jB = gd.b() - b.d();
                    zA = jB >= 0 && jB <= j;
                    aMapLocation.setTrustedLevel(3);
                } else {
                    zA = gd.a(b.b(), str);
                    aMapLocation.setTrustedLevel(2);
                }
                if (zA) {
                    AMapLocation aMapLocationA = b.a();
                    try {
                        aMapLocationA.setLocationType(9);
                        aMapLocationA.setFixLastLocation(true);
                        aMapLocationA.setLocationDetail(aMapLocation.getLocationDetail());
                        return aMapLocationA;
                    } catch (Throwable th) {
                        th = th;
                        aMapLocation = aMapLocationA;
                        fv.a(th, "LastLocationManager", "fixLastLocation");
                        return aMapLocation;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return aMapLocation;
    }

    public final void a() {
        if (this.h) {
            return;
        }
        try {
            if (this.a == null) {
                this.a = fk.a("MD5", p.k());
            }
            if (e == null) {
                e = new ba(this.i, ba.a((Class<? extends az>) fn.class));
            }
        } catch (Throwable th) {
            fv.a(th, "LastLocationManager", "<init>:DBOperation");
        }
        this.h = true;
    }

    public final boolean a(AMapLocation aMapLocation, String str) {
        if (this.i != null && aMapLocation != null && gd.a(aMapLocation) && aMapLocation.getLocationType() != 2 && !aMapLocation.isMock() && !aMapLocation.isFixLastLocation()) {
            fm fmVar = new fm();
            fmVar.a(aMapLocation);
            if (aMapLocation.getLocationType() == 1) {
                fmVar.a((String) null);
            } else {
                fmVar.a(str);
            }
            try {
                b = fmVar;
                g = gd.b();
                this.c = fmVar;
                fm fmVar2 = this.d;
                if (fmVar2 != null && gd.a(fmVar2.a(), fmVar.a()) <= 500.0f) {
                    return false;
                }
                if (gd.b() - this.f > 30000) {
                    return true;
                }
            } catch (Throwable th) {
                fv.a(th, "LastLocationManager", "setLastFix");
            }
        }
        return false;
    }

    public final AMapLocation b() {
        e();
        fm fmVar = b;
        if (fmVar != null && gd.a(fmVar.a())) {
            return b.a();
        }
        return null;
    }

    public final void c() {
        try {
            d();
            this.f = 0L;
            this.h = false;
            this.c = null;
            this.d = null;
        } catch (Throwable th) {
            fv.a(th, "LastLocationManager", "destroy");
        }
    }

    public final void d() {
        fm fmVar;
        String strB;
        try {
            a();
            fm fmVar2 = this.c;
            if (fmVar2 == null || !gd.a(fmVar2.a()) || e == null || (fmVar = this.c) == this.d || fmVar.d() != 0) {
                return;
            }
            String str = this.c.a().toStr();
            String strB2 = this.c.b();
            this.d = this.c;
            if (TextUtils.isEmpty(str)) {
                strB = null;
            } else {
                String strB3 = q.b(fk.a(str.getBytes("UTF-8"), this.a));
                strB = TextUtils.isEmpty(strB2) ? null : q.b(fk.a(strB2.getBytes("UTF-8"), this.a));
                str = strB3;
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            fm fmVar3 = new fm();
            fmVar3.b(str);
            fmVar3.a(gd.b());
            fmVar3.a(strB);
            e.a(fmVar3, "_id=1");
            this.f = gd.b();
            fm fmVar4 = b;
            if (fmVar4 != null) {
                fmVar4.a(gd.b());
            }
        } catch (Throwable th) {
            fv.a(th, "LastLocationManager", "saveLastFix");
        }
    }
}
