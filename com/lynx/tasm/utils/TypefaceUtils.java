package com.lynx.tasm.utils;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* loaded from: classes3.dex */
public class TypefaceUtils {
    public static File getTempFile(Context context) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(".lynx-font");
        sb.append(Process.myPid());
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append(Process.myTid());
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        String strRelease = StringBuilderCache.release(sb);
        for (int i = 0; i < 100; i++) {
            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(i);
            File file = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir, StringBuilderCache.release(sb2));
            if (file.createNewFile()) {
                return file;
            }
        }
        return null;
    }

    public static boolean copyToFile(File file, byte[] bArr) throws IOException {
        FileOutputStream fileOutputStream = null;
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
            try {
                fileOutputStream2.write(bArr);
                fileOutputStream2.flush();
                try {
                    fileOutputStream2.close();
                    return true;
                } catch (Exception unused) {
                    return true;
                }
            } catch (Exception unused2) {
                fileOutputStream = fileOutputStream2;
                try {
                    fileOutputStream.close();
                    return false;
                } catch (Exception unused3) {
                    return false;
                }
            } catch (Throwable th) {
                try {
                    fileOutputStream2.close();
                    throw th;
                } catch (Exception unused4) {
                    throw th;
                }
            }
        } catch (Exception unused5) {
            if (0 == 0) {
                return false;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static Typeface createFromBytes(Context context, byte[] bArr) {
        File tempFile = getTempFile(context);
        if (tempFile == null) {
            return null;
        }
        try {
            if (!copyToFile(tempFile, bArr)) {
                return null;
            }
            return GlobalProxyLancet.com_bytedance_sysoptimizer_TypeFaceLancet_createFromFile(tempFile.getPath());
        } catch (RuntimeException unused) {
            return null;
        } finally {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(tempFile);
        }
    }
}
