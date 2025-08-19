package com.bytedance.common.utility.io;

import O.O;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Set;

/* loaded from: classes3.dex */
public final class FileUtils {
    public static final byte[] GIF87A = {71, 73, 70, 56, 55, 97};
    public static final byte[] GIF89A = {71, 73, 70, 56, 57, 97};
    public static final byte[] JPEG = {-1, -40, -1};
    public static final byte[] PNG = {-119, 80, 78, 71, 13, 10, 26, 10};

    public enum ImageType {
        UNKNOWN,
        JPG,
        PNG,
        GIF
    }

    public static boolean isExternalStorageWritable() {
        if ("mounted".equals(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState())) {
            return true;
        }
        return false;
    }

    public static boolean isExternalStorageReadable() {
        String strCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState();
        if (!"mounted".equals(strCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState) && !"mounted_ro".equals(strCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState)) {
            return false;
        }
        return true;
    }

    public static boolean isGif(File file) {
        if (getImageType(file) == ImageType.GIF) {
            return true;
        }
        return false;
    }

    public static boolean exists(String str) {
        if (!StringUtils.isEmpty(str)) {
            return new File(str).exists();
        }
        return false;
    }

    public static String getExtension(String str) {
        if (str == null) {
            return null;
        }
        int iLastIndexOf = str.lastIndexOf(".");
        if (iLastIndexOf == -1) {
            return "";
        }
        return str.substring(iLastIndexOf + 1);
    }

    public static ImageType getImageType(String str) {
        if (!StringUtils.isEmpty(str)) {
            return getImageType(new File(str));
        }
        return ImageType.UNKNOWN;
    }

    public static void clearDir(String str) {
        File file = new File(str);
        if (!file.exists()) {
            return;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            int length = fileArrListFiles.length;
            for (int i = 0; i < length; i++) {
                if (fileArrListFiles[i].isDirectory()) {
                    removeDir(fileArrListFiles[i].getAbsolutePath());
                } else if (fileArrListFiles[i].isFile()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileArrListFiles[i]);
                }
            }
        }
    }

    public static String getFileNameWithoutExtension(String str) {
        int iLastIndexOf;
        String name = new File(str).getName();
        if (!StringUtils.isEmpty(name) && -1 != (iLastIndexOf = name.lastIndexOf("."))) {
            return name.substring(0, iLastIndexOf);
        }
        return "";
    }

    public static InputStream getInputStream(String str) {
        File file = new File(str);
        if (!file.exists()) {
            return null;
        }
        try {
            return new FileInputStream(file);
        } catch (Exception e) {
            try {
                CatcherTrace.reportThrowable(e, "c.b.com.uti1.io.FileUtils", "ginpstr1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.com.uti1.io.FileUtils", "ginpstr1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                return null;
            }
        }
    }

    public static void removeDir(String str) {
        File file = new File(str);
        if (file.exists() && file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                int length = fileArrListFiles.length;
                for (int i = 0; i < length; i++) {
                    if (fileArrListFiles[i].isDirectory()) {
                        removeDir(fileArrListFiles[i].getAbsolutePath());
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileArrListFiles[i]);
                    }
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
    }

    public static byte[] getByteArray(String str) throws IOException {
        File file = new File(str);
        if (!file.exists()) {
            return null;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            int length = (int) file.length();
            byte[] bArr = new byte[length];
            for (int i = 0; i < length; i++) {
                bArr[i] = (byte) fileInputStream.read();
            }
            fileInputStream.close();
            return bArr;
        } catch (Exception e) {
            try {
                CatcherTrace.reportThrowable(e, "c.b.com.uti1.io.FileUtils", "getByteArray", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.com.uti1.io.FileUtils", "getByteArray", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                return null;
            }
        }
    }

    public static String getCacheDirPath(Context context) {
        if (context != null) {
            String path = null;
            try {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context) != null) {
                    path = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context).getPath();
                } else {
                    File dir = context.getDir(O.C("/data/data/", context.getPackageName(), "/cache/"), 0);
                    if (dir != null) {
                        path = dir.getPath();
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.com.uti1.io.FileUtils", "getCacheDirPath", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (!StringUtils.isEmpty(path)) {
                return path;
            }
            throw new NullPointerException("Cannot Create Cache Dir");
        }
        throw new NullPointerException("Context is NUll");
    }

    public static String getFilesDirPath(Context context) {
        if (context != null) {
            String path = null;
            try {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context) != null) {
                    path = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getPath();
                } else {
                    File dir = context.getDir(O.C("/data/data/", context.getPackageName(), "/files/"), 0);
                    if (dir != null) {
                        path = dir.getPath();
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.com.uti1.io.FileUtils", "getFilesDirPath", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (!StringUtils.isEmpty(path)) {
                return path;
            }
            throw new NullPointerException("Cannot Create Files Dir");
        }
        throw new NullPointerException("Context is NUll");
    }

    public static ImageType getImageType(File file) throws Throwable {
        FileInputStream fileInputStream;
        if (file != null && file.exists()) {
            ImageType imageType = ImageType.UNKNOWN;
            FileInputStream fileInputStream2 = null;
            try {
                try {
                    try {
                        fileInputStream = new FileInputStream(file);
                    } catch (Exception e) {
                        e = e;
                    }
                } catch (Throwable th) {
                    th = th;
                    if (fileInputStream2 != null) {
                    }
                    throw th;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.com.uti1.io.FileUtils", "gimty", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
            try {
                byte[] bArr = new byte[8];
                fileInputStream.read(bArr);
                if (!checkSignature(bArr, GIF89A) && !checkSignature(bArr, GIF87A)) {
                    if (checkSignature(bArr, JPEG)) {
                        ImageType imageType2 = ImageType.JPG;
                        try {
                            fileInputStream.close();
                            return imageType2;
                        } catch (Exception e3) {
                            CatcherTrace.reportThrowable(e3, "c.b.com.uti1.io.FileUtils", "gimty", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                            return imageType2;
                        }
                    }
                    if (checkSignature(bArr, PNG)) {
                        ImageType imageType3 = ImageType.PNG;
                        try {
                            fileInputStream.close();
                            return imageType3;
                        } catch (Exception e4) {
                            CatcherTrace.reportThrowable(e4, "c.b.com.uti1.io.FileUtils", "gimty", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                            return imageType3;
                        }
                    }
                    fileInputStream.close();
                    return imageType;
                }
                ImageType imageType4 = ImageType.GIF;
                try {
                    fileInputStream.close();
                    return imageType4;
                } catch (Exception e5) {
                    CatcherTrace.reportThrowable(e5, "c.b.com.uti1.io.FileUtils", "gimty", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
                    return imageType4;
                }
            } catch (Exception e6) {
                e = e6;
                fileInputStream2 = fileInputStream;
                CatcherTrace.reportThrowable(e, "c.b.com.uti1.io.FileUtils", "gimty", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                if (fileInputStream2 != null) {
                    fileInputStream2.close();
                    return imageType;
                }
                return imageType;
            } catch (Throwable th2) {
                th = th2;
                fileInputStream2 = fileInputStream;
                try {
                    fileInputStream2.close();
                    throw th;
                } catch (Exception e7) {
                    CatcherTrace.reportThrowable(e7, "c.b.com.uti1.io.FileUtils", "gimty", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e7);
                    throw th;
                }
            }
        }
        return ImageType.UNKNOWN;
    }

    public static boolean checkSignature(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr2 == null) {
            return false;
        }
        for (int i = 0; i < bArr2.length; i++) {
            if (bArr[i] != bArr2[i]) {
                return false;
            }
        }
        return true;
    }

    public static void chmod(String str, int i) {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.FileUtils");
            if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName == null) {
                return;
            }
            Class<?> cls = Integer.TYPE;
            Method method = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("setPermissions", String.class, cls, cls, cls);
            if (method == null) {
                return;
            }
            ((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[]{str, Integer.valueOf(i), -1, -1})).intValue();
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.com.uti1.io.FileUtils", "chm", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
        } catch (IllegalAccessException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.com.uti1.io.FileUtils", "chm", "java/lang/IllegalAccessException", ProfileManager.VERSION);
        } catch (NoSuchMethodException e3) {
            CatcherTrace.reportThrowable(e3, "c.b.com.uti1.io.FileUtils", "chm", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
        } catch (InvocationTargetException e4) {
            CatcherTrace.reportThrowable(e4, "c.b.com.uti1.io.FileUtils", "chm", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.uti1.io.FileUtils", "chm", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void clearDir(String str, Set<String> set) {
        File file = new File(str);
        if (!file.exists()) {
            return;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            int length = fileArrListFiles.length;
            for (int i = 0; i < length; i++) {
                if (fileArrListFiles[i].isDirectory()) {
                    removeDir(fileArrListFiles[i].getAbsolutePath(), set);
                } else if (fileArrListFiles[i].isFile()) {
                    String name = fileArrListFiles[i].getName();
                    if (set == null || !set.contains(name)) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileArrListFiles[i]);
                    }
                }
            }
        }
    }

    public static long getDirectorySize(File file, boolean z) {
        long length;
        long j = 0;
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.uti1.io.FileUtils", "getDirectorySize", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (!file.exists() && file.isDirectory()) {
            return 0L;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    length = getDirectorySize(file2, z);
                } else if (file2.isFile()) {
                    length = file2.length();
                }
                j += length;
            }
        }
        return j;
    }

    public static void removeDir(String str, Set<String> set) {
        File file = new File(str);
        if (file.exists() && file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                int length = fileArrListFiles.length;
                for (int i = 0; i < length; i++) {
                    if (fileArrListFiles[i].isDirectory()) {
                        removeDir(fileArrListFiles[i].getAbsolutePath(), set);
                    } else {
                        String name = fileArrListFiles[i].getName();
                        if (set == null || !set.contains(name)) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileArrListFiles[i]);
                        }
                    }
                }
            }
        }
    }

    public static boolean copyFile(String str, String str2, String str3) {
        FileInputStream fileInputStream;
        if (StringUtils.isEmpty(str) || StringUtils.isEmpty(str2) || StringUtils.isEmpty(str3)) {
            return false;
        }
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(str);
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
            if (fileInputStream2 != null) {
            }
            throw th;
        }
        try {
            boolean zSaveInputStream = saveInputStream(fileInputStream, str2, str3);
            try {
                fileInputStream.close();
                return zSaveInputStream;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.com.uti1.io.FileUtils", "copfi", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                return zSaveInputStream;
            }
        } catch (Exception e3) {
            e = e3;
            fileInputStream2 = fileInputStream;
            CatcherTrace.reportThrowable(e, "c.b.com.uti1.io.FileUtils", "copfi", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                    return false;
                } catch (Exception e4) {
                    CatcherTrace.reportThrowable(e4, "c.b.com.uti1.io.FileUtils", "copfi", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                    return false;
                }
            }
            return false;
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            try {
                fileInputStream2.close();
                throw th;
            } catch (Exception e5) {
                CatcherTrace.reportThrowable(e5, "c.b.com.uti1.io.FileUtils", "copfi", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
                throw th;
            }
        }
    }

    public static boolean saveInputStream(InputStream inputStream, String str, String str2) throws Throwable {
        if (inputStream == null) {
            return false;
        }
        FileOutputStream fileOutputStream = null;
        try {
            try {
                File file = new File(str);
                if (!file.exists() && !file.mkdirs()) {
                    try {
                        inputStream.close();
                        return false;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.com.uti1.io.FileUtils", "saveInputStream", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        return false;
                    }
                }
                FileOutputStream fileOutputStream2 = new FileOutputStream(new File(file, str2));
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = inputStream.read(bArr);
                        if (i != -1) {
                            fileOutputStream2.write(bArr, 0, i);
                        } else {
                            fileOutputStream2.flush();
                            fileOutputStream2.close();
                            inputStream.close();
                            try {
                                inputStream.close();
                                return true;
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.com.uti1.io.FileUtils", "saveInputStream", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                return true;
                            }
                        }
                    }
                } catch (Exception e3) {
                    e = e3;
                    fileOutputStream = fileOutputStream2;
                    CatcherTrace.reportThrowable(e, "c.b.com.uti1.io.FileUtils", "saveInputStream", "java/lang/Exception", ProfileManager.VERSION);
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Exception e4) {
                            CatcherTrace.reportThrowable(e4, "c.b.com.uti1.io.FileUtils", "saveInputStream", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                    try {
                        inputStream.close();
                        return false;
                    } catch (Exception e5) {
                        CatcherTrace.reportThrowable(e5, "c.b.com.uti1.io.FileUtils", "saveInputStream", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
                        return false;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    try {
                        fileOutputStream.close();
                    } catch (Exception e6) {
                        CatcherTrace.reportThrowable(e6, "c.b.com.uti1.io.FileUtils", "saveInputStream", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    try {
                        inputStream.close();
                        throw th;
                    } catch (Exception e7) {
                        CatcherTrace.reportThrowable(e7, "c.b.com.uti1.io.FileUtils", "saveInputStream", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e7);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (0 != 0) {
                }
                inputStream.close();
                throw th;
            }
        } catch (Exception e8) {
            e = e8;
        }
    }
}
