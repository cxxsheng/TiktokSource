package com.ss.android.ugc.aweme.poi.utils;

import X.C1489510oks;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.ArrayMap;
import com.GlobalProxyLancet;
import com.amap.api.location.CoordinateConverter;
import com.amap.api.location.DPoint;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.appjump.AppJumpEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.poi.coordinate.PoiCoordinate;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes38.dex */
public final class ThirdMapNaviHelper {
    public static final ArrayMap<String, MapType> LIZ;

    static {
        ArrayMap<String, MapType> arrayMap = new ArrayMap<>();
        LIZ = arrayMap;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(arrayMap, "amap", MapType.TYPE_GAODE);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(arrayMap, "baidumap", MapType.TYPE_BAIDU);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(arrayMap, "qqmap", MapType.TYPE_TENCENT);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(arrayMap, "googlemap", MapType.TYPE_GOOGLE);
    }

    public static PoiCoordinate LIZ(double d, double d2) {
        DPoint dPoint;
        CoordinateConverter coordinateConverter = PoiCoordinate.LIZLLL;
        C1489510oks c1489510oks = new C1489510oks();
        c1489510oks.LIZIZ = d2;
        c1489510oks.LIZ = d;
        PoiCoordinate.CoordinateType coordinateType = PoiCoordinate.CoordinateType.WGS84;
        c1489510oks.LIZJ = coordinateType;
        if (coordinateType != PoiCoordinate.CoordinateType.GCJ02) {
            CoordinateConverter coordinateConverter2 = PoiCoordinate.LIZLLL;
            coordinateConverter2.from(CoordinateConverter.CoordType.GPS);
            DPoint dPoint2 = new DPoint();
            dPoint2.setLatitude(c1489510oks.LIZ);
            dPoint2.setLongitude(c1489510oks.LIZIZ);
            try {
                coordinateConverter2.coord(dPoint2);
                dPoint = coordinateConverter2.convert();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.coo2.poi156", "con14gc", "java/lang/Exception", ProfileManager.VERSION);
                dPoint = new DPoint();
                dPoint.setLatitude(0.0d);
                dPoint.setLongitude(0.0d);
            }
            c1489510oks = new C1489510oks();
            c1489510oks.LIZ = dPoint.getLatitude();
            c1489510oks.LIZIZ = dPoint.getLongitude();
            c1489510oks.LIZJ = PoiCoordinate.CoordinateType.GCJ02;
        }
        return c1489510oks.LIZ();
    }

    public enum MapType {
        TYPE_GAODE("com.autonavi.minimap"),
        TYPE_BAIDU("com.baidu.BaiduMap"),
        TYPE_TENCENT("com.tencent.map"),
        TYPE_GOOGLE("com.google.android.apps.maps");

        public String name;

        MapType(String str) {
            this.name = str;
        }
    }

    public static void LIZIZ(Context context, String str, double d, double d2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://maps.google.com/maps?q=");
        sb.append(d);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(d2);
        sb.append("(");
        sb.append(str);
        sb.append(")");
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(StringBuilderCache.release(sb)));
        intent.setPackage("com.google.android.apps.maps");
        AppJumpEntry.startActivity(context, intent, TokenCert.with("bpea-poi_jump_to_google_map"));
    }
}
