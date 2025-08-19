package com.bytedance.liko.memoryexplorer.util;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.channels.FileChannel;
import org.eclipse.mat.json.JSONObject;

/* loaded from: classes21.dex */
public class FileUtils {
    public static File sProjectDir;

    public static File getRuntimeWorkDir() {
        return new File(System.getProperty("user.dir"));
    }

    public static File getHeapDumpCacheDir() {
        File file = new File(getHeapDumpDir(), "hprof");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public static File getRawHeapDumpDir() {
        File runtimeWorkDir = sProjectDir;
        if (runtimeWorkDir == null) {
            runtimeWorkDir = getRuntimeWorkDir();
        }
        File file = new File(runtimeWorkDir.getParent());
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public static File getReportDir() {
        File file = new File(getHeapDumpDir(), "report");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public static File getHeapDumpDir() {
        String absolutePath;
        File file = sProjectDir;
        if (file == null) {
            absolutePath = getRuntimeWorkDir().getParent();
        } else {
            absolutePath = file.getAbsolutePath();
        }
        File file2 = new File(absolutePath, "memory-explorer-result");
        if (!file2.exists()) {
            file2.mkdirs();
        }
        return file2;
    }

    public static void clearHeapDumpDir() {
        File heapDumpDir = getHeapDumpDir();
        PrintStream printStream = System.out;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("==> clear ");
        sb.append(heapDumpDir.getAbsolutePath());
        printStream.println(StringBuilderCache.release(sb));
        if (heapDumpDir.isDirectory()) {
            File[] fileArrListFiles = heapDumpDir.listFiles();
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    clearDir(file);
                }
                return;
            }
            return;
        }
        if (heapDumpDir.getAbsolutePath().endsWith(".hprof") && System.currentTimeMillis() - heapDumpDir.lastModified() <= 600000) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(heapDumpDir);
    }

    public static void setProjectDir(File file) {
        sProjectDir = file;
    }

    public static void closeQuietly(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lik1.mem2.uti.FileUtils", "cloqui1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static String read(InputStream inputStream) throws IOException {
        byte[] bArr = new byte[1024];
        StringBuilder sb = new StringBuilder();
        while (true) {
            int i = inputStream.read(bArr);
            if (i != -1) {
                sb.append(new String(bArr, 0, i));
            } else {
                return sb.toString();
            }
        }
    }

    public static void clearDir(File file) {
        File[] fileArrListFiles;
        if (file.isDirectory()) {
            if (!"hprof".equals(file.getName()) && (fileArrListFiles = file.listFiles()) != null) {
                for (File file2 : fileArrListFiles) {
                    clearDir(file2);
                }
                return;
            }
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
    }

    public static JSONObject readJson(File file) {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(file);
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e) {
            e = e;
        }
        try {
            JSONObject jSONObject = new JSONObject(read(fileInputStream));
            closeQuietly(fileInputStream);
            return jSONObject;
        } catch (Exception e2) {
            e = e2;
            fileInputStream2 = fileInputStream;
            CatcherTrace.reportThrowable(e, "c.b.lik1.mem2.uti.FileUtils", "readJson", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            closeQuietly(fileInputStream2);
            return new JSONObject();
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            closeQuietly(fileInputStream2);
            throw th;
        }
    }

    public static void copyFile(File file, File file2) throws IOException {
        if (file != null && file2 != null && file.exists()) {
            FileChannel fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel = null;
            try {
                FileChannel channel = new FileInputStream(file).getChannel();
                try {
                    fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_getChannel(new FileOutputStream(file2));
                    fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.transferFrom(channel, 0L, channel.size());
                    channel.close();
                    fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.close();
                } finally {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
