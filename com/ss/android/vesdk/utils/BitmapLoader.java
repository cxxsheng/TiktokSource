package com.ss.android.vesdk.utils;

import X.C1765120vvP;
import X.C542910LAw;
import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttve.nativePort.TEImageFactory;
import com.ss.android.vesdk.VEFileUtils;
import java.io.FileNotFoundException;
import java.io.IOException;

/* loaded from: classes5.dex */
public class BitmapLoader {
    public static boolean isSampleSizeRound = false;
    public static int maxSide = 4096;

    public static int UpAlignPo2(int i, int i2) {
        return ((i + i2) - 1) & (~(i2 - 1));
    }

    /* renamed from: com_ss_android_vesdk_utils_BitmapLoader_-416052124_android_media_ExifInterface_getAttributeInt, reason: not valid java name */
    public static int m992x3ab0dc45(ExifInterface exifInterface, String str, int i) {
        if (HeliosOptimize.shouldSkip(100022, exifInterface)) {
            return exifInterface.getAttributeInt(str, i);
        }
        Object[] objArr = {str, Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(100022, exifInterface, objArr)) {
            return exifInterface.getAttributeInt(str, i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;I)I");
        extraInfo.setHashTokenValue(-416052124);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100022, "android/media/ExifInterface", "getAttributeInt", exifInterface, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : exifInterface.getAttributeInt(str, i);
    }

    public static int com_ss_android_vesdk_utils_BitmapLoader_11436057_android_media_ExifInterface_getAttributeInt(ExifInterface exifInterface, String str, int i) {
        if (HeliosOptimize.shouldSkip(100022, exifInterface)) {
            return exifInterface.getAttributeInt(str, i);
        }
        Object[] objArr = {str, Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(100022, exifInterface, objArr)) {
            return exifInterface.getAttributeInt(str, i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;I)I");
        extraInfo.setHashTokenValue(11436057);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100022, "android/media/ExifInterface", "getAttributeInt", exifInterface, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : exifInterface.getAttributeInt(str, i);
    }

    public enum ImageRotation {
        INVALID(-1),
        ROTATION_0(0),
        ROTATION_90(90),
        ROTATION_180(180),
        ROTATION_270(270);

        public int value;

        public int getRotation() {
            return this.value;
        }

        ImageRotation(int i) {
            this.value = i;
        }
    }

    public static Bitmap makeDimensionEven(Bitmap bitmap) {
        boolean z;
        if (bitmap == null) {
            return null;
        }
        try {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            boolean z2 = true;
            if ((bitmap.getWidth() & 1) == 1) {
                width = bitmap.getWidth() - 1;
                z = true;
            } else {
                z = false;
            }
            if ((bitmap.getHeight() & 1) == 1) {
                height = bitmap.getHeight() - 1;
            } else {
                z2 = z;
            }
            if (!z2) {
                return bitmap;
            }
            if (width <= 0 || height <= 0) {
                return null;
            }
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, 0, width, height);
            bitmap.recycle();
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        } catch (OutOfMemoryError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.ut.BitmapLoader", "makeDimensionEven", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
            e.getMessage();
            C542910LAw.LIZ("makeDimensionEven");
            return null;
        }
    }

    public static Point getPictureSize(ContentResolver contentResolver, String str) throws IOException {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        ParcelFileDescriptor parcelFileDescriptor = null;
        if (!VEFileUtils.isAndroidUriPath(str)) {
            TEImageFactory.decodeImage(null, null, null, str, options);
        } else {
            Uri uri = Uri.parse(str);
            try {
                try {
                    try {
                    } catch (Throwable th) {
                        if (parcelFileDescriptor != null) {
                            try {
                                parcelFileDescriptor.close();
                                throw th;
                            } catch (IOException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.ve.ut.BitmapLoader", "getPictureSize", "java/io/IOException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                throw th;
                            }
                        }
                        throw th;
                    }
                } catch (IOException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.ve.ut.BitmapLoader", "getPictureSize", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
            } catch (FileNotFoundException e3) {
                e = e3;
            } catch (Throwable th2) {
                th = th2;
            }
            if (contentResolver == null) {
                C1765120vvP.LIZJ("BitmapLoader", "contentResolver should not be null after Android Q");
                return null;
            }
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(uri, "r");
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                return null;
            }
            try {
                TEImageFactory.decodeImage(null, null, parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), str, options);
                parcelFileDescriptorOpenFileDescriptor.close();
            } catch (FileNotFoundException e4) {
                e = e4;
                parcelFileDescriptor = parcelFileDescriptorOpenFileDescriptor;
                CatcherTrace.reportThrowable(e, "c.s.a.ve.ut.BitmapLoader", "getPictureSize", "java/io/FileNotFoundException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                if (parcelFileDescriptor != null) {
                    parcelFileDescriptor.close();
                }
                return new Point(options.outWidth, options.outHeight);
            } catch (Throwable th3) {
                th = th3;
                parcelFileDescriptor = parcelFileDescriptorOpenFileDescriptor;
                CatcherTrace.reportThrowable(th, "c.s.a.ve.ut.BitmapLoader", "getPictureSize", "java/lang/Throwable", ProfileManager.VERSION);
                C1765120vvP.LIZJ("BitmapLoader", th.getMessage());
                if (parcelFileDescriptor != null) {
                    parcelFileDescriptor.close();
                }
                return new Point(options.outWidth, options.outHeight);
            }
        }
        return new Point(options.outWidth, options.outHeight);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x006c, code lost:
    
        if (r7 == null) goto L50;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int getRotation(android.content.ContentResolver r8, java.lang.String r9) throws java.io.IOException {
        /*
            boolean r0 = com.ss.android.vesdk.VEFileUtils.isAndroidUriPath(r9)
            r3 = 0
            java.lang.String r6 = "java/io/IOException"
            java.lang.String r5 = "1"
            java.lang.String r4 = "getRotation"
            java.lang.String r2 = "c.s.a.ve.ut.BitmapLoader"
            r7 = 0
            if (r0 != 0) goto L16
            android.media.ExifInterface r7 = new android.media.ExifInterface     // Catch: java.io.IOException -> L89
            r7.<init>(r9)     // Catch: java.io.IOException -> L89
            goto L6e
        L16:
            if (r8 != 0) goto L20
            java.lang.String r1 = "BitmapLoader"
            java.lang.String r0 = "contentResolver should not be null after Android Q"
            X.C1765120vvP.LIZJ(r1, r0)
            return r3
        L20:
            android.net.Uri r1 = android.net.Uri.parse(r9)
            java.lang.String r0 = "r"
            android.os.ParcelFileDescriptor r8 = r8.openFileDescriptor(r1, r0)     // Catch: java.lang.Throwable -> L45 java.io.FileNotFoundException -> L55
            if (r8 != 0) goto L2d
            return r3
        L2d:
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L41 java.io.FileNotFoundException -> L43
            r0 = 24
            if (r1 < r0) goto L3d
            android.media.ExifInterface r1 = new android.media.ExifInterface     // Catch: java.lang.Throwable -> L41 java.io.FileNotFoundException -> L43
            java.io.FileDescriptor r0 = r8.getFileDescriptor()     // Catch: java.lang.Throwable -> L41 java.io.FileNotFoundException -> L43
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L41 java.io.FileNotFoundException -> L43
            r7 = r1
        L3d:
            r8.close()     // Catch: java.io.IOException -> L65
            goto L6c
        L41:
            r1 = move-exception
            goto L47
        L43:
            r1 = move-exception
            goto L57
        L45:
            r1 = move-exception
            r8 = r7
        L47:
            java.lang.String r0 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r4, r0, r5)     // Catch: java.lang.Throwable -> L91
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)     // Catch: java.lang.Throwable -> L91
            if (r8 == 0) goto L90
            r8.close()     // Catch: java.io.IOException -> L65
            return r3
        L55:
            r1 = move-exception
            r8 = r7
        L57:
            java.lang.String r0 = "java/io/FileNotFoundException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r4, r0, r5)     // Catch: java.lang.Throwable -> L91
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)     // Catch: java.lang.Throwable -> L91
            if (r8 == 0) goto L90
            r8.close()     // Catch: java.io.IOException -> L65
            goto L88
        L65:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r4, r6, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L6c:
            if (r7 == 0) goto L90
        L6e:
            java.lang.String r0 = "Orientation"
            int r1 = com_ss_android_vesdk_utils_BitmapLoader_11436057_android_media_ExifInterface_getAttributeInt(r7, r0, r3)
            r0 = 3
            if (r1 == r0) goto L85
            r0 = 6
            if (r1 == r0) goto L82
            r0 = 8
            if (r1 == r0) goto L7f
            return r3
        L7f:
            r0 = 270(0x10e, float:3.78E-43)
            return r0
        L82:
            r0 = 90
            return r0
        L85:
            r0 = 180(0xb4, float:2.52E-43)
            return r0
        L88:
            return r3
        L89:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r4, r6, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L90:
            return r3
        L91:
            r1 = move-exception
            if (r8 == 0) goto L9f
            r8.close()     // Catch: java.io.IOException -> L98
            throw r1
        L98:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r4, r6, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L9f:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.vesdk.utils.BitmapLoader.getRotation(android.content.ContentResolver, java.lang.String):int");
    }

    public static Bitmap loadBitmap(String str, int i, int i2) {
        return loadBitmap(str, i, i2, ImageRotation.INVALID, true);
    }

    public static Bitmap loadBitmapCompat(ContentResolver contentResolver, String str, int i, int i2) {
        return loadBitmapCompat(contentResolver, str, i, i2, ImageRotation.INVALID, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x009d, code lost:
    
        if (r6 == null) goto L62;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int calculateInSampleSize(android.content.ContentResolver r9, java.lang.String r10, int r11, int r12) throws java.io.IOException {
        /*
            r7 = 1
            r0 = -1
            if (r11 == r0) goto Lbe
            if (r12 == r0) goto Lbe
            android.graphics.BitmapFactory$Options r8 = new android.graphics.BitmapFactory$Options
            r8.<init>()
            r8.inJustDecodeBounds = r7
            boolean r0 = com.ss.android.vesdk.VEFileUtils.isAndroidUriPath(r10)
            r6 = 0
            if (r0 != 0) goto L53
            com.ss.android.ttve.nativePort.TEImageFactory.decodeImage(r6, r6, r6, r10, r8)
        L17:
            int r4 = r8.outHeight
            int r3 = r8.outWidth
            if (r12 > r11) goto L20
            r0 = r12
            r12 = r11
            r11 = r0
        L20:
            if (r4 <= r3) goto L25
            r0 = r3
            r3 = r4
            r4 = r0
        L25:
            if (r4 > r11) goto L2f
            if (r3 > r12) goto L2f
            r2 = 0
        L2a:
            int r0 = java.lang.Math.max(r7, r2)
            return r0
        L2f:
            float r2 = (float) r3
            float r0 = (float) r12
            float r2 = r2 / r0
            float r1 = (float) r4
            float r0 = (float) r11
            float r1 = r1 / r0
            boolean r0 = com.ss.android.vesdk.utils.BitmapLoader.isSampleSizeRound
            if (r0 == 0) goto L4d
            float r0 = java.lang.Math.max(r1, r2)
            int r2 = java.lang.Math.round(r0)
        L41:
            int r1 = java.lang.Math.max(r3, r4)
            int r1 = r1 / r2
            int r0 = com.ss.android.vesdk.utils.BitmapLoader.maxSide
            if (r1 <= r0) goto L2a
            int r2 = r2 * 2
            goto L41
        L4d:
            float r0 = java.lang.Math.max(r1, r2)
            int r2 = (int) r0
            goto L2a
        L53:
            android.net.Uri r1 = android.net.Uri.parse(r10)
            java.lang.String r5 = "java/io/IOException"
            java.lang.String r4 = "1"
            java.lang.String r3 = "calculateInSampleSize"
            java.lang.String r2 = "c.s.a.ve.ut.BitmapLoader"
            if (r9 != 0) goto L69
            java.lang.String r1 = "BitmapLoader"
            java.lang.String r0 = "contentResolver should not be null after Android Q"
            X.C1765120vvP.LIZJ(r1, r0)     // Catch: java.lang.Throwable -> L83 java.io.FileNotFoundException -> L94
            goto Lad
        L69:
            java.lang.String r0 = "r"
            android.os.ParcelFileDescriptor r9 = r9.openFileDescriptor(r1, r0)     // Catch: java.lang.Throwable -> L83 java.io.FileNotFoundException -> L94
            if (r9 != 0) goto L72
            goto Lae
        L72:
            java.io.FileDescriptor r0 = r9.getFileDescriptor()     // Catch: java.lang.Throwable -> L7d java.io.FileNotFoundException -> L80
            com.ss.android.ttve.nativePort.TEImageFactory.decodeImage(r6, r6, r0, r10, r8)     // Catch: java.lang.Throwable -> L7d java.io.FileNotFoundException -> L80
            r9.close()     // Catch: java.io.IOException -> La4
            goto L17
        L7d:
            r1 = move-exception
            r6 = r9
            goto L84
        L80:
            r1 = move-exception
            r6 = r9
            goto L95
        L83:
            r1 = move-exception
        L84:
            java.lang.String r0 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)     // Catch: java.lang.Throwable -> Laf
            java.lang.String r0 = "loadBitmap"
            r1.getMessage()     // Catch: java.lang.Throwable -> Laf
            X.C542910LAw.LIZ(r0)     // Catch: java.lang.Throwable -> Laf
            if (r6 == 0) goto L17
            goto L9f
        L94:
            r1 = move-exception
        L95:
            java.lang.String r0 = "java/io/FileNotFoundException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)     // Catch: java.lang.Throwable -> Laf
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)     // Catch: java.lang.Throwable -> Laf
            if (r6 == 0) goto L17
        L9f:
            r6.close()     // Catch: java.io.IOException -> La4
            goto L17
        La4:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r5, r4)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            goto L17
        Lad:
            return r7
        Lae:
            return r7
        Laf:
            r1 = move-exception
            if (r6 == 0) goto Lbd
            r6.close()     // Catch: java.io.IOException -> Lb6
            throw r1
        Lb6:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r5, r4)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        Lbd:
            throw r1
        Lbe:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.vesdk.utils.BitmapLoader.calculateInSampleSize(android.content.ContentResolver, java.lang.String, int, int):int");
    }

    public static Bitmap loadBitmap(String str, int i, int i2, ImageRotation imageRotation, boolean z) {
        return loadBitmap(str, i, i2, ImageRotation.INVALID, true, false);
    }

    public static int[] calAutoScale(int i, int i2, int i3, int i4, int i5) {
        boolean z;
        int[] iArr = new int[2];
        if (i <= 0 && i2 <= 0) {
            z = false;
        } else {
            z = true;
        }
        if (i5 == 90 || i5 == 270) {
            i4 = i3;
            i3 = i4;
        }
        if (z) {
            if (i <= 0) {
                i = (i2 * i3) / i4;
            }
            if (i2 <= 0) {
                i2 = (i4 * i) / i3;
            }
            i3 = UpAlignPo2(i, 2);
            i4 = UpAlignPo2(i2, 2);
        }
        if (i5 == 90 || i5 == 270) {
            int i6 = i4;
            i4 = i3;
            i3 = i6;
        }
        iArr[0] = i3;
        iArr[1] = i4;
        return iArr;
    }

    public static Bitmap loadBitmap(String str, int i, int i2, ImageRotation imageRotation, boolean z, boolean z2) {
        return loadBitmap(str, i, i2, ImageRotation.INVALID, z, z2, false);
    }

    public static Bitmap loadBitmapCompat(ContentResolver contentResolver, String str, int i, int i2, ImageRotation imageRotation, boolean z) {
        return loadBitmapCompat(contentResolver, str, i, i2, ImageRotation.INVALID, true, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap loadBitmap(java.lang.String r12, int r13, int r14, com.ss.android.vesdk.utils.BitmapLoader.ImageRotation r15, boolean r16, boolean r17, boolean r18) {
        /*
            java.lang.String r8 = "loadBitmap"
            java.lang.String r3 = "1"
            java.lang.String r2 = "lobit"
            java.lang.String r1 = "c.s.a.ve.ut.BitmapLoader"
            android.graphics.BitmapFactory$Options r5 = new android.graphics.BitmapFactory$Options
            r5.<init>()
            r0 = 0
            if (r13 <= 0) goto L18
            if (r14 <= 0) goto L18
            int r4 = calculateInSampleSize(r0, r12, r13, r14)
            r5.inSampleSize = r4
        L18:
            android.graphics.Bitmap r9 = com.ss.android.ttve.nativePort.TEImageFactory.decodeImage(r0, r0, r0, r12, r5)     // Catch: java.lang.Exception -> Lba
            if (r9 != 0) goto L31
            java.lang.StringBuilder r5 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> Lba
            java.lang.String r4 = "BitmapFactory.decodeFile failed, imgPath"
            r5.append(r4)     // Catch: java.lang.Exception -> Lba
            r5.append(r12)     // Catch: java.lang.Exception -> Lba
            com.bytedance.memoryx.StringBuilderCache.release(r5)     // Catch: java.lang.Exception -> Lba
            X.C542910LAw.LIZ(r8)     // Catch: java.lang.Exception -> Lba
            return r0
        L31:
            com.ss.android.vesdk.utils.BitmapLoader$ImageRotation r4 = com.ss.android.vesdk.utils.BitmapLoader.ImageRotation.INVALID     // Catch: java.lang.Exception -> Lba
            r10 = 0
            if (r15 != r4) goto L60
            android.media.ExifInterface r5 = new android.media.ExifInterface     // Catch: java.io.IOException -> L3c java.lang.Exception -> Lba
            r5.<init>(r12)     // Catch: java.io.IOException -> L3c java.lang.Exception -> Lba
            goto L46
        L3c:
            r5 = move-exception
            java.lang.String r4 = "java/io/IOException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r2, r4, r3)     // Catch: java.lang.Exception -> Lba
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r5)     // Catch: java.lang.Exception -> Lba
            r5 = r0
        L46:
            if (r5 == 0) goto L5e
            java.lang.String r4 = "Orientation"
            int r5 = m992x3ab0dc45(r5, r4, r10)     // Catch: java.lang.Exception -> Lba
            r4 = 3
            if (r5 == r4) goto L65
            r4 = 6
            if (r5 == r4) goto L5b
            r4 = 8
            if (r5 != r4) goto L5e
            r6 = 270(0x10e, float:3.78E-43)
            goto L67
        L5b:
            r6 = 90
            goto L67
        L5e:
            r6 = 0
            goto L67
        L60:
            int r6 = r15.getRotation()     // Catch: java.lang.Exception -> Lba
            goto L67
        L65:
            r6 = 180(0xb4, float:2.52E-43)
        L67:
            r7 = 1
            if (r18 == 0) goto L7a
            int r5 = r9.getWidth()     // Catch: java.lang.Exception -> Lba
            int r4 = r9.getHeight()     // Catch: java.lang.Exception -> Lba
            int[] r4 = calAutoScale(r13, r14, r5, r4, r6)     // Catch: java.lang.Exception -> Lba
            r13 = r4[r10]     // Catch: java.lang.Exception -> Lba
            r14 = r4[r7]     // Catch: java.lang.Exception -> Lba
        L7a:
            if (r17 == 0) goto L90
            android.graphics.Bitmap r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(r9, r13, r14, r7)     // Catch: java.lang.Exception -> Lba
            boolean r4 = r5.sameAs(r9)     // Catch: java.lang.Exception -> Lba
            if (r4 != 0) goto L8f
            boolean r4 = r9.isRecycled()     // Catch: java.lang.Exception -> Lba
            if (r4 != 0) goto L8f
            r9.recycle()     // Catch: java.lang.Exception -> Lba
        L8f:
            r9 = r5
        L90:
            if (r6 == 0) goto Lb3
            android.graphics.Matrix r14 = new android.graphics.Matrix     // Catch: java.lang.Exception -> Lba
            r14.<init>()     // Catch: java.lang.Exception -> Lba
            float r4 = (float) r6     // Catch: java.lang.Exception -> Lba
            r14.postRotate(r4)     // Catch: java.lang.Exception -> Lba
            int r12 = r9.getWidth()     // Catch: java.lang.Exception -> Lba
            int r13 = r9.getHeight()     // Catch: java.lang.Exception -> Lba
            r15 = 1
            r11 = r10
            android.graphics.Bitmap r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(r9, r10, r11, r12, r13, r14, r15)     // Catch: java.lang.Exception -> Lba
            boolean r4 = r9.isRecycled()     // Catch: java.lang.Exception -> Lba
            if (r4 != 0) goto Lb2
            r9.recycle()     // Catch: java.lang.Exception -> Lba
        Lb2:
            r9 = r5
        Lb3:
            if (r16 == 0) goto Lb9
            android.graphics.Bitmap r9 = makeDimensionEven(r9)     // Catch: java.lang.Exception -> Lba
        Lb9:
            return r9
        Lba:
            r5 = move-exception
            java.lang.String r4 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r2, r4, r3)
            r5.getMessage()
            X.C542910LAw.LIZ(r8)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.vesdk.utils.BitmapLoader.loadBitmap(java.lang.String, int, int, com.ss.android.vesdk.utils.BitmapLoader$ImageRotation, boolean, boolean, boolean):android.graphics.Bitmap");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b1  */
    /* JADX WARN: Type inference failed for: r7v0, types: [android.net.Uri, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap loadBitmapCompat(android.content.ContentResolver r15, java.lang.String r16, int r17, int r18, com.ss.android.vesdk.utils.BitmapLoader.ImageRotation r19, boolean r20, boolean r21) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.vesdk.utils.BitmapLoader.loadBitmapCompat(android.content.ContentResolver, java.lang.String, int, int, com.ss.android.vesdk.utils.BitmapLoader$ImageRotation, boolean, boolean):android.graphics.Bitmap");
    }
}
