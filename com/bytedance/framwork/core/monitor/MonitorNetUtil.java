package com.bytedance.framwork.core.monitor;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.apm.util.NetUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.core.encrypt.RequestEncryptUtils;
import com.bytedance.frameworks.core.encrypt.TTEncryptUtils;
import com.bytedance.framwork.core.monitor.internal.HttpResponseException;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.zip.Deflater;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* loaded from: classes3.dex */
public class MonitorNetUtil {
    public static IRequestIntercept sRequestIntercept;

    public interface IRequestIntercept {
        String addRequestVerifyParams(String str, byte[] bArr);
    }

    public enum NetworkType {
        NONE(0),
        MOBILE(1),
        MOBILE_2G(2),
        MOBILE_3G(3),
        WIFI(4),
        MOBILE_4G(5);

        public final int nativeInt;

        public int getValue() {
            return this.nativeInt;
        }

        NetworkType(int i) {
            this.nativeInt = i;
        }
    }

    public static void setRequestIntercept(IRequestIntercept iRequestIntercept) {
        sRequestIntercept = iRequestIntercept;
    }

    public static boolean isNetworkAvailable(Context context) {
        if (context == null) {
            return false;
        }
        return NetUtils.isNetworkAvailable(context);
    }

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

    public static boolean isWifi(Context context) {
        try {
            NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) context.getSystemService("connectivity"));
            if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo == null || !networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isAvailable()) {
                return false;
            }
            if (1 != networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType()) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.framwork.co.mon.MonitorNetUtil", "iswif", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static String addRequestVerifyParams(String str, byte[] bArr) {
        IRequestIntercept iRequestIntercept = sRequestIntercept;
        if (iRequestIntercept != null) {
            return iRequestIntercept.addRequestVerifyParams(str, bArr);
        }
        return str;
    }

    public static void zipFile(File file, File file2) throws Throwable {
        FileOutputStream fileOutputStream;
        GZIPOutputStream gZIPOutputStream;
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            fileOutputStream = new FileOutputStream(file2);
            gZIPOutputStream = new GZIPOutputStream(fileOutputStream);
        } catch (Throwable th) {
            th = th;
        }
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i != -1) {
                    gZIPOutputStream.write(bArr, 0, i);
                } else {
                    gZIPOutputStream.close();
                    fileOutputStream.close();
                    fileInputStream.close();
                    return;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            gZIPOutputStream.close();
            if (fileOutputStream != null) {
                fileOutputStream.close();
            }
            if (fileInputStream == null) {
            }
            fileInputStream.close();
            throw th;
        }
    }

    public enum CompressType {
        NONE(0),
        GZIP(1),
        DEFLATER(2);

        public final int nativeInt;

        CompressType(int i) {
            this.nativeInt = i;
        }
    }

    public static byte[] getRequest(String str, String str2, boolean z) {
        if (TextUtils.isDigitsOnly(str)) {
            return null;
        }
        return excuteRequest(str, null, str2, null, "GET", false, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x01a2 A[Catch: all -> 0x01ca, TRY_ENTER, TryCatch #3 {all -> 0x01ca, blocks: (B:53:0x0183, B:61:0x01a6, B:60:0x01a2), top: B:116:0x0183 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String uploadFile(java.lang.String r13, java.io.File r14, java.util.Map<java.lang.String, java.lang.String> r15, java.lang.String r16, boolean r17) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 536
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.framwork.core.monitor.MonitorNetUtil.uploadFile(java.lang.String, java.io.File, java.util.Map, java.lang.String, boolean):java.lang.String");
    }

    public static byte[] excutePost(long j, String str, byte[] bArr, CompressType compressType, String str2, boolean z) throws IOException {
        String str3 = str2;
        String strRelease = str;
        byte[] byteArray = bArr;
        String str4 = null;
        if (strRelease == null) {
            return null;
        }
        if (byteArray == null) {
            byteArray = new byte[0];
        }
        int length = byteArray.length;
        if (CompressType.GZIP == compressType && length > 128) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            try {
                gZIPOutputStream.write(byteArray);
                gZIPOutputStream.close();
                byteArray = byteArrayOutputStream.toByteArray();
                str4 = "gzip";
            } catch (Throwable th) {
                try {
                    CatcherTrace.reportThrowable(th, "c.b.framwork.co.mon.MonitorNetUtil", "excutePost", "java/lang/Throwable", ProfileManager.VERSION);
                    return null;
                } finally {
                    gZIPOutputStream.close();
                }
            }
        } else if (CompressType.DEFLATER == compressType && length > 128) {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream(8192);
            Deflater deflater = new Deflater();
            deflater.setInput(byteArray);
            deflater.finish();
            byte[] bArr2 = new byte[8192];
            while (!deflater.finished()) {
                byteArrayOutputStream2.write(bArr2, 0, deflater.deflate(bArr2));
            }
            deflater.end();
            byteArray = byteArrayOutputStream2.toByteArray();
            str4 = "deflate";
        }
        if (z) {
            byte[] bArrEncrypt = TTEncryptUtils.encrypt(byteArray, byteArray.length);
            if (bArrEncrypt != null) {
                if (TextUtils.isEmpty(new URL(strRelease).getQuery())) {
                    if (!strRelease.endsWith("?")) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(strRelease);
                        sb.append("?");
                        strRelease = StringBuilderCache.release(sb);
                    }
                } else if (!strRelease.endsWith("&")) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append("&");
                    strRelease = StringBuilderCache.release(sb2);
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strRelease);
                sb3.append("tt_data=a");
                strRelease = StringBuilderCache.release(sb3);
                str3 = "application/octet-stream;tt-data=a";
                byteArray = bArrEncrypt;
            }
            return excuteRequest(strRelease, byteArray, str3, str4, "POST", true, true);
        }
        return excuteRequest(strRelease, byteArray, str3, str4, "POST", true, false);
    }

    public static byte[] excuteRequest(String str, byte[] bArr, String str2, String str3, String str4, boolean z, boolean z2) throws IOException {
        InputStream inputStream;
        URL url;
        byte[] byteArray;
        HttpURLConnection httpURLConnection = null;
        try {
            IRequestIntercept iRequestIntercept = sRequestIntercept;
            if (iRequestIntercept != null) {
                str = iRequestIntercept.addRequestVerifyParams(str, bArr);
            }
            LinkedList linkedList = new LinkedList();
            if (z2) {
                url = new URL(RequestEncryptUtils.tryEncryptRequest(str, linkedList));
            } else {
                url = new URL(str);
            }
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(url);
            if (z2) {
                try {
                    if (!linkedList.isEmpty()) {
                        Iterator it = linkedList.iterator();
                        while (it.hasNext()) {
                            Pair pair = (Pair) it.next();
                            if (pair != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection2, (String) pair.first, (String) pair.second);
                            }
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    inputStream = null;
                    httpURLConnection = httpURLConnection2;
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.framwork.co.mon.MonitorNetUtil", "excuteRequest", "java/lang/Throwable", ProfileManager.VERSION);
                        throw th;
                    } catch (Throwable th2) {
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.framwork.co.mon.MonitorNetUtil", "excuteRequest", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                        if (httpURLConnection != null) {
                            try {
                                httpURLConnection.disconnect();
                                throw th2;
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.framwork.co.mon.MonitorNetUtil", "excuteRequest", "java/lang/Exception", ProfileManager.VERSION);
                                throw th2;
                            }
                        }
                        throw th2;
                    }
                }
            }
            if (z) {
                httpURLConnection2.setDoOutput(true);
            } else {
                httpURLConnection2.setDoOutput(false);
            }
            if (str2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection2, "Content-Type", str2);
            }
            if (str3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection2, "Content-Encoding", str3);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection2, "Accept-Encoding", "gzip");
            GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection2, "Version-Code", ProfileManager.VERSION);
            if (str4 != null) {
                httpURLConnection2.setRequestMethod(str4);
                if (bArr != null && bArr.length > 0) {
                    DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection2.getOutputStream());
                    dataOutputStream.write(bArr);
                    dataOutputStream.flush();
                    dataOutputStream.close();
                }
                int iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnection2);
                if (iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode == 200) {
                    InputStream inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpURLConnection2);
                    String contentEncoding = httpURLConnection2.getContentEncoding();
                    if (!TextUtils.isEmpty(contentEncoding) && contentEncoding.equalsIgnoreCase("gzip")) {
                        GZIPInputStream gZIPInputStream = new GZIPInputStream(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream);
                        byteArray = toByteArray(gZIPInputStream);
                        gZIPInputStream.close();
                    } else {
                        byteArray = toByteArray(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream);
                    }
                    if (inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream != null) {
                        try {
                            inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream.close();
                        } catch (Exception e3) {
                            CatcherTrace.reportThrowable(e3, "c.b.framwork.co.mon.MonitorNetUtil", "excuteRequest", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                    try {
                        httpURLConnection2.disconnect();
                        return byteArray;
                    } catch (Exception e4) {
                        CatcherTrace.reportThrowable(e4, "c.b.framwork.co.mon.MonitorNetUtil", "excuteRequest", "java/lang/Exception", ProfileManager.VERSION);
                        return byteArray;
                    }
                }
                throw new HttpResponseException(iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode, httpURLConnection2.getResponseMessage());
            }
            throw new IllegalArgumentException("request method is not null");
        } catch (Throwable th3) {
            th = th3;
            inputStream = null;
        }
    }
}
