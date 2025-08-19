package com.bytedance.common.utility;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes5.dex */
public final class BitmapUtils {
    public static int com_bytedance_common_utility_BitmapUtils_482321523_android_media_ExifInterface_getAttributeInt(ExifInterface exifInterface, String str, int i) {
        if (HeliosOptimize.shouldSkip(100022, exifInterface)) {
            return exifInterface.getAttributeInt(str, i);
        }
        Object[] objArr = {str, Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(100022, exifInterface, objArr)) {
            return exifInterface.getAttributeInt(str, i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;I)I");
        extraInfo.setHashTokenValue(482321523);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100022, "android/media/ExifInterface", "getAttributeInt", exifInterface, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : exifInterface.getAttributeInt(str, i);
    }

    public static int com_bytedance_common_utility_BitmapUtils_83723724_android_media_ExifInterface_getAttributeInt(ExifInterface exifInterface, String str, int i) {
        if (HeliosOptimize.shouldSkip(100022, exifInterface)) {
            return exifInterface.getAttributeInt(str, i);
        }
        Object[] objArr = {str, Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(100022, exifInterface, objArr)) {
            return exifInterface.getAttributeInt(str, i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;I)I");
        extraInfo.setHashTokenValue(83723724);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100022, "android/media/ExifInterface", "getAttributeInt", exifInterface, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : exifInterface.getAttributeInt(str, i);
    }

    public static int readPictureDegree(String str) {
        try {
            int iCom_bytedance_common_utility_BitmapUtils_482321523_android_media_ExifInterface_getAttributeInt = com_bytedance_common_utility_BitmapUtils_482321523_android_media_ExifInterface_getAttributeInt(new ExifInterface(str), "Orientation", 1);
            if (iCom_bytedance_common_utility_BitmapUtils_482321523_android_media_ExifInterface_getAttributeInt != 3) {
                if (iCom_bytedance_common_utility_BitmapUtils_482321523_android_media_ExifInterface_getAttributeInt != 6) {
                    if (iCom_bytedance_common_utility_BitmapUtils_482321523_android_media_ExifInterface_getAttributeInt != 8) {
                        return 0;
                    }
                    return 270;
                }
                return 90;
            }
            return 180;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.com.uti1.bit5", "reapic1deg1", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return 0;
        }
    }

    public static Bitmap getBitmapFromSD(String str) {
        File file = new File(str);
        if (!file.exists()) {
            return null;
        }
        try {
            return decodeBitmap(file);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.uti1.bit5", "getBitmapFromSD", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static void rotateImage(String str) throws Throwable {
        int i;
        FileOutputStream fileOutputStream;
        try {
            int iCom_bytedance_common_utility_BitmapUtils_83723724_android_media_ExifInterface_getAttributeInt = com_bytedance_common_utility_BitmapUtils_83723724_android_media_ExifInterface_getAttributeInt(new ExifInterface(str), "Orientation", 1);
            if (iCom_bytedance_common_utility_BitmapUtils_83723724_android_media_ExifInterface_getAttributeInt == 3) {
                i = 180;
            } else if (iCom_bytedance_common_utility_BitmapUtils_83723724_android_media_ExifInterface_getAttributeInt != 6) {
                if (iCom_bytedance_common_utility_BitmapUtils_83723724_android_media_ExifInterface_getAttributeInt == 8) {
                    i = 270;
                } else {
                    return;
                }
            } else {
                i = 90;
            }
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str);
            Matrix matrix = new Matrix();
            matrix.postRotate(i);
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, 0, 0, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getWidth(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getHeight(), matrix, true);
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.recycle();
            FileOutputStream fileOutputStream2 = null;
            try {
                try {
                    fileOutputStream = new FileOutputStream(str);
                } catch (Throwable th) {
                    th = th;
                    if (fileOutputStream2 != null) {
                    }
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
                    throw th;
                }
            } catch (FileNotFoundException e) {
                e = e;
            } catch (IOException e2) {
                e = e2;
            }
            try {
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.compress(Bitmap.CompressFormat.JPEG, 50, fileOutputStream);
                fileOutputStream.flush();
                try {
                    fileOutputStream.close();
                } catch (IOException e3) {
                    e = e3;
                    CatcherTrace.reportThrowable(e, "c.b.com.uti1.bit5", "rot1im", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
                }
            } catch (FileNotFoundException e4) {
                e = e4;
                fileOutputStream2 = fileOutputStream;
                CatcherTrace.reportThrowable(e, "c.b.com.uti1.bit5", "rot1im", "java/io/FileNotFoundException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                    } catch (IOException e5) {
                        e = e5;
                        CatcherTrace.reportThrowable(e, "c.b.com.uti1.bit5", "rot1im", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
                    }
                }
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
            } catch (IOException e6) {
                e = e6;
                fileOutputStream2 = fileOutputStream;
                CatcherTrace.reportThrowable(e, "c.b.com.uti1.bit5", "rot1im", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                    } catch (IOException e7) {
                        e = e7;
                        CatcherTrace.reportThrowable(e, "c.b.com.uti1.bit5", "rot1im", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
                    }
                }
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream2 = fileOutputStream;
                try {
                    fileOutputStream2.close();
                } catch (IOException e8) {
                    CatcherTrace.reportThrowable(e8, "c.b.com.uti1.bit5", "rot1im", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e8);
                }
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
                throw th;
            }
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
        } catch (IOException e9) {
            CatcherTrace.reportThrowable(e9, "c.b.com.uti1.bit5", "rot1im", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e9);
        }
    }

    public static Bitmap decodeBitmap(File file) throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        if (!file.exists()) {
            return null;
        }
        try {
            fileInputStream = new FileInputStream(file);
            try {
                try {
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(fileInputStream);
                    try {
                        fileInputStream.close();
                        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.com.uti1.bit5", "decbit", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream;
                    }
                } catch (Exception e2) {
                    e = e2;
                    CatcherTrace.reportThrowable(e, "c.b.com.uti1.bit5", "decbit", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    try {
                        fileInputStream.close();
                        return null;
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.com.uti1.bit5", "decbit", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                        return null;
                    }
                }
            } catch (Throwable th) {
                th = th;
                fileInputStream2 = fileInputStream;
                try {
                    fileInputStream2.close();
                    throw th;
                } catch (Exception e4) {
                    CatcherTrace.reportThrowable(e4, "c.b.com.uti1.bit5", "decbit", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                    throw th;
                }
            }
        } catch (Exception e5) {
            e = e5;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2.close();
            throw th;
        }
    }

    public static Bitmap decodeBitmap(File file, int i) {
        return decodeBitmap(file, i, false);
    }

    public static Bitmap loadBitmap(int i, String str) {
        return loadBitmap(i, str, false);
    }

    public static Bitmap rotateBitmap(Bitmap bitmap, int i) {
        if (bitmap == null) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        matrix.postRotate(i);
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    public static Bitmap getBitmapFromSD(String str, int i) {
        return getBitmapFromSD(str, i, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0032 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap compressBitmap(android.graphics.Bitmap r7, long r8) {
        /*
            if (r7 != 0) goto L4
            r0 = 0
            return r0
        L4:
            r1 = 0
            int r0 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r0 > 0) goto Lb
            return r7
        Lb:
            android.graphics.Bitmap$Config r5 = android.graphics.Bitmap.Config.ARGB_8888
            int r1 = r7.getRowBytes()
            int r0 = r7.getHeight()
            int r1 = r1 * r0
            long r2 = (long) r1
            long r2 = r2 / r8
            double r0 = (double) r2
            long r0 = java.lang.Math.round(r0)
            double r3 = (double) r0
            r1 = 4611686018427387904(0x4000000000000000, double:2.0)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            r6 = 1
            if (r0 < 0) goto L33
            r1 = 4616189618054758400(0x4010000000000000, double:4.0)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 >= 0) goto L33
            android.graphics.Bitmap$Config r5 = android.graphics.Bitmap.Config.RGB_565
        L2d:
            r4 = 1
        L2e:
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888
            if (r5 != r0) goto L3d
            return r7
        L33:
            double r0 = java.lang.Math.sqrt(r3)
            int r4 = (int) r0
            if (r4 == 0) goto L2d
            if (r4 != r6) goto L3d
            goto L2e
        L3d:
            java.io.ByteArrayOutputStream r2 = new java.io.ByteArrayOutputStream
            r2.<init>()
            android.graphics.Bitmap$CompressFormat r1 = android.graphics.Bitmap.CompressFormat.JPEG
            r0 = 100
            r7.compress(r1, r0, r2)
            byte[] r3 = r2.toByteArray()
            android.graphics.BitmapFactory$Options r2 = new android.graphics.BitmapFactory$Options
            r2.<init>()
            r2.inSampleSize = r4
            r2.inPurgeable = r6
            r2.inPreferredConfig = r5
            int r1 = r3.length
            r0 = 0
            android.graphics.Bitmap r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(r3, r0, r1, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.common.utility.BitmapUtils.compressBitmap(android.graphics.Bitmap, long):android.graphics.Bitmap");
    }

    public static Bitmap getBitmapFromSD(String str, int i, int i2) {
        return getBitmapFromSD(str, i, i2, -1, null);
    }

    public static Bitmap resizeBitmap(Bitmap bitmap, int i, int i2) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width > i || height > i2) {
            if (width > height && width > i) {
                i2 = (int) (height * (i / width));
            } else {
                i = (int) (width * (i2 / height));
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap, i, i2, true);
        }
        return bitmap;
    }

    public static Bitmap loadBitmap(int i, String str, boolean z) throws IOException {
        Bitmap.CompressFormat compressFormat;
        Bitmap.Config config;
        Bitmap bitmapFromSD = getBitmapFromSD(str, i, z);
        if (bitmapFromSD == null) {
            return null;
        }
        int width = bitmapFromSD.getWidth();
        int height = bitmapFromSD.getHeight();
        if (width > i + 150 || (width > i && height > 4000)) {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmapFromSD, i, (int) (((i * 1.0f) * height) / width), true);
            bitmapFromSD.recycle();
            if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap == null) {
                return null;
            }
            bitmapFromSD = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (z) {
            compressFormat = Bitmap.CompressFormat.PNG;
        } else {
            compressFormat = Bitmap.CompressFormat.JPEG;
        }
        bitmapFromSD.compress(compressFormat, 80, byteArrayOutputStream);
        bitmapFromSD.recycle();
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byteArrayOutputStream.close();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPurgeable = true;
        if (z) {
            config = Bitmap.Config.ARGB_8888;
        } else {
            config = Bitmap.Config.RGB_565;
        }
        options.inPreferredConfig = config;
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(byteArray, 0, byteArray.length, options);
    }

    public static boolean saveImageData(byte[] bArr, String str, String str2) throws Throwable {
        FileOutputStream fileOutputStream = null;
        try {
            try {
                File file = new File(str);
                if (!file.exists() && !file.mkdirs() && !file.exists()) {
                    return false;
                }
                FileOutputStream fileOutputStream2 = new FileOutputStream(new File(file, str2));
                try {
                    fileOutputStream2.write(bArr);
                    fileOutputStream2.flush();
                    fileOutputStream2.close();
                    return true;
                } catch (Exception e) {
                    e = e;
                    fileOutputStream = fileOutputStream2;
                    CatcherTrace.reportThrowable(e, "c.b.com.uti1.bit5", "saveImageData", "java/lang/Exception", ProfileManager.VERSION);
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                            return false;
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.com.uti1.bit5", "saveImageData", "java/lang/Exception", ProfileManager.VERSION);
                            return false;
                        }
                    }
                    return false;
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    try {
                        fileOutputStream.close();
                        throw th;
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.com.uti1.bit5", "saveImageData", "java/lang/Exception", ProfileManager.VERSION);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (0 != 0) {
                }
                throw th;
            }
        } catch (Exception e4) {
            e = e4;
        }
    }

    public static Bitmap decodeBitmap(byte[] bArr, int i, int i2) {
        if (bArr != null && i >= 1 && i2 >= 1) {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(bArr, 0, bArr.length, options);
                int i3 = options.outWidth;
                int i4 = options.outHeight;
                int i5 = 1;
                while (true) {
                    if (i3 / 2 < i && i4 / 2 < i2) {
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        options2.inSampleSize = i5;
                        options2.inPurgeable = true;
                        options2.inPreferredConfig = Bitmap.Config.RGB_565;
                        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(bArr, 0, bArr.length, options2);
                    }
                    i3 /= 2;
                    i4 /= 2;
                    i5 *= 2;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.com.uti1.bit5", "decbit", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }

    public static Bitmap getBitmapFromSD(String str, int i, boolean z) {
        File file = new File(str);
        if (!file.exists()) {
            return null;
        }
        try {
            file.setLastModified(System.currentTimeMillis());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.uti1.bit5", "getBitmapFromSD", "java/lang/Exception", ProfileManager.VERSION);
        }
        try {
            return decodeBitmap(file, i, z);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.com.uti1.bit5", "getBitmapFromSD", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return null;
        }
    }

    public static boolean saveBitmapToSD(Bitmap bitmap, String str, String str2) {
        FileOutputStream fileOutputStream;
        if (!"mounted".equals(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState())) {
            return false;
        }
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file + "/" + str2);
        if (!file2.exists()) {
            try {
                file2.createNewFile();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.com.uti1.bit5", "sabittsd", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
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
            try {
                fileOutputStream.close();
                return true;
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.b.com.uti1.bit5", "sabittsd", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                return true;
            }
        } catch (Exception e4) {
            e = e4;
            fileOutputStream2 = fileOutputStream;
            CatcherTrace.reportThrowable(e, "c.b.com.uti1.bit5", "sabittsd", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            try {
                fileOutputStream2.close();
                return false;
            } catch (Exception e5) {
                CatcherTrace.reportThrowable(e5, "c.b.com.uti1.bit5", "sabittsd", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
                return false;
            }
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            try {
                fileOutputStream2.close();
                throw th;
            } catch (Exception e6) {
                CatcherTrace.reportThrowable(e6, "c.b.com.uti1.bit5", "sabittsd", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
                throw th;
            }
        }
    }

    public static Bitmap decodeBitmap(File file, int i, boolean z) throws IOException {
        BitmapFactory.Options options;
        Bitmap.Config config;
        int i2;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = null;
        try {
            options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            FileInputStream fileInputStream = new FileInputStream(file);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(fileInputStream, null, options);
            fileInputStream.close();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.uti1.bit5", "decbit", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (options.outWidth > 0 && options.outHeight > 0) {
            int i3 = 1;
            while (true) {
                int i4 = options.outWidth;
                if (i4 < i * 2 || (i2 = options.outHeight) < 4000) {
                    break;
                }
                options.outWidth = i4 / 2;
                options.outHeight = i2 / 2;
                i3 *= 2;
            }
            BitmapFactory.Options options2 = new BitmapFactory.Options();
            options2.inSampleSize = i3;
            options2.inPurgeable = true;
            if (z) {
                config = Bitmap.Config.ARGB_8888;
            } else {
                config = Bitmap.Config.RGB_565;
            }
            options2.inPreferredConfig = config;
            FileInputStream fileInputStream2 = new FileInputStream(file);
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(fileInputStream2, null, options2);
            fileInputStream2.close();
            if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream == null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream;
            }
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        return null;
    }

    public static Bitmap getBitmapFromSD(String str, int i, int i2, Bitmap.Config config) {
        return getBitmapFromSD(str, i, i2, -1, config);
    }

    public static Bitmap getBitmapFromSD(String str, int i, int i2, int i3) {
        return getBitmapFromSD(str, i, i2, i3, null);
    }

    public static Bitmap decodeBitmap(ContentResolver contentResolver, Uri uri, int i, int i2) throws IOException {
        InputStream inputStreamOpenInputStream;
        byte[] byteArray = null;
        if (contentResolver == null || uri == null || i < 1 || i2 < 1) {
            return null;
        }
        try {
            inputStreamOpenInputStream = contentResolver.openInputStream(uri);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.uti1.bit5", "decbit", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (inputStreamOpenInputStream == null) {
            return null;
        }
        byte[] bArr = new byte[8192];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            int i3 = inputStreamOpenInputStream.read(bArr);
            if (i3 == -1) {
                break;
            }
            byteArrayOutputStream.write(bArr, 0, i3);
        }
        byteArray = byteArrayOutputStream.toByteArray();
        return decodeBitmap(byteArray, i, i2);
    }

    public static Bitmap decodeBitmap(Context context, int i, int i2, int i3) {
        if (context == null || i == 0 || i2 <= 0 || i3 <= 0) {
            return null;
        }
        Resources resources = context.getResources();
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeResource(resources, i, options);
            int i4 = options.outWidth;
            int i5 = options.outHeight;
            int i6 = 1;
            while (true) {
                if (i4 / 2 < i2 && i5 / 2 < i3) {
                    BitmapFactory.Options options2 = new BitmapFactory.Options();
                    options2.inSampleSize = i6;
                    options2.inPurgeable = true;
                    options2.inPreferredConfig = Bitmap.Config.RGB_565;
                    return BitmapFactory.decodeResource(resources, i, options2);
                }
                i4 /= 2;
                i5 /= 2;
                i6 *= 2;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.uti1.bit5", "decbit", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    /* JADX WARN: Not initialized variable reg: 8, insn: 0x006c: MOVE (r7 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]) (LINE:67633260), block:B:33:0x006c */
    public static Bitmap decodeBitmap(File file, int i, int i2, Bitmap.Config config) throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        BitmapFactory.Options options;
        FileInputStream fileInputStream3;
        FileInputStream fileInputStream4 = null;
        if (file != null && i > 0) {
            try {
                if (i2 > 0) {
                    try {
                        if (!file.isFile()) {
                            return null;
                        }
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        options2.inJustDecodeBounds = true;
                        fileInputStream2 = new FileInputStream(file);
                        try {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(fileInputStream2, null, options2);
                            fileInputStream2.close();
                            int i3 = options2.outWidth;
                            int i4 = options2.outHeight;
                            int i5 = 1;
                            while (true) {
                                if (i3 / 2 < i && i4 / 2 < i2) {
                                    break;
                                }
                                i3 /= 2;
                                i4 /= 2;
                                i5 *= 2;
                            }
                            options = new BitmapFactory.Options();
                            options.inSampleSize = i5;
                            options.inPurgeable = true;
                            if (config != null) {
                                options.inPreferredConfig = config;
                            } else {
                                options.inPreferredConfig = Bitmap.Config.RGB_565;
                            }
                            fileInputStream3 = new FileInputStream(file);
                        } catch (Exception e) {
                            e = e;
                        }
                        try {
                            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(fileInputStream3, null, options);
                            fileInputStream3.close();
                            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream;
                        } catch (Exception e2) {
                            e = e2;
                            fileInputStream2 = fileInputStream3;
                            CatcherTrace.reportThrowable(e, "c.b.com.uti1.bit5", "decbit", "java/lang/Exception", ProfileManager.VERSION);
                            if (fileInputStream2 != null) {
                                try {
                                    fileInputStream2.close();
                                    return null;
                                } catch (Exception e3) {
                                    CatcherTrace.reportThrowable(e3, "c.b.com.uti1.bit5", "decbit", "java/lang/Exception", ProfileManager.VERSION);
                                    return null;
                                }
                            }
                            return null;
                        } catch (Throwable th) {
                            th = th;
                            fileInputStream4 = fileInputStream3;
                            if (fileInputStream4 != null) {
                                try {
                                    fileInputStream4.close();
                                    throw th;
                                } catch (Exception e4) {
                                    CatcherTrace.reportThrowable(e4, "c.b.com.uti1.bit5", "decbit", "java/lang/Exception", ProfileManager.VERSION);
                                    throw th;
                                }
                            }
                            throw th;
                        }
                    } catch (Exception e5) {
                        e = e5;
                        fileInputStream2 = null;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                fileInputStream4 = fileInputStream;
            }
        }
        return null;
    }

    public static Bitmap getBitmapFromSD(String str, int i, int i2, int i3, Bitmap.Config config) {
        try {
            File file = new File(str);
            if (!file.isFile()) {
                return null;
            }
            if (i3 > 0 && file.length() > i3) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                return null;
            }
            try {
                file.setLastModified(System.currentTimeMillis());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.com.uti1.bit5", "getBitmapFromSD", "java/lang/Exception", ProfileManager.VERSION);
            }
            return decodeBitmap(file, i, i2, config);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.com.uti1.bit5", "getBitmapFromSD", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
