package com.bytedance.android.ug;

import O.O;
import X.C1267290iyS;
import X.C1267310iyU;
import X.C1267350iyY;
import X.C1900340zRV;
import X.C483580Ir3;
import android.app.Activity;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import bytedance.io.BdFile;
import bytedance.io.BdFileSystem;
import bytedance.io.BdMediaItem;
import bytedance.util.BdFileUtils;
import bytedance.util.DtfsUtils;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.content.provider.ContentResolverEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt;
import com.ss.android.ugc.aweme.video.FileHelper;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes32.dex */
public final class UGFileUtilsKt {
    public static final Context context = AppContextManager.INSTANCE.getApplicationContext();
    public static List<String> dirPrefix = CollectionsKt__CollectionsKt.mutableListOf("/share");

    public static final Context getContext() {
        return context;
    }

    public static final List<String> getDirPrefix() {
        return dirPrefix;
    }

    public static final boolean checkPermission() {
        return hasReadPermission(context);
    }

    public static final boolean isAndroidQOrLater() {
        if (Build.VERSION.SDK_INT >= 29) {
            return true;
        }
        return false;
    }

    public static final long getSDAvailableSize() {
        if (!isSdcardWritable()) {
            return FileHelper.LJIILJJIL();
        }
        return BdFileSystem.LJII(context);
    }

    public static final List<String> getStorePermissionList() {
        if (TargetSdkAdaptKt.needAdaptToTarget33()) {
            return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_AUDIO"});
        }
        return CollectionsKt__CollectionsJVMKt.listOf("android.permission.WRITE_EXTERNAL_STORAGE");
    }

    public static final boolean isSdcardWritable() {
        if (!storageExpSwitch(false)) {
            return FileHelper.LJIILLIIL();
        }
        try {
            return Intrinsics.areEqual("mounted", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ug.ugf", "issdcwri", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static final void throwExceptionSafety(Exception exc) {
    }

    public static final boolean checkFileExists(String str) {
        return checkFileExists(str, false);
    }

    public static final void setDirPrefix(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        dirPrefix = list;
    }

    public static final boolean ensureDirExists(File file) {
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.exists();
    }

    public static final String mediaUriToPath(Uri uri) {
        String strConvertUriToPath = BdFileUtils.convertUriToPath(context, uri);
        if (strConvertUriToPath == null) {
            return "";
        }
        return strConvertUriToPath;
    }

    public static final boolean storageExpSwitch(boolean z) {
        if (!isAndroidQOrLater() && z) {
            return false;
        }
        return true;
    }

    public static final boolean checkFileExists(BdFile bdFile) {
        if (bdFile == null) {
            return false;
        }
        if (!storageExpSwitch(false)) {
            return bdFile.exists();
        }
        return bdFile.exists();
    }

    public static final void closeQuietly(InputStream inputStream) throws IOException {
        if (inputStream == null) {
            return;
        }
        try {
            inputStream.close();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ug.ugf", "cloqui1", "java/io/IOException", ProfileManager.VERSION);
        }
    }

    public static final InputStream getBitMapStream(Uri uri) {
        if (uri != null && !Intrinsics.areEqual(uri, Uri.EMPTY)) {
            try {
                return BdFileSystem.getInputStream(context, uri);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ug.ugf", "gbit2mastr1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }

    public static final File getFilesDir(Context context2) {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_isExternalStorageEmulated()) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context2);
        }
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context2, null);
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir != null) {
            ensureDirExists(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir);
            return fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context2);
    }

    public static final boolean hasCachePrefix(String str) {
        Iterator<String> it = dirPrefix.iterator();
        while (it.hasNext()) {
            if (StringsKt__StringsJVMKt.startsWith$default(str, it.next(), false, 2, null)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean checkFileExists(Uri uri) {
        if (uri == null) {
            return false;
        }
        if (!storageExpSwitch(false)) {
            String string = uri.toString();
            if (string == null || string.length() <= 8) {
                return false;
            }
            return new File(BdFileUtils.convertUriToPath(context, uri)).exists();
        }
        return BdFileSystem.isUriExists(context, uri);
    }

    public static final void closeQuietly(OutputStream outputStream) throws IOException {
        if (outputStream == null) {
            return;
        }
        try {
            outputStream.close();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ug.ugf", "cloqui1", "java/io/IOException", ProfileManager.VERSION);
        }
    }

    public static final void createExternalDir(String str) {
        try {
            if (new BdFile(str).getParentFile().exists()) {
                return;
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ug.ugf", "cext2dir", "java/io/IOException", ProfileManager.VERSION);
        }
        if (storageExpSwitch(false) && isExternalMediaPath(str)) {
            new StringBuilder();
            str = O.C(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getPath(), File.separator, str);
        }
        createParentDir(str);
    }

    public static final File createParentDir(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                BdFile bdFile = new BdFile(str);
                if (!bdFile.exists()) {
                    BdFile parentFile = bdFile.getParentFile();
                    if (!parentFile.exists()) {
                        parentFile.mkdirs();
                        return null;
                    }
                    return null;
                }
                return null;
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ug.ugf", "cpar4dir", "java/io/IOException", ProfileManager.VERSION);
                CrashlyticsWrapper.log(6, "UGFileUtils", O.C("createParentDir() 异常；ex = ", e.getLocalizedMessage()));
                return null;
            }
        }
        return null;
    }

    public static final Bitmap getExternalBitmap(Uri uri) {
        if (uri != null && !Intrinsics.areEqual(uri, Uri.EMPTY)) {
            try {
                return MediaStore.Images.Media.getBitmap(context.getContentResolver(), uri);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ug.ugf", "gext2bit", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }

    public static final boolean hasReadPermission(Context context2) {
        Intrinsics.checkNotNullParameter(context2, "context");
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            if (ContextCompat.checkSelfPermission(context2, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") == 0) {
                return true;
            }
            return false;
        }
        if (i >= 33) {
            if (ContextCompat.checkSelfPermission(context2, "android.permission.READ_MEDIA_IMAGES") == 0 && ContextCompat.checkSelfPermission(context2, "android.permission.READ_MEDIA_VIDEO") == 0 && ContextCompat.checkSelfPermission(context2, "android.permission.READ_MEDIA_AUDIO") == 0) {
                return true;
            }
            return false;
        }
        if (ContextCompat.checkSelfPermission(context2, "android.permission.READ_EXTERNAL_STORAGE") == 0) {
            return true;
        }
        return false;
    }

    public static final boolean isAbsExternalMediaPath(String str) {
        String path = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        if (!StringsKt__StringsJVMKt.startsWith$default(str, path, false, 2, null)) {
            String path2 = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES).getPath();
            Intrinsics.checkNotNullExpressionValue(path2, "getPath(...)");
            if (!StringsKt__StringsJVMKt.startsWith$default(str, path2, false, 2, null)) {
                return false;
            }
        }
        return true;
    }

    public static final boolean isAbsExternalPath(String str) {
        String path = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        if (!StringsKt__StringsJVMKt.startsWith$default(str, path, false, 2, null)) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getPath());
        sb.append("/Android");
        if (StringsKt__StringsJVMKt.startsWith$default(str, StringBuilderCache.release(sb), false, 2, null)) {
            return false;
        }
        return true;
    }

    public static final boolean isExternalMediaPath(String str) {
        StringBuilder sb = StringBuilderCache.get();
        String str2 = File.separator;
        sb.append(str2);
        sb.append("DCIM");
        if (!StringsKt__StringsJVMKt.startsWith$default(str, StringBuilderCache.release(sb), false, 2, null)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str2);
            sb2.append("Pictures");
            if (!StringsKt__StringsJVMKt.startsWith$default(str, StringBuilderCache.release(sb2), false, 2, null)) {
                return false;
            }
        }
        return true;
    }

    public static final boolean isAbsSandboxPath(String str) {
        String path;
        String path2;
        String string = StringsKt__StringsKt.trim((CharSequence) str).toString();
        Context context2 = context;
        String path3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context2).getPath();
        Intrinsics.checkNotNullExpressionValue(path3, "getPath(...)");
        if (!StringsKt__StringsJVMKt.startsWith$default(string, path3, false, 2, null)) {
            String path4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context2).getPath();
            Intrinsics.checkNotNullExpressionValue(path4, "getPath(...)");
            if (!StringsKt__StringsJVMKt.startsWith$default(string, path4, false, 2, null)) {
                File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context2);
                String str2 = " ";
                if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir == null || (path = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getPath()) == null) {
                    path = " ";
                }
                if (!StringsKt__StringsJVMKt.startsWith$default(string, path, false, 2, null)) {
                    File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context2, null);
                    if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir != null && (path2 = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.getPath()) != null) {
                        str2 = path2;
                    }
                    if (!StringsKt__StringsJVMKt.startsWith$default(string, str2, false, 2, null)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public static final String readFileMagicNumber(String str) throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(str);
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            String hexString = Integer.toHexString((((((fileInputStream.read() << 8) ^ fileInputStream.read()) << 8) ^ fileInputStream.read()) << 8) ^ fileInputStream.read());
            closeQuietly(fileInputStream);
            return hexString;
        } catch (Exception e2) {
            e = e2;
            fileInputStream2 = fileInputStream;
            CatcherTrace.reportThrowable(e, "c.b.a.ug.ugf", "reafimagnum", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log(4, "UGFileUtils", "读取文件类型失败");
            closeQuietly(fileInputStream2);
            return "";
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            closeQuietly(fileInputStream2);
            throw th;
        }
    }

    public static final String getExternalStorageDirectory(String str, boolean z) {
        return getExternalStorageDirectory(str, z, false);
    }

    public static final String getFileType(String str, boolean z) {
        if (str != null && str.length() != 0) {
            return readFileMagicNumber(convertPathWithExperiment(str, z));
        }
        return "";
    }

    public static final long fileLength(String str, boolean z) {
        if (str != null && str.length() != 0) {
            String strConvertPathWithExperiment = convertPathWithExperiment(str, z);
            try {
                if (!storageExpSwitch(z)) {
                    return new File(strConvertPathWithExperiment).length();
                }
                return new BdFile(strConvertPathWithExperiment).length();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ug.ugf", "filen", "java/io/IOException", ProfileManager.VERSION);
            }
        }
        return 0L;
    }

    public static final boolean checkFileExists(String str, boolean z) {
        if (str != null && str.length() != 0) {
            String strConvertPathWithExperiment = convertPathWithExperiment(str, z);
            if (!storageExpSwitch(z)) {
                if (TextUtils.isEmpty(strConvertPathWithExperiment)) {
                    return false;
                }
                return new File(strConvertPathWithExperiment).exists();
            }
            try {
                if (isExternalMediaPath(strConvertPathWithExperiment)) {
                    if (!TextUtils.isEmpty(strConvertPathWithExperiment)) {
                        new StringBuilder();
                        return new BdFile(O.C(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getPath(), strConvertPathWithExperiment)).exists();
                    }
                } else if (!TextUtils.isEmpty(strConvertPathWithExperiment)) {
                    return new BdFile(strConvertPathWithExperiment).exists();
                }
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ug.ugf", "chfiexi2", "java/io/IOException", ProfileManager.VERSION);
                CrashlyticsWrapper.log(6, "UGFileUtils", O.C("checkFileExists() 异常；ex = ", e.getLocalizedMessage()));
            }
        }
        return false;
    }

    public static final boolean createSandboxFile(String str, String str2) throws IOException {
        try {
            new StringBuilder();
            BdFile bdFile = new BdFile(O.C(str, File.separator, str2));
            if (bdFile.exists()) {
                return true;
            }
            if (bdFile.isDirectory()) {
                bdFile.mkdirs();
                return true;
            }
            BdFile parentFile = bdFile.getParentFile();
            if (!parentFile.exists()) {
                parentFile.mkdirs();
            }
            bdFile.createNewFile();
            return true;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ug.ugf", "csanfi", "java/io/IOException", ProfileManager.VERSION);
            CrashlyticsWrapper.log(4, "UGFileUtils", O.C("创建文件失败， ex = ", e.getLocalizedMessage()));
            return false;
        }
    }

    public static final InputStream getExternalInputStream(String str, TokenCert tokenCert) {
        try {
            if (isExternalMediaPath(str)) {
                return BdFileSystem.getInputStream(context, createUri(str, false, tokenCert));
            }
            return new C1267310iyU(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ug.ugf", "gext2inpstr1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("获取输入流失败 ");
            sb.append(e.getMessage());
            sb.append(' ');
            sb.append(str);
            sb.append(' ');
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            sb.append(Unit.INSTANCE);
            CrashlyticsWrapper.log(4, "UGFileUtils", StringBuilderCache.release(sb));
            return null;
        }
    }

    public static final String getFileName(String str, boolean z) {
        boolean z2;
        File bdFile;
        if (str != null) {
            if (str.length() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                String strConvertPathWithExperiment = convertPathWithExperiment(str, z);
                try {
                    if (!storageExpSwitch(z)) {
                        bdFile = new File(strConvertPathWithExperiment);
                    } else {
                        bdFile = new BdFile(strConvertPathWithExperiment);
                    }
                    if (!bdFile.isDirectory()) {
                        String strSubstring = strConvertPathWithExperiment.substring(StringsKt__StringsKt.lastIndexOf$default((CharSequence) strConvertPathWithExperiment, File.separatorChar, 0, false, 6, (Object) null) + 1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        return strSubstring;
                    }
                    return strConvertPathWithExperiment;
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.ug.ugf", "gfina", "java/io/IOException", ProfileManager.VERSION);
                }
            }
        }
        return "";
    }

    public static final String getFilePath(String str, boolean z) {
        boolean z2;
        File bdFile;
        if (str != null) {
            if (str.length() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                String strConvertPathWithExperiment = convertPathWithExperiment(str, z);
                try {
                    if (!storageExpSwitch(z)) {
                        bdFile = new File(strConvertPathWithExperiment);
                    } else {
                        bdFile = new BdFile(strConvertPathWithExperiment);
                    }
                    if (!bdFile.isDirectory()) {
                        String strSubstring = strConvertPathWithExperiment.substring(0, StringsKt__StringsKt.lastIndexOf$default((CharSequence) strConvertPathWithExperiment, File.separatorChar, 0, false, 6, (Object) null));
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        return strSubstring;
                    }
                    return strConvertPathWithExperiment;
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.ug.ugf", "gfipat", "java/io/IOException", ProfileManager.VERSION);
                }
            }
        }
        return "";
    }

    public static final boolean removeFile(String str, boolean z) {
        if (str != null && str.length() != 0) {
            String strConvertPathWithExperiment = convertPathWithExperiment(str, z);
            if (!storageExpSwitch(z)) {
                return FileHelper.LJIJJ(strConvertPathWithExperiment);
            }
            if (isExternalMediaPath(strConvertPathWithExperiment)) {
                throwExceptionSafety(new Exception("沙盒外文件不可删除"));
                return false;
            }
            try {
                BdFile bdFile = new BdFile(strConvertPathWithExperiment);
                if (bdFile.isDirectory()) {
                    BdFile[] bdFileArrListFiles = new BdFile(strConvertPathWithExperiment).listFiles();
                    Intrinsics.checkNotNullExpressionValue(bdFileArrListFiles, "listFiles(...)");
                    BdFileSystem.LJI(ArraysKt___ArraysKt.toList(bdFileArrListFiles));
                    return true;
                }
                BdFileSystem.LIZ.getClass();
                C1267290iyS.LIZ(bdFile).delete();
                return true;
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ug.ugf", "remfi", "java/io/IOException", ProfileManager.VERSION);
            }
        }
        return false;
    }

    public static final String convertPathWithExperiment(String str, boolean z) {
        String separator = File.separator;
        Intrinsics.checkNotNullExpressionValue(separator, "separator");
        if (!StringsKt__StringsJVMKt.startsWith$default(str, separator, false, 2, null)) {
            throwExceptionSafety(new Exception("路径格式不正确,请使用/作为开头"));
            return "";
        }
        if (z && !isAndroidQOrLater()) {
            return str;
        }
        if (isAbsExternalPath(str) && !isAbsExternalMediaPath(str)) {
            throwExceptionSafety(new Exception("不允许在沙盒外非DCIM和PICTURES目录读写文件。"));
            return "";
        }
        if (!storageExpSwitch(z)) {
            if (!isAbsSandboxPath(str) && !isAbsExternalMediaPath(str)) {
                if (isExternalMediaPath(str)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getPath());
                    sb.append(str);
                    return StringBuilderCache.release(sb);
                }
                return String.valueOf(getExternalStorageDirectory(str, true, z));
            }
            return str;
        }
        if (!isAbsExternalMediaPath(str)) {
            return str;
        }
        String strSubstring = str.substring(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getPath().length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final String getStorageDir(String str, boolean z) {
        String path;
        if (str != null && str.length() != 0) {
            String path2 = null;
            if (!storageExpSwitch(false)) {
                StringBuilder sb = StringBuilderCache.get();
                File filesDir = getFilesDir(context);
                if (filesDir != null) {
                    path2 = filesDir.getPath();
                }
                sb.append(path2);
                sb.append(str);
                return StringBuilderCache.release(sb);
            }
            if (hasCachePrefix(str)) {
                if (z) {
                    Context context2 = context;
                    File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context2);
                    if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir != null && (path = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getPath()) != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(path);
                        sb2.append(str);
                        String strRelease = StringBuilderCache.release(sb2);
                        if (strRelease != null) {
                            return strRelease;
                        }
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    File filesDir2 = getFilesDir(context2);
                    if (filesDir2 != null) {
                        path2 = filesDir2.getPath();
                    }
                    sb3.append(path2);
                    sb3.append(str);
                    return StringBuilderCache.release(sb3);
                }
                StringBuilder sb4 = StringBuilderCache.get();
                File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context);
                if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir != null) {
                    path2 = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir.getPath();
                }
                sb4.append(path2);
                sb4.append(str);
                return StringBuilderCache.release(sb4);
            }
            if (z) {
                StringBuilder sb5 = StringBuilderCache.get();
                File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, null);
                if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir != null) {
                    path2 = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.getPath();
                }
                sb5.append(path2);
                sb5.append(str);
                return StringBuilderCache.release(sb5);
            }
            StringBuilder sb6 = StringBuilderCache.get();
            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context);
            if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir != null) {
                path2 = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.getPath();
            }
            sb6.append(path2);
            sb6.append(str);
            return StringBuilderCache.release(sb6);
        }
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final android.net.Uri getImageUri(java.lang.String r11, com.bytedance.bpea.cert.token.TokenCert r12) throws java.lang.Throwable {
        /*
            java.lang.String r2 = "EMPTY"
            if (r11 == 0) goto La7
            int r1 = r11.length()
            r0 = 0
            r3 = 1
            if (r1 == 0) goto La7
            java.lang.String r6 = convertPathWithExperiment(r11, r0)
            boolean r0 = storageExpSwitch(r0)
            if (r0 != 0) goto L25
            java.io.File r0 = new java.io.File
            r0.<init>(r6)
            android.net.Uri r1 = android.net.Uri.fromFile(r0)
            java.lang.String r0 = "fromFile(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        L25:
            int r0 = r6.length()
            int r0 = r0 + (-4)
            java.lang.String r1 = r6.substring(r0)
            java.lang.String r5 = "substring(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r5)
            char r7 = java.io.File.separatorChar
            r8 = 0
            r10 = 6
            r11 = 0
            r9 = r8
            int r0 = kotlin.text.StringsKt.lastIndexOf$default(r6, r7, r8, r9, r10, r11)
            int r0 = r0 + 1
            java.lang.String r3 = r6.substring(r3, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r5)
            char r7 = java.io.File.separatorChar
            r9 = r8
            int r0 = kotlin.text.StringsKt.lastIndexOf$default(r6, r7, r8, r9, r10, r11)
            int r0 = r0 + 1
            java.lang.String r4 = r6.substring(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)
            int r5 = r1.hashCode()
            r0 = 1475827(0x1684f3, float:2.068074E-39)
            if (r5 == r0) goto L93
            r0 = 1481531(0x169b3b, float:2.076067E-39)
            if (r5 == r0) goto L82
            r0 = 46127306(0x2bfd8ca, float:2.8189358E-37)
            if (r5 != r0) goto La4
            java.lang.String r0 = ".webp"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto La4
            android.content.Context r1 = com.bytedance.android.ug.UGFileUtilsKt.context
            java.lang.String r0 = "image/webp"
            android.net.Uri r0 = getImageUriNoInsert(r1, r4, r0, r3, r12)
        L7a:
            if (r0 != 0) goto L81
            android.net.Uri r0 = android.net.Uri.EMPTY
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
        L81:
            return r0
        L82:
            java.lang.String r0 = ".png"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto La4
            android.content.Context r1 = com.bytedance.android.ug.UGFileUtilsKt.context
            java.lang.String r0 = "image/png"
            android.net.Uri r0 = getImageUriNoInsert(r1, r4, r0, r3, r12)
            goto L7a
        L93:
            java.lang.String r0 = ".jpg"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto La4
            android.content.Context r1 = com.bytedance.android.ug.UGFileUtilsKt.context
            java.lang.String r0 = "image/jpeg"
            android.net.Uri r0 = getImageUriNoInsert(r1, r4, r0, r3, r12)
            goto L7a
        La4:
            android.net.Uri r0 = android.net.Uri.EMPTY
            goto L7a
        La7:
            android.net.Uri r0 = android.net.Uri.EMPTY
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ug.UGFileUtilsKt.getImageUri(java.lang.String, com.bytedance.bpea.cert.token.TokenCert):android.net.Uri");
    }

    public static final String convertToAbsPath(String str, boolean z, TokenCert cert) {
        Intrinsics.checkNotNullParameter(cert, "cert");
        return mediaUriToPath(getImageUri(str, cert));
    }

    public static final boolean copyFile(String str, String str2, TokenCert cert) {
        Intrinsics.checkNotNullParameter(cert, "cert");
        return copyFile(str, str2, false, cert);
    }

    public static final Uri createUri(String str, boolean z, TokenCert cert) {
        Intrinsics.checkNotNullParameter(cert, "cert");
        return createUri(str, z, null, cert);
    }

    public static final void doWithStoragePermission1(Activity activity, Cert cert, OnPermissionResult onPermissionResult) {
        Intrinsics.checkNotNullParameter(cert, "cert");
        Intrinsics.checkNotNullParameter(onPermissionResult, "onPermissionResult");
        doWithStoragePermission(activity, cert, onPermissionResult);
    }

    public static final boolean saveBitmap(Bitmap bitmap, String str, TokenCert cert) {
        Intrinsics.checkNotNullParameter(cert, "cert");
        return saveBitmap(bitmap, str, Bitmap.CompressFormat.PNG, cert);
    }

    public static final void doWithStoragePermission(Activity activity, Cert cert, final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(cert, "cert");
        if (activity == null) {
            return;
        }
        doWithStoragePermission(activity, cert, new OnPermissionResult() { // from class: X.0zRW
            @Override // com.bytedance.android.ug.OnPermissionResult
            public final void onSuccess() {
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        });
    }

    public static final boolean copyFile(InputStream inputStream, String str, TokenCert tokenCert) throws IOException {
        OutputStream externalOutputStream = getExternalOutputStream(str, new Uri[0], tokenCert);
        try {
            try {
                BdFileSystem.LJFF(inputStream, externalOutputStream);
                closeQuietly(externalOutputStream);
                return true;
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ug.ugf", "copfi", "java/io/IOException", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("复制文件失败， ex = ");
                sb.append(e.getLocalizedMessage());
                CrashlyticsWrapper.log(4, "UGFileUtils", StringBuilderCache.release(sb));
                closeQuietly(externalOutputStream);
                return false;
            }
        } catch (Throwable th) {
            closeQuietly(externalOutputStream);
            throw th;
        }
    }

    public static final OutputStream getExternalOutputStream(String str, Uri[] uriArr, TokenCert tokenCert) {
        createParentDir(str);
        try {
            if (isExternalMediaPath(str)) {
                return BdFileSystem.getOutputStream(context, createUri(str, false, uriArr, tokenCert));
            }
            return new C1267350iyY(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ug.ugf", "gext2outstr1", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log(4, "UGFileUtils", "获取输出流失败");
            return null;
        }
    }

    public static final boolean createFile(String str, String str2, boolean z) {
        boolean z2 = true;
        if (str == null || str.length() == 0) {
            return false;
        }
        String strConvertPathWithExperiment = convertPathWithExperiment(str, z);
        if (!isAbsSandboxPath(strConvertPathWithExperiment)) {
            throwExceptionSafety(new Exception("路径非法，请使用getStorageDir获取路径"));
            return false;
        }
        if (!storageExpSwitch(z)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strConvertPathWithExperiment);
            sb.append(File.separator);
            sb.append(str2);
            String strRelease = StringBuilderCache.release(sb);
            if (str2 == null || str2.length() == 0) {
                z2 = false;
            }
            return FileHelper.LIZJ(strRelease, z2).exists();
        }
        if (str2 == null) {
            str2 = "";
        }
        return createSandboxFile(strConvertPathWithExperiment, str2);
    }

    public static final void doWithStoragePermission(Activity activity, Cert cert, final OnPermissionResult onPermissionResult) {
        Intrinsics.checkNotNullParameter(cert, "cert");
        Intrinsics.checkNotNullParameter(onPermissionResult, "onPermissionResult");
        if (activity == null) {
            onPermissionResult.onFailed();
            return;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            onPermissionResult.onSuccess();
            return;
        }
        if (!TargetSdkAdaptKt.needAdaptToTarget33() && ContextCompat.checkSelfPermission(activity, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            List<String> storePermissionList = getStorePermissionList();
            EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(activity, cert);
            ezPermissionRequestBuilderWith.permissions(storePermissionList);
            ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.0zRU
                @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                public final void onResult(boolean z, List<String> grantedList, List<String> list) {
                    Intrinsics.checkNotNullParameter(grantedList, "grantedList");
                    Intrinsics.checkNotNullParameter(list, "<unused var>");
                    if (z) {
                        onPermissionResult.onSuccess();
                    } else {
                        onPermissionResult.onFailed();
                    }
                }
            });
            return;
        }
        onPermissionResult.onSuccess();
    }

    public static final void scanFile(String str, boolean z, TokenCert tokenCert) {
        if (!storageExpSwitch(z)) {
            Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
            intent.setData(createUri(str, z, tokenCert));
            AppContextManager.INSTANCE.getApplicationContext().sendBroadcast(intent);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getPath());
        sb.append(File.separator);
        sb.append(str);
        File file = new File(StringBuilderCache.release(sb));
        Intent intent2 = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
        intent2.setData(Uri.fromFile(file));
        AppContextManager.INSTANCE.getApplicationContext().sendBroadcast(intent2);
    }

    public static final String getExternalStorageDirectory(String str, boolean z, boolean z2) {
        String strRelease;
        if (str != null && str.length() != 0) {
            if (!isAndroidQOrLater() && z2) {
                String strLIZ = C483580Ir3.LIZ(context);
                Intrinsics.checkNotNullExpressionValue(strLIZ, "getSystemCameraDir(...)");
                return strLIZ;
            }
            if (!storageExpSwitch(z2)) {
                if (z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getPath());
                    sb.append(str);
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES).getPath());
                    sb2.append(str);
                    strRelease = StringBuilderCache.release(sb2);
                }
                if (!TextUtils.isEmpty(strRelease)) {
                    File file = new File(strRelease);
                    if (file.isDirectory() && !file.exists()) {
                        file.mkdirs();
                    }
                }
                return strRelease;
            }
            if (z) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(File.separator);
                sb3.append("DCIM");
                sb3.append(str);
                return StringBuilderCache.release(sb3);
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(File.separator);
            sb4.append("Pictures");
            sb4.append(str);
            return StringBuilderCache.release(sb4);
        }
        return "";
    }

    public static final boolean saveBitmapToSD(Bitmap bitmap, String str, String str2) throws Throwable {
        FileOutputStream fileOutputStream;
        if (Intrinsics.areEqual("mounted", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState())) {
            CrashlyticsWrapper.log(4, "UGFileUtils", "saveBitmapToSD() 有权限，执行保存操作");
            File file = new File(str);
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(file + '/' + str2);
            if (!file2.exists()) {
                try {
                    file2.createNewFile();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.ug.ugf", "sabittsd", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.log(6, "UGFileUtils", "保存图片失败, e = " + e.getLocalizedMessage());
                    return false;
                }
            }
            FileOutputStream fileOutputStream2 = null;
            try {
                try {
                    fileOutputStream = new FileOutputStream(file2);
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Exception e2) {
                e = e2;
            }
            try {
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                fileOutputStream.flush();
                closeQuietly(fileOutputStream);
                return true;
            } catch (Exception e3) {
                e = e3;
                fileOutputStream2 = fileOutputStream;
                CatcherTrace.reportThrowable(e, "c.b.a.ug.ugf", "sabittsd", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log(6, "UGFileUtils", "保存图片失败 e= " + e.getLocalizedMessage());
                closeQuietly(fileOutputStream2);
                return false;
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream2 = fileOutputStream;
                closeQuietly(fileOutputStream2);
                throw th;
            }
        }
        CrashlyticsWrapper.log(4, "UGFileUtils", "saveBitmapToSD() 无权限，失败，返回false");
        return false;
    }

    public static final boolean copyFile(String str, String str2, boolean z, TokenCert cert) {
        Intrinsics.checkNotNullParameter(cert, "cert");
        return copyFile(str, str2, z, null, cert);
    }

    public static final boolean saveBitmap(Bitmap bitmap, String str, Bitmap.CompressFormat form, TokenCert cert) throws Throwable {
        ByteArrayInputStream byteArrayInputStream;
        boolean zCopyFile;
        Intrinsics.checkNotNullParameter(form, "form");
        Intrinsics.checkNotNullParameter(cert, "cert");
        boolean z = true;
        if (bitmap != null && str != null && str.length() != 0) {
            String strConvertPathWithExperiment = convertPathWithExperiment(str, false);
            createExternalDir(strConvertPathWithExperiment);
            ByteArrayOutputStream byteArrayOutputStream = null;
            if (!storageExpSwitch(false)) {
                CrashlyticsWrapper.log(4, "UGFileUtils", "saveBitmap() 走saveBitmapToSD()逻辑");
                String strSubstring = strConvertPathWithExperiment.substring(1, StringsKt__StringsKt.lastIndexOf$default((CharSequence) strConvertPathWithExperiment, File.separatorChar, 0, false, 6, (Object) null));
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                String strSubstring2 = strConvertPathWithExperiment.substring(StringsKt__StringsKt.lastIndexOf$default((CharSequence) strConvertPathWithExperiment, File.separatorChar, 0, false, 6, (Object) null) + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                zCopyFile = saveBitmapToSD(bitmap, strSubstring, strSubstring2);
            } else {
                try {
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    try {
                        bitmap.compress(form, 100, byteArrayOutputStream2);
                        byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream2.toByteArray());
                        try {
                            zCopyFile = copyFile(byteArrayInputStream, strConvertPathWithExperiment, cert);
                            closeQuietly(byteArrayOutputStream2);
                            closeQuietly(byteArrayInputStream);
                        } catch (Exception e) {
                            e = e;
                            byteArrayOutputStream = byteArrayOutputStream2;
                            try {
                                CatcherTrace.reportThrowable(e, "c.b.a.ug.ugf", "sabit", "java/lang/Exception", ProfileManager.VERSION);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("saveBitmap() 异常；ex = ");
                                sb.append(e.getLocalizedMessage());
                                CrashlyticsWrapper.log(6, "UGFileUtils", StringBuilderCache.release(sb));
                                closeQuietly(byteArrayOutputStream);
                                closeQuietly(byteArrayInputStream);
                                return false;
                            } catch (Throwable th) {
                                th = th;
                                closeQuietly(byteArrayOutputStream);
                                closeQuietly(byteArrayInputStream);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            byteArrayOutputStream = byteArrayOutputStream2;
                            closeQuietly(byteArrayOutputStream);
                            closeQuietly(byteArrayInputStream);
                            throw th;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        byteArrayInputStream = null;
                    } catch (Throwable th3) {
                        th = th3;
                        byteArrayInputStream = null;
                    }
                } catch (Exception e3) {
                    e = e3;
                    byteArrayInputStream = null;
                } catch (Throwable th4) {
                    th = th4;
                    byteArrayInputStream = null;
                }
            }
            if (zCopyFile) {
                scanFile(strConvertPathWithExperiment, false, cert);
            }
            return zCopyFile;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("saveBitmap() 参数异常; bitmap is null ? ");
        if (bitmap != null) {
            z = false;
        }
        sb2.append(z);
        sb2.append(", path = ");
        sb2.append(str);
        CrashlyticsWrapper.log(6, "UGFileUtils", StringBuilderCache.release(sb2));
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final android.net.Uri createUri(java.lang.String r10, boolean r11, android.net.Uri[] r12, com.bytedance.bpea.cert.token.TokenCert r13) throws java.lang.Throwable {
        /*
            java.lang.String r0 = "cert"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.lang.String r2 = "EMPTY"
            if (r10 == 0) goto Le2
            int r0 = r10.length()
            r8 = 0
            r3 = 1
            if (r0 == 0) goto Le2
            java.lang.String r6 = convertPathWithExperiment(r10, r11)
            boolean r0 = storageExpSwitch(r11)
            if (r0 != 0) goto L2a
            java.io.File r0 = new java.io.File
            r0.<init>(r6)
            android.net.Uri r1 = android.net.Uri.fromFile(r0)
            java.lang.String r0 = "fromFile(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        L2a:
            int r0 = r6.length()
            int r0 = r0 + (-4)
            java.lang.String r1 = r6.substring(r0)
            java.lang.String r5 = "substring(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r5)
            char r7 = java.io.File.separatorChar
            r10 = 6
            r11 = 0
            r9 = r8
            int r0 = kotlin.text.StringsKt.lastIndexOf$default(r6, r7, r8, r9, r10, r11)
            int r0 = r0 + 1
            java.lang.String r3 = r6.substring(r3, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r5)
            char r7 = java.io.File.separatorChar
            r9 = r8
            int r0 = kotlin.text.StringsKt.lastIndexOf$default(r6, r7, r8, r9, r10, r11)
            int r0 = r0 + 1
            java.lang.String r4 = r6.substring(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)
            int r0 = r1.hashCode()
            switch(r0) {
                case 1475827: goto Ld1;
                case 1478658: goto Lc0;
                case 1478659: goto Laf;
                case 1481531: goto L9e;
                case 1487870: goto L8d;
                case 46127306: goto L7c;
                default: goto L62;
            }
        L62:
            android.net.Uri r1 = android.net.Uri.EMPTY
        L64:
            if (r12 == 0) goto L72
            int r0 = r12.length
            if (r0 == 0) goto L72
            if (r1 != 0) goto L7a
            android.net.Uri r0 = android.net.Uri.EMPTY
        L6d:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r12[r8] = r0
        L72:
            if (r1 != 0) goto L79
            android.net.Uri r1 = android.net.Uri.EMPTY
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
        L79:
            return r1
        L7a:
            r0 = r1
            goto L6d
        L7c:
            java.lang.String r0 = ".webp"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L62
            android.content.Context r1 = com.bytedance.android.ug.UGFileUtilsKt.context
            java.lang.String r0 = "image/webp"
            android.net.Uri r1 = getImageUri(r1, r4, r0, r3, r13)
            goto L64
        L8d:
            java.lang.String r0 = ".wav"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L62
            android.content.Context r1 = com.bytedance.android.ug.UGFileUtilsKt.context
            java.lang.String r0 = "audio/wav"
            android.net.Uri r1 = getAudioUri(r1, r4, r0, r3, r13)
            goto L64
        L9e:
            java.lang.String r0 = ".png"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L62
            android.content.Context r1 = com.bytedance.android.ug.UGFileUtilsKt.context
            java.lang.String r0 = "image/png"
            android.net.Uri r1 = getImageUri(r1, r4, r0, r3, r13)
            goto L64
        Laf:
            java.lang.String r0 = ".mp4"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L62
            android.content.Context r1 = com.bytedance.android.ug.UGFileUtilsKt.context
            java.lang.String r0 = "video/mp4"
            android.net.Uri r1 = getVideoUri(r1, r4, r0, r3, r13)
            goto L64
        Lc0:
            java.lang.String r0 = ".mp3"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L62
            android.content.Context r1 = com.bytedance.android.ug.UGFileUtilsKt.context
            java.lang.String r0 = "audio/mp3"
            android.net.Uri r1 = getAudioUri(r1, r4, r0, r3, r13)
            goto L64
        Ld1:
            java.lang.String r0 = ".jpg"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L62
            android.content.Context r1 = com.bytedance.android.ug.UGFileUtilsKt.context
            java.lang.String r0 = "image/jpeg"
            android.net.Uri r1 = getImageUri(r1, r4, r0, r3, r13)
            goto L64
        Le2:
            android.net.Uri r0 = android.net.Uri.EMPTY
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ug.UGFileUtilsKt.createUri(java.lang.String, boolean, android.net.Uri[], com.bytedance.bpea.cert.token.TokenCert):android.net.Uri");
    }

    public static final boolean copyFile(String str, String str2, boolean z, Uri[] uriArr, TokenCert cert) throws IOException {
        Intrinsics.checkNotNullParameter(cert, "cert");
        if (str == null || str2 == null || str.length() == 0 || str2.length() == 0) {
            return false;
        }
        String strConvertPathWithExperiment = convertPathWithExperiment(str, z);
        String strConvertPathWithExperiment2 = convertPathWithExperiment(str2, z);
        createExternalDir(strConvertPathWithExperiment2);
        if (!storageExpSwitch(z)) {
            if (!FileHelper.LIZIZ(strConvertPathWithExperiment, strConvertPathWithExperiment2)) {
                return false;
            }
            scanFile(strConvertPathWithExperiment2, z, cert);
            return true;
        }
        InputStream externalInputStream = getExternalInputStream(strConvertPathWithExperiment, cert);
        OutputStream externalOutputStream = getExternalOutputStream(strConvertPathWithExperiment2, uriArr, cert);
        try {
            try {
                BdFileSystem.LJFF(externalInputStream, externalOutputStream);
                closeQuietly(externalInputStream);
                closeQuietly(externalOutputStream);
                scanFile(strConvertPathWithExperiment2, z, cert);
                return true;
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ug.ugf", "copfi", "java/io/IOException", ProfileManager.VERSION);
                CrashlyticsWrapper.log(6, "UGFileUtils", O.C("复制文件失败；ex = ", e.getLocalizedMessage()));
                closeQuietly(externalInputStream);
                closeQuietly(externalOutputStream);
                return false;
            }
        } catch (Throwable th) {
            closeQuietly(externalInputStream);
            closeQuietly(externalOutputStream);
            throw th;
        }
    }

    public static final Uri getImageUri(Context context2, String name, String str, String dirName, TokenCert cert) {
        Uri EXTERNAL_CONTENT_URI;
        TokenCert tokenCert = C1900340zRV.LIZ;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(dirName, "dirName");
        Intrinsics.checkNotNullParameter(cert, "cert");
        if (context2 == null || TextUtils.isEmpty(name) || TextUtils.isEmpty(dirName)) {
            return null;
        }
        if (!StringsKt__StringsJVMKt.endsWith$default(dirName, "/", false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(dirName);
            sb.append('/');
            dirName = StringBuilderCache.release(sb);
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", name);
        contentValues.put("datetaken", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("mime_type", str);
        if (DtfsUtils.isAndroidQOrLater()) {
            EXTERNAL_CONTENT_URI = MediaStore.Images.Media.getContentUri("external_primary");
            Intrinsics.checkNotNullExpressionValue(EXTERNAL_CONTENT_URI, "getContentUri(...)");
            contentValues.put("relative_path", dirName);
        } else {
            EXTERNAL_CONTENT_URI = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
            Intrinsics.checkNotNullExpressionValue(EXTERNAL_CONTENT_URI, "EXTERNAL_CONTENT_URI");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getPath());
            sb2.append('/');
            sb2.append(dirName);
            sb2.append('/');
            sb2.append(name);
            contentValues.put("_data", DtfsUtils.removeDupSlash(StringBuilderCache.release(sb2)));
        }
        ContentResolverEntry.Companion companion = ContentResolverEntry.Companion;
        ContentResolver contentResolver = context2.getContentResolver();
        Intrinsics.checkNotNullExpressionValue(contentResolver, "getContentResolver(...)");
        return companion.insert(contentResolver, EXTERNAL_CONTENT_URI, contentValues, cert);
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x01cb, code lost:
    
        if (r6 != null) goto L54;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final android.net.Uri getImageUriNoInsert(android.content.Context r21, java.lang.String r22, java.lang.String r23, java.lang.String r24, com.bytedance.bpea.cert.token.TokenCert r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 473
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ug.UGFileUtilsKt.getImageUriNoInsert(android.content.Context, java.lang.String, java.lang.String, java.lang.String, com.bytedance.bpea.cert.token.TokenCert):android.net.Uri");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01f6  */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r12v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r12v4, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r12v5, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v24, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v30, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r2v2, types: [android.net.Uri, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final android.net.Uri getAudioUri(android.content.Context r24, java.lang.String r25, java.lang.String r26, java.lang.String r27, com.bytedance.bpea.cert.token.TokenCert r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 671
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ug.UGFileUtilsKt.getAudioUri(android.content.Context, java.lang.String, java.lang.String, java.lang.String, com.bytedance.bpea.cert.token.TokenCert):android.net.Uri");
    }

    public static final Uri getVideoUri(Context context2, String name, String str, String str2, TokenCert cert) throws Throwable {
        Uri uri;
        char c;
        Uri EXTERNAL_CONTENT_URI;
        Cursor cursorQuery;
        int i;
        Uri uri2;
        String relativePath = str2;
        TokenCert tokenCert = C1900340zRV.LIZ;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(relativePath, "relativePath");
        Intrinsics.checkNotNullParameter(cert, "cert");
        if (context2 != null && !TextUtils.isEmpty(name) && !TextUtils.isEmpty(relativePath)) {
            Uri contentUri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
            if (DtfsUtils.isAndroidQOrLater()) {
                contentUri = MediaStore.Video.Media.getContentUri("external_primary");
            }
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getPath());
                sb.append('/');
                sb.append(relativePath);
                sb.append('/');
                sb.append(name);
                String strRemoveDupSlash = DtfsUtils.removeDupSlash(StringBuilderCache.release(sb));
                if (DtfsUtils.isAndroidQOrLater()) {
                    String strSubstring = relativePath.substring(0, relativePath.length() - 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    String[] strArr = {relativePath, strSubstring, name};
                    ContentResolverEntry.Companion companion = ContentResolverEntry.Companion;
                    ContentResolver contentResolver = context2.getContentResolver();
                    Intrinsics.checkNotNullExpressionValue(contentResolver, "getContentResolver(...)");
                    Intrinsics.checkNotNull(contentUri);
                    Bundle bundleLIZJ = DtfsUtils.LIZJ(-1, 0, "(relative_path=? OR relative_path=?) AND _display_name=?", null, strArr);
                    uri2 = contentUri;
                    i = 1;
                    cursorQuery = companion.query(contentResolver, contentUri, new String[]{"_id", "mime_type"}, bundleLIZJ, null, cert);
                } else {
                    i = 1;
                    uri2 = contentUri;
                    ContentResolverEntry.Companion companion2 = ContentResolverEntry.Companion;
                    ContentResolver contentResolver2 = context2.getContentResolver();
                    Intrinsics.checkNotNullExpressionValue(contentResolver2, "getContentResolver(...)");
                    Intrinsics.checkNotNull(contentUri);
                    cursorQuery = companion2.query(contentResolver2, uri2, new String[]{"_id", "mime_type"}, "_data=?", new String[]{strRemoveDupSlash}, null, cert);
                }
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            ArrayList arrayList = new ArrayList();
                            BdMediaItem bdMediaItem = new BdMediaItem();
                            bdMediaItem.e = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("mime_type"));
                            bdMediaItem.k = ContentUris.withAppendedId(uri2, cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("_id")));
                            arrayList.add(bdMediaItem);
                            while (cursorQuery.moveToNext()) {
                                BdMediaItem bdMediaItem2 = new BdMediaItem();
                                bdMediaItem2.e = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("mime_type"));
                                bdMediaItem2.k = ContentUris.withAppendedId(uri2, cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("_id")));
                                arrayList.add(bdMediaItem2);
                            }
                            if (arrayList.size() == i) {
                                if (!TextUtils.isEmpty(null) && !Intrinsics.areEqual("video/*", (Object) null) && !Intrinsics.areEqual((Object) null, ((BdMediaItem) arrayList.get(0)).e)) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("Except mimetype is ");
                                    sb2.append((String) null);
                                    sb2.append(", actual mimetype is ");
                                    sb2.append(((BdMediaItem) arrayList.get(0)).e);
                                    throw new IllegalArgumentException(StringBuilderCache.release(sb2));
                                }
                                uri = ((BdMediaItem) arrayList.get(0)).getUri();
                            } else {
                                Iterator it = arrayList.iterator();
                                while (it.hasNext()) {
                                    BdMediaItem bdMediaItem3 = (BdMediaItem) it.next();
                                    if (TextUtils.isEmpty(null) || Intrinsics.areEqual((Object) null, bdMediaItem3.e) || Intrinsics.areEqual("video/*", (Object) null)) {
                                        uri = bdMediaItem3.getUri();
                                        break;
                                    }
                                }
                                uri = null;
                                if (uri == null) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("Except mimetype is ");
                                    sb3.append((String) null);
                                    sb3.append(", actual mimetype is ");
                                    sb3.append(((BdMediaItem) arrayList.get(0)).e);
                                    String strRelease = StringBuilderCache.release(sb3);
                                    strRelease.toString();
                                    throw new IllegalArgumentException(strRelease);
                                }
                            }
                            cursorQuery.close();
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        throw th;
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                uri = null;
            } catch (Throwable th2) {
                th = th2;
                cursorQuery = null;
            }
        } else {
            uri = null;
        }
        if (uri == null) {
            TokenCert tokenCert2 = C1900340zRV.LIZ;
            if (context2 != null && !TextUtils.isEmpty(name) && !TextUtils.isEmpty(relativePath)) {
                if (!StringsKt__StringsJVMKt.endsWith$default(relativePath, "/", false, 2, null)) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(relativePath);
                    c = '/';
                    sb4.append('/');
                    relativePath = StringBuilderCache.release(sb4);
                } else {
                    c = '/';
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("_display_name", name);
                contentValues.put("datetaken", Long.valueOf(System.currentTimeMillis()));
                contentValues.put("mime_type", str);
                if (DtfsUtils.isAndroidQOrLater()) {
                    EXTERNAL_CONTENT_URI = MediaStore.Video.Media.getContentUri("external_primary");
                    Intrinsics.checkNotNullExpressionValue(EXTERNAL_CONTENT_URI, "getContentUri(...)");
                    contentValues.put("relative_path", relativePath);
                } else {
                    EXTERNAL_CONTENT_URI = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                    Intrinsics.checkNotNullExpressionValue(EXTERNAL_CONTENT_URI, "EXTERNAL_CONTENT_URI");
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getPath());
                    sb5.append(c);
                    sb5.append(relativePath);
                    sb5.append(c);
                    sb5.append(name);
                    contentValues.put("_data", DtfsUtils.removeDupSlash(StringBuilderCache.release(sb5)));
                }
                ContentResolverEntry.Companion companion3 = ContentResolverEntry.Companion;
                ContentResolver contentResolver3 = context2.getContentResolver();
                Intrinsics.checkNotNullExpressionValue(contentResolver3, "getContentResolver(...)");
                return companion3.insert(contentResolver3, EXTERNAL_CONTENT_URI, contentValues, cert);
            }
            return null;
        }
        return uri;
    }
}
