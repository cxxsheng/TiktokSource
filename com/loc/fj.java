package com.loc;

import android.content.ContentResolver;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.helios.mark.proxy.DeviceInfoProxy;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TreeMap;

/* loaded from: classes41.dex */
public final class fj {
    public static long d;
    public static long e;
    public static long f;
    public static long g;
    public static long h;
    public static HashMap<String, Long> v = new HashMap<>(36);
    public static long w = 0;
    public static int x = 0;
    public static long z = 0;
    public eu E;
    public WifiManager a;
    public Context i;

    /* renamed from: t, reason: collision with root package name */
    public fh f8252t;
    public ArrayList<ei> b = new ArrayList<>();
    public ArrayList<ei> c = new ArrayList<>();
    public boolean j = false;
    public StringBuilder k = null;
    public boolean l = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f8251m = true;
    public boolean n = true;
    public volatile fi B = null;
    public String o = null;
    public TreeMap<Integer, ei> p = null;
    public boolean q = true;
    public boolean r = true;
    public boolean s = false;
    public String C = "";
    public long u = 0;
    public ConnectivityManager y = null;
    public long D = 30000;
    public volatile boolean A = false;

    public fj(Context context, WifiManager wifiManager, Handler handler) {
        this.a = wifiManager;
        this.i = context;
        fh fhVar = new fh(context, "wifiAgee", handler);
        this.f8252t = fhVar;
        fhVar.a();
    }

    private void A() {
        int iT;
        try {
            if (this.a == null) {
                return;
            }
            try {
                iT = t();
            } catch (Throwable th) {
                fv.a(th, "OPENSDK_WMW", "cwsc");
                iT = 4;
            }
            if (this.b == null) {
                this.b = new ArrayList<>();
            }
            if (iT == 0 || iT == 1 || iT == 4) {
                g();
            }
        } catch (Throwable unused) {
        }
    }

    private void B() {
        try {
            if (gd.c(this.i, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19XSUZJX1NUQVRF")) {
                this.r = this.a.isWifiEnabled();
            }
        } catch (Throwable unused) {
            fx.b();
        }
    }

    private boolean C() {
        this.q = w();
        B();
        if (!this.q || !this.l) {
            return false;
        }
        if (f != 0) {
            if (gd.b() - f < 4900 || gd.b() - g < 1500) {
                return false;
            }
            gd.b();
        }
        return true;
    }

    public static boolean a(int i) {
        try {
            return WifiManager.calculateSignalLevel(i, 20) > 0;
        } catch (ArithmeticException e2) {
            fv.a(e2, "Aps", "wifiSigFine");
            return true;
        }
    }

    public static boolean a(fi fiVar) {
        if (fiVar == null) {
            return false;
        }
        return fiVar.d();
    }

    public static long b() {
        return ((gd.b() - w) / 1000) + 1;
    }

    public static int com_loc_fj_1909312029_android_net_wifi_WifiManager_getWifiState(WifiManager wifiManager) {
        if (HeliosOptimize.shouldSkip(102305, wifiManager)) {
            return wifiManager.getWifiState();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102305, wifiManager, objArr)) {
            return wifiManager.getWifiState();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(1909312029);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102305, "android/net/wifi/WifiManager", "getWifiState", wifiManager, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : wifiManager.getWifiState();
    }

    public static String com_loc_fj_458452198_android_net_wifi_ScanResult_BSSID(ScanResult scanResult) {
        if (HeliosOptimize.shouldSkip(101103, scanResult)) {
            return scanResult.BSSID;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101103, scanResult, objArr)) {
            return scanResult.BSSID;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(458452198);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101103, "android/net/wifi/ScanResult", "BSSID", scanResult, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101103, "android/net/wifi/ScanResult", "BSSID", scanResult, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String str = scanResult.BSSID;
        heliosApiHook.postInvoke(101103, "android/net/wifi/ScanResult", "BSSID", scanResult, objArr, str, extraInfo, true);
        return str;
    }

    public static String com_loc_fj_458452198_android_net_wifi_ScanResult_SSID(ScanResult scanResult) {
        if (HeliosOptimize.shouldSkip(101005, scanResult)) {
            return scanResult.SSID;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101005, scanResult, objArr)) {
            return scanResult.SSID;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(458452198);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101005, "android/net/wifi/ScanResult", "SSID", scanResult, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101005, "android/net/wifi/ScanResult", "SSID", scanResult, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String str = scanResult.SSID;
        heliosApiHook.postInvoke(101005, "android/net/wifi/ScanResult", "SSID", scanResult, objArr, str, extraInfo, true);
        return str;
    }

    private void d(boolean z2) {
        String strValueOf;
        ArrayList<ei> arrayList = this.b;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        if (gd.b() - g > 3600000) {
            g();
        }
        if (this.p == null) {
            this.p = new TreeMap<>(Collections.reverseOrder());
        }
        this.p.clear();
        if (this.s && z2) {
            try {
                this.c.clear();
            } catch (Throwable unused) {
            }
        }
        int size = this.b.size();
        this.u = 0L;
        for (int i = 0; i < size; i++) {
            ei eiVar = this.b.get(i);
            if (eiVar.h) {
                this.u = eiVar.f;
            }
            if (gd.a(ei.a(eiVar.a)) && (size <= 20 || a(eiVar.c))) {
                if (this.s && z2) {
                    this.c.add(eiVar);
                }
                if (!TextUtils.isEmpty(eiVar.b)) {
                    strValueOf = "<unknown ssid>".equals(eiVar.b) ? "unkwn" : String.valueOf(i);
                    this.p.put(Integer.valueOf((eiVar.c * 25) + i), eiVar);
                }
                eiVar.b = strValueOf;
                this.p.put(Integer.valueOf((eiVar.c * 25) + i), eiVar);
            }
        }
        this.b.clear();
        Iterator<ei> it = this.p.values().iterator();
        while (it.hasNext()) {
            this.b.add(it.next());
        }
        this.p.clear();
    }

    public static String q() {
        return String.valueOf(gd.b() - g);
    }

    private List<ei> s() {
        List<ScanResult> scanResults;
        if (this.a != null) {
            try {
                if (gd.c(this.i, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19XSUZJX1NUQVRF")) {
                    scanResults = DeviceInfoProxy.getScanResults(this.a, TokenCert.with("bpea-auto_create_com_loc_fj_s_android_net_wifi_WifiManager_getScanResults"));
                } else {
                    fv.a(new Exception("gst_n_aws"), "OPENSDK_WMW", "gsr_n_aws");
                    scanResults = null;
                }
                HashMap<String, Long> map = new HashMap<>(36);
                if (scanResults != null) {
                    for (ScanResult scanResult : scanResults) {
                        map.put(com_loc_fj_458452198_android_net_wifi_ScanResult_BSSID(scanResult), Long.valueOf(scanResult.timestamp));
                    }
                }
                if (v.isEmpty() || !v.equals(map)) {
                    v = map;
                    w = gd.b();
                }
                this.o = null;
                ArrayList arrayList = new ArrayList();
                this.C = "";
                this.B = n();
                if (a(this.B)) {
                    this.C = this.B.a();
                }
                if (scanResults != null && scanResults.size() > 0) {
                    int size = scanResults.size();
                    for (int i = 0; i < size; i++) {
                        ScanResult scanResult2 = scanResults.get(i);
                        ei eiVar = new ei(!TextUtils.isEmpty(this.C) && this.C.equals(com_loc_fj_458452198_android_net_wifi_ScanResult_BSSID(scanResult2)));
                        eiVar.b = com_loc_fj_458452198_android_net_wifi_ScanResult_SSID(scanResult2);
                        eiVar.d = scanResult2.frequency;
                        eiVar.e = scanResult2.timestamp;
                        eiVar.a = ei.a(com_loc_fj_458452198_android_net_wifi_ScanResult_BSSID(scanResult2));
                        eiVar.c = (short) scanResult2.level;
                        short sElapsedRealtime = (short) ((SystemClock.elapsedRealtime() - (scanResult2.timestamp / 1000)) / 1000);
                        eiVar.g = sElapsedRealtime;
                        if (sElapsedRealtime < 0) {
                            eiVar.g = (short) 0;
                        }
                        eiVar.f = gd.b();
                        arrayList.add(eiVar);
                    }
                }
                this.f8252t.a((List) arrayList);
                return arrayList;
            } catch (SecurityException e2) {
                this.o = e2.getMessage();
                return null;
            } catch (Throwable th) {
                this.o = null;
                fv.a(th, "WifiManagerWrapper", "getScanResults");
            }
        }
        return null;
    }

    private int t() {
        WifiManager wifiManager = this.a;
        if (wifiManager != null) {
            return com_loc_fj_1909312029_android_net_wifi_WifiManager_getWifiState(wifiManager);
        }
        return 4;
    }

    private boolean u() {
        long jB = gd.b() - d;
        if (jB < 4900) {
            return false;
        }
        if (v() && jB < 9900) {
            return false;
        }
        if (x > 1) {
            long jO = this.D;
            if (jO == 30000) {
                jO = fu.o() != -1 ? fu.o() : 30000L;
            }
            if (Build.VERSION.SDK_INT >= 28 && jB < jO) {
                return false;
            }
        }
        if (this.a != null) {
            d = gd.b();
            int i = x;
            if (i < 2) {
                x = i + 1;
            }
            if (gd.c(this.i, "WYW5kcm9pZC5wZXJtaXNzaW9uLkNIQU5HRV9XSUZJX1NUQVRF")) {
                return DeviceInfoProxy.startScan(this.a, TokenCert.with("bpea-auto_create_com_loc_fj_u_android_net_wifi_WifiManager_startScan")).booleanValue();
            }
            fv.a(new Exception("n_cws"), "OPENSDK_WMW", "wfs_n_cws");
        }
        return false;
    }

    private boolean v() {
        if (this.y == null) {
            this.y = (ConnectivityManager) gd.a(this.i, "connectivity");
        }
        return a(this.y);
    }

    private boolean w() {
        if (this.a == null) {
            return false;
        }
        return gd.g(this.i);
    }

    private void x() {
        if (C()) {
            long jB = gd.b();
            if (jB - e >= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                this.b.clear();
                h = g;
            }
            y();
            if (jB - e >= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                int i = 20;
                while (g == h) {
                    try {
                        Thread.sleep(150L);
                    } catch (Throwable unused) {
                    }
                    i--;
                    if (i <= 0) {
                        return;
                    }
                }
            }
        }
    }

    private void y() {
        if (C()) {
            try {
                if (u()) {
                    f = gd.b();
                }
            } catch (Throwable th) {
                fv.a(th, "WifiManager", "wifiScan");
            }
        }
    }

    private void z() {
        List<ei> listS;
        if (h != g) {
            try {
                listS = s();
            } catch (Throwable th) {
                fv.a(th, "WifiManager", "updateScanResult");
                listS = null;
            }
            h = g;
            if (listS == null) {
                this.b.clear();
            } else {
                this.b.clear();
                this.b.addAll(listS);
            }
        }
    }

    public final ArrayList<ei> a() {
        if (!this.s) {
            return this.c;
        }
        b(true);
        return this.c;
    }

    public final void a(eu euVar) {
        this.E = euVar;
    }

    public final void a(boolean z2) {
        Context context = this.i;
        if (!fu.n() || !this.n || this.a == null || context == null || !z2 || gd.c() <= 17) {
            return;
        }
        ContentResolver contentResolver = context.getContentResolver();
        try {
            if (((Integer) fz.a("android.provider.Settings$Global", "getInt", new Object[]{contentResolver, "wifi_scan_always_enabled"}, (Class<?>[]) new Class[]{ContentResolver.class, String.class})).intValue() == 0) {
                fz.a("android.provider.Settings$Global", "putInt", new Object[]{contentResolver, "wifi_scan_always_enabled", 1}, (Class<?>[]) new Class[]{ContentResolver.class, String.class, Integer.TYPE});
            }
        } catch (Throwable th) {
            fv.a(th, "WifiManagerWrapper", "enableWifiAlwaysScan");
        }
    }

    public final void a(boolean z2, boolean z3, boolean z4, long j) {
        this.l = z2;
        this.f8251m = z3;
        this.n = z4;
        if (j < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            this.D = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        } else {
            this.D = j;
        }
    }

    public final boolean a(ConnectivityManager connectivityManager) {
        try {
            if (gd.a(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(connectivityManager)) == 1) {
                return a(n());
            }
            return false;
        } catch (Throwable th) {
            fv.a(th, "WifiManagerWrapper", "wifiAccess");
            return false;
        }
    }

    public final void b(boolean z2) {
        if (z2) {
            x();
        } else {
            y();
        }
        boolean z3 = false;
        if (this.A) {
            this.A = false;
            A();
        }
        z();
        if (gd.b() - g > 20000) {
            this.b.clear();
        }
        e = gd.b();
        if (this.b.isEmpty()) {
            g = gd.b();
            List<ei> listS = s();
            if (listS != null) {
                this.b.addAll(listS);
                z3 = true;
            }
        }
        d(z3);
    }

    public final WifiInfo c() {
        try {
            if (this.a == null) {
                return null;
            }
            if (gd.c(this.i, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19XSUZJX1NUQVRF")) {
                return DeviceInfoProxy.getConnectionInfo(this.a, TokenCert.with("bpea-auto_create_com_loc_fj_c_android_net_wifi_WifiManager_getConnectionInfo"));
            }
            fv.a(new Exception("gci_n_aws"), "OPENSDK_WMW", "gci_n_aws");
            return null;
        } catch (Throwable th) {
            fv.a(th, "WifiManagerWrapper", "getConnectionInfo");
            return null;
        }
    }

    public final void c(boolean z2) {
        g();
        this.b.clear();
        this.f8252t.a(z2);
    }

    public final String d() {
        return this.o;
    }

    public final ArrayList<ei> e() {
        if (this.b == null) {
            return null;
        }
        ArrayList<ei> arrayList = new ArrayList<>();
        if (!this.b.isEmpty()) {
            arrayList.addAll(this.b);
        }
        return arrayList;
    }

    public final void f() {
        try {
            this.s = true;
            List<ei> listS = s();
            if (listS != null) {
                this.b.clear();
                this.b.addAll(listS);
            }
            d(true);
        } catch (Throwable unused) {
        }
    }

    public final void g() {
        this.B = null;
        this.b.clear();
    }

    public final void h() {
        this.B = null;
    }

    public final void i() {
        z = System.currentTimeMillis();
        eu euVar = this.E;
        if (euVar != null) {
            euVar.b();
        }
    }

    public final void j() {
        if (this.a != null && gd.b() - g > 4900) {
            g = gd.b();
        }
    }

    public final void k() {
        if (this.a == null) {
            return;
        }
        this.A = true;
    }

    public final boolean l() {
        return this.q;
    }

    public final boolean m() {
        return this.r;
    }

    public final fi n() {
        B();
        if (!m()) {
            return null;
        }
        if (this.B == null) {
            this.B = new fi(c());
        }
        return this.B;
    }

    public final boolean o() {
        return this.j;
    }

    public final String p() {
        String str;
        StringBuilder sb = this.k;
        if (sb == null) {
            this.k = new StringBuilder(700);
        } else {
            sb.delete(0, sb.length());
        }
        this.j = false;
        int size = this.b.size();
        boolean z2 = false;
        boolean z3 = false;
        for (int i = 0; i < size; i++) {
            String strA = ei.a(this.b.get(i).a);
            if (!this.f8251m && !"<unknown ssid>".equals(this.b.get(i).b)) {
                z2 = true;
            }
            if (TextUtils.isEmpty(this.C) || !this.C.equals(strA)) {
                str = "nb";
            } else {
                str = "access";
                z3 = true;
            }
            this.k.append(String.format(Locale.US, "#%s,%s", strA, str));
        }
        if (this.b.size() == 0) {
            z2 = true;
        }
        if (!this.f8251m && !z2) {
            this.j = true;
        }
        if (!z3 && !TextUtils.isEmpty(this.C)) {
            StringBuilder sb2 = this.k;
            sb2.append("#");
            sb2.append(this.C);
            this.k.append(",access");
        }
        return this.k.toString();
    }

    public final long r() {
        return this.u;
    }
}
