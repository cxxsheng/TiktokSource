package com.loc;

import O.O;
import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.content.pm.Signature;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.IBinder;
import android.os.Looper;
import android.os.StatFs;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Xml;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.helios.mark.proxy.DeviceInfoProxy;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.xiaomi.clientreport.data.Config;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.RandomAccessFile;
import java.security.MessageDigest;
import java.util.Map;
import java.util.UUID;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes41.dex */
public final class p {
    public static boolean A = false;
    public static String B = "";
    public static boolean C = false;
    public static String D = "";
    public static String E = "";
    public static String F = "";
    public static boolean G = false;
    public static boolean H = false;
    public static String I = "";

    /* renamed from: J, reason: collision with root package name */
    public static boolean f8275J = false;
    public static boolean K = false;
    public static long L = 0;
    public static int M = 0;
    public static String N = null;

    /* renamed from: O, reason: collision with root package name */
    public static String f8276O = "";
    public static boolean P = true;
    public static boolean Q = false;
    public static String R = "";
    public static boolean S = false;
    public static int T = -1;
    public static boolean U = false;
    public static int V = -1;
    public static boolean W = false;

    /* renamed from: X, reason: collision with root package name */
    public static volatile b f8277X = null;
    public static String a = "";
    public static String b = "";
    public static volatile boolean c = true;
    public static boolean d = false;
    public static String e = "";
    public static boolean f = false;
    public static a g = null;
    public static int h = -1;
    public static String i = "";
    public static String j = "";
    public static String k = null;
    public static boolean l = false;

    /* renamed from: m, reason: collision with root package name */
    public static String f8278m = "";
    public static volatile boolean n = false;
    public static String o = "";
    public static boolean p = false;
    public static boolean q = true;
    public static String r = null;
    public static IBinder s = null;

    /* renamed from: t, reason: collision with root package name */
    public static boolean f8279t = false;
    public static boolean u = false;
    public static String v = "";
    public static String w = "";
    public static boolean x = false;
    public static boolean y = false;
    public static String z = "";

    public interface a {
        bu a(byte[] bArr, Map<String, String> map);

        String a();

        String a(Context context, String str);

        String a(String str, String str2, String str3, String str4);

        Map<String, String> b();
    }

    public static class b {
        public static Context a;
        public static BroadcastReceiver b;
        public static ConnectivityManager c;
        public static NetworkRequest d;
        public static ConnectivityManager.NetworkCallback e;

        public final void a(Context context) {
            if (Build.VERSION.SDK_INT < 24) {
                if (context == null || b != null) {
                    return;
                }
                b = new BroadcastReceiver() { // from class: com.loc.p.b.1
                    public AsyncContext _async_context;

                    public final void com_loc_p$b$1__onReceive$___twin___(Context context2, Intent intent) {
                        if (y.c("WYW5kcm9pZC5uZXQuY29ubi5DT05ORUNUSVZJVFlfQ0hBTkdF").equals(intent.getAction())) {
                            p.q();
                        }
                    }

                    public final void com_loc_p$b$1_fork_by_transmit_onReceive(Context context2, Intent intent) {
                        com_loc_p$b$1_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context2, intent);
                    }

                    @Override // android.content.BroadcastReceiver
                    public final void onReceive(Context context2, Intent intent) {
                        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                        try {
                            com_loc_p$b$1_fork_by_transmit_onReceive(context2, intent);
                        } finally {
                            CallbackContextCarrier.restore(zReplay);
                        }
                    }

                    public static void com_loc_p$b$1_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(AnonymousClass1 anonymousClass1, Context context2, Intent intent) {
                        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                        LocationManagerLancet.dealWithLocationEnableChanged(intent);
                        com_loc_p$b$1_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(anonymousClass1, context2, intent);
                    }

                    public static void com_loc_p$b$1_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(AnonymousClass1 anonymousClass1, Context context2, Intent intent) {
                        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                            PlayerJatoHelper.onReceiverReceive();
                        }
                        anonymousClass1.com_loc_p$b$1__onReceive$___twin___(context2, intent);
                    }
                };
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction(y.c("WYW5kcm9pZC5uZXQuY29ubi5DT05ORUNUSVZJVFlfQ0hBTkdF"));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, b, intentFilter);
                return;
            }
            if (p.b(context, y.c("AYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19ORVRXT1JLX1NUQVRF")) && context != null && c == null) {
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                c = connectivityManager;
                if (connectivityManager != null) {
                    d = new NetworkRequest.Builder().addCapability(12).addTransportType(1).addTransportType(0).build();
                    ConnectivityManager.NetworkCallback networkCallback = new ConnectivityManager.NetworkCallback() { // from class: com.loc.p.b.2
                        public AsyncContext _async_context;

                        public final void com_loc_p$b$2_fork_by_transmit_onAvailable(Network network) {
                            super.onAvailable(network);
                            p.q();
                        }

                        @Override // android.net.ConnectivityManager.NetworkCallback
                        public final void onAvailable(Network network) {
                            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                            try {
                                com_loc_p$b$2_fork_by_transmit_onAvailable(network);
                            } finally {
                                CallbackContextCarrier.restore(zReplay);
                            }
                        }

                        @Override // android.net.ConnectivityManager.NetworkCallback
                        public final void onLost(Network network) {
                            super.onLost(network);
                            p.q();
                        }
                    };
                    e = networkCallback;
                    c.registerNetworkCallback(d, networkCallback);
                    a = context;
                }
            }
        }
    }

    public static class c implements ServiceConnection {
        public AsyncContext _async_context;

        public final void com_loc_p$c_fork_by_transmit_onServiceConnected(ComponentName componentName, IBinder iBinder) {
            IBinder unused = p.s = iBinder;
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_loc_p$c_fork_by_transmit_onServiceConnected(componentName, iBinder);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }
    }

    public static String A(Context context) {
        String strC = y.c("IeGlhb21p");
        String str = Build.MANUFACTURER;
        if (!strC.equalsIgnoreCase(str)) {
            String strC2 = y.c("IeGlhb21p");
            String str2 = Build.BRAND;
            if (!strC2.equalsIgnoreCase(str2) && !y.c("IUkVETUk=").equalsIgnoreCase(str) && !y.c("IUkVETUk=").equalsIgnoreCase(str2)) {
                if (y.c("Idml2bw").equalsIgnoreCase(str) || y.c("Idml2bw").equalsIgnoreCase(str2)) {
                    return z(context);
                }
                if (y.c("IaHVhd2Vp").equalsIgnoreCase(str) || y.c("IaHVhd2Vp").equalsIgnoreCase(str2) || y.c("ISE9OT1I=").equalsIgnoreCase(str)) {
                    return a(context, 2);
                }
                if (y.c("Mc2Ftc3VuZw").equalsIgnoreCase(str) || y.c("Mc2Ftc3VuZw").equalsIgnoreCase(str2)) {
                    return a(context, 4);
                }
                if (y.c("IT1BQTw").equalsIgnoreCase(str) || y.c("IT1BQTw").equalsIgnoreCase(str2) || y.c("MT25lUGx1cw").equalsIgnoreCase(str) || y.c("MT25lUGx1cw").equalsIgnoreCase(str2) || y.c("IUkVBTE1F").equalsIgnoreCase(str2)) {
                    return a(context, 5);
                }
                p = true;
                return o;
            }
        }
        return y(context);
    }

    public static String B(Context context) {
        if (!TextUtils.isEmpty(I)) {
            return I;
        }
        try {
            String strB = be.b(context, "open_common", "a1", "");
            if (TextUtils.isEmpty(strB)) {
                I = O.C("amap", UUID.randomUUID().toString().replace("_", "").toLowerCase());
                SharedPreferences.Editor editorA = be.a(context, "open_common");
                be.a(editorA, "a1", y.b(I));
                be.a(editorA);
            } else {
                I = y.c(strB);
            }
            return I;
        } catch (Throwable unused) {
            return I;
        }
    }

    public static String C(Context context) {
        if (S) {
            return R;
        }
        L(context);
        TelephonyManager telephonyManagerG = G(context);
        if (telephonyManagerG == null) {
            return R;
        }
        String strCom_loc_p_578561699_android_telephony_TelephonyManager_getSimOperatorName = com_loc_p_578561699_android_telephony_TelephonyManager_getSimOperatorName(telephonyManagerG);
        R = strCom_loc_p_578561699_android_telephony_TelephonyManager_getSimOperatorName;
        if (TextUtils.isEmpty(strCom_loc_p_578561699_android_telephony_TelephonyManager_getSimOperatorName)) {
            R = DeviceInfoProxy.getNetworkOperatorName(telephonyManagerG, TokenCert.with("bpea-auto_create_com_loc_p_C_android_telephony_TelephonyManager_getNetworkOperatorName"));
        }
        S = true;
        return R;
    }

    public static int D(Context context) {
        if (U) {
            return T;
        }
        L(context);
        if (context == null || !b(context, y.c("AYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19ORVRXT1JLX1NUQVRF"))) {
            return T;
        }
        ConnectivityManager connectivityManagerE = E(context);
        if (connectivityManagerE == null) {
            return T;
        }
        NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(connectivityManagerE);
        if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo == null) {
            U = true;
            return T;
        }
        int type = networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType();
        T = type;
        U = true;
        return type;
    }

    public static ConnectivityManager E(Context context) {
        return (ConnectivityManager) context.getSystemService("connectivity");
    }

    public static int F(Context context) {
        ConnectivityManager connectivityManagerE;
        if (W) {
            return V;
        }
        L(context);
        if (b(context, y.c("AYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19ORVRXT1JLX1NUQVRF")) && (connectivityManagerE = E(context)) != null) {
            NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(connectivityManagerE);
            if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo != null && networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isAvailable()) {
                V = networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getSubtype();
                W = true;
            }
            return V;
        }
        return V;
    }

    public static TelephonyManager G(Context context) {
        return (TelephonyManager) context.getSystemService("phone");
    }

    public static String H(Context context) {
        String strI;
        if (!c) {
            return "";
        }
        try {
            strI = I(context);
        } catch (Throwable unused) {
            strI = null;
        }
        if (TextUtils.isEmpty(strI)) {
            c = false;
            return "";
        }
        try {
            byte[] bytes = y.c("MAAAAAAAAAAAAAAAAAAAAAA").getBytes("UTF-8");
            return new String(q.a(y.c("HYW1hcGFkaXVhbWFwYWRpdWFtYXBhZGl1YW1hcGFkaXU").getBytes("UTF-8"), q.b(strI), bytes), "UTF-8");
        } catch (Throwable unused2) {
            c = false;
            return "";
        }
    }

    public static String I(Context context) {
        String strJ;
        try {
            strJ = J(context);
        } catch (Throwable unused) {
            strJ = "";
        }
        return !TextUtils.isEmpty(strJ) ? strJ : context == null ? "" : KevaSpAopHook.getSharedPreferences(context, y.c("SU2hhcmVkUHJlZmVyZW5jZUFkaXU"), 0).getString(t.a(y.c("RYW1hcF9kZXZpY2VfYWRpdQ")), "");
    }

    public static String J(Context context) {
        RandomAccessFile randomAccessFile;
        ByteArrayOutputStream byteArrayOutputStream;
        String str;
        String[] strArrSplit;
        String strA = t.a(y.c("LYW1hcF9kZXZpY2VfYWRpdQ"));
        String strK = K(context);
        if (TextUtils.isEmpty(strK)) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strK);
        sb.append(File.separator);
        sb.append(y.c("KYmFja3Vwcw"));
        File file = new File(StringBuilderCache.release(sb), y.c("MLmFkaXU"));
        if (file.exists() && file.canRead()) {
            if (file.length() == 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                return "";
            }
            ByteArrayOutputStream byteArrayOutputStream2 = null;
            try {
                randomAccessFile = new RandomAccessFile(file, "r");
                try {
                    byte[] bArr = new byte[1024];
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    while (true) {
                        try {
                            int i2 = randomAccessFile.read(bArr);
                            if (i2 == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr, 0, i2);
                        } catch (Throwable unused) {
                            byteArrayOutputStream2 = byteArrayOutputStream;
                            a(byteArrayOutputStream2);
                            a(randomAccessFile);
                            return "";
                        }
                    }
                    str = new String(byteArrayOutputStream.toByteArray(), "UTF-8");
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                randomAccessFile = null;
            }
            if (!TextUtils.isEmpty(str) && str.contains(y.c("SIw")) && (strArrSplit = str.split(y.c("SIw"))) != null && strArrSplit.length == 2 && TextUtils.equals(strA, strArrSplit[0])) {
                String str2 = strArrSplit[1];
                a(byteArrayOutputStream);
                a(randomAccessFile);
                return str2;
            }
            a(byteArrayOutputStream);
            a(randomAccessFile);
        }
        return "";
    }

    public static String K(Context context) {
        try {
            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context);
            if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir == null) {
                fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context);
            }
            if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir != null) {
                return fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getAbsolutePath();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static synchronized b L(Context context) {
        if (f8277X == null) {
            if (context == null) {
                return null;
            }
            b bVar = new b();
            f8277X = bVar;
            bVar.a(context.getApplicationContext());
        }
        return f8277X;
    }

    public static String a() {
        return k;
    }

    public static String a(final Context context) {
        if (!TextUtils.isEmpty(b)) {
            return b;
        }
        if (context == null) {
            return "";
        }
        String strH = H(context);
        b = strH;
        if (!TextUtils.isEmpty(strH)) {
            return b;
        }
        if (c() == null || n) {
            return "";
        }
        n = true;
        ct.a().b(new cu() { // from class: com.loc.p.1
            public CallbackRunnable _d_p;

            @Override // com.loc.cu
            public final void a() {
                try {
                    Map<String, String> mapB = p.g.b();
                    String strA = p.g.a(p.f(context), "", "", p.n());
                    if (TextUtils.isEmpty(strA)) {
                        return;
                    }
                    bp.a();
                    String strA2 = p.g.a(context, new String(bp.a(p.g.a(strA.getBytes(), mapB)).a));
                    if (TextUtils.isEmpty(strA2)) {
                        return;
                    }
                    p.b = strA2;
                } catch (Throwable unused) {
                }
            }
        });
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(android.content.Context r12, int r13) {
        /*
            Method dump skipped, instructions count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.loc.p.a(android.content.Context, int):java.lang.String");
    }

    public static void a(a aVar) {
        if (g == null) {
            g = aVar;
        }
    }

    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    public static void a(String str) {
        k = str;
    }

    public static void a(boolean z2) {
        q = z2;
    }

    public static String b() {
        try {
            if (!TextUtils.isEmpty(e)) {
                return e;
            }
            a aVar = g;
            return aVar == null ? "" : aVar.a();
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String b(Context context) {
        try {
            return C(context);
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return "";
        }
    }

    public static boolean b(Context context, String str) {
        return context != null && context.checkCallingOrSelfPermission(str) == 0;
    }

    public static int c(Context context) {
        try {
            return F(context);
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return -1;
        }
    }

    public static a c() {
        return g;
    }

    public static int com_loc_p_1031460651_android_os_StatFs_getBlockCount(StatFs statFs) {
        if (HeliosOptimize.shouldSkip(104014, statFs)) {
            return statFs.getBlockCount();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(104014, statFs, objArr)) {
            return statFs.getBlockCount();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(1031460651);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(104014, "android/os/StatFs", "getBlockCount", statFs, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104014, "android/os/StatFs", "getBlockCount", statFs, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int blockCount = statFs.getBlockCount();
        heliosApiHook.postInvoke(104014, "android/os/StatFs", "getBlockCount", statFs, objArr, Integer.valueOf(blockCount), extraInfo, true);
        return blockCount;
    }

    public static long com_loc_p_1031460651_android_os_StatFs_getBlockCountLong(StatFs statFs) {
        if (HeliosOptimize.shouldSkip(104015, statFs)) {
            return statFs.getBlockCountLong();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(104015, statFs, objArr)) {
            return statFs.getBlockCountLong();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()J");
        extraInfo.setHashTokenValue(1031460651);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(104015, "android/os/StatFs", "getBlockCountLong", statFs, objArr, "long", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104015, "android/os/StatFs", "getBlockCountLong", statFs, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Long) resultPreInvoke.getReturnValue()).longValue();
        }
        long blockCountLong = statFs.getBlockCountLong();
        heliosApiHook.postInvoke(104015, "android/os/StatFs", "getBlockCountLong", statFs, objArr, Long.valueOf(blockCountLong), extraInfo, true);
        return blockCountLong;
    }

    public static String com_loc_p_578561699_android_telephony_TelephonyManager_getSimOperatorName(TelephonyManager telephonyManager) {
        if (HeliosOptimize.shouldSkip(102147, telephonyManager)) {
            return telephonyManager.getSimOperatorName();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102147, telephonyManager, objArr)) {
            return telephonyManager.getSimOperatorName();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(578561699);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102147, "android/telephony/TelephonyManager", "getSimOperatorName", telephonyManager, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102147, "android/telephony/TelephonyManager", "getSimOperatorName", telephonyManager, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String simOperatorName = telephonyManager.getSimOperatorName();
        heliosApiHook.postInvoke(102147, "android/telephony/TelephonyManager", "getSimOperatorName", telephonyManager, objArr, simOperatorName, extraInfo, true);
        return simOperatorName;
    }

    public static String com_loc_p_578561734_android_provider_Settings$System_getString(ContentResolver contentResolver, String str) {
        if (HeliosOptimize.shouldSkip(102003, Settings.System.class)) {
            return Settings.System.getString(contentResolver, str);
        }
        Object[] objArr = {contentResolver, str};
        if (HeliosOptimize.shouldSkip(102003, Settings.System.class, objArr)) {
            return Settings.System.getString(contentResolver, str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;");
        extraInfo.setHashTokenValue(578561734);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102003, "android/provider/Settings$System", "getString", Settings.System.class, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102003, "android/provider/Settings$System", "getString", Settings.System.class, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String string = Settings.System.getString(contentResolver, str);
        heliosApiHook.postInvoke(102003, "android/provider/Settings$System", "getString", Settings.System.class, objArr, string, extraInfo, true);
        return string;
    }

    public static int d(Context context) {
        try {
            return D(context);
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return -1;
        }
    }

    public static String d() {
        if (Build.VERSION.SDK_INT >= 29) {
            return "";
        }
        try {
            String strN = n();
            return strN.length() < 5 ? "" : strN.substring(3, 5);
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return "";
        }
    }

    public static String e() {
        return "";
    }

    public static String e(final Context context) {
        if (!q || p) {
            return "";
        }
        if (TextUtils.isEmpty(o) && !f8279t) {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
                ct.a().b(new cu() { // from class: com.loc.p.2
                    public CallbackRunnable _d_p;

                    @Override // com.loc.cu
                    public final void a() {
                        p.A(context);
                        p.r();
                    }
                });
                return o;
            }
            f8279t = true;
            return A(context);
        }
        return o;
    }

    public static String f() {
        return "";
    }

    public static String f(Context context) {
        String str;
        if (u) {
            String str2 = a;
            return str2 == null ? "" : str2;
        }
        try {
            str = a;
        } catch (Throwable unused) {
        }
        if (str != null && !"".equals(str)) {
            return a;
        }
        if (b(context, y.c("WYW5kcm9pZC5wZXJtaXNzaW9uLldSSVRFX1NFVFRJTkdT"))) {
            a = com_loc_p_578561734_android_provider_Settings$System_getString(context.getContentResolver(), "mqBRboGZkQPcAkyk");
        }
        if (!TextUtils.isEmpty(a)) {
            u = true;
            return a;
        }
        try {
            String strV = v(context);
            a = strV;
            if (!TextUtils.isEmpty(strV)) {
                u = true;
                return a;
            }
        } catch (Throwable unused2) {
        }
        try {
            a = w(context);
            u = true;
        } catch (Throwable unused3) {
        }
        String str3 = a;
        return str3 == null ? "" : str3;
    }

    public static String g() {
        return "";
    }

    public static String g(Context context) {
        try {
            TelephonyManager telephonyManagerG = G(context);
            if (telephonyManagerG == null) {
                return "";
            }
            String networkOperator = telephonyManagerG.getNetworkOperator();
            return (TextUtils.isEmpty(networkOperator) || networkOperator.length() < 3) ? "" : networkOperator.substring(0, 3);
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String h() {
        return z;
    }

    public static String h(Context context) {
        TelephonyManager telephonyManagerG;
        if (C) {
            return B;
        }
        try {
            L(context);
            telephonyManagerG = G(context);
        } catch (Throwable unused) {
        }
        if (telephonyManagerG == null) {
            return B;
        }
        String networkOperator = telephonyManagerG.getNetworkOperator();
        if (TextUtils.isEmpty(networkOperator) || networkOperator.length() < 3) {
            C = true;
            return B;
        }
        B = networkOperator.substring(3);
        C = true;
        return B;
    }

    public static int i(Context context) {
        try {
            return F(context);
        } catch (Throwable unused) {
            return -1;
        }
    }

    public static String[] i() {
        return new String[]{"", ""};
    }

    public static int j(Context context) {
        try {
            return D(context);
        } catch (Throwable unused) {
            return -1;
        }
    }

    public static String j() {
        return i;
    }

    public static NetworkInfo k(Context context) {
        ConnectivityManager connectivityManagerE;
        if (b(context, y.c("AYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19ORVRXT1JLX1NUQVRF")) && (connectivityManagerE = E(context)) != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(connectivityManagerE);
        }
        return null;
    }

    public static String k() {
        return E;
    }

    public static String l(Context context) {
        try {
            NetworkInfo networkInfoK = k(context);
            if (networkInfoK == null) {
                return null;
            }
            return DeviceInfoProxy.getExtraInfo(networkInfoK, TokenCert.with("bpea-auto_create_com_loc_p_l_android_net_NetworkInfo_getExtraInfo"));
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void l() {
        try {
            as.a();
        } catch (Throwable unused) {
        }
    }

    public static String m() {
        return "";
    }

    public static String m(Context context) {
        String str;
        StringBuilder sb;
        try {
            str = D;
        } catch (Throwable unused) {
        }
        if (str != null && !"".equals(str)) {
            return D;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null) {
            return "";
        }
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        int i2 = displayMetrics.widthPixels;
        int i3 = displayMetrics.heightPixels;
        if (i3 > i2) {
            sb = StringBuilderCache.get();
            sb.append(i2);
            sb.append("*");
            sb.append(i3);
        } else {
            sb = StringBuilderCache.get();
            sb.append(i3);
            sb.append("*");
            sb.append(i2);
        }
        D = StringBuilderCache.release(sb);
        return D;
    }

    public static String n() {
        return "";
    }

    public static String n(Context context) {
        try {
            if (!b(context, y.c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU="))) {
                return f8276O;
            }
            TelephonyManager telephonyManagerG = G(context);
            return telephonyManagerG == null ? "" : DeviceInfoProxy.getNetworkOperatorName(telephonyManagerG, TokenCert.with("bpea-auto_create_com_loc_p_n_android_telephony_TelephonyManager_getNetworkOperatorName"));
        } catch (Throwable unused) {
            return "";
        }
    }

    public static long o() {
        long j2 = L;
        if (j2 != 0) {
            return j2;
        }
        try {
            StatFs statFs = new StatFs(Environment.getRootDirectory().getAbsolutePath());
            StatFs statFs2 = new StatFs(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getAbsolutePath());
            L = ((com_loc_p_1031460651_android_os_StatFs_getBlockCountLong(statFs) * statFs.getBlockSizeLong()) / Config.DEFAULT_MAX_FILE_LENGTH) + ((com_loc_p_1031460651_android_os_StatFs_getBlockCountLong(statFs2) * statFs2.getBlockSizeLong()) / Config.DEFAULT_MAX_FILE_LENGTH);
        } catch (Throwable unused) {
        }
        return L;
    }

    public static String o(Context context) {
        ConnectivityManager connectivityManagerE;
        NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo;
        try {
            return (!b(context, y.c("AYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19ORVRXT1JLX1NUQVRF")) || (connectivityManagerE = E(context)) == null || (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(connectivityManagerE)) == null) ? "" : networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getTypeName();
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String p() {
        if (!TextUtils.isEmpty(N)) {
            return N;
        }
        String property = System.getProperty("os.arch");
        N = property;
        return property;
    }

    public static String p(Context context) {
        try {
            String strK = k();
            try {
                if (TextUtils.isEmpty(strK)) {
                    strK = a(context);
                }
                if (TextUtils.isEmpty(strK)) {
                    strK = f(context);
                }
                if (TextUtils.isEmpty(strK)) {
                    strK = e(context);
                }
                if (TextUtils.isEmpty(strK)) {
                    strK = g();
                }
                if (!TextUtils.isEmpty(strK)) {
                    return strK;
                }
                strK = B(context);
                return strK;
            } catch (Throwable unused) {
                return strK;
            }
        } catch (Throwable unused2) {
            return "";
        }
    }

    public static String q(Context context) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(k());
        sb.append("#");
        sb.append(a(context));
        sb.append("#");
        sb.append(p(context));
        return StringBuilderCache.release(sb);
    }

    public static void q() {
        T = -1;
        U = false;
        V = -1;
        W = false;
        R = "";
        S = false;
        B = "";
        C = false;
    }

    public static int r(Context context) {
        int i2 = M;
        if (i2 != 0) {
            return i2;
        }
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null) {
            return 0;
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        int i3 = ((int) (memoryInfo.totalMem / 1024)) / 1024;
        M = i3;
        return i3;
    }

    public static /* synthetic */ boolean r() {
        f8279t = true;
        return true;
    }

    public static String s(Context context) {
        try {
            return C(context);
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String t(Context context) {
        try {
            if (TextUtils.isEmpty(f8278m)) {
                f8278m = af.a(context);
            }
        } catch (Throwable unused) {
        }
        return f8278m;
    }

    public static String v(Context context) {
        try {
            String strB = be.b(context, "Alvin2", "UTDID2", "");
            return TextUtils.isEmpty(strB) ? be.b(context, "Alvin2", "UTDID", "") : strB;
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String w(Context context) {
        FileInputStream fileInputStream;
        XmlPullParser xmlPullParserNewPullParser;
        int eventType;
        try {
            String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context).getAbsolutePath();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(absolutePath);
            sb.append("/.UTSystemConfig/Global/Alvin2.xml");
            File file = new File(StringBuilderCache.release(sb));
            xmlPullParserNewPullParser = Xml.newPullParser();
            fileInputStream = new FileInputStream(file);
        } catch (Throwable unused) {
            fileInputStream = null;
        }
        try {
            xmlPullParserNewPullParser.setInput(fileInputStream, "utf-8");
            boolean z2 = false;
            for (eventType = xmlPullParserNewPullParser.getEventType(); 1 != eventType; eventType = xmlPullParserNewPullParser.next()) {
                if (eventType != 2) {
                    if (eventType == 3) {
                        z2 = false;
                    } else if (eventType == 4 && z2) {
                        String text = xmlPullParserNewPullParser.getText();
                        try {
                            fileInputStream.close();
                        } catch (Throwable unused2) {
                        }
                        return text;
                    }
                } else if (xmlPullParserNewPullParser.getAttributeCount() > 0) {
                    int attributeCount = xmlPullParserNewPullParser.getAttributeCount();
                    for (int i2 = 0; i2 < attributeCount; i2++) {
                        String attributeValue = xmlPullParserNewPullParser.getAttributeValue(i2);
                        if ("UTDID2".equals(attributeValue) || "UTDID".equals(attributeValue)) {
                            z2 = true;
                        }
                    }
                }
            }
        } catch (Throwable unused3) {
            if (fileInputStream == null) {
                return "";
            }
            fileInputStream.close();
            return "";
        }
        try {
            fileInputStream.close();
            return "";
        } catch (Throwable unused4) {
            return "";
        }
    }

    public static String x(Context context) {
        try {
            if (!TextUtils.isEmpty(r)) {
                return r;
            }
            Signature[] signatureArr = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 64).signatures;
            byte[] bArrDigest = MessageDigest.getInstance(y.c("IU0hBMQ")).digest(signatureArr[0].toByteArray());
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b2 : bArrDigest) {
                stringBuffer.append(Integer.toHexString((b2 & 255) | 256).substring(1, 3));
            }
            String string = stringBuffer.toString();
            if (!TextUtils.isEmpty(string)) {
                r = string;
            }
            return string;
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String y(Context context) {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(y.c("WY29tLmFuZHJvaWQuaWQuaW1wbC5JZFByb3ZpZGVySW1wbA"));
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod(y.c("MZ2V0T0FJRA"), Context.class), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.newInstance(), new Object[]{context});
            if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke != null) {
                String str = (String) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
                o = str;
                return str;
            }
        } catch (Throwable th) {
            at.a(th, "oa", "xm");
            p = true;
        }
        return o;
    }

    public static String z(Context context) {
        try {
            Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(context.getContentResolver(), Uri.parse(y.c("QY29udGVudDovL2NvbS52aXZvLnZtcy5JZFByb3ZpZGVyL0lkZW50aWZpZXJJZC9PQUlE")), null, null, null, null);
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                while (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToNext()) {
                    int columnCount = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnCount();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= columnCount) {
                            break;
                        }
                        if (y.c("IdmFsdWU").equals(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnName(i2))) {
                            o = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(i2);
                            break;
                        }
                        i2++;
                    }
                }
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
            }
        } catch (Throwable th) {
            p = true;
            at.a(th, "oa", "vivo");
        }
        return o;
    }
}
