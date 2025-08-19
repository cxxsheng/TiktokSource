package com.loc;

import O.O;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.Parcelable;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.amap.api.fence.GeoFence;
import com.amap.api.fence.GeoFenceListener;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClient;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.AMapLocationListener;
import com.amap.api.location.DPoint;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class a {
    public static boolean A;
    public gb a;
    public Context b;
    public PendingIntent c;
    public String d;
    public GeoFenceListener e;
    public Object z = new Object();
    public volatile int f = 1;
    public ArrayList<GeoFence> g = new ArrayList<>();
    public c h = null;
    public Object i = new Object();
    public Object j = new Object();
    public HandlerC0167a k = null;
    public b l = null;

    /* renamed from: m, reason: collision with root package name */
    public volatile boolean f8217m = false;
    public volatile boolean n = false;
    public volatile boolean o = false;
    public com.loc.b p = null;
    public com.loc.c q = null;
    public AMapLocationClient r = null;
    public volatile AMapLocation s = null;

    /* renamed from: t, reason: collision with root package name */
    public long f8218t = 0;
    public AMapLocationClientOption u = null;
    public int v = 0;
    public AMapLocationListener w = new AMapLocationListener() { // from class: com.loc.a.1
        @Override // com.amap.api.location.AMapLocationListener
        public final void onLocationChanged(AMapLocation aMapLocation) {
            int errorCode;
            Object[] objArr = {aMapLocation};
            if (!(HeliosOptimize.shouldSkip(101329, this, objArr) | HeliosOptimize.shouldSkip(101329, this))) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Lcom/amap/api/location/AMapLocation;)V");
                extraInfo.setHashTokenValue(-1567273146);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(101329, "com/loc/a$1", "onLocationChanged", this, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
            try {
                if (!a.this.y && a.this.o) {
                    a.this.s = aMapLocation;
                    if (aMapLocation != null) {
                        errorCode = aMapLocation.getErrorCode();
                        if (aMapLocation.getErrorCode() == 0) {
                            a.this.f8218t = gd.b();
                            a.this.a(5, (Bundle) null, 0L);
                            a aVar = a.this;
                            aVar.v = 0;
                            aVar.a(6, (Bundle) null, 0L);
                            return;
                        }
                        a.a("定位失败", aMapLocation.getErrorCode(), aMapLocation.getErrorInfo(), O.C("locationDetail:", aMapLocation.getLocationDetail()));
                    } else {
                        errorCode = 8;
                    }
                    Bundle bundle = new Bundle();
                    if (!a.this.f8217m) {
                        a.this.b(7);
                        bundle.putLong("interval", 2000L);
                        a.this.a(8, bundle, 2000L);
                    }
                    a aVar2 = a.this;
                    int i = aVar2.v + 1;
                    aVar2.v = i;
                    if (i >= 3) {
                        bundle.putInt("location_errorcode", errorCode);
                        a.this.a(1002, bundle);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    };
    public final int x = 3;
    public volatile boolean y = false;

    /* renamed from: com.loc.a$a, reason: collision with other inner class name */
    public class HandlerC0167a extends TransmitHandler {
        public HandlerC0167a(Looper looper) {
            super(looper);
        }

        public final void com_loc_a$a_fork_by_async_handleMessage(Message message) {
            try {
                switch (message.what) {
                    case 0:
                        a.this.b(message.getData());
                        break;
                    case 1:
                        a.this.c(message.getData());
                        break;
                    case 2:
                        a.this.e(message.getData());
                        break;
                    case 3:
                        a.this.d(message.getData());
                        break;
                    case 4:
                        a.this.f(message.getData());
                        break;
                    case 5:
                        a.this.e();
                        break;
                    case 6:
                        a aVar = a.this;
                        aVar.a(aVar.s);
                        break;
                    case 7:
                        a.this.d();
                        break;
                    case 8:
                        a.this.j(message.getData());
                        break;
                    case 9:
                        a.this.a(message.getData());
                        break;
                    case 10:
                        a.this.c();
                        break;
                    case 11:
                        a.this.h(message.getData());
                        break;
                    case 12:
                        a.this.g(message.getData());
                        break;
                    case 13:
                        a.this.g();
                        break;
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            try {
                StackCarrier.replay(message);
                com_loc_a$a_fork_by_async_handleMessage(message);
            } finally {
                StackCarrier.restore();
            }
        }
    }

    public static class b extends TransmitHandlerThread {
        public CallbackRunnable _d_p;

        public b(String str) {
            super(str);
        }

        @Override // com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2, android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
        public final void run() {
            try {
                super.run();
            } catch (Throwable unused) {
            }
        }
    }

    public class c extends TransmitHandler {
        public c() {
        }

        public c(Looper looper) {
            super(looper);
        }

        public final void com_loc_a$c_fork_by_async_handleMessage(Message message) {
            try {
                Bundle data = message.getData();
                switch (message.what) {
                    case 1000:
                        a.this.i(data);
                        return;
                    case 1001:
                        try {
                            a.this.b((GeoFence) data.getParcelable("geoFence"));
                            return;
                        } catch (Throwable th) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                            return;
                        }
                    case 1002:
                        try {
                            a.this.c(data.getInt("location_errorcode"));
                            return;
                        } catch (Throwable th2) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                            return;
                        }
                    default:
                        return;
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            try {
                StackCarrier.replay(message);
                com_loc_a$c_fork_by_async_handleMessage(message);
            } finally {
                StackCarrier.restore();
            }
        }
    }

    public a(Context context) {
        try {
            this.b = context.getApplicationContext();
            j();
        } catch (Throwable th) {
            fv.a(th, "GeoFenceManger", "<init>");
        }
    }

    public static float a(AMapLocation aMapLocation, List<GeoFence> list) {
        float fMin = Float.MAX_VALUE;
        if (aMapLocation != null && aMapLocation.getErrorCode() == 0 && list != null && !list.isEmpty()) {
            DPoint dPoint = new DPoint(aMapLocation.getLatitude(), aMapLocation.getLongitude());
            for (GeoFence geoFence : list) {
                if (geoFence.isAble()) {
                    float fA = gd.a(dPoint, geoFence.getCenter());
                    if (fA > geoFence.getMinDis2Center() && fA < geoFence.getMaxDis2Center()) {
                        return 0.0f;
                    }
                    if (fA > geoFence.getMaxDis2Center()) {
                        fMin = Math.min(fMin, fA - geoFence.getMaxDis2Center());
                    }
                    if (fA < geoFence.getMinDis2Center()) {
                        fMin = Math.min(fMin, geoFence.getMinDis2Center() - fA);
                    }
                }
            }
        }
        return fMin;
    }

    public static float a(DPoint dPoint, List<DPoint> list) {
        float fMin = Float.MAX_VALUE;
        if (dPoint != null && list != null && !list.isEmpty()) {
            Iterator<DPoint> it = list.iterator();
            while (it.hasNext()) {
                fMin = Math.min(fMin, gd.a(dPoint, it.next()));
            }
        }
        return fMin;
    }

    private int a(List<GeoFence> list) {
        try {
            if (this.g == null) {
                this.g = new ArrayList<>();
            }
            Iterator<GeoFence> it = list.iterator();
            while (it.hasNext()) {
                c(it.next());
            }
            return 0;
        } catch (Throwable th) {
            fv.a(th, "GeoFenceManager", "addGeoFenceList");
            a("添加围栏失败", 8, th.getMessage(), new String[0]);
            return 8;
        }
    }

    public static Bundle a(GeoFence geoFence, String str, String str2, int i, int i2) {
        Bundle bundle = new Bundle();
        if (str == null) {
            str = "";
        }
        bundle.putString("fenceid", str);
        bundle.putString("customId", str2);
        bundle.putInt("event", i);
        bundle.putInt("location_errorcode", i2);
        bundle.putParcelable("fence", geoFence);
        return bundle;
    }

    private GeoFence a(Bundle bundle, boolean z) {
        GeoFence geoFence = new GeoFence();
        ArrayList arrayList = new ArrayList();
        DPoint dPoint = new DPoint();
        if (z) {
            geoFence.setType(1);
            arrayList = bundle.getParcelableArrayList("pointList");
            if (arrayList != null) {
                dPoint = b(arrayList);
            }
            geoFence.setMaxDis2Center(b(dPoint, arrayList));
            geoFence.setMinDis2Center(a(dPoint, arrayList));
        } else {
            geoFence.setType(0);
            dPoint = (DPoint) bundle.getParcelable("centerPoint");
            if (dPoint != null) {
                arrayList.add(dPoint);
            }
            float f = bundle.getFloat("fenceRadius", 1000.0f);
            float f2 = f > 0.0f ? f : 1000.0f;
            geoFence.setRadius(f2);
            geoFence.setMinDis2Center(f2);
            geoFence.setMaxDis2Center(f2);
        }
        geoFence.setActivatesAction(this.f);
        geoFence.setCustomId(bundle.getString("customId"));
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(arrayList);
        geoFence.setPointList(arrayList2);
        geoFence.setCenter(dPoint);
        geoFence.setPendingIntentAction(this.d);
        geoFence.setExpiration(-1L);
        geoFence.setPendingIntent(this.c);
        StringBuilder sb = new StringBuilder();
        sb.append(com.loc.c.a());
        geoFence.setFenceId(sb.toString());
        gb gbVar = this.a;
        if (gbVar != null) {
            gbVar.a(this.b, 2);
        }
        return geoFence;
    }

    public static void a(String str, int i, String str2, String... strArr) {
        StringBuffer stringBuffer = new StringBuffer("===========================================\n");
        stringBuffer.append(O.C("              ", str, "                "));
        stringBuffer.append("\n-------------------------------------------\n");
        stringBuffer.append("errorCode:".concat(String.valueOf(i)));
        stringBuffer.append("\n");
        stringBuffer.append("错误信息:".concat(String.valueOf(str2)));
        stringBuffer.append("\n");
        if (strArr.length > 0) {
            for (String str3 : strArr) {
                stringBuffer.append(str3);
                stringBuffer.append("\n");
            }
        }
        stringBuffer.append("===========================================\n");
    }

    public static boolean a(int i, String str, String str2, DPoint dPoint) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (i == 1) {
            return !TextUtils.isEmpty(str2);
        }
        if (i != 2) {
            return true;
        }
        if (dPoint != null) {
            if (dPoint.getLatitude() <= 90.0d && dPoint.getLatitude() >= -90.0d && dPoint.getLongitude() <= 180.0d && dPoint.getLongitude() >= -180.0d) {
                return true;
            }
            a("添加围栏失败", 0, "经纬度错误，传入的纬度：" + dPoint.getLatitude() + "传入的经度:" + dPoint.getLongitude(), new String[0]);
        }
        return false;
    }

    public static boolean a(GeoFence geoFence, int i) {
        boolean z = false;
        if ((i & 1) == 1) {
            try {
                if (geoFence.getStatus() == 1) {
                    z = true;
                }
            } catch (Throwable th) {
                fv.a(th, "Utils", "remindStatus");
                return z;
            }
        }
        if ((i & 2) == 2 && geoFence.getStatus() == 2) {
            z = true;
        }
        if ((i & 4) == 4) {
            if (geoFence.getStatus() == 3) {
                return true;
            }
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0029 A[Catch: all -> 0x0055, TryCatch #0 {all -> 0x0055, blocks: (B:3:0x0001, B:6:0x0009, B:8:0x000f, B:10:0x0019, B:21:0x0038, B:22:0x0040, B:24:0x0046, B:18:0x0029), top: B:31:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0038 A[Catch: all -> 0x0055, TryCatch #0 {all -> 0x0055, blocks: (B:3:0x0001, B:6:0x0009, B:8:0x000f, B:10:0x0019, B:21:0x0038, B:22:0x0040, B:24:0x0046, B:18:0x0029), top: B:31:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean a(com.amap.api.location.AMapLocation r4, com.amap.api.fence.GeoFence r5) {
        /*
            r3 = 0
            boolean r0 = com.loc.gd.a(r4)     // Catch: java.lang.Throwable -> L55
            if (r0 == 0) goto L28
            if (r5 == 0) goto L28
            java.util.List r0 = r5.getPointList()     // Catch: java.lang.Throwable -> L55
            if (r0 == 0) goto L28
            java.util.List r0 = r5.getPointList()     // Catch: java.lang.Throwable -> L55
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L55
            if (r0 != 0) goto L28
            int r1 = r5.getType()     // Catch: java.lang.Throwable -> L55
            r2 = 1
            if (r1 == 0) goto L29
            if (r1 == r2) goto L38
            r0 = 2
            if (r1 == r0) goto L29
            r0 = 3
            if (r1 == r0) goto L38
        L28:
            return r3
        L29:
            com.amap.api.location.DPoint r1 = r5.getCenter()     // Catch: java.lang.Throwable -> L55
            float r0 = r5.getRadius()     // Catch: java.lang.Throwable -> L55
            boolean r0 = a(r4, r1, r0)     // Catch: java.lang.Throwable -> L55
            if (r0 == 0) goto L28
            goto L54
        L38:
            java.util.List r0 = r5.getPointList()     // Catch: java.lang.Throwable -> L55
            java.util.Iterator r1 = r0.iterator()     // Catch: java.lang.Throwable -> L55
        L40:
            boolean r0 = r1.hasNext()     // Catch: java.lang.Throwable -> L55
            if (r0 == 0) goto L28
            java.lang.Object r0 = r1.next()     // Catch: java.lang.Throwable -> L55
            java.util.List r0 = (java.util.List) r0     // Catch: java.lang.Throwable -> L55
            boolean r0 = b(r4, r0)     // Catch: java.lang.Throwable -> L55
            if (r0 == 0) goto L40
            r3 = 1
            goto L40
        L54:
            return r2
        L55:
            r2 = move-exception
            java.lang.String r1 = "Utils"
            java.lang.String r0 = "isInGeoFence"
            com.loc.fv.a(r2, r1, r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.loc.a.a(com.amap.api.location.AMapLocation, com.amap.api.fence.GeoFence):boolean");
    }

    public static boolean a(AMapLocation aMapLocation, DPoint dPoint, float f) {
        return gd.a(new double[]{dPoint.getLatitude(), dPoint.getLongitude(), aMapLocation.getLatitude(), aMapLocation.getLongitude()}) <= f;
    }

    public static float b(DPoint dPoint, List<DPoint> list) {
        float fMax = Float.MIN_VALUE;
        if (dPoint != null && list != null && !list.isEmpty()) {
            Iterator<DPoint> it = list.iterator();
            while (it.hasNext()) {
                fMax = Math.max(fMax, gd.a(dPoint, it.next()));
            }
        }
        return fMax;
    }

    public static DPoint b(List<DPoint> list) {
        DPoint dPoint = new DPoint();
        if (list == null) {
            return dPoint;
        }
        try {
            double latitude = 0.0d;
            double longitude = 0.0d;
            for (DPoint dPoint2 : list) {
                latitude += dPoint2.getLatitude();
                longitude += dPoint2.getLongitude();
            }
            return new DPoint(gd.b(latitude / list.size()), gd.b(longitude / list.size()));
        } catch (Throwable th) {
            fv.a(th, "GeoFenceUtil", "getPolygonCenter");
            return dPoint;
        }
    }

    private void b(int i, Bundle bundle) {
        int iD;
        int i2;
        int i3;
        String strA;
        int iA;
        Bundle bundle2 = new Bundle();
        try {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            if (bundle == null || bundle.isEmpty()) {
                iD = 1;
            } else {
                ArrayList arrayList2 = new ArrayList();
                String string = bundle.getString("customId");
                String string2 = bundle.getString("keyWords");
                String string3 = bundle.getString("city");
                String string4 = bundle.getString("poiType");
                DPoint dPoint = (DPoint) bundle.getParcelable("centerPoint");
                int i4 = bundle.getInt("searchSize", 10);
                float f = bundle.getFloat("aroundRadius", 3000.0f);
                if (a(i, string2, string4, dPoint)) {
                    Bundle bundle3 = new Bundle();
                    bundle3.putString("customId", string);
                    bundle3.putString("pendingIntentAction", this.d);
                    bundle3.putLong("expiration", -1L);
                    bundle3.putInt("activatesAction", this.f);
                    try {
                        if (i == 1) {
                            i2 = 2;
                            i3 = 3;
                            bundle3.putFloat("fenceRadius", 1000.0f);
                            strA = this.p.a(this.b, "http://restsdk.amap.com/v3/place/text?", string2, string4, string3, String.valueOf(i4));
                        } else if (i != 2) {
                            strA = i != 3 ? null : this.p.a(this.b, "http://restsdk.amap.com/v3/config/district?", string2);
                            i2 = 2;
                            i3 = 3;
                        } else {
                            double dB = gd.b(dPoint.getLatitude());
                            double dB2 = gd.b(dPoint.getLongitude());
                            int iIntValue = Float.valueOf(f).intValue();
                            bundle3.putFloat("fenceRadius", 200.0f);
                            i2 = 2;
                            strA = this.p.a(this.b, "http://restsdk.amap.com/v3/place/around?", string2, string4, String.valueOf(i4), String.valueOf(dB), String.valueOf(dB2), String.valueOf(iIntValue));
                            i3 = 3;
                        }
                        if (strA != null) {
                            if (1 == i) {
                                iA = com.loc.c.a(strA, arrayList2, bundle3);
                            } else {
                                iA = 0;
                                if (i2 == i) {
                                    iA = com.loc.c.b(strA, arrayList2, bundle3);
                                } else if (i3 == i) {
                                    iA = this.q.c(strA, arrayList2, bundle3);
                                }
                            }
                            if (iA != 10000) {
                                iD = d(iA);
                            } else if (arrayList2.isEmpty()) {
                                iD = 16;
                            } else {
                                iD = a(arrayList2);
                                if (iD == 0) {
                                    try {
                                        arrayList.addAll(arrayList2);
                                    } catch (Throwable th) {
                                        th = th;
                                        try {
                                            fv.a(th, "GeoFenceManager", "doAddGeoFenceNearby");
                                            bundle2.putInt("errorCode", 8);
                                            a(1000, bundle2);
                                            return;
                                        } catch (Throwable th2) {
                                            bundle2.putInt("errorCode", iD);
                                            a(1000, bundle2);
                                            throw th2;
                                        }
                                    }
                                }
                            }
                        } else {
                            iD = 4;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        iD = 0;
                        fv.a(th, "GeoFenceManager", "doAddGeoFenceNearby");
                        bundle2.putInt("errorCode", 8);
                        a(1000, bundle2);
                        return;
                    }
                } else {
                    iD = 1;
                }
                bundle2.putString("customId", string);
                bundle2.putParcelableArrayList("resultList", arrayList);
            }
            bundle2.putInt("errorCode", iD);
            a(1000, bundle2);
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public static boolean b(AMapLocation aMapLocation, GeoFence geoFence) {
        boolean z = false;
        try {
            if (!a(aMapLocation, geoFence)) {
                if (geoFence.getStatus() == 2) {
                    return false;
                }
                try {
                    geoFence.setStatus(2);
                    geoFence.setEnterTime(-1L);
                    return true;
                } catch (Throwable th) {
                    th = th;
                    z = true;
                    fv.a(th, "Utils", "isFenceStatusChanged");
                    return z;
                }
            }
            if (geoFence.getEnterTime() == -1) {
                if (geoFence.getStatus() == 1) {
                    return false;
                }
                geoFence.setEnterTime(gd.b());
                geoFence.setStatus(1);
                return true;
            }
            if (geoFence.getStatus() == 3 || gd.b() - geoFence.getEnterTime() <= 600000) {
                return false;
            }
            geoFence.setStatus(3);
            return true;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static boolean b(AMapLocation aMapLocation, List<DPoint> list) {
        if (list.size() < 3) {
            return false;
        }
        return fv.a(new DPoint(aMapLocation.getLatitude(), aMapLocation.getLongitude()), list);
    }

    private int c(GeoFence geoFence) {
        try {
            if (this.g == null) {
                this.g = new ArrayList<>();
            }
            if (this.g.contains(geoFence)) {
                return 17;
            }
            this.g.add(geoFence);
            return 0;
        } catch (Throwable th) {
            fv.a(th, "GeoFenceManager", "addGeoFence2List");
            a("添加围栏失败", 8, th.getMessage(), new String[0]);
            return 8;
        }
    }

    /* renamed from: com_loc_a_-1218437395_com_amap_api_location_AMapLocationClient_startLocation, reason: not valid java name */
    public static void m730x45d9eb00(AMapLocationClient aMapLocationClient) {
        if (HeliosOptimize.shouldSkip(200100, aMapLocationClient)) {
            aMapLocationClient.startLocation();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(200100, aMapLocationClient, objArr)) {
            aMapLocationClient.startLocation();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(-1218437395);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(200100, "com/amap/api/location/AMapLocationClient", "startLocation", aMapLocationClient, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        aMapLocationClient.startLocation();
    }

    public static void com_loc_a_1031460637_com_amap_api_location_AMapLocationClient_startLocation(AMapLocationClient aMapLocationClient) {
        if (HeliosOptimize.shouldSkip(200100, aMapLocationClient)) {
            aMapLocationClient.startLocation();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(200100, aMapLocationClient, objArr)) {
            aMapLocationClient.startLocation();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(1031460637);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(200100, "com/amap/api/location/AMapLocationClient", "startLocation", aMapLocationClient, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        aMapLocationClient.startLocation();
    }

    public static int d(int i) {
        if (i != 1) {
            int i2 = 7;
            if (i != 7 && i != 4 && i != 5 && i != 16 && i != 17) {
                switch (i) {
                    case 10000:
                        return 0;
                    case 10001:
                    case BuildConfig.VERSION_CODE /* 10002 */:
                    case 10007:
                    case 10008:
                    case 10009:
                    case 10012:
                    case 10013:
                        break;
                    case 10003:
                    case 10004:
                    case 10005:
                    case 10006:
                    case 10010:
                    case 10011:
                    case 10014:
                    case 10015:
                    case 10016:
                    case 10017:
                        i = 4;
                        break;
                    default:
                        i2 = 8;
                        switch (i) {
                            case 20000:
                            case 20001:
                            case 20002:
                                i = 1;
                                break;
                        }
                }
                i = i2;
            }
        }
        a("添加围栏失败", i, "searchErrCode is ".concat(String.valueOf(i)), new String[0]);
        return i;
    }

    private void d(GeoFence geoFence) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("geoFence", geoFence);
        a(1001, bundle);
    }

    private void j() {
        c cVar;
        if (!this.o) {
            this.o = true;
        }
        if (this.n) {
            return;
        }
        try {
            if (Looper.myLooper() == null) {
                c cVar2 = new c(this.b.getMainLooper());
                QmiHandler.setName2(cVar2, "a_j_h");
                cVar = cVar2;
            } else {
                c cVar3 = new c();
                QmiHandler.setName2(cVar3, "a_j_h");
                cVar = cVar3;
            }
            this.h = cVar;
        } catch (Throwable th) {
            fv.a(th, "GeoFenceManger", "init 1");
        }
        try {
            b bVar = new b("fenceActionThread");
            this.l = bVar;
            ThreadMethodProxy.setPriority(bVar, 5);
            ThreadMethodProxy.start(this.l);
            HandlerC0167a handlerC0167a = new HandlerC0167a(this.l.getLooper());
            QmiHandler.setName2(handlerC0167a, "a_j_k");
            this.k = handlerC0167a;
        } catch (Throwable th2) {
            fv.a(th2, "GeoFenceManger", "init 2");
        }
        try {
            this.p = new com.loc.b(this.b);
            this.q = new com.loc.c();
            this.u = new AMapLocationClientOption();
            AMapLocationClient aMapLocationClient = new AMapLocationClient(this.b);
            this.r = aMapLocationClient;
            aMapLocationClient.setLocationListener(this.w);
            if (this.a == null) {
                this.a = new gb();
            }
        } catch (Throwable th3) {
            fv.a(th3, "GeoFenceManger", "initBase");
        }
        this.n = true;
        try {
            String str = this.d;
            if (str != null && this.c == null) {
                a(str);
            }
        } catch (Throwable th4) {
            fv.a(th4, "GeoFenceManger", "init 4");
        }
        if (A) {
            return;
        }
        A = true;
        gb.a(this.b, "O020", (JSONObject) null);
    }

    private boolean k() {
        ArrayList<GeoFence> arrayList = this.g;
        if (arrayList == null || arrayList.isEmpty()) {
            return true;
        }
        Iterator<GeoFence> it = this.g.iterator();
        while (it.hasNext()) {
            if (it.next().isAble()) {
                return false;
            }
        }
        return true;
    }

    private void l() {
        try {
            synchronized (this.j) {
                c cVar = this.h;
                if (cVar != null) {
                    QmiHandler.removeCallbacksAndMessages2(cVar, null);
                }
                this.h = null;
            }
        } catch (Throwable th) {
            fv.a(th, "GeoFenceManager", "destroyResultHandler");
        }
    }

    private void m() {
        try {
            synchronized (this.i) {
                HandlerC0167a handlerC0167a = this.k;
                if (handlerC0167a != null) {
                    QmiHandler.removeCallbacksAndMessages2(handlerC0167a, null);
                }
                this.k = null;
            }
        } catch (Throwable th) {
            fv.a(th, "GeoFenceManager", "destroyActionHandler");
        }
    }

    private void n() {
        if (this.y || this.k == null) {
            return;
        }
        if (p()) {
            a(6, (Bundle) null, 0L);
            a(5, (Bundle) null, 0L);
        } else {
            b(7);
            a(7, (Bundle) null, 0L);
        }
    }

    private void o() {
        try {
            if (this.f8217m) {
                b(8);
            }
            AMapLocationClient aMapLocationClient = this.r;
            if (aMapLocationClient != null) {
                aMapLocationClient.stopLocation();
            }
            this.f8217m = false;
        } catch (Throwable unused) {
        }
    }

    private boolean p() {
        return this.s != null && gd.a(this.s) && gd.b() - this.f8218t < ImSdkSlowDbOpCostLimitSettings.DEFAULT;
    }

    public final PendingIntent a(String str) {
        ArrayList<GeoFence> arrayList;
        synchronized (this.z) {
            try {
                Intent intent = new Intent(str);
                intent.setPackage(m.c(this.b));
                this.c = (Build.VERSION.SDK_INT < 31 || this.b.getApplicationInfo().targetSdkVersion < 31) ? PendingIntent.getBroadcast(this.b, 0, intent, 0) : PendingIntent.getBroadcast(this.b, 0, intent, com.huawei.updatesdk.service.appmgr.bean.a.PARSE_IS_REMOVABLE_PREINSTALLED_APK);
                this.d = str;
                arrayList = this.g;
            } finally {
                return this.c;
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                Iterator<GeoFence> it = this.g.iterator();
                while (it.hasNext()) {
                    GeoFence next = it.next();
                    next.setPendingIntent(this.c);
                    next.setPendingIntentAction(this.d);
                }
            }
        }
        return this.c;
    }

    public final void a() {
        try {
            this.o = false;
            a(10, (Bundle) null, 0L);
        } catch (Throwable th) {
            fv.a(th, "GeoFenceManager", "removeGeoFence");
        }
    }

    public final void a(int i) {
        try {
            j();
            if (i > 7 || i <= 0) {
                i = 1;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("activatesAction", i);
            a(9, bundle, 0L);
        } catch (Throwable th) {
            fv.a(th, "GeoFenceManager", "setActivateAction");
        }
    }

    public final void a(int i, Bundle bundle) {
        try {
            synchronized (this.j) {
                c cVar = this.h;
                if (cVar != null) {
                    Message messageObtainMessage = cVar.obtainMessage();
                    messageObtainMessage.what = i;
                    messageObtainMessage.setData(bundle);
                    this.h.sendMessage(messageObtainMessage);
                }
            }
        } catch (Throwable th) {
            fv.a(th, "GeoFenceManager", "sendResultHandlerMessage");
        }
    }

    public final void a(int i, Bundle bundle, long j) {
        try {
            synchronized (this.i) {
                HandlerC0167a handlerC0167a = this.k;
                if (handlerC0167a != null) {
                    Message messageObtainMessage = handlerC0167a.obtainMessage();
                    messageObtainMessage.what = i;
                    messageObtainMessage.setData(bundle);
                    this.k.sendMessageDelayed(messageObtainMessage, j);
                }
            }
        } catch (Throwable th) {
            fv.a(th, "GeoFenceManager", "sendActionHandlerMessage");
        }
    }

    public final void a(Bundle bundle) {
        int i = 1;
        if (bundle != null) {
            try {
                i = bundle.getInt("activatesAction", 1);
            } catch (Throwable th) {
                fv.a(th, "GeoFenceManager", "doSetActivatesAction");
                return;
            }
        }
        if (this.f != i) {
            ArrayList<GeoFence> arrayList = this.g;
            if (arrayList != null && !arrayList.isEmpty()) {
                Iterator<GeoFence> it = this.g.iterator();
                while (it.hasNext()) {
                    GeoFence next = it.next();
                    next.setStatus(0);
                    next.setEnterTime(-1L);
                }
            }
            n();
        }
        this.f = i;
    }

    public final void a(GeoFenceListener geoFenceListener) {
        try {
            this.e = geoFenceListener;
        } catch (Throwable unused) {
        }
    }

    public final void a(AMapLocation aMapLocation) {
        ArrayList<GeoFence> arrayList;
        try {
            if (this.y || (arrayList = this.g) == null || arrayList.isEmpty() || aMapLocation == null || aMapLocation.getErrorCode() != 0) {
                return;
            }
            Iterator<GeoFence> it = this.g.iterator();
            while (it.hasNext()) {
                GeoFence next = it.next();
                if (next.isAble() && b(aMapLocation, next) && a(next, this.f)) {
                    next.setCurrentLocation(aMapLocation);
                    d(next);
                }
            }
        } catch (Throwable th) {
            fv.a(th, "GeoFenceManager", "doCheckFence");
        }
    }

    public final void a(AMapLocationClientOption aMapLocationClientOption) {
        try {
            this.u = aMapLocationClientOption.m184clone();
        } catch (Throwable unused) {
        }
    }

    public final void a(DPoint dPoint, float f, String str) {
        try {
            j();
            Bundle bundle = new Bundle();
            bundle.putParcelable("centerPoint", dPoint);
            bundle.putFloat("fenceRadius", f);
            bundle.putString("customId", str);
            a(0, bundle, 0L);
        } catch (Throwable th) {
            fv.a(th, "GeoFenceManager", "addRoundGeoFence");
        }
    }

    public final void a(String str, String str2) {
        try {
            j();
            Bundle bundle = new Bundle();
            bundle.putString("keyWords", str);
            bundle.putString("customId", str2);
            a(4, bundle, 0L);
        } catch (Throwable th) {
            fv.a(th, "GeoFenceManager", "addDistricetGeoFence");
        }
    }

    public final void a(String str, String str2, DPoint dPoint, float f, int i, String str3) {
        try {
            j();
            if (f <= 0.0f || f > 50000.0f) {
                f = 3000.0f;
            }
            if (i <= 0) {
                i = 10;
            } else if (i > 25) {
                i = 25;
            }
            Bundle bundle = new Bundle();
            bundle.putString("keyWords", str);
            bundle.putString("poiType", str2);
            bundle.putParcelable("centerPoint", dPoint);
            bundle.putFloat("aroundRadius", f);
            bundle.putInt("searchSize", i);
            bundle.putString("customId", str3);
            a(3, bundle, 0L);
        } catch (Throwable th) {
            fv.a(th, "GeoFenceManager", "addNearbyGeoFence");
        }
    }

    public final void a(String str, String str2, String str3, int i, String str4) {
        try {
            j();
            if (i <= 0) {
                i = 10;
            } else if (i > 25) {
                i = 25;
            }
            Bundle bundle = new Bundle();
            bundle.putString("keyWords", str);
            bundle.putString("poiType", str2);
            bundle.putString("city", str3);
            bundle.putInt("searchSize", i);
            bundle.putString("customId", str4);
            a(2, bundle, 0L);
        } catch (Throwable th) {
            fv.a(th, "GeoFenceManager", "addKeywordGeoFence");
        }
    }

    public final void a(String str, boolean z) {
        try {
            j();
            Bundle bundle = new Bundle();
            bundle.putString("fid", str);
            bundle.putBoolean("ab", z);
            a(12, bundle, 0L);
        } catch (Throwable th) {
            fv.a(th, "GeoFenceManager", "setGeoFenceAble");
        }
    }

    public final void a(List<DPoint> list, String str) {
        try {
            j();
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("pointList", new ArrayList<>(list));
            bundle.putString("customId", str);
            a(1, bundle, 0L);
        } catch (Throwable th) {
            fv.a(th, "GeoFenceManager", "addPolygonGeoFence");
        }
    }

    public final boolean a(GeoFence geoFence) {
        try {
            ArrayList<GeoFence> arrayList = this.g;
            if (arrayList == null || arrayList.isEmpty()) {
                this.o = false;
                a(10, (Bundle) null, 0L);
                return true;
            }
            if (!this.g.contains(geoFence)) {
                return false;
            }
            if (this.g.size() == 1) {
                this.o = false;
            }
            Bundle bundle = new Bundle();
            bundle.putParcelable("fc", geoFence);
            a(11, bundle, 0L);
            return true;
        } catch (Throwable th) {
            fv.a(th, "GeoFenceManager", "removeGeoFence(GeoFence)");
            return false;
        }
    }

    public final List<GeoFence> b() {
        try {
            if (this.g == null) {
                this.g = new ArrayList<>();
            }
            return (ArrayList) this.g.clone();
        } catch (Throwable unused) {
            return new ArrayList();
        }
    }

    public final void b(int i) {
        try {
            synchronized (this.i) {
                HandlerC0167a handlerC0167a = this.k;
                if (handlerC0167a != null) {
                    QmiHandler.removeMessages2(handlerC0167a, i);
                }
            }
        } catch (Throwable th) {
            fv.a(th, "GeoFenceManager", "removeActionHandlerMessage");
        }
    }

    public final void b(Bundle bundle) {
        try {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            String string = "";
            int iC = 1;
            if (bundle != null && !bundle.isEmpty()) {
                DPoint dPoint = (DPoint) bundle.getParcelable("centerPoint");
                string = bundle.getString("customId");
                if (dPoint != null) {
                    if (dPoint.getLatitude() > 90.0d || dPoint.getLatitude() < -90.0d || dPoint.getLongitude() > 180.0d || dPoint.getLongitude() < -180.0d) {
                        a("添加围栏失败", 1, "经纬度错误，传入的纬度：" + dPoint.getLatitude() + "传入的经度:" + dPoint.getLongitude(), new String[0]);
                    } else {
                        GeoFence geoFenceA = a(bundle, false);
                        iC = c(geoFenceA);
                        if (iC == 0) {
                            arrayList.add(geoFenceA);
                        }
                    }
                }
            }
            Bundle bundle2 = new Bundle();
            bundle2.putInt("errorCode", iC);
            bundle2.putParcelableArrayList("resultList", arrayList);
            bundle2.putString("customId", string);
            a(1000, bundle2);
        } catch (Throwable th) {
            fv.a(th, "GeoFenceManager", "doAddGeoFenceRound");
        }
    }

    public final void b(GeoFence geoFence) {
        PendingIntent pendingIntent;
        Context context;
        try {
            synchronized (this.z) {
                if (this.b != null) {
                    if (this.c == null && geoFence.getPendingIntent() == null) {
                        return;
                    }
                    Intent intent = new Intent();
                    intent.putExtras(a(geoFence, geoFence.getFenceId(), geoFence.getCustomId(), geoFence.getStatus(), 0));
                    String str = this.d;
                    if (str != null) {
                        intent.setAction(str);
                    }
                    intent.setPackage(m.c(this.b));
                    if (geoFence.getPendingIntent() != null) {
                        pendingIntent = geoFence.getPendingIntent();
                        context = this.b;
                    } else {
                        pendingIntent = this.c;
                        context = this.b;
                    }
                    pendingIntent.send(context, 0, intent);
                }
            }
        } catch (Throwable th) {
            fv.a(th, "GeoFenceManager", "resultTriggerGeoFence");
        }
    }

    public final void c() {
        if (this.n) {
            ArrayList<GeoFence> arrayList = this.g;
            if (arrayList != null) {
                arrayList.clear();
                this.g = null;
            }
            if (this.o) {
                return;
            }
            m();
            AMapLocationClient aMapLocationClient = this.r;
            if (aMapLocationClient != null) {
                aMapLocationClient.stopLocation();
                this.r.onDestroy();
            }
            this.r = null;
            b bVar = this.l;
            if (bVar != null) {
                bVar.quitSafely();
            }
            this.l = null;
            this.p = null;
            synchronized (this.z) {
                PendingIntent pendingIntent = this.c;
                if (pendingIntent != null) {
                    pendingIntent.cancel();
                }
                this.c = null;
            }
            l();
            gb gbVar = this.a;
            if (gbVar != null) {
                gbVar.b(this.b);
            }
            this.f8217m = false;
            this.n = false;
        }
    }

    public final void c(int i) {
        try {
            if (this.b != null) {
                synchronized (this.z) {
                    if (this.c == null) {
                        return;
                    }
                    Intent intent = new Intent();
                    intent.putExtras(a((GeoFence) null, (String) null, (String) null, 4, i));
                    this.c.send(this.b, 0, intent);
                }
            }
        } catch (Throwable th) {
            fv.a(th, "GeoFenceManager", "resultRemindLocationError");
        }
    }

    public final void c(Bundle bundle) {
        GeoFence geoFenceA;
        try {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            String string = "";
            int iC = 1;
            if (bundle != null && !bundle.isEmpty()) {
                ArrayList parcelableArrayList = bundle.getParcelableArrayList("pointList");
                string = bundle.getString("customId");
                if (parcelableArrayList != null && parcelableArrayList.size() > 2 && (iC = c((geoFenceA = a(bundle, true)))) == 0) {
                    arrayList.add(geoFenceA);
                }
            }
            Bundle bundle2 = new Bundle();
            bundle2.putString("customId", string);
            bundle2.putInt("errorCode", iC);
            bundle2.putParcelableArrayList("resultList", arrayList);
            a(1000, bundle2);
        } catch (Throwable th) {
            fv.a(th, "GeoFenceManager", "doAddGeoFencePolygon");
        }
    }

    public final void d() {
        try {
            if (this.r != null) {
                o();
                this.u.setLocationCacheEnable(true);
                this.u.setNeedAddress(false);
                this.u.setOnceLocation(true);
                this.r.setLocationOption(this.u);
                com_loc_a_1031460637_com_amap_api_location_AMapLocationClient_startLocation(this.r);
            }
        } catch (Throwable th) {
            fv.a(th, "GeoFenceManager", "doStartOnceLocation");
        }
    }

    public final void d(Bundle bundle) {
        b(2, bundle);
    }

    public final void e() {
        try {
            if (!this.y && gd.a(this.s)) {
                float fA = a(this.s, this.g);
                if (fA == Float.MAX_VALUE) {
                    return;
                }
                if (fA < 1000.0f) {
                    b(7);
                    Bundle bundle = new Bundle();
                    bundle.putLong("interval", 2000L);
                    a(8, bundle, 500L);
                    return;
                }
                if (fA < 5000.0f) {
                    o();
                    b(7);
                    a(7, (Bundle) null, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                } else {
                    o();
                    b(7);
                    a(7, (Bundle) null, (long) (((fA - 4000.0f) / 100.0f) * 1000.0f));
                }
            }
        } catch (Throwable th) {
            fv.a(th, "GeoFenceManager", "doCheckLocationPolicy");
        }
    }

    public final void e(Bundle bundle) {
        b(1, bundle);
    }

    public final void f() {
        try {
            j();
            this.y = true;
            a(13, (Bundle) null, 0L);
        } catch (Throwable th) {
            fv.a(th, "GeoFenceManager", "pauseGeoFence");
        }
    }

    public final void f(Bundle bundle) {
        b(3, bundle);
    }

    public final void g() {
        try {
            b(7);
            b(8);
            AMapLocationClient aMapLocationClient = this.r;
            if (aMapLocationClient != null) {
                aMapLocationClient.stopLocation();
            }
            this.f8217m = false;
        } catch (Throwable th) {
            fv.a(th, "GeoFenceManager", "doPauseGeoFence");
        }
    }

    public final void g(Bundle bundle) {
        if (bundle != null) {
            try {
                if (bundle.isEmpty()) {
                    return;
                }
                String string = bundle.getString("fid");
                if (TextUtils.isEmpty(string)) {
                    return;
                }
                boolean z = bundle.getBoolean("ab", true);
                ArrayList<GeoFence> arrayList = this.g;
                if (arrayList != null && !arrayList.isEmpty()) {
                    Iterator<GeoFence> it = this.g.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        GeoFence next = it.next();
                        if (next.getFenceId().equals(string)) {
                            next.setAble(z);
                            break;
                        }
                    }
                }
                if (z) {
                    n();
                } else if (k()) {
                    g();
                }
            } catch (Throwable th) {
                fv.a(th, "GeoFenceManager", "doSetGeoFenceAble");
            }
        }
    }

    public final void h() {
        try {
            j();
            if (this.y) {
                this.y = false;
                n();
            }
        } catch (Throwable th) {
            fv.a(th, "GeoFenceManager", "resumeGeoFence");
        }
    }

    public final void h(Bundle bundle) {
        try {
            if (this.g != null) {
                GeoFence geoFence = (GeoFence) bundle.getParcelable("fc");
                if (this.g.contains(geoFence)) {
                    this.g.remove(geoFence);
                }
                if (this.g.size() <= 0) {
                    c();
                } else {
                    n();
                }
            }
        } catch (Throwable unused) {
        }
    }

    public final void i(Bundle bundle) {
        if (bundle != null) {
            try {
                if (bundle.isEmpty()) {
                    return;
                }
                int i = bundle.getInt("errorCode");
                ArrayList parcelableArrayList = bundle.getParcelableArrayList("resultList");
                if (parcelableArrayList == null) {
                    parcelableArrayList = new ArrayList();
                }
                String string = bundle.getString("customId");
                if (string == null) {
                    string = "";
                }
                GeoFenceListener geoFenceListener = this.e;
                if (geoFenceListener != null) {
                    geoFenceListener.onGeoFenceCreateFinished((ArrayList) parcelableArrayList.clone(), i, string);
                }
                if (i == 0) {
                    n();
                }
            } catch (Throwable th) {
                fv.a(th, "GeoFenceManager", "resultAddGeoFenceFinished");
            }
        }
    }

    public final boolean i() {
        return this.y;
    }

    public final void j(Bundle bundle) {
        try {
            if (this.r != null) {
                long j = 2000;
                if (bundle != null && !bundle.isEmpty()) {
                    j = bundle.getLong("interval", 2000L);
                }
                this.u.setOnceLocation(false);
                this.u.setInterval(j);
                this.u.setLocationCacheEnable(true);
                this.u.setNeedAddress(false);
                this.r.setLocationOption(this.u);
                if (this.f8217m) {
                    return;
                }
                this.r.stopLocation();
                m730x45d9eb00(this.r);
                this.f8217m = true;
            }
        } catch (Throwable th) {
            fv.a(th, "GeoFenceManager", "doStartContinueLocation");
        }
    }
}
