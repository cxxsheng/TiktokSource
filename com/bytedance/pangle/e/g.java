package com.bytedance.pangle.e;

import O.O;
import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* loaded from: classes3.dex */
public final class g {
    public static SharedPreferences a() {
        return KevaSpAopHook.getSharedPreferences(Zeus.getAppApplication(), "plugin-multidex.version", 0);
    }

    public static int a(String str) {
        return a().getInt(str, 0);
    }

    public static void a(Closeable closeable) throws IOException {
        try {
            closeable.close();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.e.g", "a", "java/io/IOException", ProfileManager.VERSION);
            ZeusLogger.w("Zeus/install_pangle", "Plugin-MultiDex Failed to close resource", e);
        }
    }

    public static void a(File file) {
        File[] fileArrListFiles;
        if (file.exists() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length != 0) {
            for (File file2 : fileArrListFiles) {
                ZeusLogger.i("Zeus/install_pangle", "Plugin-MultiDex Trying to delete old file " + file2.getPath() + " of size " + file2.length());
                if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2)) {
                    ZeusLogger.w("Zeus/install_pangle", "Plugin-MultiDex Failed to delete old file " + file2.getPath());
                }
            }
        }
    }

    public static class a extends File {
        public a(File file, String str) {
            super(file, str);
        }
    }

    public static int b(String str, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(".dex.number");
        return a(StringBuilderCache.release(sb2));
    }

    public static String a(String str, int i) {
        String strRelease;
        int iB = b(str, i);
        StringBuilder sb = new StringBuilder();
        for (int i2 = 1; i2 <= iB; i2++) {
            if (i2 == 1) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("classes");
                sb2.append(".dex");
                strRelease = StringBuilderCache.release(sb2);
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("classes");
                sb3.append(i2);
                sb3.append(".dex");
                strRelease = StringBuilderCache.release(sb3);
            }
            sb.append(new a(new File(com.bytedance.pangle.d.c.i(str, i)), strRelease).getAbsolutePath());
            sb.append(Constants.COLON_SEPARATOR);
        }
        if (sb.length() != 0) {
            sb.delete(sb.length() - 1, sb.length());
        }
        return sb.toString();
    }

    public static void a(ZipFile zipFile, ZipEntry zipEntry, a aVar, String str) throws IOException {
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        File fileCreateTempFile = File.createTempFile("tmp-".concat(String.valueOf(str)), ".dex", aVar.getParentFile());
        try {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(fileCreateTempFile));
            try {
                byte[] bArr = new byte[1048576];
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i == -1) {
                        break;
                    } else {
                        bufferedOutputStream.write(bArr, 0, i);
                    }
                }
                bufferedOutputStream.flush();
                bufferedOutputStream.close();
                if (fileCreateTempFile.setReadOnly()) {
                    if (fileCreateTempFile.renameTo(aVar)) {
                        return;
                    } else {
                        throw new IOException(O.C("Failed to rename \"", fileCreateTempFile.getAbsolutePath(), "\" to \"", aVar.getAbsolutePath(), "\""));
                    }
                }
                throw new IOException(O.C("Failed to mark readonly \"", fileCreateTempFile.getAbsolutePath(), "\" (tmp of \"", aVar.getAbsolutePath(), "\")"));
            } catch (Throwable th) {
                bufferedOutputStream.flush();
                bufferedOutputStream.close();
                throw th;
            }
        } finally {
            a(inputStream);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileCreateTempFile);
        }
    }
}
