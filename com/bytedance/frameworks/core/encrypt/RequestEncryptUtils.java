package com.bytedance.frameworks.core.encrypt;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.encryptor.EncryptorUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.coremedia.iso.boxes.UserBox;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class RequestEncryptUtils {
    public static boolean sDebug;
    public static IEncryptConfig sEncryptConfig;

    public interface IEncryptConfig {
        boolean isSsQueriesHeaderOpen();

        boolean isSsQueriesOpen();

        boolean isSsQueriesPlaintextOpen();
    }

    public static void setDebug(boolean z) {
        sDebug = z;
    }

    public static void setEncryptConfig(IEncryptConfig iEncryptConfig) {
        sEncryptConfig = iEncryptConfig;
    }

    public static byte[] tryEncryptRequestBody(byte[] bArr) {
        if (bArr == null || bArr.length == 0 || sDebug) {
            return bArr;
        }
        try {
            return EncryptorUtil.LIZ(bArr, bArr.length);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.fr.co.enc2.RequestEncryptUtils", "tryEncryptRequestBody", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return bArr;
        }
    }

    public static String encode(String str, String str2) {
        if (str2 == null) {
            str2 = "ISO-8859-1";
        }
        try {
            return URLEncoder.encode(str, str2);
        } catch (UnsupportedEncodingException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.co.enc2.RequestEncryptUtils", "enc", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
            throw new IllegalArgumentException(e);
        }
    }

    public static void parseQueries(Uri uri, Map<String, List<String>> map) throws IOException {
        if (uri != null) {
            if (map != null) {
                try {
                    String encodedQuery = uri.getEncodedQuery();
                    if (encodedQuery != null) {
                        for (String str : encodedQuery.split("&")) {
                            int iIndexOf = str.indexOf("=");
                            if (iIndexOf >= 0) {
                                String strDecode = URLDecoder.decode(str.substring(0, iIndexOf), "UTF-8");
                                List<String> linkedList = map.get(strDecode);
                                if (linkedList == null) {
                                    linkedList = new LinkedList<>();
                                }
                                linkedList.add(URLDecoder.decode(str.substring(iIndexOf + 1), "UTF-8"));
                                map.put(strDecode, linkedList);
                            } else {
                                String strDecode2 = URLDecoder.decode(str, "UTF-8");
                                List<String> linkedList2 = map.get(strDecode2);
                                if (linkedList2 == null) {
                                    linkedList2 = new LinkedList<>();
                                }
                                linkedList2.add("");
                                map.put(strDecode2, linkedList2);
                            }
                        }
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.fr.co.enc2.RequestEncryptUtils", "parseQueries", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    throw new IOException("parseUrl url is null !!!");
                }
            }
            return;
        }
        throw new IOException("parseUrl url is null !!!");
    }

    public static String tryEncryptRequest(String str, List<Pair<String, String>> list) {
        if (TextUtils.isEmpty(str) || sEncryptConfig == null || sDebug) {
            return str;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            Uri uri = Uri.parse(str);
            parseQueries(uri, linkedHashMap);
            LinkedList linkedList = new LinkedList();
            tryAddQuery(linkedHashMap, linkedList, "device_id");
            tryAddQuery(linkedHashMap, linkedList, "device_type");
            tryAddQuery(linkedHashMap, linkedList, "device_brand");
            tryAddQuery(linkedHashMap, linkedList, UserBox.TYPE);
            tryAddQuery(linkedHashMap, linkedList, "openudid");
            String str2 = format(linkedList, false, "UTF-8");
            if (TextUtils.isEmpty(str2)) {
                return str;
            }
            byte[] bytes = str2.getBytes();
            byte[] bArrLIZ = EncryptorUtil.LIZ(bytes, bytes.length);
            if (bArrLIZ == null) {
                return str;
            }
            String strEncodeToString = Base64.encodeToString(bArrLIZ, 2);
            LinkedList linkedList2 = new LinkedList();
            if (sEncryptConfig.isSsQueriesOpen()) {
                LinkedList linkedList3 = new LinkedList();
                linkedList3.add(strEncodeToString);
                linkedList2.add(new Pair("ss_queries", linkedList3));
            }
            if (sEncryptConfig.isSsQueriesHeaderOpen() && list != null) {
                list.add(new Pair<>("X-SS-QUERIES", encode(strEncodeToString, "UTF-8")));
            }
            if (!linkedHashMap.isEmpty()) {
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    if (entry != null) {
                        linkedList2.add(new Pair(entry.getKey(), entry.getValue()));
                    }
                }
            }
            return createUri(uri.getScheme(), uri.getHost(), uri.getPort(), uri.getPath(), format(linkedList2, true, "UTF-8"), uri.getFragment()).toString();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.fr.co.enc2.RequestEncryptUtils", "tryEncryptRequest", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return str;
        }
    }

    public static boolean tryAddQuery(Map<String, List<String>> map, List<Pair<String, List<String>>> list, String str) {
        if (TextUtils.isEmpty(str) || list == null || !map.containsKey(str)) {
            return false;
        }
        list.add(new Pair<>(str, map.get(str)));
        if (!sEncryptConfig.isSsQueriesPlaintextOpen()) {
            map.remove(str);
            return true;
        }
        return true;
    }

    public static String format(List<Pair<String, List<String>>> list, boolean z, String str) {
        StringBuilder sb = new StringBuilder();
        for (Pair<String, List<String>> pair : list) {
            Object obj = pair.first;
            String strEncode = (String) obj;
            if (z) {
                strEncode = encode((String) obj, str);
            }
            List<String> list2 = (List) pair.second;
            if (list2 != null && list2.size() > 0) {
                for (String strEncode2 : list2) {
                    if (z) {
                        if (strEncode2 != null) {
                            strEncode2 = encode(strEncode2, str);
                        } else {
                            strEncode2 = "";
                        }
                    }
                    if (sb.length() > 0) {
                        sb.append("&");
                    }
                    sb.append(strEncode);
                    sb.append("=");
                    sb.append(strEncode2);
                }
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.net.Uri createUri(java.lang.String r2, java.lang.String r3, int r4, java.lang.String r5, java.lang.String r6, java.lang.String r7) {
        /*
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            if (r3 == 0) goto L1e
            if (r2 == 0) goto L11
            r1.append(r2)
            java.lang.String r0 = "://"
            r1.append(r0)
        L11:
            r1.append(r3)
            if (r4 <= 0) goto L1e
            r0 = 58
            r1.append(r0)
            r1.append(r4)
        L1e:
            if (r5 == 0) goto L28
            java.lang.String r0 = "/"
            boolean r0 = r5.startsWith(r0)
            if (r0 != 0) goto L2f
        L28:
            r0 = 47
            r1.append(r0)
            if (r5 == 0) goto L32
        L2f:
            r1.append(r5)
        L32:
            if (r6 == 0) goto L3c
            r0 = 63
            r1.append(r0)
            r1.append(r6)
        L3c:
            if (r7 == 0) goto L46
            r0 = 35
            r1.append(r0)
            r1.append(r7)
        L46:
            java.lang.String r0 = r1.toString()
            android.net.Uri r0 = android.net.Uri.parse(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.frameworks.core.encrypt.RequestEncryptUtils.createUri(java.lang.String, java.lang.String, int, java.lang.String, java.lang.String, java.lang.String):android.net.Uri");
    }
}
