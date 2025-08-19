package com.loc;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.SparseArray;
import com.GlobalProxyLancet;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class gb {
    public SparseArray<Long> a = new SparseArray<>();
    public int b = -1;
    public long c = 0;
    public String[] d = {"ol", "cl", "gl", "ha", "bs", "ds"};
    public int e = -1;
    public long f = -1;
    public static List<cb> i = new ArrayList();
    public static JSONArray j = null;
    public static AMapLocation g = null;
    public static boolean h = false;

    /* renamed from: com.loc.gb$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[AMapLocationClientOption.AMapLocationMode.values().length];
            a = iArr;
            try {
                iArr[AMapLocationClientOption.AMapLocationMode.Battery_Saving.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[AMapLocationClientOption.AMapLocationMode.Device_Sensors.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[AMapLocationClientOption.AMapLocationMode.Hight_Accuracy.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static String a(int i2) {
        if (i2 == 2011) {
            return "ContextIsNull";
        }
        if (i2 == 2031) {
            return "CreateApsReqException";
        }
        if (i2 == 2041) {
            return "ResponseResultIsNull";
        }
        if (i2 == 2081) {
            return "LocalLocException";
        }
        if (i2 == 2091) {
            return "InitException";
        }
        if (i2 == 2111) {
            return "ErrorCgiInfo";
        }
        if (i2 == 2121) {
            return "NotLocPermission";
        }
        if (i2 == 2141) {
            return "NoEnoughStatellites";
        }
        if (i2 == 2021) {
            return "OnlyMainWifi";
        }
        if (i2 == 2022) {
            return "OnlyOneWifiButNotMain";
        }
        if (i2 == 2061) {
            return "ServerRetypeError";
        }
        if (i2 == 2062) {
            return "ServerLocFail";
        }
        switch (i2) {
            case 2051:
                return "NeedLoginNetWork\t";
            case 2052:
                return "MaybeIntercepted";
            case 2053:
                return "DecryptResponseException";
            case 2054:
                return "ParserDataException";
            default:
                switch (i2) {
                    case 2101:
                        return "BindAPSServiceException";
                    case 2102:
                        return "AuthClientScodeFail";
                    case 2103:
                        return "NotConfigAPSService";
                    default:
                        switch (i2) {
                            case 2131:
                                return "NoCgiOAndWifiInfo";
                            case 2132:
                                return "AirPlaneModeAndWifiOff";
                            case 2133:
                                return "NoCgiAndWifiOff";
                            default:
                                switch (i2) {
                                    case 2151:
                                        return "MaybeMockNetLoc";
                                    case 2152:
                                        return "MaybeMockGPSLoc";
                                    case 2153:
                                        return "UNSUPPORT_COARSE_LBSLOC";
                                    case 2154:
                                        return "UNSUPPORT_CONTINUE_LOC";
                                    default:
                                        return "";
                                }
                        }
                }
        }
    }

    public static void a(long j2, long j3) {
        try {
            if (h) {
                return;
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("gpsTime:");
            stringBuffer.append(gd.a(j2, "yyyy-MM-dd HH:mm:ss.SSS"));
            stringBuffer.append(",sysTime:");
            stringBuffer.append(gd.a(j3, "yyyy-MM-dd HH:mm:ss.SSS"));
            stringBuffer.append(",serverTime:");
            long jU = fu.u();
            stringBuffer.append(0 != jU ? gd.a(jU, "yyyy-MM-dd HH:mm:ss.SSS") : "0");
            a("checkgpstime", stringBuffer.toString());
            if (0 != jU && Math.abs(j2 - jU) < 31536000000L) {
                stringBuffer.append(", correctError");
                a("checkgpstimeerror", stringBuffer.toString());
            }
            stringBuffer.delete(0, stringBuffer.length());
            h = true;
        } catch (Throwable unused) {
        }
    }

    public static synchronized void a(Context context) {
        if (context != null) {
            try {
                if (fu.a()) {
                    List<cb> list = i;
                    if (list != null && list.size() > 0) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.addAll(i);
                        cc.b(arrayList, context);
                        i.clear();
                    }
                    f(context);
                }
            } catch (Throwable th) {
                fv.a(th, "ReportUtil", "destroy");
            }
        }
    }

    public static void a(Context context, int i2, int i3, long j2, long j3) {
        if (i2 == -1 || i3 == -1) {
            return;
        }
        try {
            a(context, "O012", i2, i3, j2, j3);
        } catch (Throwable th) {
            fv.a(th, "ReportUtil", "reportServiceAliveTime");
        }
    }

    public static void a(Context context, long j2, boolean z) {
        if (context != null) {
            try {
                if (fu.a()) {
                    a(context, j2, z, "O015");
                }
            } catch (Throwable th) {
                fv.a(th, "ReportUtil", "reportGPSLocUseTime");
            }
        }
    }

    public static void a(Context context, long j2, boolean z, String str) {
        a(context, str, !z ? "abroad" : "domestic", Long.valueOf(j2).intValue());
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0042 A[Catch: all -> 0x00e7, TryCatch #1 {all -> 0x00e7, blocks: (B:4:0x0003, B:8:0x000b, B:22:0x002c, B:32:0x003e, B:34:0x0042, B:35:0x0049, B:37:0x0082, B:40:0x008f, B:41:0x00d0, B:43:0x00e2, B:38:0x0088), top: B:55:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0082 A[Catch: all -> 0x00e7, TryCatch #1 {all -> 0x00e7, blocks: (B:4:0x0003, B:8:0x000b, B:22:0x002c, B:32:0x003e, B:34:0x0042, B:35:0x0049, B:37:0x0082, B:40:0x008f, B:41:0x00d0, B:43:0x00e2, B:38:0x0088), top: B:55:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0088 A[Catch: all -> 0x00e7, TryCatch #1 {all -> 0x00e7, blocks: (B:4:0x0003, B:8:0x000b, B:22:0x002c, B:32:0x003e, B:34:0x0042, B:35:0x0049, B:37:0x0082, B:40:0x008f, B:41:0x00d0, B:43:0x00e2, B:38:0x0088), top: B:55:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008f A[Catch: all -> 0x00e7, TryCatch #1 {all -> 0x00e7, blocks: (B:4:0x0003, B:8:0x000b, B:22:0x002c, B:32:0x003e, B:34:0x0042, B:35:0x0049, B:37:0x0082, B:40:0x008f, B:41:0x00d0, B:43:0x00e2, B:38:0x0088), top: B:55:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e2 A[Catch: all -> 0x00e7, TRY_LEAVE, TryCatch #1 {all -> 0x00e7, blocks: (B:4:0x0003, B:8:0x000b, B:22:0x002c, B:32:0x003e, B:34:0x0042, B:35:0x0049, B:37:0x0082, B:40:0x008f, B:41:0x00d0, B:43:0x00e2, B:38:0x0088), top: B:55:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized void a(android.content.Context r8, com.amap.api.location.AMapLocation r9) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.loc.gb.a(android.content.Context, com.amap.api.location.AMapLocation):void");
    }

    public static void a(Context context, AMapLocation aMapLocation, es esVar) {
        String str;
        int i2;
        if (aMapLocation == null) {
            return;
        }
        try {
            if ("gps".equalsIgnoreCase(aMapLocation.getProvider()) || aMapLocation.getLocationType() == 1) {
                return;
            }
            String str2 = a(aMapLocation) ? "abroad" : "domestic";
            if (aMapLocation.getErrorCode() != 0) {
                int errorCode = aMapLocation.getErrorCode();
                str = (errorCode == 4 || errorCode == 5 || errorCode == 6 || errorCode == 11) ? "net" : "cache";
                i2 = 0;
            } else {
                int locationType = aMapLocation.getLocationType();
                str = (locationType == 5 || locationType == 6) ? "net" : "cache";
                i2 = 1;
            }
            a(context, "O016", str, str2, i2, aMapLocation.getErrorCode(), esVar);
        } catch (Throwable th) {
            fv.a(th, "ReportUtil", "reportBatting");
        }
    }

    public static void a(Context context, String str, int i2, int i3, long j2, long j3) {
        if (context != null) {
            try {
                if (fu.a()) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("param_int_first", i2);
                    jSONObject.put("param_int_second", i3);
                    jSONObject.put("param_long_first", j2);
                    jSONObject.put("param_long_second", j3);
                    a(context, str, jSONObject);
                }
            } catch (Throwable th) {
                fv.a(th, "ReportUtil", "applyStatisticsEx");
            }
        }
    }

    public static void a(Context context, String str, String str2, int i2) {
        if (context != null) {
            try {
                if (fu.a()) {
                    JSONObject jSONObject = new JSONObject();
                    if (!TextUtils.isEmpty(str2)) {
                        jSONObject.put("param_string_first", str2);
                    }
                    if (!TextUtils.isEmpty(null)) {
                        jSONObject.put("param_string_second", (Object) null);
                    }
                    if (i2 != Integer.MAX_VALUE) {
                        jSONObject.put("param_int_first", i2);
                    }
                    a(context, str, jSONObject);
                }
            } catch (Throwable th) {
                fv.a(th, "ReportUtil", "applyStatisticsEx");
            }
        }
    }

    public static void a(Context context, String str, String str2, String str3, int i2, int i3, es esVar) {
        if (context != null) {
            try {
                if (fu.a()) {
                    JSONObject jSONObject = new JSONObject();
                    if (!TextUtils.isEmpty(str2)) {
                        jSONObject.put("param_string_first", str2);
                    }
                    if (!TextUtils.isEmpty(str3)) {
                        jSONObject.put("param_string_second", str3);
                    }
                    if (i2 != Integer.MAX_VALUE) {
                        jSONObject.put("param_int_first", i2);
                    }
                    if (i3 != Integer.MAX_VALUE) {
                        jSONObject.put("param_int_second", i3);
                    }
                    if (esVar != null) {
                        if (!TextUtils.isEmpty(esVar.d())) {
                            jSONObject.put("dns", esVar.d());
                        }
                        if (!TextUtils.isEmpty(esVar.e())) {
                            jSONObject.put("domain", esVar.e());
                        }
                        if (!TextUtils.isEmpty(esVar.f())) {
                            jSONObject.put("type", esVar.f());
                        }
                        if (!TextUtils.isEmpty(esVar.g())) {
                            jSONObject.put(MiPushCommandMessage.KEY_REASON, esVar.g());
                        }
                        if (!TextUtils.isEmpty(esVar.c())) {
                            jSONObject.put("ip", esVar.c());
                        }
                        if (!TextUtils.isEmpty(esVar.b())) {
                            jSONObject.put("stack", esVar.b());
                        }
                        if (esVar.h() > 0) {
                            jSONObject.put("ctime", String.valueOf(esVar.h()));
                        }
                        if (esVar.a() > 0) {
                            jSONObject.put("ntime", String.valueOf(esVar.a()));
                        }
                    }
                    a(context, str, jSONObject);
                }
            } catch (Throwable th) {
                fv.a(th, "ReportUtil", "applyStatisticsEx");
            }
        }
    }

    public static synchronized void a(Context context, String str, JSONObject jSONObject) {
        if (context != null) {
            try {
                if (fu.a()) {
                    cb cbVar = new cb(context, "loc", "6.4.5", str);
                    if (jSONObject != null) {
                        cbVar.a(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    }
                    i.add(cbVar);
                    if (i.size() >= 30) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.addAll(i);
                        cc.b(arrayList, context);
                        i.clear();
                    }
                }
            } catch (Throwable th) {
                fv.a(th, "ReportUtil", "applyStatistics");
            }
        }
    }

    public static void a(AMapLocation aMapLocation, AMapLocation aMapLocation2) {
        try {
            if (g == null) {
                if (!gd.a(aMapLocation)) {
                    g = aMapLocation2;
                    return;
                }
                g = aMapLocation.m183clone();
            }
            if (gd.a(g) && gd.a(aMapLocation2)) {
                AMapLocation aMapLocationM183clone = aMapLocation2.m183clone();
                if (g.getLocationType() != 1 && g.getLocationType() != 9 && !"gps".equalsIgnoreCase(g.getProvider()) && g.getLocationType() != 7 && aMapLocationM183clone.getLocationType() != 1 && aMapLocationM183clone.getLocationType() != 9 && !"gps".equalsIgnoreCase(aMapLocationM183clone.getProvider()) && aMapLocationM183clone.getLocationType() != 7) {
                    long jAbs = Math.abs(aMapLocationM183clone.getTime() - g.getTime()) / 1000;
                    if (jAbs <= 0) {
                        jAbs = 1;
                    } else if (jAbs <= 1800) {
                    }
                    float fA = gd.a(g, aMapLocationM183clone);
                    float f = fA / jAbs;
                    if (fA > 30000.0f && f > 1000.0f) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(g.getLatitude());
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        sb.append(g.getLongitude());
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        sb.append(g.getAccuracy());
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        sb.append(g.getLocationType());
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        if (aMapLocation.getTime() != 0) {
                            sb.append(gd.a(g.getTime(), "yyyyMMdd_HH:mm:ss:SS"));
                        } else {
                            sb.append(g.getTime());
                        }
                        sb.append("#");
                        sb.append(aMapLocationM183clone.getLatitude());
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        sb.append(aMapLocationM183clone.getLongitude());
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        sb.append(aMapLocationM183clone.getAccuracy());
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        sb.append(aMapLocationM183clone.getLocationType());
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        if (aMapLocationM183clone.getTime() != 0) {
                            sb.append(gd.a(aMapLocationM183clone.getTime(), "yyyyMMdd_HH:mm:ss:SS"));
                        } else {
                            sb.append(aMapLocationM183clone.getTime());
                        }
                        a("bigshiftstatistics", sb.toString());
                        sb.delete(0, sb.length());
                    }
                }
                g = aMapLocationM183clone;
            }
        } catch (Throwable unused) {
        }
    }

    public static void a(String str, int i2) {
        a(str, String.valueOf(i2), a(i2));
    }

    public static void a(String str, String str2) {
        try {
            aw.b(fv.c(), str2, str);
        } catch (Throwable th) {
            fv.a(th, "ReportUtil", "reportLog");
        }
    }

    public static void a(String str, String str2, String str3) {
        try {
            aw.a(fv.c(), "/mobile/binary", str3, str, str2);
        } catch (Throwable unused) {
        }
    }

    public static void a(String str, Throwable th) {
        try {
            if (th instanceof l) {
                aw.a(fv.c(), str, (l) th);
            }
        } catch (Throwable unused) {
        }
    }

    public static boolean a(AMapLocation aMapLocation) {
        return gd.a(aMapLocation) ? !fv.a(aMapLocation.getLatitude(), aMapLocation.getLongitude()) : "http://abroad.apilocate.amap.com/mobile/binary".equals(fv.c);
    }

    public static void b(Context context, long j2, boolean z) {
        if (context != null) {
            try {
                if (fu.a()) {
                    a(context, j2, z, "O024");
                }
            } catch (Throwable th) {
                fv.a(th, "ReportUtil", "reportCoarseLocUseTime");
            }
        }
    }

    public static void f(Context context) {
        try {
            JSONArray jSONArray = j;
            if (jSONArray == null || jSONArray.length() <= 0) {
                return;
            }
            ca.a(new bz(context, fv.c(), j.toString()), context);
            j = null;
        } catch (Throwable th) {
            fv.a(th, "ReportUtil", "writeOfflineLocLog");
        }
    }

    public final void a(Context context, int i2) {
        try {
            int i3 = this.b;
            if (i3 == i2) {
                return;
            }
            if (i3 != -1 && i3 != i2) {
                this.a.append(this.b, Long.valueOf((gd.b() - this.c) + this.a.get(this.b, 0L).longValue()));
            }
            this.c = gd.b() - gc.a(context, "pref1", this.d[i2], 0L);
            this.b = i2;
        } catch (Throwable th) {
            fv.a(th, "ReportUtil", "setLocationType");
        }
    }

    public final void a(Context context, AMapLocationClientOption aMapLocationClientOption) {
        int i2;
        try {
            int i3 = AnonymousClass1.a[aMapLocationClientOption.getLocationMode().ordinal()];
            if (i3 == 1) {
                i2 = 4;
            } else if (i3 != 2) {
                i2 = 3;
                if (i3 != 3) {
                    i2 = -1;
                }
            } else {
                i2 = 5;
            }
            int i4 = this.e;
            if (i4 == i2) {
                return;
            }
            if (i4 != -1 && i4 != i2) {
                this.a.append(this.e, Long.valueOf((gd.b() - this.f) + this.a.get(this.e, 0L).longValue()));
            }
            this.f = gd.b() - gc.a(context, "pref1", this.d[i2], 0L);
            this.e = i2;
        } catch (Throwable th) {
            fv.a(th, "ReportUtil", "setLocationMode");
        }
    }

    public final void b(Context context) {
        try {
            long jB = gd.b() - this.c;
            int i2 = this.b;
            if (i2 != -1) {
                this.a.append(this.b, Long.valueOf(jB + this.a.get(i2, 0L).longValue()));
            }
            long jB2 = gd.b() - this.f;
            int i3 = this.e;
            if (i3 != -1) {
                this.a.append(this.e, Long.valueOf(jB2 + this.a.get(i3, 0L).longValue()));
            }
            SharedPreferences.Editor editorA = gc.a(context, "pref1");
            for (int i4 = 0; i4 < this.d.length; i4++) {
                long jLongValue = this.a.get(i4, 0L).longValue();
                if (jLongValue > 0 && jLongValue > gc.a(context, "pref1", this.d[i4], 0L)) {
                    gc.a(editorA, this.d[i4], jLongValue);
                }
            }
            gc.a(editorA);
        } catch (Throwable th) {
            fv.a(th, "ReportUtil", "saveLocationTypeAndMode");
        }
    }

    public final int c(Context context) {
        try {
            long jA = gc.a(context, "pref1", this.d[2], 0L);
            long jA2 = gc.a(context, "pref1", this.d[0], 0L);
            long jA3 = gc.a(context, "pref1", this.d[1], 0L);
            if (jA == 0 && jA2 == 0 && jA3 == 0) {
                return -1;
            }
            long j2 = jA2 - jA;
            long j3 = jA3 - jA;
            return jA > j2 ? jA > j3 ? 2 : 1 : j2 > j3 ? 0 : 1;
        } catch (Throwable unused) {
            return -1;
        }
    }

    public final int d(Context context) {
        try {
            long jA = gc.a(context, "pref1", this.d[3], 0L);
            long jA2 = gc.a(context, "pref1", this.d[4], 0L);
            long jA3 = gc.a(context, "pref1", this.d[5], 0L);
            if (jA == 0 && jA2 == 0 && jA3 == 0) {
                return -1;
            }
            return jA > jA2 ? jA > jA3 ? 3 : 5 : jA2 > jA3 ? 4 : 5;
        } catch (Throwable unused) {
            return -1;
        }
    }

    public final void e(Context context) {
        try {
            SharedPreferences.Editor editorA = gc.a(context, "pref1");
            int i2 = 0;
            while (true) {
                String[] strArr = this.d;
                if (i2 >= strArr.length) {
                    gc.a(editorA);
                    return;
                } else {
                    gc.a(editorA, strArr[i2], 0L);
                    i2++;
                }
            }
        } catch (Throwable unused) {
        }
    }
}
