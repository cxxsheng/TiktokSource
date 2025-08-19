package com.loc;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;

/* loaded from: classes21.dex */
public final class al {
    public static final String a = y.c("SYmFja3Vwcw");
    public static final String b = y.c("SLmFkaXU");
    public static final String c = y.c("JIw");

    public static String a(Context context) {
        try {
            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context);
            if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir == null) {
                fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context);
            }
            if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir != null) {
                return fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getAbsolutePath();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static synchronized void a(Context context, String str, String str2) {
        RandomAccessFile randomAccessFile;
        FileChannel channel;
        String strA = a(context);
        if (TextUtils.isEmpty(strA)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(c);
        sb.append(str2);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strA);
        sb2.append(File.separator);
        sb2.append(a);
        File file = new File(StringBuilderCache.release(sb2));
        File file2 = new File(file, b);
        FileLock fileLockTryLock = null;
        try {
            if (!file.exists() || file.isDirectory()) {
                file.mkdirs();
            }
            file2.createNewFile();
            randomAccessFile = new RandomAccessFile(file2, "rws");
            try {
                channel = randomAccessFile.getChannel();
            } catch (IOException unused) {
            }
        } catch (Throwable unused2) {
            randomAccessFile = null;
        }
        try {
            fileLockTryLock = channel.tryLock();
            if (fileLockTryLock != null) {
                channel.write(ByteBuffer.wrap(strRelease.getBytes("UTF-8")));
                try {
                    fileLockTryLock.release();
                } catch (IOException unused3) {
                }
            }
            try {
                channel.close();
            } catch (IOException unused4) {
            }
            a(randomAccessFile);
        } catch (Throwable unused5) {
            if (fileLockTryLock != null) {
                try {
                    fileLockTryLock.release();
                } catch (IOException unused6) {
                }
            }
            if (channel != null) {
                channel.close();
            }
            a(randomAccessFile);
        }
    }

    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }
}
