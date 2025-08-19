package com.ss.android.ugc.effectmanager.disklrucache;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.Reader;
import java.io.StringWriter;
import java.nio.charset.Charset;

/* loaded from: classes21.dex */
public final class Util {
    public static final Charset US_ASCII = Charset.forName("US-ASCII");
    public static final Charset UTF_8 = Charset.forName("UTF-8");

    public static void closeQuietly(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.eff2.dis3.uti4", "cloqui1", "java/lang/RuntimeException", ProfileManager.VERSION);
                throw e;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.eff2.dis3.uti4", "cloqui1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static String readFully(Reader reader) throws IOException {
        try {
            StringWriter stringWriter = new StringWriter();
            char[] cArr = new char[1024];
            while (true) {
                int i = reader.read(cArr);
                if (i != -1) {
                    stringWriter.write(cArr, 0, i);
                } else {
                    return stringWriter.toString();
                }
            }
        } finally {
            reader.close();
        }
    }

    public static void deleteContents(File file) throws IOException {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    deleteContents(file2);
                }
                if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("failed to delete file: ");
                    sb.append(file2);
                    throw new IOException(StringBuilderCache.release(sb));
                }
            }
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("not a readable directory: ");
        sb2.append(file);
        throw new IOException(StringBuilderCache.release(sb2));
    }
}
