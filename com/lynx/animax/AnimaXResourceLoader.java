package com.lynx.animax;

import X.C1783430wOw;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.animax.util.AnimaX;
import com.lynx.animax.util.AnimaXLog;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/* loaded from: classes30.dex */
public class AnimaXResourceLoader {
    public static String getCacheDirectory() {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir;
        String absolutePath;
        Context context = AnimaX.LIZJ().LIZJ;
        if (context == null || (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context)) == null || (absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir.getAbsolutePath()) == null) {
            return null;
        }
        File file = new File(absolutePath, "animax");
        if (!file.exists() && !file.mkdirs()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Failed to make animax cache directory: ");
            sb.append(file.getAbsolutePath());
            AnimaXLog.LIZ("AnimaXResourceLoader", StringBuilderCache.release(sb));
        }
        if (file.exists() && file.isFile()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Failed to make animax cache directory, path is a file: ");
            sb2.append(file.getAbsolutePath());
            AnimaXLog.LIZ("AnimaXResourceLoader", StringBuilderCache.release(sb2));
        }
        return file.getAbsolutePath();
    }

    public static byte[] readFile(String str) throws IOException {
        FileInputStream fileInputStream;
        int iAvailable;
        if (str != null && new File(str).exists()) {
            try {
                fileInputStream = new FileInputStream(str);
            } catch (Exception e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("createFileInputStream error: ");
                sb.append(e);
                AnimaXLog.LIZ("AnimaXStreamUtil", StringBuilderCache.release(sb));
            }
        } else {
            fileInputStream = null;
        }
        try {
            iAvailable = fileInputStream.available();
        } catch (IOException unused) {
            iAvailable = 0;
        }
        return C1783430wOw.LIZJ(iAvailable, fileInputStream);
    }

    public static boolean saveByteArrayIntoFile(String str, byte[] bArr) {
        int iAvailable;
        BufferedOutputStream bufferedOutputStream;
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            iAvailable = byteArrayInputStream.available();
        } catch (IOException unused) {
            iAvailable = 0;
        }
        try {
            bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(str));
        } catch (IOException unused2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Failed to create FileOutputStream for file: ");
            sb.append(str);
            AnimaXLog.LIZ("AnimaXStreamUtil", StringBuilderCache.release(sb));
            bufferedOutputStream = null;
        }
        return C1783430wOw.LIZIZ(byteArrayInputStream, bufferedOutputStream, iAvailable);
    }
}
