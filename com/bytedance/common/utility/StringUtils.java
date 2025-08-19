package com.bytedance.common.utility;

import android.text.TextUtils;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.EnvExperiment;
import com.xiaomi.clientreport.data.Config;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.lang.Character;
import java.net.URLEncoder;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class StringUtils {
    public static boolean isEmpty(String str) {
        if (str != null && str.length() != 0) {
            return false;
        }
        return true;
    }

    public static String trimString(String str) {
        if (str != null && str.length() != 0) {
            return str.trim();
        }
        return str;
    }

    public static String clean(String str) {
        int iIndexOf = str.indexOf(34);
        int iLastIndexOf = str.lastIndexOf(34);
        if (iIndexOf >= 0 && iLastIndexOf > iIndexOf) {
            return str.substring(iIndexOf + 1, iLastIndexOf).trim();
        }
        return str;
    }

    public static String getShortDateTime(String str) {
        int iIndexOf = str.indexOf(45) + 1;
        int iLastIndexOf = str.lastIndexOf(58);
        if (iIndexOf > 0 && iLastIndexOf > 0) {
            return str.substring(iIndexOf, iLastIndexOf);
        }
        return str;
    }

    public static boolean isChinese(char c) {
        Character.UnicodeBlock unicodeBlockOf = Character.UnicodeBlock.of(c);
        if (unicodeBlockOf != Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS && unicodeBlockOf != Character.UnicodeBlock.CJK_COMPATIBILITY_IDEOGRAPHS && unicodeBlockOf != Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_A && unicodeBlockOf != Character.UnicodeBlock.GENERAL_PUNCTUATION && unicodeBlockOf != Character.UnicodeBlock.CJK_SYMBOLS_AND_PUNCTUATION && unicodeBlockOf != Character.UnicodeBlock.HALFWIDTH_AND_FULLWIDTH_FORMS) {
            return false;
        }
        return true;
    }

    public static String strEncode(String str) {
        if (!isEmpty(str)) {
            try {
                return URLEncoder.encode(str, "UTF-8");
            } catch (UnsupportedEncodingException e) {
                CatcherTrace.reportThrowable(e, "c.b.com.uti1.StringUtils", "str2enc", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
            }
        }
        return str;
    }

    public static String encryptWithXor(String str) throws UnsupportedEncodingException {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            byte[] bytes = str.getBytes("UTF-8");
            for (int i = 0; i < bytes.length; i++) {
                bytes[i] = (byte) (bytes[i] ^ 5);
            }
            return DigestUtils.toHexString(bytes, 0, bytes.length);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.uti1.StringUtils", "enc1wxo", "java/lang/Exception", ProfileManager.VERSION);
            return str;
        }
    }

    public static String handleAdClickTrackUrl(String str) {
        if (!isEmpty(str)) {
            try {
                str = str.replace("[ss_random]", String.valueOf(new Random().nextLong())).replace("[ss_timestamp]", String.valueOf(System.currentTimeMillis()));
                return str;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.com.uti1.StringUtils", "handleAdClickTrackUrl", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return str;
    }

    public static String removeBlank(String str) {
        if (isEmpty(str)) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) >= '0' && str.charAt(i) <= '9') {
                stringBuffer.append(str.charAt(i));
            }
        }
        return stringBuffer.toString();
    }

    public static String toDBC(String str) {
        char[] charArray = str.toCharArray();
        for (int i = 0; i < charArray.length; i++) {
            if (isChinese(charArray[i])) {
                char c = charArray[i];
                if (c == 12288) {
                    charArray[i] = ' ';
                } else if (c > 65280 && c < 65375) {
                    charArray[i] = (char) (c - 65248);
                }
            }
        }
        return new String(charArray);
    }

    public static String toSBC(String str) {
        char[] charArray = str.toCharArray();
        for (int i = 0; i < charArray.length; i++) {
            char c = charArray[i];
            if (c == ' ') {
                charArray[i] = 12288;
            } else if (c < 127 && c > ' ') {
                charArray[i] = (char) (c + 65248);
            }
        }
        return new String(charArray);
    }

    public static String bytesToHuman(long j) {
        long[] jArr = {EnvExperiment.COUNT_PENDING_MASK, 1073741824, Config.DEFAULT_MAX_FILE_LENGTH, 1024, 1};
        String[] strArr = {"TB", "GB", "MB", "KB", "B"};
        if (j < 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("0 ");
            sb.append(strArr[4]);
            return StringBuilderCache.release(sb);
        }
        int i = 0;
        do {
            long j2 = jArr[i];
            if (j >= j2) {
                return format(j, j2, strArr[i]);
            }
            i++;
        } while (i < 5);
        return null;
    }

    public static String compressWithGzip(String str) {
        ByteArrayOutputStream byteArrayOutputStream;
        GZIPOutputStream gZIPOutputStream;
        if (isEmpty(str)) {
            return null;
        }
        try {
            byteArrayOutputStream = new ByteArrayOutputStream(str.length());
            try {
                gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            } catch (Throwable th) {
                th = th;
                gZIPOutputStream = null;
            }
        } catch (Throwable th2) {
            th = th2;
            byteArrayOutputStream = null;
            gZIPOutputStream = null;
        }
        try {
            gZIPOutputStream.write(str.getBytes());
            gZIPOutputStream.close();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            String hexString = DigestUtils.toHexString(byteArray, 0, byteArray.length);
            try {
                gZIPOutputStream.close();
                byteArrayOutputStream.close();
                return hexString;
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.b.com.uti1.StringUtils", "com3wgz", "java/lang/Throwable", ProfileManager.VERSION);
                return hexString;
            }
        } catch (Throwable th4) {
            th = th4;
            try {
                CatcherTrace.reportThrowable(th, "c.b.com.uti1.StringUtils", "com3wgz", "java/lang/Throwable", ProfileManager.VERSION);
                if (gZIPOutputStream != null) {
                    try {
                        gZIPOutputStream.close();
                    } catch (Throwable th5) {
                        CatcherTrace.reportThrowable(th5, "c.b.com.uti1.StringUtils", "com3wgz", "java/lang/Throwable", ProfileManager.VERSION);
                        return null;
                    }
                }
                if (byteArrayOutputStream != null) {
                    byteArrayOutputStream.close();
                    return null;
                }
                return null;
            } catch (Throwable th6) {
                if (gZIPOutputStream != null) {
                    try {
                        gZIPOutputStream.close();
                    } catch (Throwable th7) {
                        CatcherTrace.reportThrowable(th7, "c.b.com.uti1.StringUtils", "com3wgz", "java/lang/Throwable", ProfileManager.VERSION);
                        throw th6;
                    }
                }
                if (byteArrayOutputStream != null) {
                    byteArrayOutputStream.close();
                    throw th6;
                }
                throw th6;
            }
        }
    }

    public static String mapToString(Map<String, String> map) throws JSONException {
        if (map == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            for (String str : map.keySet()) {
                String str2 = map.get(str);
                if (!isEmpty(str) && !isEmpty(str2)) {
                    jSONObject.put(str, str2);
                }
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.uti1.StringUtils", "matstr", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static HashMap<String, String> parseResponse(String str) {
        String[] strArrSplit = str.substring(str.indexOf(123) + 1, str.lastIndexOf(125)).split(Constants.ACCEPT_TIME_SEPARATOR_SP);
        for (int i = 0; i < strArrSplit.length; i++) {
            strArrSplit[i] = strArrSplit[i].trim();
        }
        HashMap<String, String> map = new HashMap<>();
        for (String str2 : strArrSplit) {
            String[] strArrSplit2 = str2.split(Constants.COLON_SEPARATOR, 2);
            map.put(clean(strArrSplit2[0]), clean(strArrSplit2[1]));
        }
        return map;
    }

    public static String decompressWithGzip(String str) {
        GZIPInputStream gZIPInputStream;
        ByteArrayInputStream byteArrayInputStream;
        BufferedReader bufferedReader;
        if (isEmpty(str)) {
            return null;
        }
        try {
            byteArrayInputStream = new ByteArrayInputStream(DigestUtils.hexStringToBytes(str));
            try {
                gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
                try {
                    bufferedReader = new BufferedReader(new InputStreamReader(gZIPInputStream, "UTF-8"));
                    try {
                        StringBuilder sb = new StringBuilder();
                        while (true) {
                            String line = bufferedReader.readLine();
                            if (line != null) {
                                sb.append(line);
                            } else {
                                String string = sb.toString();
                                try {
                                    bufferedReader.close();
                                    gZIPInputStream.close();
                                    byteArrayInputStream.close();
                                    return string;
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.com.uti1.StringUtils", "decompressWithGzip", "java/lang/Throwable", ProfileManager.VERSION);
                                    return string;
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            CatcherTrace.reportThrowable(th, "c.b.com.uti1.StringUtils", "decompressWithGzip", "java/lang/Throwable", ProfileManager.VERSION);
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (Throwable th3) {
                                    CatcherTrace.reportThrowable(th3, "c.b.com.uti1.StringUtils", "decompressWithGzip", "java/lang/Throwable", ProfileManager.VERSION);
                                    return null;
                                }
                            }
                            if (gZIPInputStream != null) {
                                gZIPInputStream.close();
                            }
                            if (byteArrayInputStream != null) {
                                byteArrayInputStream.close();
                                return null;
                            }
                            return null;
                        } catch (Throwable th4) {
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (Throwable th5) {
                                    CatcherTrace.reportThrowable(th5, "c.b.com.uti1.StringUtils", "decompressWithGzip", "java/lang/Throwable", ProfileManager.VERSION);
                                    throw th4;
                                }
                            }
                            if (gZIPInputStream != null) {
                                gZIPInputStream.close();
                            }
                            if (byteArrayInputStream != null) {
                                byteArrayInputStream.close();
                                throw th4;
                            }
                            throw th4;
                        }
                    }
                } catch (Throwable th6) {
                    th = th6;
                    bufferedReader = null;
                }
            } catch (Throwable th7) {
                th = th7;
                gZIPInputStream = null;
                bufferedReader = null;
            }
        } catch (Throwable th8) {
            th = th8;
            gZIPInputStream = null;
            byteArrayInputStream = null;
            bufferedReader = null;
        }
    }

    public static boolean equal(String str, String str2) {
        if (!isEmpty(str) || !isEmpty(str2)) {
            if (str != null && str.equals(str2)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static String ellipsize(String str, int i) {
        if (str == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= str.length()) {
                break;
            }
            char cCharAt = str.charAt(i2);
            if (cCharAt > 0 && cCharAt <= 255) {
                i3++;
            } else {
                i3 += 2;
            }
            if (i3 > i) {
                sb.append("...");
                break;
            }
            sb.append(cCharAt);
            i2++;
        }
        return sb.toString();
    }

    public static String decryptWithXor(String str, Boolean... boolArr) {
        byte[] bArrHexStringToBytes;
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            if (boolArr != null && boolArr.length > 0 && boolArr[0].booleanValue()) {
                bArrHexStringToBytes = Base64.decode(str, 0);
            } else {
                bArrHexStringToBytes = DigestUtils.hexStringToBytes(str);
            }
            for (int i = 0; i < bArrHexStringToBytes.length; i++) {
                bArrHexStringToBytes[i] = (byte) (bArrHexStringToBytes[i] ^ 5);
            }
            return new String(bArrHexStringToBytes, 0, bArrHexStringToBytes.length, "UTF-8");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.uti1.StringUtils", "decryptWithXor", "java/lang/Exception", ProfileManager.VERSION);
            return str;
        }
    }

    public static Map<String, String> stringToMap(String str, Map<String, String> map) {
        if (!isEmpty(str) && map != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    String string = JSONObjectProtectorUtils.getString(jSONObject, next);
                    if (!isEmpty(next) && !isEmpty(string)) {
                        map.put(next, string);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.com.uti1.StringUtils", "strtma", "java/lang/Exception", ProfileManager.VERSION);
            }
            return map;
        }
        return null;
    }

    public static String format(long j, long j2, String str) {
        double d = j;
        if (j2 > 1) {
            d /= j2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(new DecimalFormat("#.##").format(d));
        sb.append(" ");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static void escapeEcmaScript(StringBuilder sb, String str, boolean z) {
        if (z) {
            sb.append("\"");
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '\f') {
                if (cCharAt != '\r') {
                    if (cCharAt != '\"' && cCharAt != '\\') {
                        if (cCharAt != 8232 && cCharAt != 8233) {
                            switch (cCharAt) {
                                case '\b':
                                    sb.append("\\b");
                                    break;
                                case '\t':
                                    sb.append("\\t");
                                    break;
                                case '\n':
                                    sb.append("\\n");
                                    break;
                                default:
                                    if (cCharAt <= 31) {
                                        sb.append(String.format("\\u%04x", Integer.valueOf(cCharAt)));
                                        break;
                                    } else {
                                        sb.append(cCharAt);
                                        break;
                                    }
                            }
                        } else {
                            sb.append(String.format("\\u%04x", Integer.valueOf(cCharAt)));
                        }
                    } else {
                        sb.append('\\');
                        sb.append(cCharAt);
                    }
                } else {
                    sb.append("\\r");
                }
            } else {
                sb.append("\\f");
            }
        }
        if (z) {
            sb.append("\"");
        }
    }
}
