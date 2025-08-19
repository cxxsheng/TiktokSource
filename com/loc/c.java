package com.loc;

import android.os.Bundle;
import com.amap.api.fence.DistrictItem;
import com.amap.api.fence.GeoFence;
import com.amap.api.fence.PoiItem;
import com.amap.api.location.DPoint;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class c {
    public static long a;

    public static double a(DPoint dPoint, DPoint dPoint2, DPoint dPoint3) {
        double longitude;
        double latitude;
        double longitude2 = dPoint.getLongitude() - dPoint2.getLongitude();
        double latitude2 = dPoint.getLatitude() - dPoint2.getLatitude();
        double longitude3 = dPoint3.getLongitude() - dPoint2.getLongitude();
        double latitude3 = dPoint3.getLatitude() - dPoint2.getLatitude();
        double d = ((longitude2 * longitude3) + (latitude2 * latitude3)) / ((longitude3 * longitude3) + (latitude3 * latitude3));
        boolean z = dPoint2.getLongitude() == dPoint3.getLongitude() && dPoint2.getLatitude() == dPoint3.getLatitude();
        if (d < 0.0d || z) {
            longitude = dPoint2.getLongitude();
            latitude = dPoint2.getLatitude();
        } else if (d > 1.0d) {
            longitude = dPoint3.getLongitude();
            latitude = dPoint3.getLatitude();
        } else {
            longitude = dPoint2.getLongitude() + (longitude3 * d);
            latitude = dPoint2.getLatitude() + (d * latitude3);
        }
        return gd.a(new DPoint(dPoint.getLatitude(), dPoint.getLongitude()), new DPoint(latitude, longitude));
    }

    public static int a(String str, List<GeoFence> list, Bundle bundle) {
        JSONArray jSONArrayOptJSONArray;
        try {
            JSONObject jSONObject = new JSONObject(str);
            char c = 0;
            int iOptInt = jSONObject.optInt("status", 0);
            int iOptInt2 = jSONObject.optInt("infocode", 0);
            if (iOptInt != 1 || (jSONArrayOptJSONArray = jSONObject.optJSONArray("pois")) == null) {
                return iOptInt2;
            }
            int i = 0;
            while (i < jSONArrayOptJSONArray.length()) {
                GeoFence geoFence = new GeoFence();
                PoiItem poiItem = new PoiItem();
                JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
                poiItem.setPoiId(jSONObject2.optString("id"));
                poiItem.setPoiName(jSONObject2.optString("name"));
                poiItem.setPoiType(jSONObject2.optString("type"));
                poiItem.setTypeCode(jSONObject2.optString("typecode"));
                poiItem.setAddress(jSONObject2.optString("address"));
                String strOptString = jSONObject2.optString("location");
                if (strOptString != null) {
                    String[] strArrSplit = strOptString.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    poiItem.setLongitude(Double.parseDouble(strArrSplit[c]));
                    poiItem.setLatitude(Double.parseDouble(strArrSplit[1]));
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    DPoint dPoint = new DPoint(poiItem.getLatitude(), poiItem.getLongitude());
                    arrayList2.add(dPoint);
                    arrayList.add(arrayList2);
                    geoFence.setPointList(arrayList);
                    geoFence.setCenter(dPoint);
                }
                poiItem.setTel(jSONObject2.optString("tel"));
                poiItem.setProvince(jSONObject2.optString("pname"));
                poiItem.setCity(jSONObject2.optString("cityname"));
                poiItem.setAdname(jSONObject2.optString("adname"));
                geoFence.setPoiItem(poiItem);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(a());
                geoFence.setFenceId(StringBuilderCache.release(sb));
                if (bundle != null) {
                    geoFence.setCustomId(bundle.getString("customId"));
                    geoFence.setPendingIntentAction(bundle.getString("pendingIntentAction"));
                    geoFence.setType(2);
                    geoFence.setRadius(bundle.getFloat("fenceRadius"));
                    geoFence.setExpiration(bundle.getLong("expiration"));
                    geoFence.setActivatesAction(bundle.getInt("activatesAction", 1));
                }
                if (list != null) {
                    list.add(geoFence);
                }
                i++;
                c = 0;
            }
            return iOptInt2;
        } catch (Throwable unused) {
            return 5;
        }
    }

    public static synchronized long a() {
        long jB = gd.b();
        long j = a;
        if (jB > j) {
            a = jB;
        } else {
            a = j + 1;
        }
        return a;
    }

    private List<DPoint> a(List<DPoint> list, float f) {
        if (list == null) {
            return null;
        }
        if (list.size() <= 2) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        DPoint dPoint = list.get(0);
        DPoint dPoint2 = list.get(list.size() - 1);
        double d = 0.0d;
        int i = 0;
        for (int i2 = 1; i2 < list.size() - 1; i2++) {
            double dA = a(list.get(i2), dPoint, dPoint2);
            if (dA > d) {
                i = i2;
                d = dA;
            }
        }
        if (d < f) {
            arrayList.add(dPoint);
            arrayList.add(dPoint2);
            return arrayList;
        }
        List<DPoint> listA = a(list.subList(0, i + 1), f);
        List<DPoint> listA2 = a(list.subList(i, list.size()), f);
        arrayList.addAll(listA);
        arrayList.remove(arrayList.size() - 1);
        arrayList.addAll(listA2);
        return arrayList;
    }

    public static int b(String str, List<GeoFence> list, Bundle bundle) {
        return a(str, list, bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r31v0, types: [com.loc.c] */
    /* JADX WARN: Type inference failed for: r33v0, types: [java.util.List, java.util.List<com.amap.api.fence.GeoFence>] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.amap.api.fence.DistrictItem, java.lang.Object] */
    public final int c(String str, List<GeoFence> list, Bundle bundle) {
        JSONArray jSONArrayOptJSONArray;
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("status", 0);
            int iOptInt2 = jSONObject.optInt("infocode", 0);
            String string = bundle.getString("customId");
            String string2 = bundle.getString("pendingIntentAction");
            float f = bundle.getFloat("fenceRadius");
            long j = bundle.getLong("expiration");
            int i = bundle.getInt("activatesAction", 1);
            if (iOptInt != 1 || (jSONArrayOptJSONArray = jSONObject.optJSONArray("districts")) == null) {
                return iOptInt2;
            }
            for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                GeoFence geoFence = new GeoFence();
                JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i2);
                String strOptString = jSONObject2.optString("citycode");
                String strOptString2 = jSONObject2.optString("adcode");
                String strOptString3 = jSONObject2.optString("name");
                String string3 = JSONObjectProtectorUtils.getString(jSONObject2, "center");
                DPoint dPoint = new DPoint();
                if (string3 != null) {
                    String[] strArrSplit = string3.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    dPoint.setLatitude(Double.parseDouble(strArrSplit[1]));
                    dPoint.setLongitude(Double.parseDouble(strArrSplit[0]));
                    geoFence.setCenter(dPoint);
                }
                geoFence.setCustomId(string);
                geoFence.setPendingIntentAction(string2);
                geoFence.setType(3);
                geoFence.setRadius(f);
                geoFence.setExpiration(j);
                geoFence.setActivatesAction(i);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(a());
                geoFence.setFenceId(StringBuilderCache.release(sb));
                String strOptString4 = jSONObject2.optString("polyline");
                if (strOptString4 != null) {
                    float fMin = Float.MAX_VALUE;
                    float fMax = Float.MIN_VALUE;
                    for (String str2 : strOptString4.split("\\|")) {
                        ?? districtItem = new DistrictItem();
                        ?? arrayList3 = new ArrayList();
                        districtItem.setCitycode(strOptString);
                        districtItem.setAdcode(strOptString2);
                        districtItem.setDistrictName(strOptString3);
                        for (String str3 : str2.split(";")) {
                            String[] strArrSplit2 = str3.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                            if (strArrSplit2.length > 1) {
                                arrayList3.add(new DPoint(Double.parseDouble(strArrSplit2[1]), Double.parseDouble(strArrSplit2[0])));
                            }
                        }
                        if (arrayList3.size() > 100.0f) {
                            arrayList3 = a(arrayList3, 100.0f);
                        }
                        arrayList2.add(arrayList3);
                        districtItem.setPolyline(arrayList3);
                        arrayList.add(districtItem);
                        fMax = Math.max(fMax, a.b(dPoint, (List<DPoint>) arrayList3));
                        fMin = Math.min(fMin, a.a(dPoint, (List<DPoint>) arrayList3));
                    }
                    geoFence.setMaxDis2Center(fMax);
                    geoFence.setMinDis2Center(fMin);
                    geoFence.setDistrictItemList(arrayList);
                    geoFence.setPointList(arrayList2);
                    list.add(geoFence);
                }
            }
            return iOptInt2;
        } catch (Throwable unused) {
            return 5;
        }
    }
}
