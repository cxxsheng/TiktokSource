package com.bytedance.mobsec.metasec.core;

import O.O;
import X.C442270HFu;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.DhcpInfo;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import ms.bd.c.b2;
import ms.bd.c.c2;
import ms.bd.c.e0;
import ms.bd.c.f1;
import ms.bd.c.l2;
import ms.bd.c.m1;
import ms.bd.c.n;
import ms.bd.c.n1;
import ms.bd.c.o0;
import ms.bd.c.q0;
import ms.bd.c.q1;
import ms.bd.c.v1;
import ms.bd.c.w1;
import ms.bd.c.y0;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class d {
    public static final b2 LIZ = new b2();
    public static final l2 LIZIZ = new l2();
    public static JSONArray LIZJ = null;

    public static String LIZ() {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) q0.a().b().getSystemService((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "7bc476", new byte[]{37, 111, 30, 78, 13, 34, 32, 74, 36, 109, 50, 121}));
            return (String) (connectivityManager.getNetworkCapabilities(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetwork(connectivityManager)).hasTransport(4) ? com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "c80854", new byte[]{35}) : com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "43822e", new byte[]{117}));
        } catch (Throwable unused) {
            return (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "61c7c2", new byte[]{119});
        }
    }

    public static Object LIZIZ(String str) {
        return o0.b(q0.a().b(), str).a();
    }

    public static String LIZJ() {
        return ms.bd.c.e.a(q0.a().b());
    }

    public static String LJ(String str, String str2) {
        return KevaSpAopHook.getSharedPreferences(q0.a().b(), str, 0).getString(str2, null);
    }

    public static void LJFF(String str, String[] strArr) {
        Context contextB = q0.a().b();
        if (contextB == null || str == null || strArr == null || strArr.length % 2 != 0) {
            return;
        }
        Intent intent = new Intent(str);
        intent.setPackage(contextB.getPackageName());
        for (int i = 0; i < strArr.length; i += 2) {
            intent.putExtra(strArr[i], strArr[i + 1]);
        }
        contextB.sendBroadcast(intent);
    }

    public static Integer LJI() {
        return Integer.valueOf(m1.a(q0.a().b()).c());
    }

    public static String LJII(String str) {
        try {
            return (String) (y0.a().a(str) ? com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "8d2bd0", new byte[]{120}) : com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "f7b2db", new byte[]{39}));
        } catch (Throwable unused) {
            return (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "5c50ec", new byte[]{117});
        }
    }

    public static void LJIIIIZZ(String str, String str2) {
        Context contextB = q0.a().b();
        String[] strArrSplit = str.split((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "f4abc5", new byte[]{75, 42}));
        String str3 = strArrSplit[0];
        String str4 = strArrSplit[1];
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(contextB, str3, 0).edit();
        editorEdit.putString(str4, str2);
        editorEdit.commit();
    }

    public static Object LJIIIZ() {
        return m1.a(q0.a().b()).f();
    }

    public static DhcpInfo LJIIJ(WifiManager wifiManager) {
        if (HeliosOptimize.shouldSkip(102312, wifiManager)) {
            return wifiManager.getDhcpInfo();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102312, wifiManager, objArr)) {
            return wifiManager.getDhcpInfo();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Landroid/net/DhcpInfo;");
        extraInfo.setHashTokenValue(178516983);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102312, "android/net/wifi/WifiManager", "getDhcpInfo", wifiManager, objArr, "android.net.DhcpInfo", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102312, "android/net/wifi/WifiManager", "getDhcpInfo", wifiManager, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (DhcpInfo) resultPreInvoke.getReturnValue();
        }
        DhcpInfo dhcpInfo = wifiManager.getDhcpInfo();
        heliosApiHook.postInvoke(102312, "android/net/wifi/WifiManager", "getDhcpInfo", wifiManager, objArr, dhcpInfo, extraInfo, true);
        return dhcpInfo;
    }

    public static Integer LJIIJJI() {
        return Integer.valueOf(m1.a(q0.a().b()).b());
    }

    public static Integer LJIIL() {
        return Integer.valueOf(m1.a(q0.a().b()).e());
    }

    public static void LJIILJJIL() {
        m1.a(q0.a().b()).a();
    }

    public static String LJIILL() {
        String strC;
        try {
            Locale locale = q0.a().b().getResources().getConfiguration().locale;
            String language = locale.getLanguage();
            String country = locale.getCountry();
            new StringBuilder();
            strC = O.C(language, (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "ed8705", new byte[]{75}), country);
        } catch (Throwable unused) {
            strC = null;
        }
        return w1.a(strC);
    }

    public static String LJIIZILJ() {
        return ms.bd.c.e.d(q0.a().b());
    }

    public static String LJIJ() {
        JSONObject jSONObjectB;
        try {
            q1 q1VarA = q1.a();
            return (!q1VarA.c() || (jSONObjectB = q1VarA.b()) == null) ? "" : GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectB);
        } catch (Exception unused) {
            return "";
        }
    }

    public static String LJIJI() {
        Context contextB = q0.a().b();
        return contextB != null ? contextB.getPackageName() : "";
    }

    public static String LJIJJLI() {
        Throwable thB = v1.a().b();
        return thB != null ? Arrays.toString(thB.getStackTrace()) : "";
    }

    public static Integer LJIL() {
        return Integer.valueOf(n.b(q0.a().b()));
    }

    public static String LJJ() {
        return String.valueOf(C442270HFu.LIZJ);
    }

    public static String LJJI() {
        return String.valueOf(C442270HFu.LIZIZ);
    }

    public static String LJJIFFI() {
        return n1.a(q0.a().b()).b();
    }

    public static Long LJJII() {
        try {
            Method method = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "589a63", new byte[]{39, 53, 71, 91, 11, 61, 34, 28, 108, 48, 42, 57, 79, 91, 4, 43, 52, 10, 109, 50, 106, 41, 79, 27, 26, 43, 36, 87, 101, 61, 106, 23, 121, 55})).getMethod((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "3a5bcc", new byte[]{35}), new Class[0]);
            if (method != null) {
                return (Long) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[0]);
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static void LJJIII() {
        n1.a(q0.a().b()).a();
    }

    public static String LJJIIJZLJL() {
        return c2.a(q0.a().b());
    }

    public static Boolean LJJIJ() {
        return Boolean.valueOf(e0.a(q0.a().b()));
    }

    public static String LJIILIIL() {
        int iD;
        m1 m1VarA = m1.a(q0.a().b());
        m1VarA.getClass();
        try {
            synchronized (m1VarA) {
                iD = m1VarA.d();
            }
        } catch (Exception unused) {
            iD = -1;
        }
        return "" + iD;
    }

    public static String LJJIIZI() {
        char c;
        Object objA;
        try {
            if (ms.bd.c.e.e() != null) {
                c = 1;
            } else {
                c = 0;
            }
        } catch (Throwable unused) {
            c = 65535;
        }
        if (c != 1) {
            objA = com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "c7ccc7", new byte[]{34});
        } else {
            try {
                f1.a();
            } catch (Throwable unused2) {
            }
            if (TextUtils.isEmpty(null)) {
                objA = com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "b0ec75", new byte[]{35});
            } else {
                throw null;
            }
        }
        return (String) objA;
    }

    public static ArrayList LJIJJ() throws SecurityException {
        Throwable thB = v1.a().b();
        if (thB == null) {
            return null;
        }
        StackTraceElement[] stackTrace = thB.getStackTrace();
        if (stackTrace.length < 4) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i = 1;
        do {
            StackTraceElement stackTraceElement = stackTrace[i];
            if (stackTraceElement != null && !TextUtils.isEmpty(stackTraceElement.getClassName())) {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(stackTrace[i].getClassName());
                v1 v1VarA = v1.a();
                String methodName = stackTrace[i].getMethodName();
                v1VarA.getClass();
                ArrayList arrayList2 = new ArrayList();
                if (!TextUtils.isEmpty(methodName)) {
                    Method[] declaredMethods = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethods();
                    for (Method method : declaredMethods) {
                        if (method != null && method.getName().equals(methodName)) {
                            arrayList2.add(method);
                        }
                    }
                }
                arrayList.addAll(arrayList2);
            }
            i++;
        } while (i < 4);
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Boolean LJJIIJ() {
        /*
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            ms.bd.c.q0 r0 = ms.bd.c.q0.a()
            android.content.Context r0 = r0.b()
            android.content.Context r2 = r0.getApplicationContext()
            r1 = 5
            byte[] r10 = new byte[r1]
            r10 = {x0078: FILL_ARRAY_DATA , data: [48, 108, 24, 75, 91} // fill-array
            r5 = 16777217(0x1000001, float:2.350989E-38)
            r6 = 0
            r7 = 0
            java.lang.String r9 = "1fd1ae"
            java.lang.Object r0 = com.bytedance.mobsec.matrix.a.a(r5, r6, r7, r9, r10)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r9 = r2.getSystemService(r0)
            android.telephony.TelephonyManager r9 = (android.telephony.TelephonyManager) r9
            if (r9 == 0) goto L71
            r3 = 102048(0x18ea0, float:1.43E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r9)
            if (r0 != 0) goto L72
            r2 = 0
            java.lang.Object[] r10 = new java.lang.Object[r2]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r9, r10)
            if (r0 != 0) goto L72
            com.bytedance.helios.statichook.api.HeliosApiHook r5 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r5.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r12 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "()I"
            r12.<init>(r2, r0)
            r0 = -1451459605(0xffffffffa97c7beb, float:-5.6062722E-14)
            r12.setHashTokenValue(r0)
            r12.psm = r2
            r6 = 102048(0x18ea0, float:1.43E-40)
            java.lang.String r7 = "android/telephony/TelephonyManager"
            java.lang.String r8 = "getSimState"
            java.lang.String r11 = "int"
            com.bytedance.helios.statichook.api.Result r2 = r5.preInvoke(r6, r7, r8, r9, r10, r11, r12)
            boolean r0 = r2.isIntercept()
            if (r0 == 0) goto L72
            java.lang.Object r0 = r2.getReturnValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
        L6d:
            if (r0 != r1) goto L71
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
        L71:
            return r4
        L72:
            int r0 = r9.getSimState()
            goto L6d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.mobsec.metasec.core.d.LJJIIJ():java.lang.Boolean");
    }

    public static String LJIILLIIL() {
        char c;
        JSONArray jSONArray = LIZJ;
        if (jSONArray != null) {
            return jSONArray.toString();
        }
        try {
            if (ms.bd.c.e.e() != null) {
                c = 1;
            } else {
                c = 0;
            }
        } catch (Throwable unused) {
            c = 65535;
        }
        if (c == 1) {
            try {
                LIZJ = new JSONArray();
                DhcpInfo dhcpInfoLJIIJ = LJIIJ((WifiManager) q0.a().b().getApplicationContext().getSystemService((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "2bc415", new byte[]{52, 105, 22, 73})));
                LIZJ.put((dhcpInfoLJIIJ.dns1 & 255) + ((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "8c9d7e", new byte[]{103})) + ((dhcpInfoLJIIJ.dns1 >> 8) & 255) + ((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "0d8fec", new byte[]{111})) + ((dhcpInfoLJIIJ.dns1 >> 16) & 255) + ((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "34a09e", new byte[]{108})) + ((dhcpInfoLJIIJ.dns1 >> 24) & 255));
                LIZJ.put((dhcpInfoLJIIJ.dns2 & 255) + ((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "5e2c51", new byte[]{106})) + ((dhcpInfoLJIIJ.dns2 >> 8) & 255) + ((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "b2fc2f", new byte[]{61})) + ((dhcpInfoLJIIJ.dns2 >> 16) & 255) + ((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "92229d", new byte[]{102})) + ((dhcpInfoLJIIJ.dns2 >> 24) & 255));
            } catch (Throwable unused2) {
                com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "f6bbb9", new byte[]{122, 61, 25, 41, 89, 34});
            }
        }
        JSONArray jSONArray2 = LIZJ;
        if (jSONArray2 != null) {
            return jSONArray2.toString();
        }
        return new JSONArray().toString();
    }

    public static Boolean LJJIIZ() {
        Context contextB = q0.a().b();
        if (contextB != null) {
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) contextB.getSystemService((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "6e6d1d", new byte[]{36, 104, 75, 30, 11, 112, 33, 77, 113, 61, 51, 126}));
                Method declaredMethod = connectivityManager.getClass().getDeclaredMethod((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "fe4d88", new byte[]{112, 98, 83, 49, 4, 59, 108, 82, 96, 26, 114, 115, 80, 31, 21, 36, 76, 74, 99, 59}), new Class[0]);
                declaredMethod.setAccessible(true);
                NetworkInfo networkInfo = (NetworkInfo) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, connectivityManager, new Object[0]);
                if (networkInfo != null) {
                    Method declaredMethod2 = networkInfo.getClass().getDeclaredMethod((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "f59771", new byte[]{126, 36, 107, 85, 9, 47, 105, 21, 106, 107, 114}), new Class[0]);
                    declaredMethod2.setAccessible(true);
                    return Boolean.valueOf(((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod2, networkInfo, new Object[0])).booleanValue());
                }
            } catch (Throwable unused) {
            }
        }
        return Boolean.FALSE;
    }

    public static String LIZLLL(long j, int i, Object[] objArr) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
        int i2 = (int) j;
        String str = (String) objArr[0];
        String str2 = (String) objArr[1];
        try {
            if (i2 == 0) {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str);
                Method declaredMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod(str2, new Class[0]);
                if (i == 1) {
                    objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{q0.a().b()});
                } else {
                    objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[0]);
                }
            } else if (i2 == 1) {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str);
                Field declaredField = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2.getDeclaredField(str2);
                if (declaredField.getType() == String.class) {
                    declaredField.setAccessible(true);
                    objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = declaredField.get(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2);
                } else {
                    return null;
                }
            } else {
                return null;
            }
            return (String) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
        } catch (Exception unused) {
            return null;
        }
    }
}
