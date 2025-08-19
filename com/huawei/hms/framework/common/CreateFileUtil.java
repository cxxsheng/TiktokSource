package com.huawei.hms.framework.common;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.huawei.libcore.io.ExternalStorageFile;
import com.huawei.libcore.io.ExternalStorageFileInputStream;
import com.huawei.libcore.io.ExternalStorageFileOutputStream;
import com.huawei.libcore.io.ExternalStorageRandomAccessFile;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;

/* loaded from: classes3.dex */
public class CreateFileUtil {
    public static boolean isPVersion() {
        return EmuiUtil.isUpPVersion();
    }

    public static void deleteSecure(String str) {
        if (!TextUtils.isEmpty(str)) {
            deleteSecure(newFile(str));
        }
    }

    public static void deleteSecure(File file) {
        if (file != null && file.exists() && !GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file)) {
            Logger.w("CreateFileUtil", "deleteSecure exception");
        }
    }

    public static String getCacheDirPath(Context context) {
        if (context == null) {
            return "";
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(ContextCompat.getProtectedStorageContext(context)).getPath();
    }

    public static File newFile(String str) {
        if (str == null) {
            return null;
        }
        if (EmuiUtil.isUpPVersion() && ReflectionUtils.checkCompatible("com.huawei.libcore.io.ExternalStorageFile")) {
            return new ExternalStorageFile(str);
        }
        return new File(str);
    }

    public static String getCanonicalPath(String str) throws IOException {
        try {
            str = newFile(str).getCanonicalPath();
            return str;
        } catch (IOException e) {
            Logger.w("CreateFileUtil", "the canonicalPath has IOException", e);
            return str;
        } catch (SecurityException e2) {
            Logger.w("CreateFileUtil", "the canonicalPath has securityException", e2);
            return str;
        } catch (Exception e3) {
            Logger.w("CreateFileUtil", "the canonicalPath has other Exception", e3);
            return str;
        }
    }

    public static FileInputStream newFileInputStream(String str) throws FileNotFoundException {
        if (str != null) {
            if (EmuiUtil.isUpPVersion() && ReflectionUtils.checkCompatible("com.huawei.libcore.io.ExternalStorageFileInputStream")) {
                return new ExternalStorageFileInputStream(str);
            }
            return new FileInputStream(str);
        }
        Logger.w("CreateFileUtil", "newFileInputStream  file is null");
        throw new FileNotFoundException("file is null");
    }

    public static FileOutputStream newFileOutputStream(File file) throws FileNotFoundException {
        if (file != null) {
            if (EmuiUtil.isUpPVersion() && ReflectionUtils.checkCompatible("com.huawei.libcore.io.ExternalStorageFileOutputStream")) {
                return new ExternalStorageFileOutputStream(file);
            }
            return new FileOutputStream(file);
        }
        Logger.e("CreateFileUtil", "newFileOutputStream  file is null");
        throw new FileNotFoundException("file is null");
    }

    public static RandomAccessFile newRandomAccessFile(String str, String str2) throws FileNotFoundException {
        if (str != null) {
            if (EmuiUtil.isUpPVersion() && ReflectionUtils.checkCompatible("com.huawei.libcore.io.ExternalStorageRandomAccessFile")) {
                return new ExternalStorageRandomAccessFile(str, str2);
            }
            return new RandomAccessFile(str, str2);
        }
        Logger.w("CreateFileUtil", "newFileOutputStream  file is null");
        throw new FileNotFoundException("file is null");
    }
}
