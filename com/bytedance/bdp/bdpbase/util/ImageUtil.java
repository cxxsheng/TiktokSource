package com.bytedance.bdp.bdpbase.util;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.os.Build;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes30.dex */
public class ImageUtil {
    public static final List<String> LIZ = Arrays.asList("jpg", "jpeg", "png", "bmp", "gif", LiveAudienceAvatarConfig.V2);
    public static final String[] LIZIZ = {"_data"};

    public static int LIZ(ExifInterface exifInterface) {
        if (HeliosOptimize.shouldSkip(100022, exifInterface)) {
            return exifInterface.getAttributeInt("Orientation", 1);
        }
        Object[] objArr = {"Orientation", 1};
        if (HeliosOptimize.shouldSkip(100022, exifInterface, objArr)) {
            return exifInterface.getAttributeInt("Orientation", 1);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;I)I");
        extraInfo.setHashTokenValue(107420124);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100022, "android/media/ExifInterface", "getAttributeInt", exifInterface, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : exifInterface.getAttributeInt("Orientation", 1);
    }

    public static int LIZIZ(ExifInterface exifInterface) {
        if (HeliosOptimize.shouldSkip(100022, exifInterface)) {
            return exifInterface.getAttributeInt("Orientation", 1);
        }
        Object[] objArr = {"Orientation", 1};
        if (HeliosOptimize.shouldSkip(100022, exifInterface, objArr)) {
            return exifInterface.getAttributeInt("Orientation", 1);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;I)I");
        extraInfo.setHashTokenValue(975326499);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100022, "android/media/ExifInterface", "getAttributeInt", exifInterface, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : exifInterface.getAttributeInt("Orientation", 1);
    }

    public static List<String> getSupportImageTypes() {
        return LIZ;
    }

    public static byte[] readStream(InputStream inputStream) {
        return IOUtils.readBytes(inputStream);
    }

    public static int getExifOrientation(File file) {
        try {
            return LIZ(new ExifInterface(file.getAbsolutePath()));
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.ImageUtil", "gexi3ori2", "java/io/IOException", ProfileManager.VERSION);
            return 1;
        }
    }

    public static boolean isImageFile(String str) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str, options);
        if (options.outWidth != -1) {
            return true;
        }
        return false;
    }

    public static byte[] readImage(String str) {
        HttpURLConnection httpURLConnection = (HttpURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(new URL(str));
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.setConnectTimeout(5000);
        return readStream(GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpURLConnection));
    }

    public static Bitmap cropCenterBitmap(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width >= height) {
            width = height;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, (bitmap.getWidth() - width) / 2, (bitmap.getHeight() - width) / 2, width, width);
    }

    public static String getVideoThumbPath(Context context, int i) throws Throwable {
        Cursor cursor = null;
        try {
            Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(context.getContentResolver(), MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, LIZIZ, "kind = 1 AND video_id = ?", new String[]{String.valueOf(i)}, null);
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                try {
                    if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst()) {
                        String string = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(0);
                        cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                        return string;
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
            }
            return null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static boolean isImageFile(String str, boolean z) {
        if (!z) {
            return isImageFile(str);
        }
        String[] strArrSplit = str.split("\\?");
        if (strArrSplit.length < 1 || TextUtils.isEmpty(strArrSplit[0])) {
            return false;
        }
        String mimeType = MimeTypeUtil.getMimeType(strArrSplit[0]);
        if (TextUtils.isEmpty(mimeType)) {
            return false;
        }
        String[] strArrSplit2 = mimeType.split("/");
        if (strArrSplit2.length == 2 && strArrSplit2[0].equals("image")) {
            return true;
        }
        return false;
    }

    public static Bitmap rotaingImageView(int i, Bitmap bitmap) {
        Matrix matrix = new Matrix();
        matrix.postRotate(i);
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != bitmap && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public static int getExifOrientation(byte[] bArr, File file) throws IOException {
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                return LIZIZ(new ExifInterface(new ByteArrayInputStream(bArr)));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(System.currentTimeMillis());
            sb.append(".temp");
            File file2 = new File(file, StringBuilderCache.release(sb));
            new FileOutputStream(file2).write(bArr);
            return getExifOrientation(file2);
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.ImageUtil", "gexi3ori2", "java/io/IOException", ProfileManager.VERSION);
            return 1;
        }
    }

    public static int calculateInSampleSize(BitmapFactory.Options options, int i, int i2) {
        return calculateInSampleSize(options.outWidth, options.outHeight, i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap decodeSampledBitmapFromFile(java.io.File r16, int r17, int r18) {
        /*
            android.graphics.BitmapFactory$Options r1 = new android.graphics.BitmapFactory$Options
            r1.<init>()
            r4 = 1
            r1.inJustDecodeBounds = r4
            java.lang.String r0 = r16.getAbsolutePath()
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(r0, r1)
            r0 = r18
            r2 = r17
            int r0 = calculateInSampleSize(r1, r2, r0)
            r1.inSampleSize = r0
            r13 = 0
            r1.inJustDecodeBounds = r13
            java.lang.String r0 = r16.getAbsolutePath()
            android.graphics.Bitmap r12 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(r0, r1)
            if (r12 == 0) goto L9a
            android.graphics.Matrix r1 = new android.graphics.Matrix
            r1.<init>()
            android.media.ExifInterface r8 = new android.media.ExifInterface
            java.lang.String r0 = r16.getAbsolutePath()
            r8.<init>(r0)
            r2 = 100022(0x186b6, float:1.4016E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r8)
            java.lang.String r3 = "Orientation"
            if (r0 != 0) goto Lae
            r0 = 2
            java.lang.Object[] r9 = new java.lang.Object[r0]
            r9[r13] = r3
            java.lang.Integer r0 = java.lang.Integer.valueOf(r13)
            r9[r4] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r8, r9)
            if (r0 != 0) goto Lae
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Ljava/lang/String;I)I"
            r11.<init>(r13, r0)
            r0 = 1715854750(0x6645dd9e, float:2.3359858E23)
            r11.setHashTokenValue(r0)
            r11.psm = r13
            r5 = 100022(0x186b6, float:1.4016E-40)
            java.lang.String r6 = "android/media/ExifInterface"
            java.lang.String r7 = "getAttributeInt"
            java.lang.String r10 = "int"
            com.bytedance.helios.statichook.api.Result r2 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r0 = r2.isIntercept()
            if (r0 == 0) goto Lae
            java.lang.Object r0 = r2.getReturnValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r2 = r0.intValue()
        L81:
            r0 = 6
            if (r2 != r0) goto L9b
            r0 = 1119092736(0x42b40000, float:90.0)
            r1.postRotate(r0)
        L89:
            int r15 = r12.getWidth()
            int r16 = r12.getHeight()
            r18 = 1
            r14 = r13
            r17 = r1
            android.graphics.Bitmap r12 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(r12, r13, r14, r15, r16, r17, r18)
        L9a:
            return r12
        L9b:
            r0 = 3
            if (r2 != r0) goto La4
            r0 = 1127481344(0x43340000, float:180.0)
            r1.postRotate(r0)
            goto L89
        La4:
            r0 = 8
            if (r2 != r0) goto L89
            r0 = 1132920832(0x43870000, float:270.0)
            r1.postRotate(r0)
            goto L89
        Lae:
            int r2 = r8.getAttributeInt(r3, r13)
            goto L81
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.bdpbase.util.ImageUtil.decodeSampledBitmapFromFile(java.io.File, int, int):android.graphics.Bitmap");
    }

    public static int calculateInSampleSize(int i, int i2, int i3, int i4) {
        int i5 = 1;
        if (i2 > i4 || i > i3) {
            int i6 = i2 / 2;
            int i7 = i / 2;
            while (i6 / i5 >= i4 && i7 / i5 >= i3) {
                i5 *= 2;
            }
        }
        return i5;
    }

    public static File compressImage(File file, int i, int i2, Bitmap.CompressFormat compressFormat, int i3, String str) throws Throwable {
        FileOutputStream fileOutputStream;
        File parentFile = new File(str).getParentFile();
        if (!parentFile.exists()) {
            parentFile.mkdirs();
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            fileOutputStream = new FileOutputStream(str);
        } catch (Throwable th) {
            th = th;
        }
        try {
            Bitmap bitmapDecodeSampledBitmapFromFile = decodeSampledBitmapFromFile(file, i, i2);
            if (bitmapDecodeSampledBitmapFromFile != null) {
                bitmapDecodeSampledBitmapFromFile.compress(compressFormat, i3, fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.close();
                return new File(str);
            }
            File file2 = new File(str);
            IOUtils.copyFile(file, file2, false);
            fileOutputStream.flush();
            fileOutputStream.close();
            return file2;
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                fileOutputStream2.flush();
                fileOutputStream2.close();
            }
            throw th;
        }
    }
}
