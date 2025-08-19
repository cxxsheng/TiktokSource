package com.ss.android.ugc.aweme.poi.coordinate;

import X.C1489510oks;
import com.amap.api.location.CoordinateConverter;
import com.amap.api.location.DPoint;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes38.dex */
public final class PoiCoordinate {
    public static final CoordinateConverter LIZLLL = new CoordinateConverter(AppContextManager.INSTANCE.getApplicationContext());
    public double LIZ;
    public double LIZIZ;
    public CoordinateType LIZJ;

    /* loaded from: classes26.dex */
    public enum CoordinateType {
        WGS84,
        GCJ02
    }

    public final PoiCoordinate LIZ() {
        DPoint dPoint;
        if (this.LIZJ == CoordinateType.GCJ02) {
            return this;
        }
        CoordinateConverter coordinateConverter = LIZLLL;
        coordinateConverter.from(CoordinateConverter.CoordType.GPS);
        DPoint dPoint2 = new DPoint();
        dPoint2.setLatitude(this.LIZ);
        dPoint2.setLongitude(this.LIZIZ);
        try {
            coordinateConverter.coord(dPoint2);
            dPoint = coordinateConverter.convert();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.coo2.poi60", "con14gc", "java/lang/Exception", ProfileManager.VERSION);
            dPoint = new DPoint();
            dPoint.setLatitude(0.0d);
            dPoint.setLongitude(0.0d);
        }
        C1489510oks c1489510oks = new C1489510oks();
        c1489510oks.LIZIZ = dPoint.getLongitude();
        c1489510oks.LIZ = dPoint.getLatitude();
        c1489510oks.LIZJ = CoordinateType.GCJ02;
        return c1489510oks.LIZ();
    }

    public final double LIZIZ(PoiCoordinate poiCoordinate) {
        CoordinateType coordinateType;
        float fCalculateLineDistance;
        if (poiCoordinate.LIZJ == null) {
            poiCoordinate.LIZJ = CoordinateType.WGS84;
        }
        if (this.LIZJ == null) {
            this.LIZJ = CoordinateType.WGS84;
        }
        CoordinateType coordinateType2 = this.LIZJ;
        CoordinateType coordinateType3 = CoordinateType.WGS84;
        if ((coordinateType2 == coordinateType3 && poiCoordinate.LIZJ == coordinateType3) || (coordinateType2 == (coordinateType = CoordinateType.GCJ02) && poiCoordinate.LIZJ == coordinateType)) {
            DPoint dPoint = new DPoint();
            dPoint.setLongitude(this.LIZIZ);
            dPoint.setLatitude(this.LIZ);
            DPoint dPoint2 = new DPoint();
            dPoint2.setLongitude(poiCoordinate.LIZIZ);
            dPoint2.setLatitude(poiCoordinate.LIZ);
            fCalculateLineDistance = CoordinateConverter.calculateLineDistance(dPoint, dPoint2);
        } else if (poiCoordinate.LIZJ == coordinateType3) {
            CoordinateConverter coordinateConverter = LIZLLL;
            coordinateConverter.from(CoordinateConverter.CoordType.GPS);
            DPoint dPoint3 = new DPoint();
            dPoint3.setLatitude(poiCoordinate.LIZ);
            dPoint3.setLongitude(poiCoordinate.LIZIZ);
            try {
                coordinateConverter.coord(dPoint3);
                DPoint dPointConvert = coordinateConverter.convert();
                DPoint dPoint4 = new DPoint();
                dPoint4.setLongitude(this.LIZIZ);
                dPoint4.setLatitude(this.LIZ);
                fCalculateLineDistance = CoordinateConverter.calculateLineDistance(dPoint4, dPointConvert);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.coo2.poi60", "dis5t", "java/lang/Exception", ProfileManager.VERSION);
                return 0.0d;
            }
        } else {
            if (coordinateType2 == coordinateType3) {
                CoordinateConverter coordinateConverter2 = LIZLLL;
                coordinateConverter2.from(CoordinateConverter.CoordType.GPS);
                DPoint dPoint5 = new DPoint();
                dPoint5.setLatitude(this.LIZ);
                dPoint5.setLongitude(this.LIZIZ);
                try {
                    coordinateConverter2.coord(dPoint5);
                    DPoint dPointConvert2 = coordinateConverter2.convert();
                    DPoint dPoint6 = new DPoint();
                    dPoint6.setLongitude(poiCoordinate.LIZIZ);
                    dPoint6.setLatitude(poiCoordinate.LIZ);
                    fCalculateLineDistance = CoordinateConverter.calculateLineDistance(dPointConvert2, dPoint6);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.p.coo2.poi60", "dis5t", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            return 0.0d;
        }
        return fCalculateLineDistance / 1000.0f;
    }
}
