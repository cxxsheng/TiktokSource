package com.bytedance.frameworks.baselib.network.http.parser;

import X.InterfaceC1291950jcE;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.frameworks.baselib.network.http.NetworkParams;
import com.bytedance.frameworks.baselib.network.http.RequestHandler;
import com.bytedance.frameworks.baselib.network.http.util.DownloadFileTooLargeException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.RetrofitMetrics;
import com.bytedance.retrofit2.mime.MimeUtil;
import com.ss.android.ugc.aweme.lancet.network.StreamParserLancet;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.GZIPInputStream;
import okio.Buffer;
import okio.BufferedSource;
import okio.Okio;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class StreamParser {
    public static final String TAG = "StreamParser";
    public static volatile int sReadBodyBuffInitSize = 0;
    public static volatile int sReadBodyBuffFirstIncreaseSize = 0;
    public static final Map<String, Integer> sSpecificReadBodyBuffInitSize = new ConcurrentHashMap();

    public static int com_bytedance_frameworks_baselib_network_http_parser_StreamParser__getMaxLength$___twin___(int i) {
        if (i <= 0) {
            return 5242880;
        }
        if (i < 1048576) {
            return 1048576;
        }
        return i;
    }

    public static int getMaxLength(int i) {
        return com_bytedance_frameworks_baselib_network_http_parser_StreamParser_com_ss_android_ugc_aweme_lancet_network_StreamParserLancet_getMaxLength(i);
    }

    public static boolean isBuffSizeValid(int i) {
        return i >= 4096 && i <= 5242880;
    }

    public static void safeClose(Closeable closeable) throws IOException {
        safeClose(closeable, null);
    }

    public static int com_bytedance_frameworks_baselib_network_http_parser_StreamParser_com_ss_android_ugc_aweme_lancet_network_StreamParserLancet_getMaxLength(int i) {
        int i2;
        if (i <= 0 && (i2 = StreamParserLancet.DEF_MAX_SIZE) > 0) {
            return i2;
        }
        return com_bytedance_frameworks_baselib_network_http_parser_StreamParser__getMaxLength$___twin___(i);
    }

    public static void onSaveConfigToSP(SharedPreferences.Editor editor) {
        editor.putInt("read_response_buff_init_size", sReadBodyBuffInitSize);
        editor.putInt("read_response_buff_increase_size", sReadBodyBuffFirstIncreaseSize);
    }

    public static void onConfigUpdate(SharedPreferences sharedPreferences) {
        sReadBodyBuffInitSize = sharedPreferences.getInt("read_response_buff_init_size", 0);
        sReadBodyBuffFirstIncreaseSize = sharedPreferences.getInt("read_response_buff_increase_size", 0);
    }

    public static boolean testIsSSBinary(String str) {
        int iIndexOf;
        if (str == null || (iIndexOf = str.indexOf("application/octet-stream")) < 0 || str.indexOf("ssmix=", iIndexOf + 24) <= 0) {
            return false;
        }
        return true;
    }

    public static void onServerConfigUpdate(JSONObject jSONObject) {
        sReadBodyBuffInitSize = jSONObject.optInt("read_response_buff_init_size", 0);
        sReadBodyBuffFirstIncreaseSize = jSONObject.optInt("read_response_buff_increase_size", 0);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("specific_init_size");
        if (jSONObjectOptJSONObject != null) {
            sSpecificReadBodyBuffInitSize.clear();
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                int iOptInt = jSONObjectOptJSONObject.optInt(next);
                if (iOptInt >= 4096) {
                    sSpecificReadBodyBuffInitSize.put(next, Integer.valueOf(iOptInt));
                }
            }
            Logger.debug();
        }
    }

    public static String bytesToString(byte[] bArr, String str) {
        if (bArr == null) {
            return null;
        }
        String str2 = "UTF-8";
        String charset = MimeUtil.parseCharset(str, "UTF-8");
        if (charset != null) {
            str2 = charset;
        }
        return new String(bArr, str2);
    }

    public static void safeClose(Closeable closeable, String str) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.par.StreamParser", "safclo", "java/lang/Exception", ProfileManager.VERSION);
                Logger.debug();
            }
        }
    }

    public static String bytesToString(byte[] bArr, Map<String, String> map) {
        if (bArr == null) {
            return null;
        }
        String str = map.get("Content-Type");
        if (TextUtils.isEmpty(str)) {
            str = map.get("Content-Type".toLowerCase());
        }
        return bytesToString(bArr, str);
    }

    public static void decodeSSBinary(byte[] bArr, int i) {
        if (bArr != null && i > 0) {
            byte[] bArr2 = {-99, -114, Byte.MAX_VALUE, 90};
            int i2 = 0;
            do {
                bArr[i2] = (byte) (bArr[i2] ^ bArr2[i2 % 4]);
                i2++;
            } while (i2 < i);
        }
    }

    public static byte[] readResponseWithZeroCopy(InputStream inputStream, RetrofitMetrics retrofitMetrics) throws IOException {
        if (inputStream == null) {
            return null;
        }
        try {
            inputStream.read(new byte[0]);
            int iAvailable = inputStream.available();
            Logger.debug();
            byte[] bArr = new byte[iAvailable];
            inputStream.read(bArr);
            if (retrofitMetrics != null) {
                retrofitMetrics.responseReadType = 2;
                retrofitMetrics.extra.put("streamReadByteCount", Long.valueOf(iAvailable));
            }
            return bArr;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.par.StreamParser", "readResponseWithZeroCopy", "java/io/IOException", ProfileManager.VERSION);
            throw e;
        }
    }

    public static byte[] readResponseWithOkio(int i, InputStream inputStream, RetrofitMetrics retrofitMetrics) throws Exception {
        Buffer buffer = new Buffer();
        try {
            BufferedSource bufferedSourceBuffer = Okio.buffer(Okio.source(inputStream));
            while (!bufferedSourceBuffer.exhausted()) {
                try {
                    long j = i;
                    if (bufferedSourceBuffer.read(buffer, j - buffer.size()) == -1 || buffer.size() > j) {
                        throw new DownloadFileTooLargeException(i, buffer.size());
                    }
                } finally {
                }
            }
            if (retrofitMetrics != null) {
                retrofitMetrics.responseReadType = 1;
                retrofitMetrics.extra.put("streamReadByteCount", Long.valueOf(buffer.size()));
            }
            byte[] byteArray = buffer.readByteArray();
            bufferedSourceBuffer.close();
            return byteArray;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.par.StreamParser", "readResponseWithOkio", "java/lang/Exception", ProfileManager.VERSION);
            throw e;
        }
    }

    public static InputStream processInputStream(InputStream inputStream, Map<String, List<String>> map, boolean z, RetrofitMetrics retrofitMetrics) {
        if (z) {
            return new GZIPInputStream(inputStream);
        }
        InterfaceC1291950jcE streamProcessor = NetworkParams.getStreamProcessor();
        if (streamProcessor == null) {
            return inputStream;
        }
        if (retrofitMetrics != null) {
            retrofitMetrics.inputStreamProcessStart();
        }
        InputStream inputStreamLIZ = streamProcessor.LIZ(inputStream, map, retrofitMetrics);
        if (retrofitMetrics != null) {
            retrofitMetrics.inputStreamProcessEnd();
        }
        return inputStreamLIZ;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0048, code lost:
    
        r2 = r8.LIZIZ;
        r1 = new byte[r2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004c, code lost:
    
        if (r2 <= 0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x004e, code lost:
    
        java.lang.System.arraycopy(r8.LIZ, 0, r1, 0, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0056, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static byte[] stream2ByteArray(int r10, java.io.InputStream r11, long r12, com.bytedance.frameworks.baselib.network.http.RequestHandler r14) throws java.io.IOException {
        /*
            java.lang.String r5 = "1"
            java.lang.String r4 = "stream2ByteArray"
            java.lang.String r3 = "c.b.fr.bas.n.ht.par.StreamParser"
            r9 = 0
            if (r11 != 0) goto La
            return r9
        La:
            r1 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r0 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r0 <= 0) goto L15
            safeClose(r11)
            return r9
        L15:
            r1 = 0
            int r0 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r0 >= 0) goto L1e
            r12 = 4096(0x1000, double:2.0237E-320)
            goto L29
        L1e:
            if (r10 <= 0) goto L29
            long r0 = (long) r10
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r2 <= 0) goto L29
            safeClose(r11)
            return r9
        L29:
            X.0HKZ r8 = new X.0HKZ     // Catch: java.lang.Exception -> L57 java.lang.Throwable -> L6a
            int r0 = (int) r12     // Catch: java.lang.Exception -> L57 java.lang.Throwable -> L6a
            r8.<init>(r0)     // Catch: java.lang.Exception -> L57 java.lang.Throwable -> L6a
            r0 = 4096(0x1000, float:5.74E-42)
            byte[] r7 = new byte[r0]     // Catch: java.lang.Exception -> L57 java.lang.Throwable -> L6a
            r6 = 0
            r2 = 0
        L35:
            int r1 = r11.read(r7)     // Catch: java.lang.Exception -> L57 java.lang.Throwable -> L6a
            r0 = -1
            if (r1 == r0) goto L48
            r8.LIZ(r7, r1)     // Catch: java.lang.Exception -> L57 java.lang.Throwable -> L6a
            int r2 = r2 + r1
            if (r10 <= 0) goto L35
            if (r2 <= r10) goto L35
            safeClose(r11)
            return r9
        L48:
            int r2 = r8.LIZIZ     // Catch: java.lang.Exception -> L57 java.lang.Throwable -> L6a
            byte[] r1 = new byte[r2]     // Catch: java.lang.Exception -> L57 java.lang.Throwable -> L6a
            if (r2 <= 0) goto L53
            byte[] r0 = r8.LIZ     // Catch: java.lang.Exception -> L57 java.lang.Throwable -> L6a
            java.lang.System.arraycopy(r0, r6, r1, r6, r2)     // Catch: java.lang.Exception -> L57 java.lang.Throwable -> L6a
        L53:
            safeClose(r11)
            return r1
        L57:
            r2 = move-exception
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r3, r4, r0, r5)     // Catch: java.lang.Throwable -> L6a
            if (r14 == 0) goto L69
            r14.abort()     // Catch: java.lang.Throwable -> L63
            goto L69
        L63:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r4, r0, r5)     // Catch: java.lang.Throwable -> L6a
        L69:
            throw r2     // Catch: java.lang.Throwable -> L6a
        L6a:
            r0 = move-exception
            safeClose(r11)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.frameworks.baselib.network.http.parser.StreamParser.stream2ByteArray(int, java.io.InputStream, long, com.bytedance.frameworks.baselib.network.http.RequestHandler):byte[]");
    }

    public static byte[] readResponseLegacy(boolean z, int i, InputStream inputStream, int[] iArr, RetrofitMetrics retrofitMetrics) throws IOException {
        int iIntValue;
        int i2;
        int i3;
        int length;
        URL url;
        Integer num;
        if (isBuffSizeValid(sReadBodyBuffInitSize)) {
            iIntValue = sReadBodyBuffInitSize;
        } else {
            iIntValue = 32768;
        }
        if (isBuffSizeValid(sReadBodyBuffFirstIncreaseSize)) {
            i2 = sReadBodyBuffFirstIncreaseSize;
        } else {
            i2 = 102400;
        }
        if (retrofitMetrics != null && (url = retrofitMetrics.url) != null && !TextUtils.isEmpty(url.getPath()) && (num = sSpecificReadBodyBuffInitSize.get(retrofitMetrics.url.getPath())) != null) {
            iIntValue = num.intValue();
        }
        Logger.debug();
        byte[] bArr = new byte[iIntValue];
        int i4 = 0;
        int i5 = 0;
        do {
            try {
                if (i4 + 4096 > bArr.length) {
                    if (bArr.length < i2) {
                        length = bArr.length + i2;
                    } else {
                        length = bArr.length * 2;
                    }
                    byte[] bArr2 = new byte[length];
                    System.arraycopy(bArr, 0, bArr2, 0, i4);
                    i5++;
                    bArr = bArr2;
                }
                i3 = inputStream.read(bArr, i4, bArr.length - i4);
            } catch (EOFException e) {
                CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.par.StreamParser", "readResponseLegacy", "java/io/EOFException", ProfileManager.VERSION);
                if (!z || i4 <= 0) {
                    throw e;
                }
            } catch (IOException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.fr.bas.n.ht.par.StreamParser", "readResponseLegacy", "java/io/IOException", ProfileManager.VERSION);
                String message = e2.getMessage();
                if (!z || i4 <= 0 || (!"CRC mismatch".equals(message) && !"Size mismatch".equals(message))) {
                    throw e2;
                }
            } catch (OutOfMemoryError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.fr.bas.n.ht.par.StreamParser", "readResponseLegacy", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
                return null;
            }
            if (i3 > 0) {
                i4 += i3;
            } else {
                if (i4 <= 0) {
                    return null;
                }
                if (retrofitMetrics != null) {
                    retrofitMetrics.responseReadType = 0;
                    retrofitMetrics.extra.put("streamReadByteCount", Long.valueOf(i4));
                    retrofitMetrics.streamParserCopyCount = i5;
                }
                Logger.debug();
                byte[] bArr3 = new byte[i4];
                System.arraycopy(bArr, 0, bArr3, 0, i4);
                iArr[0] = i4;
                return bArr3;
            }
        } while (i4 <= i);
        throw new DownloadFileTooLargeException(i, i4);
    }

    public static byte[] readResponse(boolean z, Map<String, List<String>> map, int i, InputStream inputStream, int[] iArr, RetrofitMetrics retrofitMetrics) throws IOException {
        InputStream inputStreamProcessInputStream = inputStream;
        if (inputStreamProcessInputStream == null) {
            return null;
        }
        try {
            inputStreamProcessInputStream = processInputStream(inputStreamProcessInputStream, map, z, retrofitMetrics);
            return readResponseInternal(z, i, inputStreamProcessInputStream, iArr, retrofitMetrics, false, false);
        } finally {
            safeClose(inputStreamProcessInputStream);
        }
    }

    public static byte[] response2buf(boolean z, Map<String, List<String>> map, int i, InputStream inputStream, int[] iArr, RequestHandler requestHandler) throws Exception {
        if (inputStream == null) {
            return null;
        }
        try {
            byte[] response = readResponse(z, map, i, inputStream, iArr, null);
            if (response == null || iArr[0] <= 0) {
                return null;
            }
            return response;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.par.StreamParser", "response2buf", "java/lang/Exception", ProfileManager.VERSION);
            if (requestHandler != null) {
                try {
                    requestHandler.abort();
                    throw e;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.ht.par.StreamParser", "response2buf", "java/lang/Throwable", ProfileManager.VERSION);
                    throw e;
                }
            }
            throw e;
        }
    }

    public static byte[] readResponseInternal(boolean z, int i, InputStream inputStream, int[] iArr, RetrofitMetrics retrofitMetrics, boolean z2, boolean z3) {
        if (inputStream == null) {
            return null;
        }
        int maxLength = getMaxLength(i);
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            if (z3) {
                return readResponseWithZeroCopy(inputStream, retrofitMetrics);
            }
            if (z2) {
                byte[] responseWithOkio = readResponseWithOkio(maxLength, inputStream, retrofitMetrics);
                if (retrofitMetrics != null) {
                    retrofitMetrics.extra.put("streamReadTime", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                }
                return responseWithOkio;
            }
            byte[] responseLegacy = readResponseLegacy(z, maxLength, inputStream, iArr, retrofitMetrics);
            if (retrofitMetrics != null) {
                retrofitMetrics.extra.put("streamReadTime", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            }
            return responseLegacy;
        } finally {
            if (retrofitMetrics != null) {
                retrofitMetrics.extra.put("streamReadTime", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x015f, code lost:
    
        if (r2 <= 0) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0161, code lost:
    
        r6.seek(0);
        r2 = new java.io.FileOutputStream(new java.io.File(r29, r36));
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0172, code lost:
    
        r1 = r6.read(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0176, code lost:
    
        if (r1 == (-1)) goto L211;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0178, code lost:
    
        r2.write(r14, 0, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x017d, code lost:
    
        r2.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0181, code lost:
    
        r3 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0182, code lost:
    
        r9 = null;
        r2 = r2;
        r6 = r6;
        r7 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0184, code lost:
    
        r3 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0185, code lost:
    
        r9 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0188, code lost:
    
        r3 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0189, code lost:
    
        r9 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x018c, code lost:
    
        r6.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x018f, code lost:
    
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0192, code lost:
    
        safeClose(null, "close instream exception ");
        safeClose(null, "close outstream exception ");
        safeClose(null, "close random file exception ");
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x01a3, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x01a4, code lost:
    
        r3 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x01a5, code lost:
    
        r9 = null;
        r6 = 0;
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x01a9, code lost:
    
        r3 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x01aa, code lost:
    
        r9 = null;
        r2 = 0;
        r6 = 0;
        r7 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x01ae, code lost:
    
        r3 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x01af, code lost:
    
        r9 = null;
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x01b2, code lost:
    
        r3 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x01b3, code lost:
    
        r9 = null;
        r2 = 0;
        r6 = r6;
        r7 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x01e5, code lost:
    
        r32.abort();
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x01e9, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x01ea, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, "c.b.fr.bas.n.ht.par.StreamParser", "stream2File", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x01f2, code lost:
    
        r3 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x01f3, code lost:
    
        r9 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:?, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0106, code lost:
    
        if (r32 == null) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0108, code lost:
    
        r32.getURI();
        r32.abort();
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x010e, code lost:
    
        r6.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0111, code lost:
    
        safeClose(r9, "close instream exception ");
        safeClose(null, "close outstream exception ");
        safeClose(null, "close random file exception ");
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0121, code lost:
    
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0125, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0126, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, "c.b.fr.bas.n.ht.par.StreamParser", "stream2File", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.bytedance.common.utility.Logger.debug();
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x012e, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0134, code lost:
    
        r6.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x013c, code lost:
    
        throw new com.bytedance.frameworks.baselib.network.http.util.DownloadFileTooLargeException(r33, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x013d, code lost:
    
        r3 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x013e, code lost:
    
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0140, code lost:
    
        r3 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0145, code lost:
    
        r3 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0147, code lost:
    
        r3 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0151, code lost:
    
        r9.close();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01e5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0205 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d2  */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14, types: [java.io.RandomAccessFile] */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean stream2File(java.io.InputStream r29, long r30, com.bytedance.frameworks.baselib.network.http.RequestHandler r32, int r33, java.lang.String r34, java.lang.String r35, java.lang.String r36, com.bytedance.frameworks.baselib.network.http.util.IDownloadPublisher<java.lang.String> r37, java.lang.String r38, com.bytedance.frameworks.baselib.network.http.util.TaskInfo r39) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 531
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.frameworks.baselib.network.http.parser.StreamParser.stream2File(java.io.InputStream, long, com.bytedance.frameworks.baselib.network.http.RequestHandler, int, java.lang.String, java.lang.String, java.lang.String, com.bytedance.frameworks.baselib.network.http.util.IDownloadPublisher, java.lang.String, com.bytedance.frameworks.baselib.network.http.util.TaskInfo):boolean");
    }
}
