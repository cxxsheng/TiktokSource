package com.tencent.open.utils;

import X.C0IFT;
import X.C0IGC;
import X.C0IGS;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.io.CharConversionException;
import java.io.EOFException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InvalidClassException;
import java.io.InvalidObjectException;
import java.io.NotActiveException;
import java.io.NotSerializableException;
import java.io.OptionalDataException;
import java.io.StreamCorruptedException;
import java.io.SyncFailedException;
import java.io.UTFDataFormatException;
import java.io.UnsupportedEncodingException;
import java.io.WriteAbortedException;
import java.net.BindException;
import java.net.ConnectException;
import java.net.HttpRetryException;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.PortUnreachableException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.net.URLEncoder;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.FileLockInterruptionException;
import java.nio.charset.MalformedInputException;
import java.nio.charset.UnmappableCharacterException;
import java.util.HashMap;
import java.util.InvalidPropertiesFormatException;
import java.util.Map;
import java.util.zip.ZipException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLKeyException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLProtocolException;

/* loaded from: classes3.dex */
public final class HttpUtils {

    public static class NetworkUnavailableException extends Exception {
        public NetworkUnavailableException(String str) {
            super(str);
        }
    }

    public static class HttpStatusException extends Exception {
        public final int statusCode;

        public HttpStatusException(String str) {
            super(str);
            this.statusCode = -1;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public HttpStatusException(int i) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("http status code error:");
            sb.append(i);
            super(StringBuilderCache.release(sb));
            this.statusCode = i;
        }
    }

    public static Map<String, String> LIZ(Bundle bundle) {
        HashMap map = new HashMap();
        if (bundle.size() != 0) {
            for (String str : bundle.keySet()) {
                Object obj = bundle.get(str);
                if (!(obj instanceof String) && !(obj instanceof String[])) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("parseBundleToMap: the type ");
                    sb.append(obj.getClass());
                    sb.append(" is unsupported");
                    C0IFT.LJIIIIZZ("openSDK_LOG.HttpUtils", StringBuilderCache.release(sb));
                } else if (obj instanceof String[]) {
                    String[] strArr = (String[]) obj;
                    StringBuilder sb2 = new StringBuilder();
                    for (int i = 0; i < strArr.length; i++) {
                        if (i != 0) {
                            sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        }
                        sb2.append(strArr[i]);
                    }
                    map.put(str, sb2.toString());
                } else {
                    map.put(str, obj);
                }
            }
        }
        return map;
    }

    public static String LIZJ(Bundle bundle) {
        HashMap map = (HashMap) LIZ(bundle);
        if (map.size() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        for (String str : map.keySet()) {
            if (z) {
                z = false;
            } else {
                sb.append("&");
            }
            sb.append(URLEncoder.encode(str));
            sb.append("=");
            sb.append(URLEncoder.encode((String) map.get(str)));
        }
        return sb.toString();
    }

    public static int LIZLLL(IOException iOException) {
        if (iOException instanceof CharConversionException) {
            return -20;
        }
        if (iOException instanceof MalformedInputException) {
            return -21;
        }
        if (iOException instanceof UnmappableCharacterException) {
            return -22;
        }
        if (iOException instanceof ClosedChannelException) {
            return -24;
        }
        if (iOException instanceof EOFException) {
            return -26;
        }
        if (iOException instanceof FileLockInterruptionException) {
            return -27;
        }
        if (iOException instanceof FileNotFoundException) {
            return -28;
        }
        if (iOException instanceof HttpRetryException) {
            return -29;
        }
        if (iOException instanceof SocketTimeoutException) {
            return -8;
        }
        if (iOException instanceof InvalidPropertiesFormatException) {
            return -30;
        }
        if (iOException instanceof MalformedURLException) {
            return -3;
        }
        if (iOException instanceof InvalidClassException) {
            return -33;
        }
        if (iOException instanceof InvalidObjectException) {
            return -34;
        }
        if (iOException instanceof NotActiveException) {
            return -35;
        }
        if (iOException instanceof NotSerializableException) {
            return -36;
        }
        if (iOException instanceof OptionalDataException) {
            return -37;
        }
        if (iOException instanceof StreamCorruptedException) {
            return -38;
        }
        if (iOException instanceof WriteAbortedException) {
            return -39;
        }
        if (iOException instanceof ProtocolException) {
            return -40;
        }
        if (iOException instanceof SSLHandshakeException) {
            return -41;
        }
        if (iOException instanceof SSLKeyException) {
            return -42;
        }
        if (iOException instanceof SSLPeerUnverifiedException) {
            return -43;
        }
        if (iOException instanceof SSLProtocolException) {
            return -44;
        }
        if (iOException instanceof BindException) {
            return -45;
        }
        if (iOException instanceof ConnectException) {
            return -46;
        }
        if (iOException instanceof NoRouteToHostException) {
            return -47;
        }
        if (iOException instanceof PortUnreachableException) {
            return -48;
        }
        if (iOException instanceof SyncFailedException) {
            return -49;
        }
        if (iOException instanceof UTFDataFormatException) {
            return -50;
        }
        if (iOException instanceof UnknownHostException) {
            return -51;
        }
        if (iOException instanceof UnknownServiceException) {
            return -52;
        }
        if (iOException instanceof UnsupportedEncodingException) {
            return -53;
        }
        if (iOException instanceof ZipException) {
            return -54;
        }
        return -2;
    }

    public static C0IGS LIZIZ(Bundle bundle, String str, String str2) throws IOException {
        Bundle bundle2;
        Bundle bundle3;
        if (bundle != null) {
            bundle2 = new Bundle(bundle);
        } else {
            bundle2 = new Bundle();
        }
        if (str2.equalsIgnoreCase("GET")) {
            Map<String, String> mapLIZ = LIZ(bundle2);
            if (!bundle2.containsKey("access_token") && !bundle2.containsKey("pay_token") && !bundle2.containsKey("pfkey") && !bundle2.containsKey("expires_in") && !bundle2.containsKey("openid") && !bundle2.containsKey("proxy_code") && !bundle2.containsKey("proxy_expires_in")) {
                bundle3 = bundle2;
            } else {
                bundle3 = new Bundle(bundle2);
                bundle3.remove("access_token");
                bundle3.remove("pay_token");
                bundle3.remove("pfkey");
                bundle3.remove("expires_in");
                bundle3.remove("openid");
                bundle3.remove("proxy_code");
                bundle3.remove("proxy_expires_in");
            }
            if (bundle3 != bundle2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("-->openUrl encodedParam =");
                sb.append(bundle3.toString());
                sb.append(" -- url = ");
                sb.append(str);
                C0IFT.LJFF("openSDK_LOG.HttpUtils", StringBuilderCache.release(sb));
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("-->openUrl encodedParam =");
                sb2.append(mapLIZ.toString());
                sb2.append(" -- url = ");
                sb2.append(str);
                C0IFT.LJFF("openSDK_LOG.HttpUtils", StringBuilderCache.release(sb2));
            }
            return C0IGC.LIZ().LIZIZ(str, mapLIZ);
        }
        if (str2.equalsIgnoreCase("POST")) {
            Map<String, String> mapLIZ2 = LIZ(bundle2);
            HashMap map = new HashMap(0);
            if (bundle2.size() != 0) {
                for (String str3 : bundle2.keySet()) {
                    Object obj = bundle2.get(str3);
                    if (obj instanceof byte[]) {
                        map.put(str3, obj);
                    }
                }
            }
            if (map.size() == 0) {
                return C0IGC.LIZ().LIZJ(str, mapLIZ2);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("openUrl: has binary ");
            sb3.append(map.size());
            C0IFT.LJIIIIZZ("openSDK_LOG.HttpUtils", StringBuilderCache.release(sb3));
            C0IGC c0igcLIZ = C0IGC.LIZ();
            c0igcLIZ.getClass();
            if (map.size() == 0) {
                return c0igcLIZ.LIZJ(str, mapLIZ2);
            }
            return c0igcLIZ.LIZIZ.LIZ(str, mapLIZ2, map);
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("openUrl: http method ");
        sb4.append(str2);
        sb4.append(" is not supported.");
        C0IFT.LIZJ("openSDK_LOG.HttpUtils", StringBuilderCache.release(sb4));
        throw new IOException("http method is not supported.");
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x015a, code lost:
    
        X.C0IGB.LIZ().getClass();
        X.C0IGB.LIZIZ(r9, r10, r11, r13, r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0164, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(X.C0IG9 r14, android.content.Context r15, java.lang.String r16, android.os.Bundle r17, java.lang.String r18) throws org.json.JSONException, java.io.IOException, com.tencent.open.utils.HttpUtils.HttpStatusException, com.tencent.open.utils.HttpUtils.NetworkUnavailableException {
        /*
            Method dump skipped, instructions count: 445
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.open.utils.HttpUtils.LJ(X.0IG9, android.content.Context, java.lang.String, android.os.Bundle, java.lang.String):void");
    }
}
