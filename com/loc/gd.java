package com.loc;

import O.O;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.location.Location;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.DPoint;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class gd {
    public static WifiManager a;
    public static int b;
    public static String[] c;
    public static String d;

    public static double a(double d2) {
        return b(d2);
    }

    public static float a(float f) {
        return (float) (((long) (f * 100.0d)) / 100.0d);
    }

    public static float a(AMapLocation aMapLocation, AMapLocation aMapLocation2) {
        return a(new double[]{aMapLocation.getLatitude(), aMapLocation.getLongitude(), aMapLocation2.getLatitude(), aMapLocation2.getLongitude()});
    }

    public static float a(DPoint dPoint, DPoint dPoint2) {
        return a(new double[]{dPoint.getLatitude(), dPoint.getLongitude(), dPoint2.getLatitude(), dPoint2.getLongitude()});
    }

    public static float a(double[] dArr) {
        float[] fArr = new float[1];
        Location.distanceBetween(dArr[0], dArr[1], dArr[2], dArr[3], fArr);
        return fArr[0];
    }

    public static int a(NetworkInfo networkInfo) {
        if (networkInfo != null && networkInfo.isAvailable() && networkInfo.isConnected()) {
            return networkInfo.getType();
        }
        return -1;
    }

    public static long a() {
        return System.currentTimeMillis();
    }

    public static Object a(Context context, String str) {
        Object systemService = null;
        if (context == null) {
            return null;
        }
        try {
            systemService = context.getApplicationContext().getSystemService(str);
            return systemService;
        } catch (Throwable th) {
            fv.a(th, "Utils", "getServ");
            return systemService;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:7:0x000c A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(int r1) {
        /*
            r0 = 33
            if (r1 == r0) goto L43
            java.lang.String r0 = "其他错误"
            switch(r1) {
                case 0: goto L40;
                case 1: goto L3d;
                case 2: goto L3a;
                case 3: goto L37;
                case 4: goto L34;
                case 5: goto L31;
                case 6: goto L2e;
                case 7: goto L2b;
                case 8: goto Lc;
                case 9: goto L28;
                case 10: goto L25;
                case 11: goto L22;
                case 12: goto L1f;
                case 13: goto L1c;
                case 14: goto L19;
                case 15: goto L16;
                default: goto L9;
            }
        L9:
            switch(r1) {
                case 18: goto L13;
                case 19: goto L10;
                case 20: goto Ld;
                default: goto Lc;
            }
        Lc:
            return r0
        Ld:
            java.lang.String r0 = "模糊定位失败，具体可查看错误信息/详细信息描述"
            return r0
        L10:
            java.lang.String r0 = "定位失败，没有检查到SIM卡，并且关闭了WIFI开关，请打开WIFI开关或者插入SIM卡"
            return r0
        L13:
            java.lang.String r0 = "定位失败，飞行模式下关闭了WIFI开关，请关闭飞行模式或者打开WIFI开关"
            return r0
        L16:
            java.lang.String r0 = "当前返回位置为模拟软件返回，请关闭模拟软件，或者在option中设置允许模拟"
            return r0
        L19:
            java.lang.String r0 = "GPS 定位失败，由于设备当前 GPS 状态差,建议持设备到相对开阔的露天场所再次尝试"
            return r0
        L1c:
            java.lang.String r0 = "网络定位失败，请检查设备是否插入sim卡，是否开启移动网络或开启了wifi模块"
            return r0
        L1f:
            java.lang.String r0 = "缺少定位权限"
            return r0
        L22:
            java.lang.String r0 = "错误的基站信息，请检查是否插入SIM卡"
            return r0
        L25:
            java.lang.String r0 = "定位服务启动失败"
            return r0
        L28:
            java.lang.String r0 = "初始化异常"
            return r0
        L2b:
            java.lang.String r0 = "KEY错误"
            return r0
        L2e:
            java.lang.String r0 = "定位结果错误"
            return r0
        L31:
            java.lang.String r0 = "解析数据异常"
            return r0
        L34:
            java.lang.String r0 = "网络连接异常"
            return r0
        L37:
            java.lang.String r0 = "请求参数获取出现异常"
            return r0
        L3a:
            java.lang.String r0 = "WIFI信息不足"
            return r0
        L3d:
            java.lang.String r0 = "重要参数为空"
            return r0
        L40:
            java.lang.String r0 = "success"
            return r0
        L43:
            java.lang.String r0 = "补偿定位失败，未命中缓存"
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.loc.gd.a(int):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(long r5, java.lang.String r7) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 == 0) goto L8
            java.lang.String r7 = "yyyy-MM-dd HH:mm:ss"
        L8:
            r4 = 0
            java.text.SimpleDateFormat r3 = new java.text.SimpleDateFormat     // Catch: java.lang.Throwable -> L17
            java.util.Locale r0 = java.util.Locale.CHINA     // Catch: java.lang.Throwable -> L17
            r3.<init>(r7, r0)     // Catch: java.lang.Throwable -> L17
            r3.applyPattern(r7)     // Catch: java.lang.Throwable -> L14
            goto L20
        L14:
            r2 = move-exception
            r4 = r3
            goto L18
        L17:
            r2 = move-exception
        L18:
            java.lang.String r1 = "Utils"
            java.lang.String r0 = "formatUTC"
            com.loc.fv.a(r2, r1, r0)
            r3 = r4
        L20:
            r1 = 0
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 > 0) goto L2a
            long r5 = a()
        L2a:
            if (r3 != 0) goto L2f
            java.lang.String r0 = "NULL"
            return r0
        L2f:
            java.lang.Long r0 = java.lang.Long.valueOf(r5)
            java.lang.String r0 = r3.format(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.loc.gd.a(long, java.lang.String):java.lang.String");
    }

    public static String a(ConnectivityManager connectivityManager) {
        NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo;
        int subtype = 0;
        if (connectivityManager == null) {
            return "UNKWN";
        }
        try {
            networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(connectivityManager);
        } catch (Throwable unused) {
        }
        if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo == null) {
            return "UNKWN";
        }
        subtype = networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getSubtype();
        switch (subtype) {
            case 1:
                return "GPRS";
            case 2:
                return "EDGE";
            case 3:
                return "UMTS";
            case 4:
                return "CDMA";
            case 5:
                return "EVDO_0";
            case 6:
                return "EVDO_A";
            case 7:
                return "1xRTT";
            case 8:
                return "HSDPA";
            case 9:
                return "HSUPA";
            case 10:
                return "HSPA";
            case 11:
                return "IDEN";
            case 12:
                return "EVDO_B";
            case 13:
                return "LTE";
            case 14:
                return "EHRPD";
            case 15:
                return "HSPAP";
            default:
                return "UNKWN";
        }
    }

    public static List<String> a(File file) throws IOException {
        FileInputStream fileInputStreamB;
        InputStreamReader inputStreamReader;
        ArrayList arrayList = new ArrayList();
        BufferedReader bufferedReader = null;
        try {
            try {
                fileInputStreamB = b(file);
                try {
                    inputStreamReader = new InputStreamReader(fileInputStreamB, Charset.defaultCharset());
                    try {
                        BufferedReader bufferedReader2 = new BufferedReader(inputStreamReader);
                        while (true) {
                            try {
                                String line = bufferedReader2.readLine();
                                if (line == null) {
                                    bufferedReader2.close();
                                    inputStreamReader.close();
                                    fileInputStreamB.close();
                                    return arrayList;
                                }
                                arrayList.add(line);
                            } catch (Throwable unused) {
                                bufferedReader = bufferedReader2;
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                }
                                if (inputStreamReader != null) {
                                    inputStreamReader.close();
                                }
                                if (fileInputStreamB != null) {
                                    fileInputStreamB.close();
                                    return arrayList;
                                }
                                return arrayList;
                            }
                        }
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    inputStreamReader = null;
                }
            } catch (IOException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return arrayList;
            }
        } catch (Throwable unused4) {
            fileInputStreamB = null;
            inputStreamReader = null;
        }
    }

    public static void a(File file, String str) throws IOException {
        FileOutputStream fileOutputStreamC = null;
        try {
            try {
                fileOutputStreamC = c(file);
                if (str != null) {
                    fileOutputStreamC.write(str.getBytes());
                }
                try {
                    fileOutputStreamC.close();
                } catch (IOException e) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            } catch (IOException e2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                if (fileOutputStreamC != null) {
                    try {
                        fileOutputStreamC.close();
                    } catch (IOException e3) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                    }
                }
            }
        } catch (Throwable th) {
            if (fileOutputStreamC != null) {
                try {
                    fileOutputStreamC.close();
                    throw th;
                } catch (IOException e4) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                    throw th;
                }
            }
            throw th;
        }
    }

    public static boolean a(Context context) {
        if (context == null) {
            return false;
        }
        try {
            return c() < 17 ? d(context, "android.provider.Settings$System") : d(context, "android.provider.Settings$Global");
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean a(SQLiteDatabase sQLiteDatabase, String str) {
        boolean z = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String strReplace = "2.0.201501131131".replace(".", "");
        if (sQLiteDatabase != null) {
            try {
                if (sQLiteDatabase.isOpen()) {
                    Cursor cursorQuery = sQLiteDatabase.query("sqlite_master", new String[]{"count(*) as c"}, O.C("type = 'table' AND name = '", str.trim(), strReplace, "'"), null, null, null, null);
                    if (cursorQuery != null) {
                        try {
                            if (cursorQuery.moveToFirst()) {
                                if (cursorQuery.getInt(0) > 0) {
                                    z = true;
                                }
                            }
                            cursorQuery.close();
                        } catch (Throwable unused) {
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            return true;
                        }
                    }
                    return z;
                }
            } catch (Throwable unused2) {
            }
        }
        return false;
    }

    public static boolean a(Location location, int i) {
        boolean zIsFromMockProvider;
        Bundle extras;
        try {
            zIsFromMockProvider = location.isFromMockProvider();
        } catch (Throwable unused) {
            zIsFromMockProvider = false;
        }
        if (zIsFromMockProvider) {
            return true;
        }
        try {
            extras = location.getExtras();
        } catch (Throwable unused2) {
        }
        if (extras == null || extras.getInt("satellites") <= 0) {
            return true;
        }
        if (i == 0 && location.getAltitude() == 0.0d && location.getBearing() == 0.0f) {
            if (location.getSpeed() == 0.0f) {
                return true;
            }
        }
        return false;
    }

    public static boolean a(AMapLocation aMapLocation) {
        if (aMapLocation != null && aMapLocation.getErrorCode() == 0) {
            return b(aMapLocation);
        }
        return false;
    }

    public static boolean a(ey eyVar) {
        if (eyVar == null || "8".equals(eyVar.d()) || "5".equals(eyVar.d()) || "6".equals(eyVar.d())) {
            return false;
        }
        return b(eyVar);
    }

    public static boolean a(String str) {
        return (TextUtils.isEmpty(str) || "00:00:00:00:00:00".equals(str) || "02:00:00:00:00:00".equals(str) || str.contains(" :")) ? false : true;
    }

    public static boolean a(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            ArrayList<String> arrayListB = b(str);
            str2.toString();
            String[] strArrSplit = str2.split("#");
            int i = 0;
            int i2 = 0;
            for (int i3 = 0; i3 < strArrSplit.length; i3++) {
                if (strArrSplit[i3].contains(",nb") || strArrSplit[i3].contains(",access")) {
                    i++;
                    if (arrayListB.contains(strArrSplit[i3])) {
                        i2++;
                    }
                }
            }
            if (i2 * 2 >= (arrayListB.size() + i) * 0.618d) {
                return true;
            }
        }
        return false;
    }

    public static boolean a(JSONObject jSONObject, String str) {
        return y.a(jSONObject, str);
    }

    public static byte[] a(int i, byte[] bArr) {
        if (bArr == null || bArr.length < 2) {
            bArr = new byte[2];
        }
        bArr[0] = (byte) (i & 255);
        bArr[1] = (byte) ((i & 65280) >> 8);
        return bArr;
    }

    public static byte[] a(long j) {
        byte[] bArr = new byte[8];
        int i = 0;
        do {
            bArr[i] = (byte) ((j >> (i * 8)) & 255);
            i++;
        } while (i < 8);
        return bArr;
    }

    public static byte[] a(byte[] bArr) {
        return y.b(bArr);
    }

    public static String[] a(TelephonyManager telephonyManager) {
        int i;
        String[] strArr;
        String networkOperator = telephonyManager != null ? telephonyManager.getNetworkOperator() : null;
        String[] strArr2 = {"0", "0"};
        if (!TextUtils.isEmpty(networkOperator) && TextUtils.isDigitsOnly(networkOperator) && networkOperator.length() > 4) {
            strArr2[0] = networkOperator.substring(0, 3);
            char[] charArray = networkOperator.substring(3).toCharArray();
            int i2 = 0;
            while (i2 < charArray.length && Character.isDigit(charArray[i2])) {
                i2++;
            }
            strArr2[1] = networkOperator.substring(3, i2 + 3);
        }
        try {
            i = Integer.parseInt(strArr2[0]);
        } catch (Throwable th) {
            fv.a(th, "Utils", "getMccMnc");
            i = 0;
        }
        if (i == 0) {
            strArr2[0] = "0";
        }
        if (!"0".equals(strArr2[0]) && !"0".equals(strArr2[1])) {
            c = strArr2;
        } else if ("0".equals(strArr2[0]) && "0".equals(strArr2[1]) && (strArr = c) != null) {
            return strArr;
        }
        return strArr2;
    }

    public static double b(double d2) {
        return ((long) (d2 * 1000000.0d)) / 1000000.0d;
    }

    public static int b(byte[] bArr) {
        int i = 0;
        int i2 = 0;
        do {
            i2 |= (bArr[i] & 255) << ((1 - i) * 8);
            i++;
        } while (i < 2);
        return i2;
    }

    public static long b() {
        return SystemClock.elapsedRealtime();
    }

    public static FileInputStream b(File file) throws IOException {
        if (!file.exists()) {
            throw new FileNotFoundException("File '" + file + "' does not exist");
        }
        if (file.isDirectory()) {
            throw new IOException("File '" + file + "' exists but is a directory");
        }
        if (file.canRead()) {
            return new FileInputStream(file);
        }
        throw new IOException("File '" + file + "' cannot be read");
    }

    public static String b(Context context) {
        PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo;
        if (!TextUtils.isEmpty(fv.j)) {
            return fv.j;
        }
        if (context == null) {
            return null;
        }
        try {
            packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), m.c(context), 64);
        } catch (Throwable th) {
            fv.a(th, "Utils", "getAppName part");
            packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = null;
        }
        try {
            if (TextUtils.isEmpty(fv.k)) {
                fv.k = null;
            }
        } catch (Throwable th2) {
            fv.a(th2, "Utils", "getAppName");
        }
        StringBuilder sb = new StringBuilder();
        if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null) {
            ApplicationInfo applicationInfo = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.applicationInfo;
            CharSequence charSequenceLoadLabel = applicationInfo != null ? applicationInfo.loadLabel(context.getPackageManager()) : null;
            if (charSequenceLoadLabel != null) {
                sb.append(charSequenceLoadLabel.toString());
            }
            if (!TextUtils.isEmpty(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionName)) {
                sb.append(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionName);
            }
        }
        String strC = m.c(context);
        if (!TextUtils.isEmpty(strC)) {
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(strC);
        }
        if (!TextUtils.isEmpty(fv.k)) {
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(fv.k);
        }
        String string = sb.toString();
        fv.j = string;
        return string;
    }

    public static ArrayList<String> b(String str) {
        ArrayList<String> arrayList = new ArrayList<>();
        if (!TextUtils.isEmpty(str)) {
            String[] strArrSplit = str.split("#");
            for (int i = 0; i < strArrSplit.length; i++) {
                if (strArrSplit[i].contains(",nb") || strArrSplit[i].contains(",access")) {
                    arrayList.add(strArrSplit[i]);
                }
            }
        }
        return arrayList;
    }

    public static boolean b(Context context, String str) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getApplicationContext().getPackageManager(), str, 256) != null;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean b(AMapLocation aMapLocation) {
        double longitude = aMapLocation.getLongitude();
        double latitude = aMapLocation.getLatitude();
        return !(longitude == 0.0d && latitude == 0.0d) && longitude <= 180.0d && latitude <= 90.0d && longitude >= -180.0d && latitude >= -90.0d;
    }

    public static byte[] b(int i, byte[] bArr) {
        if (bArr == null || bArr.length < 4) {
            bArr = new byte[4];
        }
        for (int i2 = 0; i2 < bArr.length; i2++) {
            bArr[i2] = (byte) ((i >> (i2 * 8)) & 255);
        }
        return bArr;
    }

    public static double c(double d2) {
        return ((long) (d2 * 100.0d)) / 100.0d;
    }

    public static double c(String str) {
        return Double.parseDouble(str);
    }

    public static int c() {
        int i = b;
        if (i > 0) {
            return i;
        }
        try {
            try {
                return fz.b("android.os.Build$VERSION", "SDK_INT");
            } catch (Throwable unused) {
                return 0;
            }
        } catch (Throwable unused2) {
            return Integer.parseInt(fz.a("android.os.Build$VERSION", "SDK").toString());
        }
    }

    public static NetworkInfo c(Context context) {
        try {
            return p.k(context);
        } catch (Throwable th) {
            fv.a(th, "Utils", "getNetWorkInfo");
            return null;
        }
    }

    public static FileOutputStream c(File file) throws IOException {
        if (!file.exists()) {
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                if (!parentFile.mkdirs() && !parentFile.isDirectory()) {
                    throw new IOException("Directory '" + parentFile + "' could not be created");
                }
                file.createNewFile();
            }
        } else {
            if (file.isDirectory()) {
                throw new IOException("File '" + file + "' exists but is a directory");
            }
            if (!file.canWrite()) {
                throw new IOException("File '" + file + "' cannot be written to");
            }
        }
        return new FileOutputStream(file, false);
    }

    public static boolean c(Context context, String str) {
        if (context == null) {
            return false;
        }
        try {
            return m733xff015644(context, y.c(str)) == 0;
        } catch (Throwable unused) {
            fx.b();
            return false;
        }
    }

    /* renamed from: com_loc_gd_-775344194_android_content_Context_checkSelfPermission, reason: not valid java name */
    public static int m733xff015644(Context context, String str) {
        if (HeliosOptimize.shouldSkip(102608, context)) {
            return context.checkSelfPermission(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(102608, context, objArr)) {
            return context.checkSelfPermission(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.proxyCallerToken = "auto_cert_".concat(String.valueOf(-775344194));
        extraInfo.setHashTokenValue(-775344194);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102608, "android/content/Context", "checkSelfPermission", context, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : context.checkSelfPermission(str);
    }

    public static int com_loc_gd_1646427329_android_content_Context_checkSelfPermission(Context context, String str) {
        if (HeliosOptimize.shouldSkip(102608, context)) {
            return context.checkSelfPermission(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(102608, context, objArr)) {
            return context.checkSelfPermission(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.proxyCallerToken = "auto_cert_".concat(String.valueOf(1646427329));
        extraInfo.setHashTokenValue(1646427329);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102608, "android/content/Context", "checkSelfPermission", context, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : context.checkSelfPermission(str);
    }

    public static int com_loc_gd_1646427332_android_content_Context_checkSelfPermission(Context context, String str) {
        if (HeliosOptimize.shouldSkip(102608, context)) {
            return context.checkSelfPermission(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(102608, context, objArr)) {
            return context.checkSelfPermission(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.proxyCallerToken = "auto_cert_".concat(String.valueOf(1646427332));
        extraInfo.setHashTokenValue(1646427332);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102608, "android/content/Context", "checkSelfPermission", context, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : context.checkSelfPermission(str);
    }

    public static float d(String str) {
        return Float.parseFloat(str);
    }

    public static int d() {
        return new Random().nextInt(LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) - 32768;
    }

    public static boolean d(Context context) {
        try {
            NetworkInfo networkInfoC = c(context);
            if (networkInfoC != null) {
                if (networkInfoC.isConnectedOrConnecting()) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static boolean d(Context context, String str) {
        ContentResolver contentResolver = context.getContentResolver();
        String str2 = (String) fz.a(str, "AIRPLANE_MODE_ON");
        str2.toString();
        return ((Integer) fz.a(str, "getInt", new Object[]{contentResolver, str2}, (Class<?>[]) new Class[]{ContentResolver.class, String.class})).intValue() == 1;
    }

    public static int e(String str) {
        return Integer.parseInt(str);
    }

    public static String e() {
        try {
            return q.b("S128DF1572465B890OE3F7A13167KLEI".getBytes("UTF-8")).substring(20);
        } catch (Throwable unused) {
            return "";
        }
    }

    public static boolean e(Context context) {
        if (context.getApplicationInfo().targetSdkVersion >= 23) {
            ContextWrapper contextWrapper = (ContextWrapper) context;
            for (String str : et.D) {
                if (fz.b(contextWrapper.getBaseContext(), "checkSelfPermission", str) != 0) {
                    return false;
                }
            }
        } else {
            for (String str2 : et.D) {
                if (context.checkCallingOrSelfPermission(str2) != 0) {
                    return false;
                }
            }
        }
        return true;
    }

    public static int f(String str) {
        return Integer.parseInt(str, 16);
    }

    public static boolean f(Context context) {
        if (context.getApplicationInfo().targetSdkVersion < 29 || Build.VERSION.SDK_INT < 29) {
            return true;
        }
        try {
            return fz.b(((ContextWrapper) context).getBaseContext(), "checkSelfPermission", et.E) == 0;
        } catch (Throwable unused) {
            return true;
        }
    }

    public static byte g(String str) {
        return Byte.parseByte(str);
    }

    public static boolean g(Context context) {
        boolean zIsWifiEnabled;
        if (context == null) {
            return true;
        }
        if (a == null) {
            a = (WifiManager) a(context, "wifi");
        }
        try {
            if (c(context, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19XSUZJX1NUQVRF")) {
                zIsWifiEnabled = a.isWifiEnabled();
            } else {
                fv.a(new Exception("n_aws"), "OPENSDK_UTS", "iwfal_n_aws");
                zIsWifiEnabled = false;
            }
        } catch (Throwable unused) {
            zIsWifiEnabled = false;
        }
        try {
            fx.b();
        } catch (Throwable unused2) {
            fx.d();
            return zIsWifiEnabled ? zIsWifiEnabled : zIsWifiEnabled;
        }
        if (zIsWifiEnabled && c() > 17) {
            try {
                return "true".equals(String.valueOf(fz.a(a, "isScanAlwaysAvailable", new Object[0])));
            } catch (Throwable unused3) {
                return zIsWifiEnabled;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004b A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String h(android.content.Context r3) {
        /*
            android.net.NetworkInfo r2 = c(r3)
            if (r2 == 0) goto L4f
            boolean r0 = r2.isConnectedOrConnecting()
            if (r0 == 0) goto L4f
            int r1 = r2.getType()
            r0 = 1
            if (r1 != r0) goto L16
            java.lang.String r1 = "WIFI"
        L15:
            return r1
        L16:
            if (r1 != 0) goto L4c
            java.lang.String r3 = r2.getSubtypeName()
            int r0 = r2.getSubtype()
            java.lang.String r2 = "3G"
            java.lang.String r1 = "2G"
            switch(r0) {
                case 1: goto L15;
                case 2: goto L15;
                case 3: goto L4b;
                case 4: goto L15;
                case 5: goto L4b;
                case 6: goto L4b;
                case 7: goto L15;
                case 8: goto L4b;
                case 9: goto L4b;
                case 10: goto L4b;
                case 11: goto L15;
                case 12: goto L4b;
                case 13: goto L48;
                case 14: goto L4b;
                case 15: goto L4b;
                case 16: goto L15;
                case 17: goto L4b;
                default: goto L27;
            }
        L27:
            java.lang.String r0 = "GSM"
            boolean r0 = r0.equalsIgnoreCase(r3)
            if (r0 != 0) goto L15
            java.lang.String r0 = "TD-SCDMA"
            boolean r0 = r0.equalsIgnoreCase(r3)
            if (r0 != 0) goto L4b
            java.lang.String r0 = "WCDMA"
            boolean r0 = r0.equalsIgnoreCase(r3)
            if (r0 != 0) goto L4b
            java.lang.String r0 = "CDMA2000"
            boolean r0 = r0.equalsIgnoreCase(r3)
            if (r0 != 0) goto L4b
            return r3
        L48:
            java.lang.String r1 = "4G"
            return r1
        L4b:
            return r2
        L4c:
            java.lang.String r1 = "UNKNOWN"
            return r1
        L4f:
            java.lang.String r0 = "DISCONNECTED"
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.loc.gd.h(android.content.Context):java.lang.String");
    }

    public static boolean h(String str) {
        try {
            String str2 = Build.MANUFACTURER;
            String str3 = Build.BRAND;
            if (!str2.equalsIgnoreCase(str)) {
                if (!str3.toLowerCase().contains(str)) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            fx.b();
            return false;
        }
    }

    public static String i(Context context) {
        String strH = p.h();
        if (TextUtils.isEmpty(strH) || strH.equals("00:00:00:00:00:00")) {
            strH = gc.a(context);
        }
        return !TextUtils.isEmpty(strH) ? strH : "00:00:00:00:00:00";
    }

    public static boolean j(Context context) {
        return Build.VERSION.SDK_INT >= 28 && context.getApplicationInfo().targetSdkVersion >= 28;
    }

    public static boolean k(Context context) {
        try {
            return context.getPackageManager().getServiceInfo(new ComponentName(context, "com.amap.api.location.APSService"), 128) != null;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String l(Context context) {
        if (d == null) {
            d = fk.a("MD5", m.c(context));
        }
        return d;
    }

    public static boolean m(Context context) {
        try {
            if (!p(context) && !o(context)) {
                if (!n(context)) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            fx.b();
            return false;
        }
    }

    public static boolean n(Context context) {
        return h("huawei") && q(context) && s(context);
    }

    public static boolean o(Context context) {
        return h("vivo") && q(context) && r(context);
    }

    public static boolean p(Context context) {
        try {
            if (Build.VERSION.SDK_INT < 31 || context == null || com_loc_gd_1646427329_android_content_Context_checkSelfPermission(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                return false;
            }
            return com_loc_gd_1646427329_android_content_Context_checkSelfPermission(context, "android.permission.ACCESS_COARSE_LOCATION") == 0;
        } catch (Throwable unused) {
            fx.b();
            return false;
        }
    }

    public static boolean q(Context context) {
        try {
            int i = Build.VERSION.SDK_INT;
            int i2 = context.getApplicationInfo().targetSdkVersion;
            return ((i == 30) && (i2 >= 23)) || ((i == 31) && (i2 <= 30 && i2 >= 23));
        } catch (Throwable unused) {
            fx.b();
            return false;
        }
    }

    public static boolean r(Context context) {
        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query;
        boolean z = false;
        try {
            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(context.getContentResolver(), Uri.parse("content://com.vivo.permissionmanager.provider.permission/fuzzy_location_apps"), new String[]{Constants.PACKAGE_NAME, "selected_fuzzy"}, "package_name=?", new String[]{context.getPackageName()}, null);
            boolean z2 = false;
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                while (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToNext()) {
                    try {
                        if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(0) != null && cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getInt(1) == 1) {
                            z2 = true;
                        }
                    } catch (Throwable unused) {
                        z = z2;
                        try {
                            fx.b();
                            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                            }
                            return z;
                        } catch (Throwable unused2) {
                            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                            }
                            return z;
                        }
                    }
                }
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
            }
            return z2;
        } catch (Throwable unused3) {
            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = null;
        }
    }

    public static boolean s(Context context) {
        if (context == null) {
            return false;
        }
        try {
            try {
                return com_loc_gd_1646427332_android_content_Context_checkSelfPermission(context, "com.huawei.permission.ACCESS_APPROXIMATELY_LOCATION") == 0;
            } catch (Throwable unused) {
                return false;
            }
        } catch (Throwable unused2) {
            fx.b();
            return false;
        }
    }
}
