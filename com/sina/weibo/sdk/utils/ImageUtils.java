package com.sina.weibo.sdk.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.media.MediaMetadataRetriever;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* loaded from: classes3.dex */
public class ImageUtils {
    public static boolean isFileExisted(String str) {
        if (TextUtils.isEmpty(str) || !new File(str).exists()) {
            return false;
        }
        return true;
    }

    public static boolean isParentExist(File file) {
        File parentFile;
        if (file == null || (parentFile = file.getParentFile()) == null || parentFile.exists()) {
            return false;
        }
        if (!file.exists() && !file.mkdirs()) {
            return false;
        }
        return true;
    }

    public static boolean isWifi(Context context) {
        NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) context.getSystemService("connectivity"));
        if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo != null && networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType() == 1) {
            return true;
        }
        return false;
    }

    public static void delete(File file) {
        if (file != null && file.exists() && !GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(file.getAbsolutePath());
            sb.append(" doesn't be deleted!");
            throw new RuntimeException(StringBuilderCache.release(sb));
        }
    }

    public static boolean deleteDependon(String str) {
        boolean zCom_ss_android_ugc_aweme_lancet_FileLancet_delete = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        File file = new File(str);
        int i = 1;
        while (file.isFile() && file.exists() && !(zCom_ss_android_ugc_aweme_lancet_FileLancet_delete = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file)) && (i = i + 1) <= 5) {
        }
        return zCom_ss_android_ugc_aweme_lancet_FileLancet_delete;
    }

    public static long getVideoDuring(String str) throws IllegalArgumentException {
        if (!new File(str).exists()) {
            return 0L;
        }
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(str);
            return Long.parseLong(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 9));
        } catch (Exception unused) {
            return 0L;
        }
    }

    public static void makesureFileExist(String str) throws IOException {
        if (str == null) {
            return;
        }
        File file = new File(str);
        if (!file.exists() && isParentExist(file)) {
            if (file.exists()) {
                delete(file);
            }
            try {
                file.createNewFile();
            } catch (IOException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static Bitmap safeDecodeBimtapFile(String str, BitmapFactory.Options options) throws IOException {
        BitmapFactory.Options options2;
        FileInputStream fileInputStream;
        if (options == null) {
            options2 = new BitmapFactory.Options();
            options2.inSampleSize = 1;
        } else {
            options2 = options;
        }
        int i = 0;
        Bitmap bitmap = null;
        FileInputStream fileInputStream2 = null;
        while (i < 5) {
            try {
                try {
                    fileInputStream = new FileInputStream(str);
                } catch (FileNotFoundException unused) {
                }
            } catch (OutOfMemoryError e) {
                e = e;
                fileInputStream = fileInputStream2;
            }
            try {
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(fileInputStream, null, options);
                try {
                    fileInputStream.close();
                    return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream;
                } catch (IOException e2) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream;
                }
            } catch (OutOfMemoryError e3) {
                e = e3;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                options2.inSampleSize *= 2;
                try {
                    fileInputStream.close();
                } catch (IOException e4) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                }
                i++;
                fileInputStream2 = fileInputStream;
            }
        }
        return bitmap;
    }

    public static void revitionImageSize(String str, int i, int i2) throws IOException {
        if (i > 0) {
            if (!isFileExisted(str)) {
                if (str == null) {
                    str = "null";
                }
                throw new FileNotFoundException(str);
            }
            if (BitmapHelper.verifyBitmap(str)) {
                FileInputStream fileInputStream = new FileInputStream(str);
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(fileInputStream, null, options);
                try {
                    fileInputStream.close();
                } catch (Exception e) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                int i3 = 0;
                while (true) {
                    if ((options.outWidth >> i3) <= i && (options.outHeight >> i3) <= i) {
                        break;
                    } else {
                        i3++;
                    }
                }
                options.inSampleSize = (int) Math.pow(2.0d, i3);
                options.inJustDecodeBounds = false;
                Bitmap bitmapSafeDecodeBimtapFile = safeDecodeBimtapFile(str, options);
                if (bitmapSafeDecodeBimtapFile != null) {
                    deleteDependon(str);
                    makesureFileExist(str);
                    FileOutputStream fileOutputStream = new FileOutputStream(str);
                    String str2 = options.outMimeType;
                    if (str2 != null && str2.contains("png")) {
                        bitmapSafeDecodeBimtapFile.compress(Bitmap.CompressFormat.PNG, i2, fileOutputStream);
                    } else {
                        bitmapSafeDecodeBimtapFile.compress(Bitmap.CompressFormat.JPEG, i2, fileOutputStream);
                    }
                    try {
                        fileOutputStream.close();
                    } catch (Exception e2) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                    bitmapSafeDecodeBimtapFile.recycle();
                    return;
                }
                throw new IOException("Bitmap decode error!");
            }
            throw new IOException("");
        }
        throw new IllegalArgumentException("size must be greater than 0!");
    }

    public static void revitionImageSizeHD(String str, int i, int i2) throws IOException {
        int height;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        if (i > 0) {
            if (!isFileExisted(str)) {
                if (str == null) {
                    str = "null";
                }
                throw new FileNotFoundException(str);
            }
            if (BitmapHelper.verifyBitmap(str)) {
                int i3 = i * 2;
                FileInputStream fileInputStream = new FileInputStream(str);
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(fileInputStream, null, options);
                try {
                    fileInputStream.close();
                } catch (Exception e) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                int i4 = 0;
                while (true) {
                    if ((options.outWidth >> i4) <= i3 && (options.outHeight >> i4) <= i3) {
                        break;
                    } else {
                        i4++;
                    }
                }
                options.inSampleSize = (int) Math.pow(2.0d, i4);
                options.inJustDecodeBounds = false;
                Bitmap bitmapSafeDecodeBimtapFile = safeDecodeBimtapFile(str, options);
                if (bitmapSafeDecodeBimtapFile != null) {
                    deleteDependon(str);
                    makesureFileExist(str);
                    if (bitmapSafeDecodeBimtapFile.getWidth() > bitmapSafeDecodeBimtapFile.getHeight()) {
                        height = bitmapSafeDecodeBimtapFile.getWidth();
                    } else {
                        height = bitmapSafeDecodeBimtapFile.getHeight();
                    }
                    float f = i / height;
                    if (f < 1.0f) {
                        while (true) {
                            try {
                                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap((int) (bitmapSafeDecodeBimtapFile.getWidth() * f), (int) (bitmapSafeDecodeBimtapFile.getHeight() * f), Bitmap.Config.ARGB_8888);
                                break;
                            } catch (OutOfMemoryError unused) {
                                System.gc();
                                f = (float) (f * 0.8d);
                            }
                        }
                        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap == null) {
                            bitmapSafeDecodeBimtapFile.recycle();
                        }
                        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                        Matrix matrix = new Matrix();
                        matrix.setScale(f, f);
                        canvas.drawBitmap(bitmapSafeDecodeBimtapFile, matrix, new Paint());
                        bitmapSafeDecodeBimtapFile.recycle();
                        bitmapSafeDecodeBimtapFile = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                    }
                    FileOutputStream fileOutputStream = new FileOutputStream(str);
                    String str2 = options.outMimeType;
                    if (str2 != null && str2.contains("png")) {
                        bitmapSafeDecodeBimtapFile.compress(Bitmap.CompressFormat.PNG, i2, fileOutputStream);
                    } else {
                        bitmapSafeDecodeBimtapFile.compress(Bitmap.CompressFormat.JPEG, i2, fileOutputStream);
                    }
                    try {
                        fileOutputStream.close();
                    } catch (Exception e2) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                    bitmapSafeDecodeBimtapFile.recycle();
                    return;
                }
                throw new IOException("Bitmap decode error!");
            }
            throw new IOException("");
        }
        throw new IllegalArgumentException("size must be greater than 0!");
    }
}
