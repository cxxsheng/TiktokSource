package com.ss.avframework.livestreamv2.utils;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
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
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.FileNotFoundException;
import java.io.IOException;

/* loaded from: classes5.dex */
public class ImageLoadUtils {
    public static boolean isSampleSizeRound = false;
    public static int maxSide = 4096;

    public static int UpAlignPo2(int i, int i2) {
        return ((i + i2) - 1) & (~(i2 - 1));
    }

    /* renamed from: com_ss_avframework_livestreamv2_utils_ImageLoadUtils_-1532556158_android_media_ExifInterface_getAttributeInt, reason: not valid java name */
    public static int m1005x9dbaca16(ExifInterface exifInterface, String str, int i) {
        if (HeliosOptimize.shouldSkip(100022, exifInterface)) {
            return exifInterface.getAttributeInt(str, i);
        }
        Object[] objArr = {str, Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(100022, exifInterface, objArr)) {
            return exifInterface.getAttributeInt(str, i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;I)I");
        extraInfo.setHashTokenValue(-1532556158);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100022, "android/media/ExifInterface", "getAttributeInt", exifInterface, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : exifInterface.getAttributeInt(str, i);
    }

    public static int com_ss_avframework_livestreamv2_utils_ImageLoadUtils_1887447914_android_media_ExifInterface_getAttributeInt(ExifInterface exifInterface, String str, int i) {
        if (HeliosOptimize.shouldSkip(100022, exifInterface)) {
            return exifInterface.getAttributeInt(str, i);
        }
        Object[] objArr = {str, Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(100022, exifInterface, objArr)) {
            return exifInterface.getAttributeInt(str, i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;I)I");
        extraInfo.setHashTokenValue(1887447914);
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
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.ImageLoadUtils", "makeDimensionEven", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0053, code lost:
    
        if (r8 == null) goto L41;
     */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0079: IF  (r7 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:60:? (LINE:33947769), block:B:43:0x0079 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int getRotation(android.content.ContentResolver r9, java.lang.String r10) throws java.io.IOException {
        /*
            java.lang.String r0 = "content"
            boolean r0 = r10.startsWith(r0)
            r3 = 0
            java.lang.String r6 = "1"
            java.lang.String r5 = "java/io/IOException"
            java.lang.String r4 = "getRotation"
            java.lang.String r2 = "c.s.av.liv2.ut.ImageLoadUtils"
            r8 = 0
            if (r0 != 0) goto L18
            android.media.ExifInterface r8 = new android.media.ExifInterface     // Catch: java.io.IOException -> L70
            r8.<init>(r10)     // Catch: java.io.IOException -> L70
            goto L55
        L18:
            if (r9 != 0) goto L1b
            return r3
        L1b:
            android.net.Uri r1 = android.net.Uri.parse(r10)
            java.lang.String r0 = "r"
            android.os.ParcelFileDescriptor r7 = r9.openFileDescriptor(r1, r0)     // Catch: java.io.IOException -> L3e java.lang.Throwable -> L87
            if (r7 != 0) goto L28
            return r3
        L28:
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.io.IOException -> L3c java.lang.Throwable -> L78
            r0 = 24
            if (r1 < r0) goto L38
            android.media.ExifInterface r1 = new android.media.ExifInterface     // Catch: java.io.IOException -> L3c java.lang.Throwable -> L78
            java.io.FileDescriptor r0 = r7.getFileDescriptor()     // Catch: java.io.IOException -> L3c java.lang.Throwable -> L78
            r1.<init>(r0)     // Catch: java.io.IOException -> L3c java.lang.Throwable -> L78
            r8 = r1
        L38:
            r7.close()     // Catch: java.io.IOException -> L4c
            goto L53
        L3c:
            r0 = move-exception
            goto L40
        L3e:
            r0 = move-exception
            r7 = r8
        L40:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r4, r5, r6)     // Catch: java.lang.Throwable -> L78
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)     // Catch: java.lang.Throwable -> L78
            if (r7 == 0) goto L77
            r7.close()     // Catch: java.io.IOException -> L4c
            goto L6f
        L4c:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r4, r5, r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L53:
            if (r8 == 0) goto L77
        L55:
            java.lang.String r0 = "Orientation"
            int r1 = m1005x9dbaca16(r8, r0, r3)
            r0 = 3
            if (r1 == r0) goto L6c
            r0 = 6
            if (r1 == r0) goto L69
            r0 = 8
            if (r1 == r0) goto L66
            return r3
        L66:
            r0 = 270(0x10e, float:3.78E-43)
            return r0
        L69:
            r0 = 90
            return r0
        L6c:
            r0 = 180(0xb4, float:2.52E-43)
            return r0
        L6f:
            return r3
        L70:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r4, r5, r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L77:
            return r3
        L78:
            r1 = move-exception
            if (r7 == 0) goto L88
            r7.close()     // Catch: java.io.IOException -> L7f
            throw r1
        L7f:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r4, r5, r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            throw r1
        L87:
            r1 = move-exception
        L88:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.livestreamv2.utils.ImageLoadUtils.getRotation(android.content.ContentResolver, java.lang.String):int");
    }

    public static Bitmap loadBitmapCompat(ContentResolver contentResolver, String str, int i, int i2) {
        return loadBitmapCompat(contentResolver, str, i, i2, ImageRotation.INVALID, true);
    }

    public static Bitmap loadBitmapCompat(Context context, String str, int i, int i2) {
        return loadBitmapCompat(context.getContentResolver(), str, i, i2, ImageRotation.INVALID, true);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x0099 -> B:53:0x0020). Please report as a decompilation issue!!! */
    public static int calculateInSampleSize(ContentResolver contentResolver, String str, int i, int i2) throws IOException {
        int iMax;
        if (i == -1 || i2 == -1) {
            return 1;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        if (!str.startsWith(MiPushMessage.KEY_CONTENT)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str, options);
        } else {
            Uri uri = Uri.parse(str);
            if (contentResolver == null) {
                return 1;
            }
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = null;
            try {
                try {
                    try {
                        try {
                            parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(uri, "r");
                        } catch (Throwable th) {
                            if (parcelFileDescriptorOpenFileDescriptor != null) {
                                try {
                                    parcelFileDescriptorOpenFileDescriptor.close();
                                    throw th;
                                } catch (IOException e) {
                                    CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.ImageLoadUtils", "calculateInSampleSize", "java/io/IOException", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                    throw th;
                                }
                            }
                            throw th;
                        }
                    } catch (FileNotFoundException e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.av.liv2.ut.ImageLoadUtils", "calculateInSampleSize", "java/io/FileNotFoundException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        if (parcelFileDescriptorOpenFileDescriptor != null) {
                            parcelFileDescriptorOpenFileDescriptor.close();
                        }
                    }
                } catch (OutOfMemoryError e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.av.liv2.ut.ImageLoadUtils", "calculateInSampleSize", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    }
                }
            } catch (IOException e4) {
                CatcherTrace.reportThrowable(e4, "c.s.av.liv2.ut.ImageLoadUtils", "calculateInSampleSize", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
            }
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                return 1;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), new Rect(-1, -1, -1, -1), options);
            parcelFileDescriptorOpenFileDescriptor.close();
        }
        int i3 = options.outHeight;
        int i4 = options.outWidth;
        if (i2 <= i) {
            i2 = i;
            i = i2;
        }
        if (i3 > i4) {
            i4 = i3;
            i3 = i4;
        }
        if (i3 <= i && i4 <= i2) {
            iMax = 0;
        } else {
            float f = i4 / i2;
            float f2 = i3 / i;
            if (isSampleSizeRound) {
                iMax = Math.round(Math.max(f2, f));
                while (Math.max(i4, i3) / iMax > maxSide) {
                    iMax *= 2;
                }
            } else {
                iMax = (int) Math.max(f2, f);
            }
        }
        return Math.max(1, iMax);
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

    public static Bitmap loadBitmapCompat(ContentResolver contentResolver, String str, int i, int i2, ImageRotation imageRotation, boolean z) {
        return loadBitmapCompat(contentResolver, str, i, i2, ImageRotation.INVALID, z, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap loadBitmap(java.lang.String r11, int r12, int r13, com.ss.avframework.livestreamv2.utils.ImageLoadUtils.ImageRotation r14, boolean r15, boolean r16, boolean r17) {
        /*
            java.lang.String r3 = "1"
            java.lang.String r2 = "lobit"
            java.lang.String r1 = "c.s.av.liv2.ut.ImageLoadUtils"
            android.graphics.BitmapFactory$Options r5 = new android.graphics.BitmapFactory$Options
            r5.<init>()
            r0 = 0
            if (r12 <= 0) goto L16
            if (r13 <= 0) goto L16
            int r4 = calculateInSampleSize(r0, r11, r12, r13)
            r5.inSampleSize = r4
        L16:
            android.graphics.Bitmap r8 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(r11, r5)     // Catch: java.lang.OutOfMemoryError -> Lbc
            if (r8 != 0) goto L1d
            return r0
        L1d:
            r5 = 1
            if (r16 == 0) goto L34
            android.graphics.Bitmap r6 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(r8, r12, r13, r5)     // Catch: java.lang.OutOfMemoryError -> Lbc
            boolean r4 = r6.sameAs(r8)     // Catch: java.lang.OutOfMemoryError -> Lbc
            if (r4 != 0) goto L33
            boolean r4 = r8.isRecycled()     // Catch: java.lang.OutOfMemoryError -> Lbc
            if (r4 != 0) goto L33
            r8.recycle()     // Catch: java.lang.OutOfMemoryError -> Lbc
        L33:
            r8 = r6
        L34:
            com.ss.avframework.livestreamv2.utils.ImageLoadUtils$ImageRotation r4 = com.ss.avframework.livestreamv2.utils.ImageLoadUtils.ImageRotation.INVALID     // Catch: java.lang.OutOfMemoryError -> Lbc
            r9 = 0
            if (r14 != r4) goto L63
            android.media.ExifInterface r6 = new android.media.ExifInterface     // Catch: java.io.IOException -> L3f java.lang.OutOfMemoryError -> Lbc
            r6.<init>(r11)     // Catch: java.io.IOException -> L3f java.lang.OutOfMemoryError -> Lbc
            goto L49
        L3f:
            r6 = move-exception
            java.lang.String r4 = "java/io/IOException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r1, r2, r4, r3)     // Catch: java.lang.OutOfMemoryError -> Lbc
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r6)     // Catch: java.lang.OutOfMemoryError -> Lbc
            r6 = r0
        L49:
            if (r6 == 0) goto L61
            java.lang.String r4 = "Orientation"
            int r6 = com_ss_avframework_livestreamv2_utils_ImageLoadUtils_1887447914_android_media_ExifInterface_getAttributeInt(r6, r4, r9)     // Catch: java.lang.OutOfMemoryError -> Lbc
            r4 = 3
            if (r6 == r4) goto L68
            r4 = 6
            if (r6 == r4) goto L5e
            r4 = 8
            if (r6 != r4) goto L61
            r6 = 270(0x10e, float:3.78E-43)
            goto L6a
        L5e:
            r6 = 90
            goto L6a
        L61:
            r6 = 0
            goto L6a
        L63:
            int r6 = r14.getRotation()     // Catch: java.lang.OutOfMemoryError -> Lbc
            goto L6a
        L68:
            r6 = 180(0xb4, float:2.52E-43)
        L6a:
            if (r17 == 0) goto L7c
            int r7 = r8.getWidth()     // Catch: java.lang.OutOfMemoryError -> Lbc
            int r4 = r8.getHeight()     // Catch: java.lang.OutOfMemoryError -> Lbc
            int[] r4 = calAutoScale(r12, r13, r7, r4, r6)     // Catch: java.lang.OutOfMemoryError -> Lbc
            r12 = r4[r9]     // Catch: java.lang.OutOfMemoryError -> Lbc
            r13 = r4[r5]     // Catch: java.lang.OutOfMemoryError -> Lbc
        L7c:
            if (r16 == 0) goto L92
            android.graphics.Bitmap r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(r8, r12, r13, r5)     // Catch: java.lang.OutOfMemoryError -> Lbc
            boolean r4 = r5.sameAs(r8)     // Catch: java.lang.OutOfMemoryError -> Lbc
            if (r4 != 0) goto L91
            boolean r4 = r8.isRecycled()     // Catch: java.lang.OutOfMemoryError -> Lbc
            if (r4 != 0) goto L91
            r8.recycle()     // Catch: java.lang.OutOfMemoryError -> Lbc
        L91:
            r8 = r5
        L92:
            if (r6 == 0) goto Lb5
            android.graphics.Matrix r13 = new android.graphics.Matrix     // Catch: java.lang.OutOfMemoryError -> Lbc
            r13.<init>()     // Catch: java.lang.OutOfMemoryError -> Lbc
            float r4 = (float) r6     // Catch: java.lang.OutOfMemoryError -> Lbc
            r13.postRotate(r4)     // Catch: java.lang.OutOfMemoryError -> Lbc
            int r11 = r8.getWidth()     // Catch: java.lang.OutOfMemoryError -> Lbc
            int r12 = r8.getHeight()     // Catch: java.lang.OutOfMemoryError -> Lbc
            r14 = 1
            r10 = r9
            android.graphics.Bitmap r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(r8, r9, r10, r11, r12, r13, r14)     // Catch: java.lang.OutOfMemoryError -> Lbc
            boolean r4 = r8.isRecycled()     // Catch: java.lang.OutOfMemoryError -> Lbc
            if (r4 != 0) goto Lb4
            r8.recycle()     // Catch: java.lang.OutOfMemoryError -> Lbc
        Lb4:
            r8 = r5
        Lb5:
            if (r15 == 0) goto Lbb
            android.graphics.Bitmap r8 = makeDimensionEven(r8)     // Catch: java.lang.OutOfMemoryError -> Lbc
        Lbb:
            return r8
        Lbc:
            r5 = move-exception
            java.lang.String r4 = "java/lang/OutOfMemoryError"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r2, r4, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.livestreamv2.utils.ImageLoadUtils.loadBitmap(java.lang.String, int, int, com.ss.avframework.livestreamv2.utils.ImageLoadUtils$ImageRotation, boolean, boolean, boolean):android.graphics.Bitmap");
    }

    /* JADX WARN: Not initialized variable reg: 8, insn: 0x00de: MOVE (r10 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]) (LINE:117833950), block:B:61:0x00de */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap loadBitmapCompat(android.content.ContentResolver r17, java.lang.String r18, int r19, int r20, com.ss.avframework.livestreamv2.utils.ImageLoadUtils.ImageRotation r21, boolean r22, boolean r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.livestreamv2.utils.ImageLoadUtils.loadBitmapCompat(android.content.ContentResolver, java.lang.String, int, int, com.ss.avframework.livestreamv2.utils.ImageLoadUtils$ImageRotation, boolean, boolean):android.graphics.Bitmap");
    }
}
