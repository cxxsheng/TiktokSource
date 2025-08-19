package com.bytedance.unisus.uniservice.utils;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Ref;

/* loaded from: classes3.dex */
public final class IOUtils {
    public static final IOUtils INSTANCE = new IOUtils();

    @JvmStatic
    public static final byte[] readBytes(String str) {
        if (str != null && str.length() != 0) {
            return readBytes(new File(str));
        }
        return null;
    }

    public final void close(Closeable closeable) throws IOException {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.uni3.uni7.ut.IOUtils", "clo", "java/io/IOException", ProfileManager.VERSION);
        }
    }

    @JvmStatic
    public static final byte[] readBytes(File file) throws Throwable {
        Closeable closeable;
        ByteArrayOutputStream byteArrayOutputStream;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            if (!file.exists()) {
                return null;
            }
            try {
                fileInputStream = new FileInputStream(file);
            } catch (FileNotFoundException e) {
                e = e;
                byteArrayOutputStream = null;
                fileInputStream = null;
            } catch (IOException e2) {
                e = e2;
                byteArrayOutputStream = null;
                fileInputStream = null;
            } catch (Throwable th) {
                th = th;
                closeable = null;
                IOUtils iOUtils = INSTANCE;
                iOUtils.close(fileInputStream2);
                iOUtils.close(closeable);
                throw th;
            }
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    byte[] bArr = new byte[1024];
                    new Ref.IntRef();
                    while (true) {
                        int i = fileInputStream.read(bArr);
                        if (i != -1) {
                            byteArrayOutputStream.write(bArr, 0, i);
                        } else {
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            IOUtils iOUtils2 = INSTANCE;
                            iOUtils2.close(fileInputStream);
                            iOUtils2.close(byteArrayOutputStream);
                            return byteArray;
                        }
                    }
                } catch (FileNotFoundException e3) {
                    e = e3;
                    CatcherTrace.reportThrowable(e, "c.b.uni3.uni7.ut.IOUtils", "reabyt1", "java/io/FileNotFoundException", ProfileManager.VERSION);
                    IOUtils iOUtils3 = INSTANCE;
                    iOUtils3.close(fileInputStream);
                    iOUtils3.close(byteArrayOutputStream);
                    return null;
                } catch (IOException e4) {
                    e = e4;
                    CatcherTrace.reportThrowable(e, "c.b.uni3.uni7.ut.IOUtils", "reabyt1", "java/io/IOException", ProfileManager.VERSION);
                    IOUtils iOUtils32 = INSTANCE;
                    iOUtils32.close(fileInputStream);
                    iOUtils32.close(byteArrayOutputStream);
                    return null;
                }
            } catch (FileNotFoundException e5) {
                e = e5;
                byteArrayOutputStream = null;
            } catch (IOException e6) {
                e = e6;
                byteArrayOutputStream = null;
            } catch (Throwable th2) {
                th = th2;
                closeable = null;
                fileInputStream2 = fileInputStream;
                IOUtils iOUtils4 = INSTANCE;
                iOUtils4.close(fileInputStream2);
                iOUtils4.close(closeable);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final String readString(String str, Charset charset) {
        if (str != null && str.length() != 0) {
            return readString(new File(str), charset);
        }
        return "";
    }

    public final String readString(File file, Charset charset) throws Throwable {
        byte[] bytes = readBytes(file);
        if (bytes != null) {
            try {
                return new String(bytes, charset);
            } catch (UnsupportedEncodingException e) {
                CatcherTrace.reportThrowable(e, "c.b.uni3.uni7.ut.IOUtils", "reastr", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
                return "";
            } catch (UnsupportedCharsetException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.uni3.uni7.ut.IOUtils", "reastr", "java/nio/charset/UnsupportedCharsetException", ProfileManager.VERSION);
            }
        }
        return "";
    }
}
