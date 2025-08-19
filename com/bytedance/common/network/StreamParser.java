package com.bytedance.common.network;

import X.C0HZA;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;

/* loaded from: classes3.dex */
public class StreamParser {
    public static void safeClose(Closeable closeable) throws IOException {
        safeClose(closeable, null);
    }

    public static boolean testIsSSBinary(String str) {
        int iIndexOf;
        if (str == null || (iIndexOf = str.indexOf("application/octet-stream")) < 0 || str.indexOf("ssmix=", iIndexOf + 24) <= 0) {
            return false;
        }
        return true;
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

    public static void safeClose(Closeable closeable, String str) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.com.n.StreamParser", "safclo", "java/lang/Exception", ProfileManager.VERSION);
                if (C0HZA.LIZ && str != null) {
                    C0HZA.LIZIZ("NetworkUtils", str + " " + e);
                }
            }
        }
    }

    public static byte[] readResponse(boolean z, int i, InputStream inputStream, int[] iArr) throws IOException {
        int i2;
        if (i <= 0) {
            i = 5242880;
        }
        if (i < 1048576) {
            i = 1048576;
        }
        if (inputStream == null) {
            return null;
        }
        if (z) {
            try {
                inputStream = new GZIPInputStream(inputStream);
            } finally {
                safeClose(inputStream);
            }
        }
        byte[] bArr = new byte[8192];
        int i3 = 0;
        do {
            try {
                if (i3 + 4096 > bArr.length) {
                    byte[] bArr2 = new byte[bArr.length * 2];
                    System.arraycopy(bArr, 0, bArr2, 0, i3);
                    bArr = bArr2;
                }
                i2 = inputStream.read(bArr, i3, 4096);
            } catch (EOFException e) {
                CatcherTrace.reportThrowable(e, "c.b.com.n.StreamParser", "readResponse", "java/io/EOFException", ProfileManager.VERSION);
                if (z && i3 > 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ungzip got exception ");
                    sb.append(e);
                    C0HZA.LIZIZ("NetworkUtils", StringBuilderCache.release(sb));
                } else {
                    throw e;
                }
            } catch (IOException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.com.n.StreamParser", "readResponse", "java/io/IOException", ProfileManager.VERSION);
                String message = e2.getMessage();
                if (z && i3 > 0 && ("CRC mismatch".equals(message) || "Size mismatch".equals(message))) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("ungzip got exception ");
                    sb2.append(e2);
                    C0HZA.LIZIZ("NetworkUtils", StringBuilderCache.release(sb2));
                } else {
                    throw e2;
                }
            }
            if (i2 > 0) {
                i3 += i2;
            } else {
                if (i3 <= 0) {
                    return null;
                }
                iArr[0] = i3;
                return bArr;
            }
        } while (i3 <= i);
        C0HZA.LIZIZ("NetworkUtils", "entity length did exceed given maxLength");
        return null;
    }

    public static byte[] response2buf(boolean z, int i, InputStream inputStream, int[] iArr, RequestHandler requestHandler) throws Exception {
        if (inputStream == null) {
            return null;
        }
        try {
            byte[] response = readResponse(z, i, inputStream, iArr);
            if (response == null || iArr[0] <= 0) {
                return null;
            }
            return response;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.n.StreamParser", "response2buf", "java/lang/Exception", ProfileManager.VERSION);
            if (requestHandler != null) {
                try {
                    requestHandler.abort();
                    throw e;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.com.n.StreamParser", "response2buf", "java/lang/Throwable", ProfileManager.VERSION);
                    throw e;
                }
            }
            throw e;
        }
    }
}
