package com.loc;

import android.text.TextUtils;
import com.amap.api.location.AMapLocation;

/* loaded from: classes41.dex */
public final class ex {
    public ey a;
    public long b;
    public long c;
    public int d;
    public long e;
    public AMapLocation f;
    public long g;
    public boolean h = true;

    private ey b(ey eyVar) {
        int i;
        if (gd.a(eyVar)) {
            if (!this.h || !fu.a(eyVar.getTime())) {
                i = this.d;
            } else if (eyVar.getLocationType() == 5 || eyVar.getLocationType() == 6) {
                i = 4;
            }
            eyVar.setLocationType(i);
        }
        return eyVar;
    }

    public final AMapLocation a(AMapLocation aMapLocation) {
        if (!gd.a(aMapLocation)) {
            return aMapLocation;
        }
        long jB = gd.b() - this.g;
        this.g = gd.b();
        if (jB > 5000) {
            return aMapLocation;
        }
        AMapLocation aMapLocation2 = this.f;
        if (aMapLocation2 == null) {
            this.f = aMapLocation;
            return aMapLocation;
        }
        if (1 != aMapLocation2.getLocationType() && !"gps".equalsIgnoreCase(this.f.getProvider())) {
            this.f = aMapLocation;
            return aMapLocation;
        }
        if (this.f.getAltitude() == aMapLocation.getAltitude() && this.f.getLongitude() == aMapLocation.getLongitude()) {
            this.f = aMapLocation;
            return aMapLocation;
        }
        long jAbs = Math.abs(aMapLocation.getTime() - this.f.getTime());
        if (30000 < jAbs) {
            this.f = aMapLocation;
            return aMapLocation;
        }
        if (gd.a(aMapLocation, this.f) > (((this.f.getSpeed() + aMapLocation.getSpeed()) * jAbs) / 2000.0f) + ((this.f.getAccuracy() + aMapLocation.getAccuracy()) * 2.0f) + 3000.0f) {
            return this.f;
        }
        this.f = aMapLocation;
        return aMapLocation;
    }

    public final ey a(ey eyVar) {
        if (gd.b() - this.e > 30000) {
            this.a = eyVar;
            this.e = gd.b();
            return this.a;
        }
        this.e = gd.b();
        if (!gd.a(this.a) || !gd.a(eyVar)) {
            this.b = gd.b();
            this.a = eyVar;
            return eyVar;
        }
        if (eyVar.getTime() == this.a.getTime() && eyVar.getAccuracy() < 300.0f) {
            return eyVar;
        }
        if ("gps".equals(eyVar.getProvider())) {
            this.b = gd.b();
            this.a = eyVar;
            return eyVar;
        }
        if (eyVar.c() != this.a.c()) {
            this.b = gd.b();
            this.a = eyVar;
            return eyVar;
        }
        if (eyVar.getBuildingId() != null && !eyVar.getBuildingId().equals(this.a.getBuildingId()) && !TextUtils.isEmpty(eyVar.getBuildingId())) {
            this.b = gd.b();
            this.a = eyVar;
            return eyVar;
        }
        this.d = eyVar.getLocationType();
        float fA = gd.a(eyVar, this.a);
        float accuracy = this.a.getAccuracy();
        float accuracy2 = eyVar.getAccuracy();
        float f = accuracy2 - accuracy;
        long jB = gd.b();
        long j = jB - this.b;
        boolean z = accuracy <= 100.0f && accuracy2 > 299.0f;
        boolean z2 = accuracy > 299.0f && accuracy2 > 299.0f;
        if (z || z2) {
            long j2 = this.c;
            if (j2 == 0) {
                this.c = jB;
            } else if (jB - j2 > 30000) {
                this.b = jB;
                this.a = eyVar;
                this.c = 0L;
                return eyVar;
            }
            ey eyVar2 = this.a;
            b(eyVar2);
            this.a = eyVar2;
            return eyVar2;
        }
        if (accuracy2 < 100.0f && accuracy > 299.0f) {
            this.b = jB;
            this.a = eyVar;
            this.c = 0L;
            return eyVar;
        }
        if (accuracy2 <= 299.0f) {
            this.c = 0L;
        }
        if (fA >= 10.0f || fA <= 0.1d || accuracy2 <= 5.0f) {
            if (f < 300.0f) {
                this.b = gd.b();
                this.a = eyVar;
                return eyVar;
            }
            if (j >= 30000) {
                this.b = gd.b();
                this.a = eyVar;
                return eyVar;
            }
            ey eyVar3 = this.a;
            b(eyVar3);
            this.a = eyVar3;
            return eyVar3;
        }
        if (f >= -300.0f) {
            ey eyVar4 = this.a;
            b(eyVar4);
            this.a = eyVar4;
            return eyVar4;
        }
        if (accuracy / accuracy2 >= 2.0f) {
            this.b = jB;
            this.a = eyVar;
            return eyVar;
        }
        ey eyVar5 = this.a;
        b(eyVar5);
        this.a = eyVar5;
        return eyVar5;
    }

    public final void a() {
        this.a = null;
        this.b = 0L;
        this.c = 0L;
        this.f = null;
        this.g = 0L;
    }

    public final void a(boolean z) {
        this.h = z;
    }
}
