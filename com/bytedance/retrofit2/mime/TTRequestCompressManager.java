package com.bytedance.retrofit2.mime;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class TTRequestCompressManager {
    public static AddZstdCompressCallback sAddZstdCompressCallback = null;
    public static int sBrotliCompressQuality = 4;
    public static volatile CompressDataCallback sCallback = null;
    public static volatile boolean sCompressOptEnabled = false;
    public static int sMaxBodyCompressSize = 1048576;
    public static int sMinBodyCompressSize = 100;
    public static volatile boolean sRequestCompressEnabled = false;
    public static int sZstdCompressLevel = 6;
    public static CompressType sCompressType = CompressType.NONE;
    public static CopyOnWriteArraySet<String> sEqualPathArraySet = new CopyOnWriteArraySet<>();
    public static CopyOnWriteArraySet<String> sPrefixPathArraySet = new CopyOnWriteArraySet<>();
    public static CopyOnWriteArraySet<Pattern> sRegexPathArraySet = new CopyOnWriteArraySet<>();
    public static CopyOnWriteArraySet<String> sZstdEqualPathArraySet = new CopyOnWriteArraySet<>();
    public static CopyOnWriteArraySet<String> sZstdPrefixPathArraySet = new CopyOnWriteArraySet<>();
    public static CopyOnWriteArraySet<Pattern> sZstdRegexPathArraySet = new CopyOnWriteArraySet<>();
    public static CopyOnWriteArraySet<String> sHostGroupArraySet = new CopyOnWriteArraySet<>();
    public static CopyOnWriteArraySet<String> sBlockEqualPathArraySet = new CopyOnWriteArraySet<>();
    public static CopyOnWriteArraySet<Pattern> sBlockPatternPathArraySet = new CopyOnWriteArraySet<>();
    public static volatile Boolean sGlobalCompressDisabled = Boolean.FALSE;
    public static final char[] HEX_ARRAY = "0123456789ABCDEF".toCharArray();

    /* loaded from: classes36.dex */
    public interface AddZstdCompressCallback {
        byte[] compress(byte[] bArr, int i);

        byte[] decompress(byte[] bArr, int i);
    }

    public interface CompressDataCallback {
        byte[] compressData(byte[] bArr, int i, int i2, int i3);

        byte[] decompressData(byte[] bArr, int i, int i2);
    }

    public enum CompressType {
        NONE(0),
        GZIP(1),
        BROTLI(2),
        ZSTD(3);

        public final int mType;

        public int getType() {
            return this.mType;
        }

        CompressType(int i) {
            this.mType = i;
        }
    }

    public enum DisableCompress {
        NONE(0),
        GLOBAL_DISABLE(1),
        TNC_DISABLE(2),
        URL_MISMATCH(3),
        BODY_SIZE_MISMATCH(4),
        BODY_SIZE_OVERFLOW(5),
        ZSTD_PREFIX_MISMATCH(6),
        GZIP_PREFIX_MISMATCH(7),
        BODY_ENCRYPTED(8),
        REMOVE_ENCODING(9),
        DATA_NULL(10),
        NON_POST_METHOD(11),
        BODY_ENCODED(12);

        public final int reason;

        public int getReason() {
            return this.reason;
        }

        DisableCompress(int i) {
            this.reason = i;
        }
    }

    public static boolean isBodyOptEnabled() {
        return sCompressOptEnabled;
    }

    public static void setGlobalForbidenCompress() {
        sGlobalCompressDisabled = Boolean.TRUE;
    }

    public static void resetCompressConfig() {
        sRequestCompressEnabled = false;
        sMaxBodyCompressSize = 1048576;
        sMinBodyCompressSize = 100;
        sCompressType = CompressType.NONE;
        sEqualPathArraySet.clear();
        sPrefixPathArraySet.clear();
        sRegexPathArraySet.clear();
        sZstdEqualPathArraySet.clear();
        sZstdPrefixPathArraySet.clear();
        sZstdRegexPathArraySet.clear();
        sHostGroupArraySet.clear();
        sBlockEqualPathArraySet.clear();
        sBlockPatternPathArraySet.clear();
    }

    public static void setAddZstdCompressCallback(AddZstdCompressCallback addZstdCompressCallback) {
        sAddZstdCompressCallback = addZstdCompressCallback;
    }

    public static void setCompressDataCallback(CompressDataCallback compressDataCallback) {
        sCallback = compressDataCallback;
    }

    public static class CompressData {
        public String contentEncoding;
        public byte[] data;
        public int failedCode;
        public String failedPrefixData;
        public CompressType type;

        public CompressData(int i) {
            this.failedCode = i;
        }
    }

    public static boolean isEmptySet(Set<?> set) {
        if (set != null && !set.isEmpty()) {
            return false;
        }
        return true;
    }

    public static void covertIntToCompressType(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    sCompressType = CompressType.NONE;
                    return;
                } else {
                    sCompressType = CompressType.ZSTD;
                    return;
                }
            }
            sCompressType = CompressType.BROTLI;
            return;
        }
        sCompressType = CompressType.GZIP;
    }

    public static String byteArrayToHexString(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i = 0; i < bArr.length; i++) {
            int i2 = bArr[i] & 255;
            int i3 = i * 2;
            char[] cArr2 = HEX_ARRAY;
            cArr[i3] = cArr2[i2 >>> 4];
            cArr[i3 + 1] = cArr2[i2 & 15];
        }
        return new String(cArr);
    }

    public static boolean isHostMatch(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Iterator<String> it = sHostGroupArraySet.iterator();
        while (it.hasNext()) {
            if (matchPattern(str, it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0048 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static byte[] gzipDecompress(byte[] r10) throws java.lang.Throwable {
        /*
            java.lang.String r7 = "1"
            java.lang.String r6 = "java/io/IOException"
            java.lang.String r5 = "gzipDecompress"
            java.lang.String r4 = "c.b.ret.mim.TTRequestCompressManager"
            java.io.ByteArrayOutputStream r9 = new java.io.ByteArrayOutputStream
            r9.<init>()
            r8 = 0
            java.util.zip.GZIPInputStream r3 = new java.util.zip.GZIPInputStream     // Catch: java.io.IOException -> L3c java.lang.Throwable -> L45
            java.io.ByteArrayInputStream r0 = new java.io.ByteArrayInputStream     // Catch: java.io.IOException -> L3c java.lang.Throwable -> L45
            r0.<init>(r10)     // Catch: java.io.IOException -> L3c java.lang.Throwable -> L45
            r3.<init>(r0)     // Catch: java.io.IOException -> L3c java.lang.Throwable -> L45
            r0 = 4096(0x1000, float:5.74E-42)
            byte[] r2 = new byte[r0]     // Catch: java.io.IOException -> L3a java.lang.Throwable -> L42
        L1c:
            int r1 = r3.read(r2)     // Catch: java.io.IOException -> L3a java.lang.Throwable -> L42
            if (r1 < 0) goto L27
            r0 = 0
            r9.write(r2, r0, r1)     // Catch: java.io.IOException -> L3a java.lang.Throwable -> L42
            goto L1c
        L27:
            r3.close()     // Catch: java.io.IOException -> L2e
            r9.close()     // Catch: java.io.IOException -> L2e
            goto L35
        L2e:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L35:
            byte[] r0 = r9.toByteArray()
            return r0
        L3a:
            r0 = move-exception
            goto L3e
        L3c:
            r0 = move-exception
            r3 = r8
        L3e:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L42
            goto L57
        L42:
            r1 = move-exception
            r8 = r3
            goto L46
        L45:
            r1 = move-exception
        L46:
            if (r8 == 0) goto L4b
            r8.close()     // Catch: java.io.IOException -> L4f
        L4b:
            r9.close()     // Catch: java.io.IOException -> L4f
            throw r1
        L4f:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            throw r1
        L57:
            if (r3 == 0) goto L5c
            r3.close()     // Catch: java.io.IOException -> L60
        L5c:
            r9.close()     // Catch: java.io.IOException -> L60
            return r8
        L60:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.retrofit2.mime.TTRequestCompressManager.gzipDecompress(byte[]):byte[]");
    }

    public static void onServerConfigChanged(JSONObject jSONObject) {
        boolean z;
        if (jSONObject == null) {
            return;
        }
        resetCompressConfig();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("tt_compress");
        if (jSONObjectOptJSONObject == null) {
            return;
        }
        boolean z2 = false;
        if (jSONObjectOptJSONObject.optInt("enabled", 0) > 0) {
            z = true;
        } else {
            z = false;
        }
        sRequestCompressEnabled = z;
        if (jSONObjectOptJSONObject.optInt("opt_enabled", 0) > 0) {
            z2 = true;
        }
        sCompressOptEnabled = z2;
        sMaxBodyCompressSize = jSONObjectOptJSONObject.optInt("max_body_size", 1048576);
        sMinBodyCompressSize = jSONObjectOptJSONObject.optInt("min_body_size", 100);
        int iOptInt = jSONObjectOptJSONObject.optInt("br_level", 4);
        if (iOptInt >= 0 && iOptInt <= 11) {
            sBrotliCompressQuality = iOptInt;
        }
        int iOptInt2 = jSONObjectOptJSONObject.optInt("zstd_level", 6);
        if (iOptInt2 >= 1 && iOptInt2 <= 22) {
            sZstdCompressLevel = iOptInt2;
        }
        covertIntToCompressType(jSONObjectOptJSONObject.optInt("type", CompressType.GZIP.getType()));
        parseArraySetStringConfig(jSONObjectOptJSONObject.optJSONArray("equal_path"), sEqualPathArraySet);
        parseArraySetStringConfig(jSONObjectOptJSONObject.optJSONArray("prefix_path"), sPrefixPathArraySet);
        parseArraySetPatternConfig(jSONObjectOptJSONObject.optJSONArray("regex_path"), sRegexPathArraySet);
        parseArraySetStringConfig(jSONObjectOptJSONObject.optJSONArray("zstd_equal_path"), sZstdEqualPathArraySet);
        parseArraySetStringConfig(jSONObjectOptJSONObject.optJSONArray("zstd_prefix_path"), sZstdPrefixPathArraySet);
        parseArraySetPatternConfig(jSONObjectOptJSONObject.optJSONArray("zstd_regex_path"), sZstdRegexPathArraySet);
        parseArraySetStringConfig(jSONObjectOptJSONObject.optJSONArray("host_group"), sHostGroupArraySet);
        parseArraySetStringConfig(jSONObjectOptJSONObject.optJSONArray("block_path_equal_list"), sBlockEqualPathArraySet);
        parseArraySetPatternConfig(jSONObjectOptJSONObject.optJSONArray("block_path_regex_list"), sBlockPatternPathArraySet);
        Logger.debug();
    }

    public static byte[] zstdCompress(byte[] bArr, int i) {
        AddZstdCompressCallback addZstdCompressCallback = sAddZstdCompressCallback;
        if (addZstdCompressCallback != null) {
            return addZstdCompressCallback.compress(bArr, i);
        }
        return null;
    }

    public static byte[] zstdDecompress(byte[] bArr, int i) {
        AddZstdCompressCallback addZstdCompressCallback = sAddZstdCompressCallback;
        if (addZstdCompressCallback != null) {
            return addZstdCompressCallback.decompress(bArr, i);
        }
        return null;
    }

    public static byte[] brotliDecompress(byte[] bArr, int i) {
        if (bArr == null || sCallback == null) {
            return null;
        }
        return sCallback.decompressData(bArr, i, CompressType.BROTLI.getType());
    }

    public static void parseArraySetPatternConfig(JSONArray jSONArray, CopyOnWriteArraySet<Pattern> copyOnWriteArraySet) {
        if (jSONArray != null && copyOnWriteArraySet != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    String string = JSONArrayProtectorUtils.getString(jSONArray, i);
                    if (!TextUtils.isEmpty(string)) {
                        try {
                            copyOnWriteArraySet.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(string, 2));
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ret.mim.TTRequestCompressManager", "parseArraySetPatternConfig", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ret.mim.TTRequestCompressManager", "parseArraySetPatternConfig", "org/json/JSONException", ProfileManager.VERSION);
                    return;
                }
            }
        }
    }

    public static void parseArraySetStringConfig(JSONArray jSONArray, CopyOnWriteArraySet<String> copyOnWriteArraySet) {
        if (jSONArray != null && copyOnWriteArraySet != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    String string = JSONArrayProtectorUtils.getString(jSONArray, i);
                    if (!TextUtils.isEmpty(string)) {
                        copyOnWriteArraySet.add(string);
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ret.mim.TTRequestCompressManager", "parseArraySetStringConfig", "org/json/JSONException", ProfileManager.VERSION);
                    return;
                }
            }
        }
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0035: MOVE (r4 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]) (LINE:33882165), block:B:19:0x0035 */
    /* JADX WARN: Removed duplicated region for block: B:36:0x003a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static byte[] gzipCompress(byte[] r9, int r10) throws java.lang.Throwable {
        /*
            java.lang.String r8 = "1"
            java.lang.String r7 = "java/io/IOException"
            java.lang.String r6 = "gzipCompress"
            java.lang.String r5 = "c.b.ret.mim.TTRequestCompressManager"
            r4 = 0
            if (r9 != 0) goto Lc
            return r4
        Lc:
            java.io.ByteArrayOutputStream r3 = new java.io.ByteArrayOutputStream
            r3.<init>()
            java.util.zip.GZIPOutputStream r2 = new java.util.zip.GZIPOutputStream     // Catch: java.io.IOException -> L2e java.lang.Throwable -> L37
            r2.<init>(r3)     // Catch: java.io.IOException -> L2e java.lang.Throwable -> L37
            r2.write(r9)     // Catch: java.io.IOException -> L2c java.lang.Throwable -> L34
            r2.close()     // Catch: java.io.IOException -> L20
            r3.close()     // Catch: java.io.IOException -> L20
            goto L27
        L20:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r6, r7, r8)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L27:
            byte[] r0 = r3.toByteArray()
            return r0
        L2c:
            r0 = move-exception
            goto L30
        L2e:
            r0 = move-exception
            r2 = r4
        L30:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L34
            goto L49
        L34:
            r1 = move-exception
            r4 = r2
            goto L38
        L37:
            r1 = move-exception
        L38:
            if (r4 == 0) goto L3d
            r4.close()     // Catch: java.io.IOException -> L41
        L3d:
            r3.close()     // Catch: java.io.IOException -> L41
            throw r1
        L41:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r6, r7, r8)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            throw r1
        L49:
            if (r2 == 0) goto L4e
            r2.close()     // Catch: java.io.IOException -> L52
        L4e:
            r3.close()     // Catch: java.io.IOException -> L52
            return r4
        L52:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r6, r7, r8)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.retrofit2.mime.TTRequestCompressManager.gzipCompress(byte[], int):byte[]");
    }

    public static boolean matchPattern(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        int length = str.length();
        int length2 = str2.length();
        int i = 0;
        int i2 = 0;
        int i3 = -1;
        int i4 = -1;
        while (i < length) {
            if (i2 < length2 && (str2.charAt(i2) == '?' || str2.charAt(i2) == str.charAt(i))) {
                i++;
                i2++;
            } else if (i2 < length2 && str2.charAt(i2) == '*') {
                i4 = i;
                i3 = i2;
                i2++;
            } else {
                if (i3 == -1) {
                    return false;
                }
                i2 = i3 + 1;
                i4++;
                i = i4;
            }
        }
        while (i2 < length2) {
            if (str2.charAt(i2) != '*') {
                return false;
            }
            i2++;
        }
        return true;
    }

    public static CompressType getCompressType(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            if (!isEmptySet(sZstdEqualPathArraySet) && sZstdEqualPathArraySet.contains(str2)) {
                return CompressType.ZSTD;
            }
            if (!isEmptySet(sZstdPrefixPathArraySet)) {
                Iterator<String> it = sZstdPrefixPathArraySet.iterator();
                while (it.hasNext()) {
                    if (str2.startsWith(it.next())) {
                        return CompressType.ZSTD;
                    }
                }
            }
            if (!isEmptySet(sZstdRegexPathArraySet)) {
                Iterator<Pattern> it2 = sZstdRegexPathArraySet.iterator();
                while (it2.hasNext()) {
                    Pattern next = it2.next();
                    if (next != null) {
                        try {
                            if (next.matcher(str2).matches()) {
                                return CompressType.ZSTD;
                            }
                            continue;
                        } catch (IllegalArgumentException e) {
                            CatcherTrace.reportThrowable(e, "c.b.ret.mim.TTRequestCompressManager", "getCompressType", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                        }
                    }
                }
            }
            if (!isEmptySet(sEqualPathArraySet) && sEqualPathArraySet.contains(str2)) {
                return sCompressType;
            }
            if (!isEmptySet(sPrefixPathArraySet)) {
                Iterator<String> it3 = sPrefixPathArraySet.iterator();
                while (it3.hasNext()) {
                    if (str2.startsWith(it3.next())) {
                        return sCompressType;
                    }
                }
            }
            if (!isEmptySet(sRegexPathArraySet)) {
                Iterator<Pattern> it4 = sRegexPathArraySet.iterator();
                while (it4.hasNext()) {
                    Pattern next2 = it4.next();
                    if (next2 != null) {
                        try {
                            if (next2.matcher(str2).matches()) {
                                return sCompressType;
                            }
                            continue;
                        } catch (IllegalArgumentException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.ret.mim.TTRequestCompressManager", "getCompressType", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                        }
                    }
                }
            }
            if (!isEmptySet(sHostGroupArraySet) && isHostMatch(str)) {
                if (!isEmptySet(sBlockEqualPathArraySet) && sBlockEqualPathArraySet.contains(str2)) {
                    return CompressType.NONE;
                }
                if (!isEmptySet(sBlockPatternPathArraySet)) {
                    Iterator<Pattern> it5 = sBlockPatternPathArraySet.iterator();
                    while (it5.hasNext()) {
                        Pattern next3 = it5.next();
                        if (next3 != null) {
                            try {
                                if (next3.matcher(str2).matches()) {
                                    return CompressType.NONE;
                                }
                                continue;
                            } catch (IllegalArgumentException e3) {
                                CatcherTrace.reportThrowable(e3, "c.b.ret.mim.TTRequestCompressManager", "getCompressType", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                            }
                        }
                    }
                }
                return sCompressType;
            }
            return CompressType.NONE;
        }
        return CompressType.NONE;
    }

    public static byte[] brotliCompress(byte[] bArr, int i, int i2) {
        if (bArr == null || sCallback == null) {
            return null;
        }
        return sCallback.compressData(bArr, i, i2, CompressType.BROTLI.getType());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static byte[] decompressDataByType(byte[] bArr, String str, int i) {
        if (bArr != null && !TextUtils.isEmpty(str)) {
            str.getClass();
            switch (str.hashCode()) {
                case 3152:
                    if (str.equals("br")) {
                        return brotliDecompress(bArr, bArr.length);
                    }
                    return bArr;
                case 3189082:
                    if (str.equals("gzip")) {
                        return gzipDecompress(bArr);
                    }
                    return bArr;
                case 3748713:
                    if (str.equals("zstd")) {
                        return zstdDecompress(bArr, i);
                    }
                    return bArr;
                default:
                    return bArr;
            }
        }
        return bArr;
    }

    public static boolean canUseCompressedBody(int i, byte[] bArr, CompressType compressType, CompressData compressData) {
        if (bArr == null || bArr.length <= 3) {
            return false;
        }
        if (!sCompressOptEnabled) {
            return true;
        }
        if (bArr.length >= i) {
            compressData.failedCode = DisableCompress.BODY_SIZE_OVERFLOW.getReason();
            return false;
        }
        if (compressType == CompressType.GZIP) {
            byte b = bArr[0];
            byte b2 = bArr[1];
            byte b3 = bArr[2];
            if (b == 31 && b2 == -117 && b3 == 8) {
                return true;
            }
            compressData.failedCode = DisableCompress.GZIP_PREFIX_MISMATCH.getReason();
            compressData.failedPrefixData = byteArrayToHexString(new byte[]{b, b2, b3});
            return false;
        }
        if (compressType != CompressType.ZSTD) {
            return true;
        }
        byte b4 = bArr[0];
        byte b5 = bArr[1];
        byte b6 = bArr[2];
        if (b4 == 40 && b5 == -75 && b6 == 47) {
            return true;
        }
        compressData.failedCode = DisableCompress.ZSTD_PREFIX_MISMATCH.getReason();
        compressData.failedPrefixData = byteArrayToHexString(new byte[]{b4, b5, b6});
        return false;
    }

    public static CompressData compressBody(byte[] bArr, int i, String str, String str2, boolean z) {
        CompressData compressData = new CompressData(0);
        if (sGlobalCompressDisabled.booleanValue()) {
            Logger.debug();
            compressData.failedCode = DisableCompress.GLOBAL_DISABLE.getReason();
            return compressData;
        }
        if (sRequestCompressEnabled) {
            CompressType compressType = sCompressType;
            CompressType compressType2 = CompressType.NONE;
            if (compressType != compressType2) {
                CompressType compressType3 = getCompressType(str, str2);
                if (!z && compressType3 == compressType2) {
                    Logger.debug();
                    compressData.failedCode = DisableCompress.URL_MISMATCH.getReason();
                    return compressData;
                }
                if (i <= sMaxBodyCompressSize && i >= sMinBodyCompressSize) {
                    if (compressType3 == CompressType.GZIP) {
                        byte[] bArrGzipCompress = gzipCompress(bArr, i);
                        if (!canUseCompressedBody(i, bArrGzipCompress, compressType3, compressData)) {
                            return compressData;
                        }
                        compressData.data = bArrGzipCompress;
                        compressData.type = compressType3;
                        compressData.contentEncoding = "gzip";
                        return compressData;
                    }
                    if (compressType3 == CompressType.BROTLI) {
                        byte[] bArrBrotliCompress = brotliCompress(bArr, i, sBrotliCompressQuality);
                        if (!canUseCompressedBody(i, bArrBrotliCompress, compressType3, compressData)) {
                            return compressData;
                        }
                        compressData.data = bArrBrotliCompress;
                        compressData.type = compressType3;
                        compressData.contentEncoding = "br";
                        return compressData;
                    }
                    if (compressType3 == CompressType.ZSTD) {
                        byte[] bArrZstdCompress = zstdCompress(bArr, sZstdCompressLevel);
                        if (!canUseCompressedBody(i, bArrZstdCompress, compressType3, compressData)) {
                            return compressData;
                        }
                        compressData.data = bArrZstdCompress;
                        compressData.type = compressType3;
                        compressData.contentEncoding = "zstd";
                        return compressData;
                    }
                    return null;
                }
                Logger.debug();
                compressData.failedCode = DisableCompress.BODY_SIZE_MISMATCH.getReason();
                return compressData;
            }
        }
        Logger.debug();
        compressData.failedCode = DisableCompress.TNC_DISABLE.getReason();
        return compressData;
    }
}
