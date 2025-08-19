package com.bytedance.ies.cutsame.util;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes30.dex */
public final class FileUtils {
    public static final FileUtils LIZ = new FileUtils();

    public static boolean LJI(String str) {
        String scheme;
        if (str == null || str.length() == 0) {
            return false;
        }
        try {
            Uri uri = Uri.parse(str);
            if (uri == null) {
                scheme = null;
            } else {
                scheme = uri.getScheme();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.cut1.uti.FileUtils", "isuri", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (Intrinsics.areEqual(MiPushMessage.KEY_CONTENT, scheme)) {
            return true;
        }
        return false;
    }

    public static String LJIIIIZZ(String filePath) {
        FileReader fileReader;
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        FileReader fileReader2 = null;
        try {
            try {
                fileReader = new FileReader(filePath);
            } catch (IOException e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
            fileReader = fileReader2;
        }
        try {
            String text = TextStreamsKt.readText(fileReader);
            fileReader.close();
            return text;
        } catch (IOException e2) {
            e = e2;
            fileReader2 = fileReader;
            CatcherTrace.reportThrowable(e, "c.b.ie.cut1.uti.FileUtils", "reaffi", "java/io/IOException", ProfileManager.VERSION);
            throw e;
        } catch (Throwable th2) {
            th = th2;
            if (fileReader != null) {
                fileReader.close();
            }
            throw th;
        }
    }

    public static boolean LJIIIZ(File file) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(file.getAbsolutePath());
        sb.append("_rename_to_tmp_when_");
        sb.append(System.currentTimeMillis());
        File file2 = new File(StringBuilderCache.release(sb));
        if (file.exists() && !file2.exists() && file.renameTo(file2)) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
    }

    public static MediaMetadataRetriever LJ(Context context, String filePath) throws SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            if (LJI(filePath)) {
                mediaMetadataRetriever.setDataSource(context, Uri.parse(filePath));
                return mediaMetadataRetriever;
            }
            mediaMetadataRetriever.setDataSource(filePath);
            return mediaMetadataRetriever;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.cut1.uti.FileUtils", "gmedmet4ret8", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return mediaMetadataRetriever;
        }
    }

    public static boolean LJII(String dir, boolean z) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        File file = new File(dir);
        if (file.exists()) {
            if (file.isDirectory()) {
                return true;
            }
            if (!z || LJIIIZ(file)) {
                return false;
            }
        }
        return file.mkdirs();
    }

    public static void LIZ(File srcFile, File destFile) {
        Intrinsics.checkNotNullParameter(srcFile, "srcFile");
        Intrinsics.checkNotNullParameter(destFile, "destFile");
        if ((destFile.exists() || destFile.mkdirs()) && srcFile.exists() && srcFile.listFiles() != null) {
            File[] fileArrListFiles = srcFile.listFiles();
            Intrinsics.checkNotNullExpressionValue(fileArrListFiles, "srcFile.listFiles()");
            int i = 0;
            if (fileArrListFiles.length != 0) {
                File[] fileArrListFiles2 = srcFile.listFiles();
                Intrinsics.checkNotNullExpressionValue(fileArrListFiles2, "srcFile.listFiles()");
                int length = fileArrListFiles2.length;
                while (i < length) {
                    File file = fileArrListFiles2[i];
                    i++;
                    File file2 = new File(destFile.getAbsolutePath(), file.getName());
                    if (file.isFile()) {
                        FilesKt__FileReadWriteKt.writeBytes(file2, FilesKt__FileReadWriteKt.readBytes(file));
                    } else if (!file2.exists() && !file2.mkdir()) {
                        return;
                    } else {
                        LIZ(file, file2);
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, androidx.exifinterface.media.ExifInterface] */
    public static ExifInterface LIZJ(Context context, String filepath) {
        Intrinsics.checkNotNullParameter(filepath, "filepath");
        if (context == null) {
            return null;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        try {
            if (Build.VERSION.SDK_INT >= 24 && LJI(filepath)) {
                Uri uri = Uri.parse(filepath);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(filepath)");
                LIZLLL(context, uri, new ALambdaS919S0100000_35(objectRef, (Ref.ObjectRef<ExifInterface>) 109));
            } else {
                objectRef.element = new ExifInterface(filepath);
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.cut1.uti.FileUtils", "getExifInterface", "java/io/IOException", ProfileManager.VERSION);
        }
        return (ExifInterface) objectRef.element;
    }

    public static boolean LJFF(Context context, String str) throws IOException {
        if (str == null || str.length() == 0) {
            return false;
        }
        if (LJI(str)) {
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(filePath)");
            if (context != null) {
                try {
                    AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = context.getContentResolver().openAssetFileDescriptor(uri, "r");
                    if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                        try {
                            assetFileDescriptorOpenAssetFileDescriptor.close();
                            return true;
                        } catch (IOException e) {
                            CatcherTrace.reportThrowable(e, "c.b.ie.cut1.uti.FileUtils", "isUriExists", "java/io/IOException", ProfileManager.VERSION);
                            return true;
                        }
                    }
                } catch (FileNotFoundException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.ie.cut1.uti.FileUtils", "isUriExists", "java/io/FileNotFoundException", ProfileManager.VERSION);
                }
            }
            return false;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        File file = new File(str);
        if (!file.isFile() || !file.exists() || file.length() <= 0) {
            return false;
        }
        return true;
    }

    public static void LIZLLL(Context context, Uri uri, Function1 block) throws IOException {
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        FileDescriptor fileDescriptor;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(block, "block");
        if (context == null) {
            return;
        }
        try {
            parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                fileDescriptor = null;
            } else {
                try {
                    try {
                        fileDescriptor = parcelFileDescriptorOpenFileDescriptor.getFileDescriptor();
                    } catch (IOException e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.b.ie.cut1.uti.FileUtils", "getFileDescriptor", "java/io/IOException", ProfileManager.VERSION);
                        block.invoke(null);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        if (parcelFileDescriptorOpenFileDescriptor == null) {
                            return;
                        }
                        parcelFileDescriptorOpenFileDescriptor.close();
                    }
                } catch (Throwable th) {
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        try {
                            parcelFileDescriptorOpenFileDescriptor.close();
                            throw th;
                        } catch (IOException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.ie.cut1.uti.FileUtils", "getFileDescriptor", "java/io/IOException", ProfileManager.VERSION);
                            throw th;
                        }
                    }
                    throw th;
                }
            }
            block.invoke(fileDescriptor);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                return;
            }
        } catch (IOException e3) {
            e = e3;
            parcelFileDescriptorOpenFileDescriptor = null;
        }
        try {
            parcelFileDescriptorOpenFileDescriptor.close();
        } catch (IOException e4) {
            CatcherTrace.reportThrowable(e4, "c.b.ie.cut1.uti.FileUtils", "getFileDescriptor", "java/io/IOException", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.os.ParcelFileDescriptor] */
    /* JADX WARN: Type inference failed for: r5v1, types: [kotlin.Unit] */
    public static Bitmap LIZIZ(Context context, BitmapFactory.Options options, String str) throws Throwable {
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        Unit unit;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFileDescriptor;
        boolean z;
        Intrinsics.checkNotNullParameter(options, "options");
        Object obj = 0;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = null;
        Unit unit2 = null;
        if (context == null) {
            return null;
        }
        boolean z2 = false;
        if (str != null) {
            if (str.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                z2 = true;
            }
        }
        if (z2) {
            return null;
        }
        try {
            if (LJI(str)) {
                try {
                    ContentResolver contentResolver = context.getContentResolver();
                    if (contentResolver != null) {
                        parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(Uri.parse(str), "r");
                    } else {
                        parcelFileDescriptorOpenFileDescriptor = null;
                    }
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        try {
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFileDescriptor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), null, options);
                        } catch (Exception e) {
                            e = e;
                            CatcherTrace.reportThrowable(e, "c.b.ie.cut1.uti.FileUtils", "decodeOptions", "java/lang/Exception", ProfileManager.VERSION);
                            if (parcelFileDescriptorOpenFileDescriptor == null) {
                                unit = null;
                            } else {
                                try {
                                    parcelFileDescriptorOpenFileDescriptor.close();
                                    unit = Unit.INSTANCE;
                                } catch (Throwable th) {
                                    return null;
                                }
                            }
                            Result.m1866constructorimpl(unit);
                            return null;
                        }
                    } else {
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFileDescriptor = null;
                    }
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        try {
                            parcelFileDescriptorOpenFileDescriptor.close();
                            unit2 = Unit.INSTANCE;
                        } catch (Throwable th2) {
                            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFileDescriptor;
                        }
                    }
                    Result.m1866constructorimpl(unit2);
                    return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFileDescriptor;
                } catch (Exception e2) {
                    e = e2;
                    parcelFileDescriptorOpenFileDescriptor = null;
                } catch (Throwable th3) {
                    th = th3;
                    if (0 != 0) {
                        try {
                            obj.close();
                            obj = Unit.INSTANCE;
                        } finally {
                            CatcherTrace.reportThrowable(th, "c.b.ie.cut1.uti.FileUtils", "decodeOptions", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                    Result.m1866constructorimpl(obj);
                    throw th;
                }
            } else {
                try {
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str, options);
                    return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile;
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.ie.cut1.uti.FileUtils", "decodeOptions", "java/lang/Exception", ProfileManager.VERSION);
                    return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile;
                }
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }
}
