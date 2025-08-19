package com.sina.weibo.sdk.net;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.sina.weibo.sdk.exception.WeiboException;
import com.sina.weibo.sdk.exception.WeiboHttpException;
import com.sina.weibo.sdk.network.IRequestParam;
import com.sina.weibo.sdk.utils.LogUtil;
import com.sina.weibo.sdk.utils.Utility;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import java.util.Set;

/* loaded from: classes3.dex */
public class HttpManager {
    public static final String BOUNDARY;
    public static final String END_MP_BOUNDARY;
    public static final String MP_BOUNDARY;

    public static native String calcOauthSignNative(Context context, String str, String str2);

    public static void fillCommonRequestParam(IRequestParam iRequestParam) {
    }

    public static String getTimestamp() {
        return String.valueOf(System.currentTimeMillis() / 1000);
    }

    static {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("weibosdkcore");
        String boundry = getBoundry();
        BOUNDARY = boundry;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("--");
        sb.append(boundry);
        MP_BOUNDARY = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("--");
        sb2.append(boundry);
        sb2.append("--");
        END_MP_BOUNDARY = StringBuilderCache.release(sb2);
    }

    public static String getBoundry() {
        StringBuffer stringBuffer = new StringBuffer();
        int i = 1;
        do {
            long jCurrentTimeMillis = System.currentTimeMillis() + i;
            long j = jCurrentTimeMillis % 3;
            if (j == 0) {
                stringBuffer.append(((char) jCurrentTimeMillis) % '\t');
            } else if (j == 1) {
                stringBuffer.append((char) ((jCurrentTimeMillis % 26) + 65));
            } else {
                stringBuffer.append((char) ((jCurrentTimeMillis % 26) + 97));
            }
            i++;
        } while (i < 12);
        return stringBuffer.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0059 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0054 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String readConnectResponse(java.net.HttpURLConnection r6, boolean r7) throws java.lang.Throwable {
        /*
            r0 = 8192(0x2000, float:1.14794E-41)
            r5 = 0
            byte[] r4 = new byte[r0]     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45
            if (r7 == 0) goto Lc
            java.io.InputStream r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getErrorStream(r6)     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45
            goto L10
        Lc:
            java.io.InputStream r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(r6)     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45
        L10:
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream     // Catch: java.io.IOException -> L3e java.lang.Throwable -> L4f
            r1.<init>()     // Catch: java.io.IOException -> L3e java.lang.Throwable -> L4f
            if (r3 == 0) goto L35
        L17:
            int r2 = r3.read(r4)     // Catch: java.lang.Throwable -> L2f java.io.IOException -> L32
            r0 = -1
            if (r2 == r0) goto L23
            r0 = 0
            r1.write(r4, r0, r2)     // Catch: java.lang.Throwable -> L2f java.io.IOException -> L32
            goto L17
        L23:
            java.lang.String r5 = new java.lang.String     // Catch: java.lang.Throwable -> L2f java.io.IOException -> L32
            byte[] r2 = r1.toByteArray()     // Catch: java.lang.Throwable -> L2f java.io.IOException -> L32
            java.lang.String r0 = "UTF-8"
            r5.<init>(r2, r0)     // Catch: java.lang.Throwable -> L2f java.io.IOException -> L32
            goto L35
        L2f:
            r0 = move-exception
            r5 = r3
            goto L52
        L32:
            r2 = move-exception
            r5 = r3
            goto L47
        L35:
            if (r3 == 0) goto L3a
            r3.close()     // Catch: java.lang.Exception -> L3a
        L3a:
            r1.close()     // Catch: java.lang.Exception -> L3d
        L3d:
            return r5
        L3e:
            r2 = move-exception
            r1 = r5
            r5 = r3
            goto L47
        L42:
            r0 = move-exception
            r1 = r5
            goto L52
        L45:
            r2 = move-exception
            r1 = r5
        L47:
            com.sina.weibo.sdk.exception.WeiboException r0 = new com.sina.weibo.sdk.exception.WeiboException     // Catch: java.lang.Throwable -> L4d
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L4d
            throw r0     // Catch: java.lang.Throwable -> L4d
        L4d:
            r0 = move-exception
            goto L52
        L4f:
            r0 = move-exception
            r1 = r5
            r5 = r3
        L52:
            if (r5 == 0) goto L57
            r5.close()     // Catch: java.lang.Exception -> L57
        L57:
            if (r1 == 0) goto L5c
            r1.close()     // Catch: java.lang.Exception -> L5c
        L5c:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sina.weibo.sdk.net.HttpManager.readConnectResponse(java.net.HttpURLConnection, boolean):java.lang.String");
    }

    public static void setHttpCommonParam(Context context, WeiboParameters weiboParameters) {
        String aid;
        String str = "";
        if (TextUtils.isEmpty(weiboParameters.getAppKey())) {
            aid = "";
        } else {
            aid = Utility.getAid(context, weiboParameters.getAppKey());
            if (!TextUtils.isEmpty(aid)) {
                weiboParameters.put("aid", aid);
            }
        }
        String timestamp = getTimestamp();
        weiboParameters.put("oauth_timestamp", timestamp);
        Object obj = weiboParameters.get("access_token");
        Object obj2 = weiboParameters.get("refresh_token");
        Object obj3 = weiboParameters.get("phone");
        if (obj != null && (obj instanceof String)) {
            str = (String) obj;
        } else if (obj2 != null && (obj2 instanceof String)) {
            str = (String) obj2;
        } else if (obj3 != null && (obj3 instanceof String)) {
            str = (String) obj3;
        }
        weiboParameters.put("oauth_sign", getOauthSign(context, aid, str, weiboParameters.getAppKey(), timestamp));
    }

    public static void buildParams(OutputStream outputStream, WeiboParameters weiboParameters) throws IOException {
        try {
            Set<String> setKeySet = weiboParameters.keySet();
            for (String str : setKeySet) {
                if (weiboParameters.get(str) instanceof String) {
                    StringBuilder sb = new StringBuilder(100);
                    sb.setLength(0);
                    sb.append(MP_BOUNDARY);
                    sb.append("\r\n");
                    sb.append("content-disposition: form-data; name=\"");
                    sb.append(str);
                    sb.append("\"\r\n\r\n");
                    sb.append(weiboParameters.get(str));
                    sb.append("\r\n");
                    outputStream.write(sb.toString().getBytes());
                }
            }
            for (String str2 : setKeySet) {
                Object obj = weiboParameters.get(str2);
                if (obj instanceof Bitmap) {
                    outputStream.write((MP_BOUNDARY + "\r\ncontent-disposition: form-data; name=\"" + str2 + "\"; filename=\"file\"\r\nContent-Type: application/octet-stream; charset=utf-8\r\n\r\n").getBytes());
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    ((Bitmap) obj).compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                    outputStream.write(byteArrayOutputStream.toByteArray());
                    outputStream.write("\r\n".getBytes());
                } else if (obj instanceof ByteArrayOutputStream) {
                    outputStream.write((MP_BOUNDARY + "\r\ncontent-disposition: form-data; name=\"" + str2 + "\"; filename=\"file\"\r\nContent-Type: application/octet-stream; charset=utf-8\r\n\r\n").getBytes());
                    ByteArrayOutputStream byteArrayOutputStream2 = (ByteArrayOutputStream) obj;
                    outputStream.write(byteArrayOutputStream2.toByteArray());
                    outputStream.write("\r\n".getBytes());
                    byteArrayOutputStream2.close();
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("\r\n");
            sb2.append(END_MP_BOUNDARY);
            outputStream.write(StringBuilderCache.release(sb2).getBytes());
        } catch (IOException e) {
            throw new WeiboException(e);
        }
    }

    public static String openUrl(Context context, String str, String str2, WeiboParameters weiboParameters) {
        String strRequestHttpExecute = requestHttpExecute(context, str, str2, weiboParameters);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Response : ");
        sb.append(strRequestHttpExecute);
        LogUtil.d("HttpManager", StringBuilderCache.release(sb));
        return strRequestHttpExecute;
    }

    public static String openRedirectUrl4LocationUri(Context context, String str, String str2, WeiboParameters weiboParameters) throws IOException {
        HttpURLConnection httpURLConnectionCreateConnect;
        if (str2.equals("GET")) {
            if (str.endsWith("?")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(weiboParameters.encodeUrl());
                str = StringBuilderCache.release(sb);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append("?");
                sb2.append(weiboParameters.encodeUrl());
                str = StringBuilderCache.release(sb2);
            }
            httpURLConnectionCreateConnect = ConnectionFactory.createConnect(str, context);
        } else {
            httpURLConnectionCreateConnect = ConnectionFactory.createConnect(str, context);
        }
        try {
            httpURLConnectionCreateConnect.setInstanceFollowRedirects(false);
            httpURLConnectionCreateConnect.connect();
            int iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnectionCreateConnect);
            if (iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode != 302 && iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode != 301) {
                if (iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode != 200) {
                    return "";
                }
                return str;
            }
            return httpURLConnectionCreateConnect.getHeaderField("Location");
        } catch (Exception unused) {
            return "";
        }
    }

    public static synchronized String downloadFile(Context context, String str, String str2, String str3) {
        long length;
        long contentLength;
        File file = new File(str2);
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, str3);
        if (file2.exists()) {
            return file2.getPath();
        }
        if (!URLUtil.isValidUrl(str)) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str3);
        sb.append("_temp");
        File file3 = new File(str2, StringBuilderCache.release(sb));
        HttpURLConnection httpURLConnectionCreateConnect = ConnectionFactory.createConnect(str, context);
        httpURLConnectionCreateConnect.setConnectTimeout(300000);
        httpURLConnectionCreateConnect.setReadTimeout(300000);
        try {
            httpURLConnectionCreateConnect.setRequestMethod("GET");
        } catch (Exception unused) {
        }
        try {
            if (file3.exists()) {
                length = file3.length();
            } else {
                file3.createNewFile();
                length = 0;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnectionCreateConnect, "RANGE", "bytes=" + length);
            int iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnectionCreateConnect);
            if (iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode == 206) {
                contentLength = 0;
            } else if (iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode == 200) {
                contentLength = httpURLConnectionCreateConnect.getContentLength();
            } else {
                throw new WeiboHttpException(readConnectResponse(httpURLConnectionCreateConnect, true), iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode);
            }
            InputStream inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpURLConnectionCreateConnect);
            RandomAccessFile randomAccessFile = new RandomAccessFile(file3, "rw");
            randomAccessFile.seek(0L);
            byte[] bArr = new byte[1024];
            while (true) {
                int i = inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream.read(bArr);
                if (i == -1) {
                    break;
                }
                randomAccessFile.write(bArr, 0, i);
            }
            randomAccessFile.close();
            inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream.close();
        } catch (Exception unused2) {
        }
        if (contentLength != 0 && file3.length() >= contentLength) {
            file3.renameTo(file2);
            return file2.getPath();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file3);
        return "";
    }

    public static String requestHttpExecute(Context context, String str, String str2, WeiboParameters weiboParameters) {
        HttpURLConnection httpURLConnectionCreateConnect;
        HttpURLConnection httpURLConnection = null;
        try {
            try {
                setHttpCommonParam(context, weiboParameters);
                if ("GET".equals(str2)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append("?");
                    sb.append(weiboParameters.encodeUrl());
                    httpURLConnectionCreateConnect = ConnectionFactory.createConnect(StringBuilderCache.release(sb), context);
                    httpURLConnectionCreateConnect.setRequestMethod("GET");
                    httpURLConnectionCreateConnect.setInstanceFollowRedirects(true);
                    httpURLConnectionCreateConnect.connect();
                } else {
                    httpURLConnectionCreateConnect = ConnectionFactory.createConnect(str, context);
                    httpURLConnectionCreateConnect.setInstanceFollowRedirects(true);
                    httpURLConnectionCreateConnect.connect();
                    if (weiboParameters.hasBinaryData()) {
                        DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnectionCreateConnect.getOutputStream());
                        buildParams(dataOutputStream, weiboParameters);
                        dataOutputStream.flush();
                        dataOutputStream.close();
                    } else {
                        DataOutputStream dataOutputStream2 = new DataOutputStream(httpURLConnectionCreateConnect.getOutputStream());
                        dataOutputStream2.write(weiboParameters.encodeUrl().getBytes("UTF-8"));
                        dataOutputStream2.flush();
                        dataOutputStream2.close();
                    }
                }
                int iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnectionCreateConnect);
                if (iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode == 200) {
                    String connectResponse = readConnectResponse(httpURLConnectionCreateConnect, false);
                    httpURLConnectionCreateConnect.disconnect();
                    return connectResponse;
                }
                throw new WeiboHttpException(readConnectResponse(httpURLConnectionCreateConnect, true), iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode);
            } catch (IOException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                throw new WeiboException(e);
            }
        } catch (Throwable th) {
            if (0 != 0) {
                httpURLConnection.disconnect();
            }
            throw th;
        }
    }

    public static String getOauthSign(Context context, String str, String str2, String str3, String str4) {
        StringBuilder sb = new StringBuilder("");
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
        }
        if (!TextUtils.isEmpty(str2)) {
            sb.append(str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            sb.append(str3);
        }
        return calcOauthSignNative(context, sb.toString(), str4);
    }
}
