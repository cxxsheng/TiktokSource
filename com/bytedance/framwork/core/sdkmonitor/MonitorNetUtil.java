package com.bytedance.framwork.core.sdkmonitor;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.zip.GZIPOutputStream;

/* loaded from: classes3.dex */
public class MonitorNetUtil {
    public static byte[] toByteArray(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int i = inputStream.read(bArr);
            if (-1 != i) {
                byteArrayOutputStream.write(bArr, 0, i);
            } else {
                inputStream.close();
                return byteArrayOutputStream.toByteArray();
            }
        }
    }

    public static boolean isNetworkAvailable(Context context) {
        if (context == null) {
            return false;
        }
        try {
            NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) context.getSystemService("connectivity"));
            if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo == null) {
                return false;
            }
            if (!networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isConnected()) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.framwork.co.sdkmonitor.MonitorNetUtil", "isnetava", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public static byte[] compress(byte[] bArr, Map<String, String> map) throws IOException {
        if (bArr.length > 128) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            try {
                try {
                    gZIPOutputStream.write(bArr);
                    gZIPOutputStream.close();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    map.put("Content-Encoding", "gzip");
                    return byteArray;
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.b.framwork.co.sdkmonitor.MonitorNetUtil", "com3", "java/io/IOException", ProfileManager.VERSION);
                    throw e;
                }
            } catch (Throwable th) {
                gZIPOutputStream.close();
                throw th;
            }
        }
        return bArr;
    }

    public static byte[] getRequest(String str, String str2, boolean z) {
        if (TextUtils.isDigitsOnly(str)) {
            return null;
        }
        return excuteRequest(str, null, str2, null, "GET", false, z).getResponseBytes();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0050 A[Catch: all -> 0x0127, TryCatch #5 {all -> 0x0127, blocks: (B:9:0x0029, B:11:0x002f, B:12:0x0033, B:14:0x0039, B:16:0x0041, B:19:0x0050, B:22:0x005a, B:24:0x0061, B:25:0x0066, B:27:0x006f, B:29:0x0074, B:39:0x008f, B:37:0x008b, B:38:0x008e, B:40:0x0092, B:42:0x009a, B:73:0x0114, B:74:0x011d, B:75:0x011e, B:76:0x0126, B:20:0x0055), top: B:101:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0055 A[Catch: all -> 0x0127, TryCatch #5 {all -> 0x0127, blocks: (B:9:0x0029, B:11:0x002f, B:12:0x0033, B:14:0x0039, B:16:0x0041, B:19:0x0050, B:22:0x005a, B:24:0x0061, B:25:0x0066, B:27:0x006f, B:29:0x0074, B:39:0x008f, B:37:0x008b, B:38:0x008e, B:40:0x0092, B:42:0x009a, B:73:0x0114, B:74:0x011d, B:75:0x011e, B:76:0x0126, B:20:0x0055), top: B:101:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005a A[Catch: all -> 0x0127, TryCatch #5 {all -> 0x0127, blocks: (B:9:0x0029, B:11:0x002f, B:12:0x0033, B:14:0x0039, B:16:0x0041, B:19:0x0050, B:22:0x005a, B:24:0x0061, B:25:0x0066, B:27:0x006f, B:29:0x0074, B:39:0x008f, B:37:0x008b, B:38:0x008e, B:40:0x0092, B:42:0x009a, B:73:0x0114, B:74:0x011d, B:75:0x011e, B:76:0x0126, B:20:0x0055), top: B:101:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0061 A[Catch: all -> 0x0127, TryCatch #5 {all -> 0x0127, blocks: (B:9:0x0029, B:11:0x002f, B:12:0x0033, B:14:0x0039, B:16:0x0041, B:19:0x0050, B:22:0x005a, B:24:0x0061, B:25:0x0066, B:27:0x006f, B:29:0x0074, B:39:0x008f, B:37:0x008b, B:38:0x008e, B:40:0x0092, B:42:0x009a, B:73:0x0114, B:74:0x011d, B:75:0x011e, B:76:0x0126, B:20:0x0055), top: B:101:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006f A[Catch: all -> 0x0127, TryCatch #5 {all -> 0x0127, blocks: (B:9:0x0029, B:11:0x002f, B:12:0x0033, B:14:0x0039, B:16:0x0041, B:19:0x0050, B:22:0x005a, B:24:0x0061, B:25:0x0066, B:27:0x006f, B:29:0x0074, B:39:0x008f, B:37:0x008b, B:38:0x008e, B:40:0x0092, B:42:0x009a, B:73:0x0114, B:74:0x011d, B:75:0x011e, B:76:0x0126, B:20:0x0055), top: B:101:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x011e A[Catch: all -> 0x0127, TryCatch #5 {all -> 0x0127, blocks: (B:9:0x0029, B:11:0x002f, B:12:0x0033, B:14:0x0039, B:16:0x0041, B:19:0x0050, B:22:0x005a, B:24:0x0061, B:25:0x0066, B:27:0x006f, B:29:0x0074, B:39:0x008f, B:37:0x008b, B:38:0x008e, B:40:0x0092, B:42:0x009a, B:73:0x0114, B:74:0x011d, B:75:0x011e, B:76:0x0126, B:20:0x0055), top: B:101:0x0029 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.services.apm.api.HttpResponse excuteRequest(java.lang.String r12, byte[] r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, boolean r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.framwork.core.sdkmonitor.MonitorNetUtil.excuteRequest(java.lang.String, byte[], java.lang.String, java.lang.String, java.lang.String, boolean, boolean):com.bytedance.services.apm.api.HttpResponse");
    }
}
