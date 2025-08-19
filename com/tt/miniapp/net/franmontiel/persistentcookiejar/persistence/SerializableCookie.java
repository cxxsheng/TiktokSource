package com.tt.miniapp.net.franmontiel.persistentcookiejar.persistence;

import android.util.Log;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.monitor.AppBrandMonitor;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import okhttp3.Cookie;
import org.json.JSONException;

/* loaded from: classes21.dex */
public class SerializableCookie implements Serializable {
    public static long NON_VALID_EXPIRES_AT = -1;
    public static final long serialVersionUID = -8594045714036645534L;
    public transient Cookie cookie;

    public static String byteArrayToHexString(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b : bArr) {
            int i = b & 255;
            if (i < 16) {
                sb.append('0');
            }
            sb.append(Integer.toHexString(i));
        }
        return sb.toString();
    }

    public static byte[] hexStringToByteArray(String str) throws JSONException {
        try {
            int length = str.length();
            byte[] bArr = new byte[length / 2];
            for (int i = 0; i < length; i += 2) {
                bArr[i / 2] = (byte) ((Character.digit(str.charAt(i), 16) << 4) + Character.digit(str.charAt(i + 1), 16));
            }
            return bArr;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.ne.fra3.per5.per2.ser7", "hexstrtbytar", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("tma_SerializableCookie", str, th);
            AppBrandMonitor.reportError(null, null, null, "cookie_hexStringToByteArray", Log.getStackTraceString(th), str);
            return null;
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        Cookie.Builder builder = new Cookie.Builder();
        builder.name((String) objectInputStream.readObject());
        builder.value((String) objectInputStream.readObject());
        long j = objectInputStream.readLong();
        if (j != NON_VALID_EXPIRES_AT) {
            builder.expiresAt(j);
        }
        String str = (String) objectInputStream.readObject();
        builder.domain(str);
        builder.path((String) objectInputStream.readObject());
        if (objectInputStream.readBoolean()) {
            builder.secure();
        }
        if (objectInputStream.readBoolean()) {
            builder.httpOnly();
        }
        if (objectInputStream.readBoolean()) {
            builder.hostOnlyDomain(str);
        }
        this.cookie = builder.build();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        long jExpiresAt;
        objectOutputStream.writeObject(this.cookie.name());
        objectOutputStream.writeObject(this.cookie.value());
        if (this.cookie.persistent()) {
            jExpiresAt = this.cookie.expiresAt();
        } else {
            jExpiresAt = NON_VALID_EXPIRES_AT;
        }
        objectOutputStream.writeLong(jExpiresAt);
        objectOutputStream.writeObject(this.cookie.domain());
        objectOutputStream.writeObject(this.cookie.path());
        objectOutputStream.writeBoolean(this.cookie.secure());
        objectOutputStream.writeBoolean(this.cookie.httpOnly());
        objectOutputStream.writeBoolean(this.cookie.hostOnly());
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0037 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String encode(okhttp3.Cookie r9) throws java.lang.Throwable {
        /*
            r8 = this;
            java.lang.String r7 = "1"
            java.lang.String r6 = "java/io/IOException"
            java.lang.String r5 = "enc"
            java.lang.String r4 = "c.tt.m.ne.fra3.per5.per2.ser7"
            r8.cookie = r9
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream
            r1.<init>()
            r3 = 0
            java.io.ObjectOutputStream r2 = new java.io.ObjectOutputStream     // Catch: java.io.IOException -> L2b java.lang.Throwable -> L34
            r2.<init>(r1)     // Catch: java.io.IOException -> L2b java.lang.Throwable -> L34
            r2.writeObject(r8)     // Catch: java.io.IOException -> L29 java.lang.Throwable -> L31
            r2.close()     // Catch: java.io.IOException -> L1c
            goto L20
        L1c:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
        L20:
            byte[] r0 = r1.toByteArray()
            java.lang.String r0 = byteArrayToHexString(r0)
            return r0
        L29:
            r0 = move-exception
            goto L2d
        L2b:
            r0 = move-exception
            r2 = r3
        L2d:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L31
            goto L40
        L31:
            r1 = move-exception
            r3 = r2
            goto L35
        L34:
            r1 = move-exception
        L35:
            if (r3 == 0) goto L3f
            r3.close()     // Catch: java.io.IOException -> L3b
            throw r1
        L3b:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
        L3f:
            throw r1
        L40:
            if (r2 == 0) goto L4a
            r2.close()     // Catch: java.io.IOException -> L46
            return r3
        L46:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
        L4a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.net.franmontiel.persistentcookiejar.persistence.SerializableCookie.encode(okhttp3.Cookie):java.lang.String");
    }

    public Cookie decode(String str) throws JSONException, IOException {
        ObjectInputStream objectInputStream;
        byte[] bArrHexStringToByteArray = hexStringToByteArray(str);
        Cookie cookie = null;
        if (bArrHexStringToByteArray != null) {
            try {
                try {
                    objectInputStream = new ObjectInputStream(new ByteArrayInputStream(bArrHexStringToByteArray));
                } catch (Throwable th) {
                    if (objectInputStream != null) {
                        try {
                            objectInputStream.close();
                            throw th;
                        } catch (IOException e) {
                            CatcherTrace.reportThrowable(e, "c.tt.m.ne.fra3.per5.per2.ser7", "dec", "java/io/IOException", ProfileManager.VERSION);
                            BdpLogger.e("tma_SerializableCookie", "Stream not closed in decodeCookie", e);
                            throw th;
                        }
                    }
                    throw th;
                }
            } catch (IOException e2) {
                e = e2;
                objectInputStream = null;
            } catch (ClassNotFoundException e3) {
                e = e3;
                objectInputStream = null;
            } catch (Throwable th2) {
                throw th2;
            }
            try {
                cookie = ((SerializableCookie) objectInputStream.readObject()).cookie;
                try {
                    objectInputStream.close();
                    return cookie;
                } catch (IOException e4) {
                    CatcherTrace.reportThrowable(e4, "c.tt.m.ne.fra3.per5.per2.ser7", "dec", "java/io/IOException", ProfileManager.VERSION);
                    BdpLogger.e("tma_SerializableCookie", "Stream not closed in decodeCookie", e4);
                    return cookie;
                }
            } catch (IOException e5) {
                e = e5;
                CatcherTrace.reportThrowable(e, "c.tt.m.ne.fra3.per5.per2.ser7", "dec", "java/io/IOException", ProfileManager.VERSION);
                BdpLogger.e("tma_SerializableCookie", "IOException in decodeCookie", e);
                if (objectInputStream != null) {
                    try {
                        objectInputStream.close();
                        return null;
                    } catch (IOException e6) {
                        CatcherTrace.reportThrowable(e6, "c.tt.m.ne.fra3.per5.per2.ser7", "dec", "java/io/IOException", ProfileManager.VERSION);
                        BdpLogger.e("tma_SerializableCookie", "Stream not closed in decodeCookie", e6);
                        return null;
                    }
                }
                return cookie;
            } catch (ClassNotFoundException e7) {
                e = e7;
                CatcherTrace.reportThrowable(e, "c.tt.m.ne.fra3.per5.per2.ser7", "dec", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                BdpLogger.e("tma_SerializableCookie", "ClassNotFoundException in decodeCookie", e);
                if (objectInputStream != null) {
                    try {
                        objectInputStream.close();
                        return null;
                    } catch (IOException e8) {
                        CatcherTrace.reportThrowable(e8, "c.tt.m.ne.fra3.per5.per2.ser7", "dec", "java/io/IOException", ProfileManager.VERSION);
                        BdpLogger.e("tma_SerializableCookie", "Stream not closed in decodeCookie", e8);
                        return null;
                    }
                }
                return cookie;
            }
        }
        return cookie;
    }
}
