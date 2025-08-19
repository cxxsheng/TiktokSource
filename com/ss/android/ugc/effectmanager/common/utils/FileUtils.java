package com.ss.android.ugc.effectmanager.common.utils;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.common.cachemanager.TotalLengthOutputStream;
import com.ss.android.ugc.effectmanager.common.download.DownloadListener;
import com.ss.android.ugc.effectmanager.common.exception.UnzipException;
import com.ss.android.ugc.effectmanager.common.logger.EPLog;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.StringWriter;
import java.nio.charset.Charset;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;

/* loaded from: classes41.dex */
public final class FileUtils {
    public static final FileUtils INSTANCE = new FileUtils();
    public static final Charset US_ASCII = Charset.forName("US-ASCII");
    public static final Charset UTF_8 = Charset.forName("UTF-8");
    public static final int BUFFER_SIZE = 8192;

    public final int getBUFFER_SIZE() {
        return BUFFER_SIZE;
    }

    public final Charset getUS_ASCII() {
        return US_ASCII;
    }

    public final Charset getUTF_8() {
        return UTF_8;
    }

    public final boolean isSdcardAvailable() {
        String strCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState();
        if (!Intrinsics.areEqual("mounted", strCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState) && !Intrinsics.areEqual("mounted_ro", strCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState)) {
            return false;
        }
        return true;
    }

    public final boolean isSdcardWritable() {
        try {
            return Intrinsics.areEqual("mounted", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.eff2.com.ut.FileUtils", "issdcwri", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public final boolean checkFileExists(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return new File(str).exists();
    }

    public final void closeQuietly(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.eff2.com.ut.FileUtils", "cloqui1", "java/lang/RuntimeException", ProfileManager.VERSION);
                throw e;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.eff2.com.ut.FileUtils", "cloqui1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
    }

    public final boolean deleteDir(File file) {
        try {
            deleteContents(file);
            if (file == null) {
                return false;
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.eff2.com.ut.FileUtils", "deleteDir", "java/io/IOException", ProfileManager.VERSION);
            return false;
        }
    }

    public final boolean ensureDirExists(File dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        if (!dir.exists()) {
            dir.mkdirs();
        }
        return dir.exists();
    }

    public final String joinSeparator(String originPath) {
        Intrinsics.checkNotNullParameter(originPath, "originPath");
        String separator = File.separator;
        Intrinsics.checkNotNullExpressionValue(separator, "separator");
        if (!StringsKt__StringsJVMKt.endsWith$default(originPath, separator, false, 2, null)) {
            return Intrinsics.stringPlus(originPath, separator);
        }
        return originPath;
    }

    public final synchronized void removeDir(String str) {
        if (str == null) {
            return;
        }
        removeDir(new File(str));
    }

    public final boolean removeFile(String str) {
        if (str == null) {
            return false;
        }
        File file = new File(str);
        if (!file.exists() || !file.canWrite() || !GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file)) {
            return false;
        }
        return true;
    }

    public final void deleteContents(File file) throws IOException {
        if (file == null) {
            return;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            int length = fileArrListFiles.length;
            int i = 0;
            while (i < length) {
                File file2 = fileArrListFiles[i];
                i++;
                if (file2.isDirectory()) {
                    deleteContents(file2);
                }
                if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2)) {
                    throw new IOException(Intrinsics.stringPlus("failed to delete file: ", file2));
                }
            }
            return;
        }
        throw new IOException(Intrinsics.stringPlus("not a readable directory: ", file));
    }

    public final OutputStream getFileOutputStream(String str) {
        if (str == null) {
            return null;
        }
        File parentFile = new File(str).getParentFile();
        if (!parentFile.exists()) {
            parentFile.mkdirs();
        }
        try {
            return new FileOutputStream(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.eff2.com.ut.FileUtils", "getFileOutputStream", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public final InputStream getFileStream(String str) {
        if (str == null) {
            return null;
        }
        File file = new File(str);
        if (!checkFileExists(file.getPath())) {
            return null;
        }
        try {
            return new FileInputStream(file);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.eff2.com.ut.FileUtils", "getFileStream", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public final long getFolderSize(File file) {
        File[] fileArrListFiles;
        long folderSize;
        long j = 0;
        if (file == null || (fileArrListFiles = file.listFiles()) == null) {
            return 0L;
        }
        int length = fileArrListFiles.length;
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            if (fileArrListFiles[i].isFile()) {
                folderSize = fileArrListFiles[i].length();
            } else {
                folderSize = getFolderSize(fileArrListFiles[i]);
            }
            j += folderSize;
            i = i2;
        }
        return j;
    }

    public final void removeDir(File file) {
        File[] fileArrListFiles;
        if (file == null || !file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
            return;
        }
        if (fileArrListFiles.length == 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            return;
        }
        int length = fileArrListFiles.length;
        int i = 0;
        while (i < length) {
            File file2 = fileArrListFiles[i];
            i++;
            if (file2.isDirectory()) {
                removeDir(file2);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
    }

    public final String readFully(Reader reader) throws Throwable {
        Intrinsics.checkNotNullParameter(reader, "reader");
        try {
            StringWriter stringWriter = new StringWriter();
            char[] cArr = new char[1024];
            int i = reader.read(cArr);
            while (i != -1) {
                stringWriter.write(cArr, 0, i);
                i = reader.read(cArr);
            }
            String string = stringWriter.toString();
            Intrinsics.checkNotNullExpressionValue(string, "writer.toString()");
            CloseableKt.closeFinally(reader, null);
            return string;
        } catch (Throwable th) {
            th = th;
            try {
                CatcherTrace.reportThrowable(th, "c.s.a.u.eff2.com.ut.FileUtils", "readFully", "java/lang/Throwable", ProfileManager.VERSION);
                try {
                    throw th;
                } catch (Throwable th2) {
                    th = th2;
                    CloseableKt.closeFinally(reader, th);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                th = null;
            }
        }
    }

    public final String getFileContent(String path) throws Throwable {
        FileReader fileReader;
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2;
        Intrinsics.checkNotNullParameter(path, "path");
        File file = new File(path);
        String strStringPlus = "";
        if (!checkFileExists(file.getPath())) {
            return "";
        }
        try {
            try {
                try {
                    fileReader = new FileReader(file);
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Exception e) {
                e = e;
                fileReader = null;
                bufferedReader2 = null;
            } catch (Throwable th2) {
                th = th2;
                fileReader = null;
                bufferedReader = null;
            }
            try {
                bufferedReader2 = new BufferedReader(fileReader);
                try {
                    for (String line = bufferedReader2.readLine(); line != null; line = bufferedReader2.readLine()) {
                        strStringPlus = Intrinsics.stringPlus(strStringPlus, line);
                    }
                    try {
                        fileReader.close();
                    } catch (IOException e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.eff2.com.ut.FileUtils", "gficon2", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                    bufferedReader2.close();
                    return strStringPlus;
                } catch (Exception e3) {
                    e = e3;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.eff2.com.ut.FileUtils", "gficon2", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    if (fileReader != null) {
                        try {
                            fileReader.close();
                        } catch (IOException e4) {
                            CatcherTrace.reportThrowable(e4, "c.s.a.u.eff2.com.ut.FileUtils", "gficon2", "java/io/IOException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                        }
                    }
                    if (bufferedReader2 != null) {
                        bufferedReader2.close();
                        return strStringPlus;
                    }
                    return strStringPlus;
                }
            } catch (Exception e5) {
                e = e5;
                bufferedReader2 = null;
            } catch (Throwable th3) {
                th = th3;
                bufferedReader = null;
                if (fileReader != null) {
                    try {
                        fileReader.close();
                    } catch (IOException e6) {
                        CatcherTrace.reportThrowable(e6, "c.s.a.u.eff2.com.ut.FileUtils", "gficon2", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
                    }
                }
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                        throw th;
                    } catch (IOException e7) {
                        CatcherTrace.reportThrowable(e7, "c.s.a.u.eff2.com.ut.FileUtils", "gficon2", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e7);
                        throw th;
                    }
                }
                throw th;
            }
        } catch (IOException e8) {
            CatcherTrace.reportThrowable(e8, "c.s.a.u.eff2.com.ut.FileUtils", "gficon2", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e8);
        }
    }

    public final String combineFilePath(String path1, String path2) {
        Intrinsics.checkNotNullParameter(path1, "path1");
        Intrinsics.checkNotNullParameter(path2, "path2");
        if (TextUtils.isEmpty(path1)) {
            path1 = "";
        }
        if (TextUtils.isEmpty(path2)) {
            path2 = "";
        }
        return Intrinsics.stringPlus(path1, path2);
    }

    public final long copyStream(InputStream source, OutputStream sink) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(sink, "sink");
        return copyStream(source, sink, 0L, null);
    }

    public final String addPathSuffix(String str, String suffix) {
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        if (str == null) {
            return null;
        }
        String separator = File.separator;
        Intrinsics.checkNotNullExpressionValue(separator, "separator");
        if (StringsKt__StringsJVMKt.endsWith$default(str, separator, false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(StringsKt___StringsKt.dropLast(str, 1));
            sb.append(suffix);
            sb.append((Object) separator);
            return StringBuilderCache.release(sb);
        }
        return Intrinsics.stringPlus(str, suffix);
    }

    public final File createFile(String str, boolean z) throws IOException {
        File file = null;
        if (str == null) {
            return null;
        }
        if (!TextUtils.isEmpty(str)) {
            file = new File(str);
            if (!file.exists()) {
                if (!z) {
                    file.mkdirs();
                } else {
                    try {
                        File parentFile = file.getParentFile();
                        if (parentFile != null && !parentFile.exists()) {
                            parentFile.mkdirs();
                        }
                        file.createNewFile();
                        return file;
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.eff2.com.ut.FileUtils", "cfi", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        return file;
                    }
                }
            }
        }
        return file;
    }

    public final long writeToExternal(InputStream inputStream, String str) {
        FileOutputStream fileOutputStream;
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        long length = 0;
        if (str == null) {
            return 0L;
        }
        synchronized (FileUtils.class) {
            File file = new File(str);
            if (!file.exists()) {
                INSTANCE.createFile(file.getPath(), true);
            }
            FileOutputStream fileOutputStream2 = null;
            try {
                try {
                    fileOutputStream = new FileOutputStream(file);
                } catch (Throwable th) {
                    th = th;
                    if (fileOutputStream2 == null) {
                        throw th;
                    }
                }
            } catch (Exception e) {
                e = e;
            }
            try {
                TotalLengthOutputStream totalLengthOutputStream = new TotalLengthOutputStream(fileOutputStream);
                INSTANCE.copyStream(inputStream, totalLengthOutputStream);
                totalLengthOutputStream.flush();
                totalLengthOutputStream.close();
                length = totalLengthOutputStream.getLength();
                try {
                    fileOutputStream.close();
                } catch (IOException e2) {
                    e = e2;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.eff2.com.ut.FileUtils", "wrtext2", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return length;
                }
            } catch (Exception e3) {
                e = e3;
                CatcherTrace.reportThrowable(e, "c.s.a.u.eff2.com.ut.FileUtils", "wrtext2", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                    } catch (IOException e4) {
                        e = e4;
                        CatcherTrace.reportThrowable(e, "c.s.a.u.eff2.com.ut.FileUtils", "wrtext2", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        return length;
                    }
                }
                return length;
            } finally {
                th = th;
                try {
                    fileOutputStream2.close();
                } catch (IOException e5) {
                    CatcherTrace.reportThrowable(e5, "c.s.a.u.eff2.com.ut.FileUtils", "wrtext2", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
                    throw th;
                }
            }
        }
        return length;
    }

    public final void unZip(String str, String str2) throws Throwable {
        File file;
        String canonicalDirPath;
        ZipInputStream zipInputStream;
        if (str != null && str2 != null) {
            Closeable closeable = null;
            try {
                try {
                    file = new File(str2);
                    if (file.exists()) {
                        removeDir(file);
                    }
                    canonicalDirPath = file.getCanonicalPath();
                    zipInputStream = new ZipInputStream(new BufferedInputStream(new FileInputStream(str)));
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Exception e) {
                e = e;
            }
            try {
                ZipEntry nextEntry = zipInputStream.getNextEntry();
                while (nextEntry != null) {
                    String szName = nextEntry.getName();
                    Intrinsics.checkNotNullExpressionValue(szName, "szName");
                    if (StringsKt__StringsKt.contains$default((CharSequence) szName, (CharSequence) "../", false, 2, (Object) null)) {
                        EPLog.INSTANCE.e("FileUtils", "file name contains illegal pattern with ..!");
                        zipInputStream.closeEntry();
                        nextEntry = zipInputStream.getNextEntry();
                    } else {
                        File file2 = new File(file, szName);
                        String canonicalDestPath = file2.getCanonicalPath();
                        Intrinsics.checkNotNullExpressionValue(canonicalDestPath, "canonicalDestPath");
                        Intrinsics.checkNotNullExpressionValue(canonicalDirPath, "canonicalDirPath");
                        if (StringsKt__StringsJVMKt.startsWith$default(canonicalDestPath, canonicalDirPath, false, 2, null)) {
                            if (nextEntry.isDirectory()) {
                                if (!file2.mkdirs()) {
                                    EPLog.INSTANCE.e("FileUtils", Intrinsics.stringPlus("mkdir failed! file name:", file2.getName()));
                                }
                                zipInputStream.closeEntry();
                                nextEntry = zipInputStream.getNextEntry();
                            } else {
                                File parentFile = file2.getParentFile();
                                if (parentFile != null && !parentFile.exists()) {
                                    if (!parentFile.mkdirs()) {
                                        EPLog.INSTANCE.e("FileUtils", Intrinsics.stringPlus("parent mkdir failed! file name:", parentFile.getName()));
                                    }
                                } else if (file2.exists() && !GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2)) {
                                    EPLog.INSTANCE.e("FileUtils", Intrinsics.stringPlus("delete file failed! file name:", file2.getName()));
                                }
                                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file2));
                                byte[] bArr = new byte[BUFFER_SIZE];
                                while (true) {
                                    int i = zipInputStream.read(bArr);
                                    if (i == -1) {
                                        break;
                                    } else {
                                        bufferedOutputStream.write(bArr, 0, i);
                                    }
                                }
                                bufferedOutputStream.flush();
                                bufferedOutputStream.close();
                                zipInputStream.closeEntry();
                                nextEntry = zipInputStream.getNextEntry();
                            }
                        } else {
                            throw new UnzipException(Intrinsics.stringPlus("Entry is outside of the target dir: ", nextEntry.getName()));
                        }
                    }
                }
                closeQuietly(zipInputStream);
            } catch (Exception e2) {
                e = e2;
                CatcherTrace.reportThrowable(e, "c.s.a.u.eff2.com.ut.FileUtils", "unz", "java/lang/Exception", ProfileManager.VERSION);
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                throw new UnzipException(message);
            } catch (Throwable th2) {
                th = th2;
                closeable = zipInputStream;
                closeQuietly(closeable);
                throw th;
            }
        }
    }

    public final long writeToExternal(String cache, String path) {
        long length;
        FileOutputStream fileOutputStream;
        Intrinsics.checkNotNullParameter(cache, "cache");
        Intrinsics.checkNotNullParameter(path, "path");
        synchronized (FileUtils.class) {
            File file = new File(path);
            if (!file.exists()) {
                INSTANCE.createFile(file.getPath(), true);
            }
            FileOutputStream fileOutputStream2 = null;
            try {
                try {
                    fileOutputStream = new FileOutputStream(file);
                } catch (Throwable th) {
                    th = th;
                    if (fileOutputStream2 == null) {
                        throw th;
                    }
                }
            } catch (Exception e) {
                e = e;
            }
            try {
                OutputStreamWriter outputStreamWriter = new OutputStreamWriter(fileOutputStream);
                try {
                    outputStreamWriter.write(cache);
                    outputStreamWriter.flush();
                    CloseableKt.closeFinally(outputStreamWriter, null);
                    length = cache.length();
                    try {
                        fileOutputStream.close();
                    } catch (IOException e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.eff2.com.ut.FileUtils", "wrtext2", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.eff2.com.ut.FileUtils", "wrtext2", "java/lang/Throwable", ProfileManager.VERSION);
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            th = th3;
                            CloseableKt.closeFinally(outputStreamWriter, th);
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        th = null;
                    }
                }
            } catch (Exception e3) {
                e = e3;
                CatcherTrace.reportThrowable(e, "c.s.a.u.eff2.com.ut.FileUtils", "wrtext2", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                    } catch (IOException e4) {
                        CatcherTrace.reportThrowable(e4, "c.s.a.u.eff2.com.ut.FileUtils", "wrtext2", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                    }
                }
                length = 0;
                return length;
            } finally {
                th = th;
                try {
                    fileOutputStream2.close();
                } catch (IOException e5) {
                    CatcherTrace.reportThrowable(e5, "c.s.a.u.eff2.com.ut.FileUtils", "wrtext2", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
                    throw th;
                }
            }
        }
        return length;
    }

    public final synchronized void rename(String str, String str2, boolean z) {
        if (str == null) {
            return;
        }
        if (str2 == null) {
            return;
        }
        rename(new File(str), new File(str2), true);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001a A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x001c A[Catch: all -> 0x004e, TRY_ENTER, TryCatch #0 {, blocks: (B:10:0x000b, B:12:0x0011, B:13:0x0014, B:17:0x001c, B:18:0x004d), top: B:22:0x000b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void rename(java.io.File r5, java.io.File r6, boolean r7) {
        /*
            r4 = this;
            monitor-enter(r4)
            if (r5 != 0) goto L5
            monitor-exit(r4)
            return
        L5:
            if (r6 != 0) goto L9
            monitor-exit(r4)
            return
        L9:
            if (r7 == 0) goto L14
            boolean r0 = r6.exists()     // Catch: java.lang.Throwable -> L4e
            if (r0 == 0) goto L14
            kotlin.io.FilesKt.deleteRecursively(r6)     // Catch: java.lang.Throwable -> L4e
        L14:
            boolean r0 = r5.renameTo(r6)     // Catch: java.lang.Throwable -> L4e
            if (r0 == 0) goto L1c
            monitor-exit(r4)
            return
        L1c:
            com.ss.android.ugc.effectmanager.common.logger.EPLog r3 = com.ss.android.ugc.effectmanager.common.logger.EPLog.INSTANCE     // Catch: java.lang.Throwable -> L4e
            java.lang.String r2 = "FileUtils"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L4e
            java.lang.String r0 = "rename "
            r1.append(r0)     // Catch: java.lang.Throwable -> L4e
            java.lang.String r0 = r5.getName()     // Catch: java.lang.Throwable -> L4e
            r1.append(r0)     // Catch: java.lang.Throwable -> L4e
            java.lang.String r0 = " to "
            r1.append(r0)     // Catch: java.lang.Throwable -> L4e
            java.lang.String r0 = r6.getName()     // Catch: java.lang.Throwable -> L4e
            r1.append(r0)     // Catch: java.lang.Throwable -> L4e
            java.lang.String r0 = " failed!"
            r1.append(r0)     // Catch: java.lang.Throwable -> L4e
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L4e
            r3.e(r2, r0)     // Catch: java.lang.Throwable -> L4e
            java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Throwable -> L4e
            r0.<init>()     // Catch: java.lang.Throwable -> L4e
            throw r0     // Catch: java.lang.Throwable -> L4e
        L4e:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.effectmanager.common.utils.FileUtils.rename(java.io.File, java.io.File, boolean):void");
    }

    public final synchronized void rename(String str, String str2, boolean z, boolean z2) {
        if (str == null) {
            return;
        }
        if (str2 == null) {
            return;
        }
        rename(new File(str), new File(str2), z, z2);
    }

    public final long copyStream(InputStream source, OutputStream sink, long j, DownloadListener downloadListener) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(sink, "sink");
        byte[] bArr = new byte[BUFFER_SIZE];
        int i = source.read(bArr);
        long j2 = 0;
        while (i > 0) {
            sink.write(bArr, 0, i);
            j2 += i;
            if (j2 < j && j > 0 && downloadListener != null) {
                downloadListener.onProgress((int) ((j2 / j) * 100), j);
            }
            i = source.read(bArr);
        }
        if (downloadListener != null) {
            downloadListener.onProgress(100, j);
        }
        return j2;
    }

    public final synchronized void rename(File file, File file2, boolean z, boolean z2) {
        if (file == null) {
            return;
        }
        if (file2 == null) {
            return;
        }
        if (z && !z2) {
            if (file2.exists()) {
                FilesKt__UtilsKt.deleteRecursively(file2);
            }
        }
        if (!file.renameTo(file2)) {
            if (z2 && z) {
                FilesKt__UtilsKt.deleteRecursively(file2);
                if (!file.renameTo(file2)) {
                    EPLog ePLog = EPLog.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("rename ");
                    sb.append((Object) file.getName());
                    sb.append(" to ");
                    sb.append((Object) file2.getName());
                    sb.append(" failed!");
                    ePLog.e("FileUtils", StringBuilderCache.release(sb));
                    throw new IOException();
                }
            } else {
                EPLog ePLog2 = EPLog.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("rename ");
                sb2.append((Object) file.getName());
                sb2.append(" to ");
                sb2.append((Object) file2.getName());
                sb2.append(" failed!");
                ePLog2.e("FileUtils", StringBuilderCache.release(sb2));
                throw new IOException();
            }
        }
    }
}
