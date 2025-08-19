package com.ttnet.org.chromium.base;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ttnet.org.chromium.base.FileUtils;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.Locale;

/* loaded from: classes3.dex */
public class FileUtils {
    public static Function<String, Boolean> DELETE_ALL = new Function() { // from class: X.0HJ4
        @Override // com.ttnet.org.chromium.base.Function
        public final Object apply(Object obj) {
            return FileUtils.lambda$static$0((String) obj);
        }
    };

    public interface Natives {
        String getAbsoluteFilePath(String str);
    }

    public static /* synthetic */ Boolean lambda$static$0(String str) {
        return Boolean.TRUE;
    }

    public static String getAbsoluteFilePath(String str) {
        return FileUtilsJni.get().getAbsoluteFilePath(str);
    }

    public static byte[] readStream(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        copyStream(inputStream, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public static String getExtension(String str) {
        int iLastIndexOf = str.lastIndexOf(47);
        int iLastIndexOf2 = str.lastIndexOf(46);
        if (iLastIndexOf >= iLastIndexOf2) {
            return "";
        }
        return str.substring(iLastIndexOf2 + 1).toLowerCase(Locale.US);
    }

    public static long getFileSizeBytes(File file) {
        long fileSizeBytes = 0;
        if (file == null) {
            return 0L;
        }
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                return 0L;
            }
            for (File file2 : fileArrListFiles) {
                fileSizeBytes += getFileSizeBytes(file2);
            }
            return fileSizeBytes;
        }
        return file.length();
    }

    public static Uri getUriForFile(File file) {
        Uri contentUriFromFile;
        try {
            contentUriFromFile = ContentUriUtils.getContentUriFromFile(file);
        } catch (IllegalArgumentException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Could not create content uri: ");
            sb.append(e);
            Log.e("FileUtils", StringBuilderCache.release(sb), new Object[0]);
            contentUriFromFile = null;
        }
        if (contentUriFromFile == null) {
            return Uri.fromFile(file);
        }
        return contentUriFromFile;
    }

    public static void copyStream(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[8192];
        while (true) {
            int i = inputStream.read(bArr);
            if (i != -1) {
                outputStream.write(bArr, 0, i);
            } else {
                return;
            }
        }
    }

    public static void batchDeleteFiles(List<String> list, Function<String, Boolean> function) {
        for (String str : list) {
            if (function == null || function.apply(str).booleanValue()) {
                if (ContentUriUtils.isContentUri(str)) {
                    ContentUriUtils.delete(str);
                } else {
                    File file = new File(str);
                    if (file.exists()) {
                        recursivelyDeleteFile(file, function);
                    }
                }
            }
        }
    }

    public static void copyStreamToFile(InputStream inputStream, File file) throws IOException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(file.getPath());
        sb.append(".tmp");
        File file2 = new File(StringBuilderCache.release(sb));
        FileOutputStream fileOutputStream = new FileOutputStream(file2);
        try {
            Log.i("FileUtils", "Writing to %s", file);
            copyStream(inputStream, fileOutputStream);
            fileOutputStream.close();
            if (file2.renameTo(file)) {
            } else {
                throw new IOException();
            }
        } catch (Throwable th) {
            try {
                fileOutputStream.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    public static boolean recursivelyDeleteFile(File file, Function<String, Boolean> function) {
        File[] fileArrListFiles;
        if (!file.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            return true;
        }
        if (function != null && !function.apply(file.getPath()).booleanValue()) {
            return true;
        }
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                recursivelyDeleteFile(file2, function);
            }
        }
        boolean zCom_ss_android_ugc_aweme_lancet_FileLancet_delete = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        if (!zCom_ss_android_ugc_aweme_lancet_FileLancet_delete) {
            Log.e("FileUtils", "Failed to delete: %s", file);
        }
        return zCom_ss_android_ugc_aweme_lancet_FileLancet_delete;
    }

    public static Bitmap queryBitmapFromContentProvider(Context context, Uri uri) throws IOException {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
            try {
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Null ParcelFileDescriptor from uri ");
                    sb.append(uri);
                    Log.w("FileUtils", StringBuilderCache.release(sb), new Object[0]);
                    return null;
                }
                FileDescriptor fileDescriptor = parcelFileDescriptorOpenFileDescriptor.getFileDescriptor();
                if (fileDescriptor == null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Null FileDescriptor from uri ");
                    sb2.append(uri);
                    Log.w("FileUtils", StringBuilderCache.release(sb2), new Object[0]);
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return null;
                }
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFileDescriptor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFileDescriptor(fileDescriptor);
                if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFileDescriptor == null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Failed to decode image from uri ");
                    sb3.append(uri);
                    Log.w("FileUtils", StringBuilderCache.release(sb3), new Object[0]);
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return null;
                }
                parcelFileDescriptorOpenFileDescriptor.close();
                return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFileDescriptor;
            } finally {
            }
        } catch (IOException unused) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("IO exception when reading uri ");
            sb4.append(uri);
            Log.w("FileUtils", StringBuilderCache.release(sb4), new Object[0]);
            return null;
        }
    }
}
