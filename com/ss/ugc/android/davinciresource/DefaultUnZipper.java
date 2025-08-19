package com.ss.ugc.android.davinciresource;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.android.davinciresource.jni.DAVUnZipFunc;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes3.dex */
public final class DefaultUnZipper extends DAVUnZipFunc {
    public static final DefaultUnZipper INSTANCE = new DefaultUnZipper();

    private final boolean deleteFile(File file) {
        if (file.isDirectory()) {
            String[] list = file.list();
            if (list != null && ArraysKt___ArraysKt.getIndices(list) != null) {
                for (String str : list) {
                    if (!deleteFile(new File(file, str))) {
                        return false;
                    }
                }
            } else {
                return true;
            }
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
    }

    private final boolean isSafe(ZipEntry zipEntry) {
        String name;
        if (zipEntry == null || (name = zipEntry.getName()) == null || name.length() == 0) {
            return false;
        }
        String name2 = zipEntry.getName();
        Intrinsics.checkExpressionValueIsNotNull(name2, "name");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("..");
        sb.append(File.separator);
        if (StringsKt__StringsKt.contains$default((CharSequence) name2, (CharSequence) StringBuilderCache.release(sb), false, 2, (Object) null)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean renameFile(String str, String str2) {
        File file = new File(str2);
        if (file.exists()) {
            INSTANCE.deleteFile(file);
        }
        File file2 = new File(str);
        File file3 = new File(str2);
        if (!file2.exists()) {
            return false;
        }
        return file2.renameTo(file3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.util.zip.ZipEntry] */
    @JvmStatic
    public static final String unzip(File file, File file2) throws Exception {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            String absolutePath = file2.getAbsolutePath();
            ZipInputStream zipInputStream = new ZipInputStream(fileInputStream);
            Throwable th = null;
            try {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                while (true) {
                    ?? nextEntry = zipInputStream.getNextEntry();
                    objectRef.element = nextEntry;
                    if (nextEntry != 0) {
                        DefaultUnZipper defaultUnZipper = INSTANCE;
                        if (defaultUnZipper.isSafe(nextEntry)) {
                            ZipEntry zipEntry = (ZipEntry) objectRef.element;
                            if (zipEntry == null) {
                                Intrinsics.throwNpe();
                            }
                            if (zipEntry.isDirectory()) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(absolutePath);
                                sb.append(File.separator);
                                ZipEntry zipEntry2 = (ZipEntry) objectRef.element;
                                if (zipEntry2 == null) {
                                    Intrinsics.throwNpe();
                                }
                                sb.append(zipEntry2.getName());
                                new File(StringBuilderCache.release(sb)).mkdirs();
                            } else {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(absolutePath);
                                sb2.append(File.separator);
                                ZipEntry zipEntry3 = (ZipEntry) objectRef.element;
                                if (zipEntry3 == null) {
                                    Intrinsics.throwNpe();
                                }
                                sb2.append(zipEntry3.getName());
                                File file3 = new File(StringBuilderCache.release(sb2));
                                File parentFile = file3.getParentFile();
                                if (parentFile != null && !parentFile.exists()) {
                                    parentFile.mkdirs();
                                } else if (file3.exists()) {
                                    defaultUnZipper.deleteFile(file3);
                                } else {
                                    file3.createNewFile();
                                }
                                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file3));
                                try {
                                    new Ref.IntRef();
                                    byte[] bArr = new byte[2048];
                                    while (true) {
                                        int i = zipInputStream.read(bArr);
                                        if (i == -1) {
                                            break;
                                        }
                                        bufferedOutputStream.write(bArr, 0, i);
                                    }
                                    bufferedOutputStream.flush();
                                    CloseableKt.closeFinally(bufferedOutputStream, null);
                                } finally {
                                    th = th;
                                }
                            }
                        }
                    } else {
                        CloseableKt.closeFinally(zipInputStream, null);
                        String absolutePath2 = file2.getAbsolutePath();
                        Intrinsics.checkExpressionValueIsNotNull(absolutePath2, "destFile.absolutePath");
                        return absolutePath2;
                    }
                }
            } catch (Throwable th2) {
                try {
                    CatcherTrace.reportThrowable(th2, "c.s.u.a.davinciresource.DefaultUnZipper", "unz", "java/lang/Throwable", ProfileManager.VERSION);
                } catch (Throwable th3) {
                    th = th3;
                }
                try {
                    throw th2;
                } catch (Throwable th4) {
                    th = th4;
                    th = th2;
                    CloseableKt.closeFinally(zipInputStream, th);
                    throw th;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.a.davinciresource.DefaultUnZipper", "unz", "java/lang/Exception", ProfileManager.VERSION);
            INSTANCE.deleteFile(file2);
            if (!(e instanceof IOException)) {
                throw new IOException("Error when decompressing zip file.", e);
            }
            throw e;
        }
    }

    @Override // com.ss.ugc.android.davinciresource.jni.DAVUnZipFunc
    public boolean unZip(String str, String str2, boolean z) {
        boolean zRenameFile = false;
        if (str != null && !StringsKt__StringsKt.isBlank(str) && str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
            new StringBuilder();
            File file = new File(O.C(str2, "_temp"));
            if (file.exists()) {
                deleteFile(file);
            }
            try {
                unzip(new File(str), file);
                String absolutePath = file.getAbsolutePath();
                Intrinsics.checkExpressionValueIsNotNull(absolutePath, "unzipTemp.absolutePath");
                zRenameFile = renameFile(absolutePath, str2);
                if (z) {
                    deleteFile(new File(str));
                    return zRenameFile;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.a.davinciresource.DefaultUnZipper", "unz", "java/lang/Exception", ProfileManager.VERSION);
                e.getMessage();
            }
        }
        return zRenameFile;
    }
}
