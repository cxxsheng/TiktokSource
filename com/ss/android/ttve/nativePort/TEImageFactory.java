package com.ss.android.ttve.nativePort;

import X.C1765120vvP;
import X.C454840Hln;
import X.C454850Hlo;
import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Paint;
import android.graphics.Rect;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.vesdk.VEConfigCenter;
import com.ss.android.vesdk.VEFileUtils;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;

/* loaded from: classes30.dex */
public class TEImageFactory {
    public static RandomAccessFile raf;

    /* renamed from: com_ss_android_ttve_nativePort_TEImageFactory_-62856148_android_media_ExifInterface_getAttributeInt, reason: not valid java name */
    public static int m806xf39e78f7(ExifInterface exifInterface, String str, int i) {
        if (HeliosOptimize.shouldSkip(100022, exifInterface)) {
            return exifInterface.getAttributeInt(str, i);
        }
        Object[] objArr = {str, Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(100022, exifInterface, objArr)) {
            return exifInterface.getAttributeInt(str, i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;I)I");
        extraInfo.setHashTokenValue(-62856148);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100022, "android/media/ExifInterface", "getAttributeInt", exifInterface, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : exifInterface.getAttributeInt(str, i);
    }

    /* loaded from: classes11.dex */
    public static class ImageInfo {
        public Bitmap bitmap;
        public String colorSpace;
        public int height;
        public String mimeType;
        public int rotation;
        public int width;

        public Bitmap getBitmap() {
            return this.bitmap;
        }

        public String getColorSpace() {
            return this.colorSpace;
        }

        public int getHeight() {
            return this.height;
        }

        public String getMimeType() {
            return this.mimeType;
        }

        public int getRotation() {
            return this.rotation;
        }

        public int getWidth() {
            return this.width;
        }
    }

    public static boolean isDeviceOptOpen() {
        VEConfigCenter.ValuePkt value = VEConfigCenter.getInstance().getValue("ve_enable_schdule_device_capability_opt");
        if (value == null || value.getValue() == null || !(value.getValue() instanceof Integer) || ((Integer) value.getValue()).intValue() < 7) {
            return false;
        }
        return true;
    }

    public static void recycleBitmap(Bitmap bitmap) {
        if (bitmap != null && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
    }

    public static ImageInfo decodeFile(ContentResolver contentResolver, String str) {
        return decodeFile(contentResolver, str, null, 0, 0, -1, null);
    }

    public static Bitmap copyByDraw(Bitmap.Config config, Bitmap bitmap) {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap.getWidth(), bitmap.getHeight(), config);
        new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public static String getImageColorSpace(ContentResolver contentResolver, String str) {
        String name = "Unknown";
        if (Build.VERSION.SDK_INT < 26) {
            return "Unknown";
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        Bitmap bitmapDecodeFileCompat = decodeFileCompat(contentResolver, str, options);
        ColorSpace colorSpace = options.outColorSpace;
        if (colorSpace != null) {
            name = colorSpace.getName();
        }
        if (isDeviceOptOpen()) {
            recycleBitmap(bitmapDecodeFileCompat);
        }
        return name;
    }

    public static ImageInfo getImageInfo(ContentResolver contentResolver, String str) {
        String strSubstring;
        ColorSpace colorSpace;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (VEConfigCenter.getInstance().getValue("ve_enable_cache_file_info_opt", false).booleanValue()) {
            C454840Hln c454840Hln = C454850Hlo.LIZ;
            if (c454840Hln.LIZ.containsKey(str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getImageInfo cache cost = ");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                sb.append(", filePath = ");
                sb.append(C1765120vvP.LJFF(str));
                C1765120vvP.LIZ("TEImageFactory", StringBuilderCache.release(sb));
                return c454840Hln.LIZ.get(str);
            }
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        Bitmap bitmapDecodeFileCompat = decodeFileCompat(contentResolver, str, options);
        ImageInfo imageInfo = new ImageInfo();
        imageInfo.width = options.outWidth;
        imageInfo.height = options.outHeight;
        imageInfo.mimeType = options.outMimeType;
        if (Build.VERSION.SDK_INT >= 26 && (colorSpace = options.outColorSpace) != null) {
            imageInfo.colorSpace = colorSpace.getName();
        } else {
            imageInfo.colorSpace = "Unknown";
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getImageInfo colorSapce is ");
        sb2.append(imageInfo.colorSpace);
        sb2.append(" ,width is ");
        sb2.append(imageInfo.width);
        sb2.append(" ,height is ");
        sb2.append(imageInfo.height);
        sb2.append(" ,mimeType is ");
        sb2.append(imageInfo.mimeType);
        C1765120vvP.LJI("TEImageFactory", StringBuilderCache.release(sb2));
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf >= 0 && iLastIndexOf + 1 < str.length()) {
            strSubstring = str.substring(str.lastIndexOf(46) + 1);
        } else {
            strSubstring = null;
        }
        if (imageInfo.mimeType != null && strSubstring != null && (strSubstring.equals("mpg") || strSubstring.equals("mpeg"))) {
            imageInfo.mimeType = null;
        }
        if (isDeviceOptOpen()) {
            recycleBitmap(bitmapDecodeFileCompat);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("getImageInfo cost = ");
        sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb3.append(", filePath = ");
        sb3.append(C1765120vvP.LJFF(str));
        C1765120vvP.LIZ("TEImageFactory", StringBuilderCache.release(sb3));
        C454850Hlo.LIZ.LIZ.put(str, imageInfo);
        return imageInfo;
    }

    /* JADX WARN: Not initialized variable reg: 11, insn: 0x00f1: IF  (r11 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:65:? (LINE:34013425), block:B:48:0x00f1 */
    public static int getRotation(ContentResolver contentResolver, String str) throws IOException {
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        ParcelFileDescriptor parcelFileDescriptor;
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i = 0;
        if (VEConfigCenter.getInstance().getValue("ve_enable_cache_file_info_opt", false).booleanValue()) {
            C454840Hln c454840Hln = C454850Hlo.LIZ;
            if (c454840Hln.LIZIZ.containsKey(str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getRotation cache cost = ");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                sb.append(", filePath = ");
                sb.append(str);
                C1765120vvP.LIZ("TEImageFactory", StringBuilderCache.release(sb));
                return c454840Hln.LIZIZ.get(str).intValue();
            }
        }
        ExifInterface exifInterface = null;
        if (!VEFileUtils.isAndroidUriPath(str)) {
            try {
                exifInterface = new ExifInterface(str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ttve.nativePort.TEImageFactory", "getRotation", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return 0;
            }
        } else {
            if (contentResolver == null) {
                C1765120vvP.LIZJ("TEImageFactory", "contentResolver should not be null after Android Q");
                return 0;
            }
            try {
                try {
                    try {
                        parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(Uri.parse(str), "r");
                    } catch (Throwable th) {
                        if (parcelFileDescriptor != null) {
                            try {
                                parcelFileDescriptor.close();
                                throw th;
                            } catch (IOException e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.ttve.nativePort.TEImageFactory", "getRotation", "java/io/IOException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                throw th;
                            }
                        }
                        throw th;
                    }
                } catch (Exception e3) {
                    e = e3;
                    parcelFileDescriptorOpenFileDescriptor = null;
                } catch (Throwable th2) {
                    throw th2;
                }
            } catch (IOException e4) {
                CatcherTrace.reportThrowable(e4, "c.s.a.ttve.nativePort.TEImageFactory", "getRotation", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
            }
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                return 0;
            }
            try {
                if (Build.VERSION.SDK_INT >= 24) {
                    exifInterface = new ExifInterface(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                }
                parcelFileDescriptorOpenFileDescriptor.close();
                if (exifInterface != null) {
                }
            } catch (Exception e5) {
                e = e5;
                CatcherTrace.reportThrowable(e, "c.s.a.ttve.nativePort.TEImageFactory", "getRotation", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return 0;
                }
                return i;
            }
            return i;
        }
        int iM806xf39e78f7 = m806xf39e78f7(exifInterface, "Orientation", 0);
        if (iM806xf39e78f7 != 3) {
            if (iM806xf39e78f7 != 6) {
                if (iM806xf39e78f7 == 8) {
                    i = 270;
                }
            } else {
                i = 90;
            }
        } else {
            i = 180;
        }
        C454850Hlo.LIZ.LIZIZ.put(str, Integer.valueOf(i));
        C1765120vvP.LIZ("TEImageFactory", "getRotation cost = " + (System.currentTimeMillis() - jCurrentTimeMillis) + ", filePath = " + str);
        return i;
    }

    public static Bitmap decodeFileCompat(ContentResolver contentResolver, String str, BitmapFactory.Options options) {
        return decodeFileCompat(contentResolver, str, options, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002b A[PHI: r1
      0x002b: PHI (r1v1 java.lang.String) = (r1v19 java.lang.String), (r1v20 java.lang.String) binds: [B:3:0x001a, B:7:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap decodeFileCompatBeforeQ(java.lang.String r10, android.graphics.BitmapFactory.Options r11, android.graphics.Rect r12) throws java.io.IOException {
        /*
            java.lang.String r9 = "mz decodeFileDescriptor error "
            java.lang.String r6 = "mz raf close error "
            java.lang.String r8 = "java/io/IOException"
            java.lang.String r4 = "TEImageFactory"
            java.lang.String r7 = "1"
            java.lang.String r5 = "decodeFileCompatBeforeQ"
            java.lang.String r3 = "c.s.a.ttve.nativePort.TEImageFactory"
            java.lang.String r0 = android.os.Build.MANUFACTURER
            java.lang.String r1 = r0.toLowerCase()
            java.lang.String r0 = "meizu"
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L2b
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 24
            if (r1 == r0) goto L26
            r0 = 25
            if (r1 != r0) goto L2b
        L26:
            r0 = 1
        L27:
            r2 = 0
            if (r0 == 0) goto Lca
            goto L2d
        L2b:
            r0 = 0
            goto L27
        L2d:
            java.io.RandomAccessFile r1 = new java.io.RandomAccessFile     // Catch: java.lang.Throwable -> L5b java.io.FileNotFoundException -> L79
            java.lang.String r0 = "r"
            r1.<init>(r10, r0)     // Catch: java.lang.Throwable -> L5b java.io.FileNotFoundException -> L79
            java.io.FileDescriptor r0 = r1.getFD()     // Catch: java.lang.Throwable -> L57 java.io.FileNotFoundException -> L59
            android.graphics.Bitmap r2 = decodeImage(r12, r2, r0, r10, r11)     // Catch: java.lang.Throwable -> L57 java.io.FileNotFoundException -> L59
            r1.close()     // Catch: java.io.IOException -> L40
            goto L56
        L40:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r5, r8, r7)
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r6)
            r0.append(r1)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            X.C1765120vvP.LIZJ(r4, r0)
            return r2
        L56:
            return r2
        L57:
            r10 = move-exception
            goto L5d
        L59:
            r10 = move-exception
            goto L7b
        L5b:
            r10 = move-exception
            r1 = r2
        L5d:
            java.lang.String r0 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r10, r3, r5, r0, r7)     // Catch: java.lang.Throwable -> Lad
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lad
            r0.append(r9)     // Catch: java.lang.Throwable -> Lad
            r0.append(r10)     // Catch: java.lang.Throwable -> Lad
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)     // Catch: java.lang.Throwable -> Lad
            X.C1765120vvP.LIZJ(r4, r0)     // Catch: java.lang.Throwable -> Lad
            if (r1 == 0) goto Lac
            r1.close()     // Catch: java.io.IOException -> L97
            return r2
        L79:
            r10 = move-exception
            r1 = r2
        L7b:
            java.lang.String r0 = "java/io/FileNotFoundException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r10, r3, r5, r0, r7)     // Catch: java.lang.Throwable -> Lad
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lad
            r0.append(r9)     // Catch: java.lang.Throwable -> Lad
            r0.append(r10)     // Catch: java.lang.Throwable -> Lad
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)     // Catch: java.lang.Throwable -> Lad
            X.C1765120vvP.LIZJ(r4, r0)     // Catch: java.lang.Throwable -> Lad
            if (r1 == 0) goto Lac
            r1.close()     // Catch: java.io.IOException -> L97
            return r2
        L97:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r5, r8, r7)
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r6)
            r0.append(r1)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            X.C1765120vvP.LIZJ(r4, r0)
        Lac:
            return r2
        Lad:
            r2 = move-exception
            if (r1 == 0) goto Lc9
            r1.close()     // Catch: java.io.IOException -> Lb4
            throw r2
        Lb4:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r5, r8, r7)
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r6)
            r0.append(r1)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            X.C1765120vvP.LIZJ(r4, r0)
        Lc9:
            throw r2
        Lca:
            android.graphics.Bitmap r0 = decodeImage(r12, r2, r2, r10, r11)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ttve.nativePort.TEImageFactory.decodeFileCompatBeforeQ(java.lang.String, android.graphics.BitmapFactory$Options, android.graphics.Rect):android.graphics.Bitmap");
    }

    public static Bitmap decodeFileCompat(ContentResolver contentResolver, String str, BitmapFactory.Options options, Rect rect) {
        if (!VEFileUtils.isAndroidUriPath(str)) {
            return decodeFileCompatBeforeQ(str, options, rect);
        }
        return decodeFileCompatAfterQ(contentResolver, str, options, rect);
    }

    public static Bitmap decodeFileCompatAfterQ(ContentResolver contentResolver, String str, BitmapFactory.Options options, Rect rect) throws IOException {
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        if (contentResolver == null) {
            C1765120vvP.LIZJ("TEImageFactory", "contentResolver should not be null after Android Q");
            return null;
        }
        try {
            parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(Uri.parse(str), "r");
            try {
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    C1765120vvP.LIZJ("TEImageFactory", "can not open file descriptor");
                    return null;
                }
                Bitmap bitmapDecodeImage = decodeImage(rect, null, parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), str, options);
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return bitmapDecodeImage;
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ttve.nativePort.TEImageFactory", "decodeFileCompatAfterQ", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return bitmapDecodeImage;
                }
            } catch (Throwable th) {
                th = th;
                try {
                    CatcherTrace.reportThrowable(th, "c.s.a.ttve.nativePort.TEImageFactory", "decodeFileCompatAfterQ", "java/lang/Throwable", ProfileManager.VERSION);
                    C1765120vvP.LIZLLL("TEImageFactory", "decodeFileCompatAfterQ exception!", th);
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        try {
                            parcelFileDescriptorOpenFileDescriptor.close();
                            return null;
                        } catch (IOException e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.ttve.nativePort.TEImageFactory", "decodeFileCompatAfterQ", "java/io/IOException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                            return null;
                        }
                    }
                    return null;
                } catch (Throwable th2) {
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        try {
                            parcelFileDescriptorOpenFileDescriptor.close();
                            throw th2;
                        } catch (IOException e3) {
                            CatcherTrace.reportThrowable(e3, "c.s.a.ttve.nativePort.TEImageFactory", "decodeFileCompatAfterQ", "java/io/IOException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                            throw th2;
                        }
                    }
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            parcelFileDescriptorOpenFileDescriptor = null;
        }
    }

    public static Bitmap decodeImage(Rect rect, Rect rect2, FileDescriptor fileDescriptor, final String str, final BitmapFactory.Options options) {
        if (rect == null) {
            try {
                if (fileDescriptor != null) {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFileDescriptor(fileDescriptor, rect2, options);
                }
                final Bitmap[] bitmapArr = new Bitmap[1];
                TEUtils.nativeTryExecute(new Runnable() { // from class: X.0Kb0
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        bitmapArr[0] = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str, options);
                    }
                });
                return bitmapArr[0];
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.ttve.nativePort.TEImageFactory", "decim", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("BitmapRegionDecoder filePath mode error ");
                sb.append(th);
                C1765120vvP.LIZJ("TEImageFactory", StringBuilderCache.release(sb));
                return null;
            }
        }
        try {
            if (fileDescriptor != null) {
                return BitmapRegionDecoder.newInstance(fileDescriptor, false).decodeRegion(rect, options);
            }
            return BitmapRegionDecoder.newInstance(str, false).decodeRegion(rect, options);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.ttve.nativePort.TEImageFactory", "decim", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("BitmapRegionDecoder filePath mode error ");
            sb2.append(th2);
            C1765120vvP.LIZJ("TEImageFactory", StringBuilderCache.release(sb2));
            return null;
        }
    }

    public static ImageInfo decodeFile(ContentResolver contentResolver, String str, BitmapFactory.Options options, int i, int i2, int i3) {
        return decodeFile(contentResolver, str, options, i, i2, i3, null);
    }

    public static int writeFrame2file(byte[] bArr, int i, int i2, int i3, int i4, String str) throws Throwable {
        FileOutputStream fileOutputStream;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(byteBufferWrap);
        C1765120vvP.LJI("TEImageFactory", "writeFrameData2JPGFile path " + str);
        File file = new File(str);
        if (file.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                try {
                    file.createNewFile();
                    fileOutputStream = new FileOutputStream(file);
                } catch (Exception e) {
                    e = e;
                }
            } catch (Throwable th) {
                th = th;
            }
        } catch (IOException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.ttve.nativePort.TEImageFactory", "writeFrame2file", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        try {
            if (i3 == 1) {
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.compress(Bitmap.CompressFormat.JPEG, i4, fileOutputStream);
            } else if (i3 != 0) {
                if (i3 == 2) {
                    Boolean value = VEConfigCenter.getInstance().getValue("ve_enable_android_webp_encode_opt", false);
                    if (Build.VERSION.SDK_INT >= 30 && value.booleanValue()) {
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.compress(Bitmap.CompressFormat.WEBP_LOSSY, i4, fileOutputStream);
                    } else {
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.compress(Bitmap.CompressFormat.WEBP, i4, fileOutputStream);
                    }
                } else {
                    C1765120vvP.LJI("TEImageFactory", "writeFrameData2JPGFile error type = " + i3);
                }
            } else {
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.compress(Bitmap.CompressFormat.PNG, i4, fileOutputStream);
            }
            fileOutputStream.flush();
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
            fileOutputStream.close();
            return 0;
        } catch (Exception e3) {
            e = e3;
            fileOutputStream2 = fileOutputStream;
            CatcherTrace.reportThrowable(e, "c.s.a.ttve.nativePort.TEImageFactory", "writeFrame2file", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
            if (fileOutputStream2 != null) {
                fileOutputStream2.close();
                return 0;
            }
            return 0;
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                    throw th;
                } catch (IOException e4) {
                    CatcherTrace.reportThrowable(e4, "c.s.a.ttve.nativePort.TEImageFactory", "writeFrame2file", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                    throw th;
                }
            }
            throw th;
        }
    }

    public static ImageInfo decodeFile(ContentResolver contentResolver, String str, BitmapFactory.Options options, int i, int i2, int i3, Rect rect) {
        int iCalBestSampleSize2;
        if (options == null) {
            options = new BitmapFactory.Options();
        }
        if (Build.VERSION.SDK_INT >= 26) {
            if (i3 != 1) {
                options.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
            } else {
                options.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
            }
        }
        if (i > 0 && i2 > 0) {
            options.inJustDecodeBounds = true;
            Bitmap bitmapDecodeFileCompat = decodeFileCompat(contentResolver, str, options);
            if (!VEConfigCenter.getInstance().getValue("ve_enable_img_downsample_calculate_opt", false).booleanValue() && !VEConfigCenter.getInstance().getValue("ve_enable_image_decode_sharpness_opt", false).booleanValue()) {
                iCalBestSampleSize2 = TEJpegUtils.calBestSampleSize(options.outWidth, options.outHeight, i, i2);
            } else {
                iCalBestSampleSize2 = TEJpegUtils.calBestSampleSize2(options.outWidth, options.outHeight, i, i2);
            }
            if (iCalBestSampleSize2 > 0) {
                options.inSampleSize = iCalBestSampleSize2;
            }
            options.inJustDecodeBounds = false;
            if (isDeviceOptOpen()) {
                recycleBitmap(bitmapDecodeFileCompat);
            }
        }
        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
        Bitmap bitmapDecodeFileCompat2 = decodeFileCompat(contentResolver, str, options, rect);
        if (bitmapDecodeFileCompat2 == null) {
            C1765120vvP.LIZJ("TEImageFactory", "bitmap is null");
            return null;
        }
        Bitmap.Config config = bitmapDecodeFileCompat2.getConfig();
        Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
        if (config != config2) {
            Bitmap bitmapCopyByDraw = copyByDraw(config2, bitmapDecodeFileCompat2);
            recycleBitmap(bitmapDecodeFileCompat2);
            bitmapDecodeFileCompat2 = bitmapCopyByDraw;
        }
        ImageInfo imageInfo = new ImageInfo();
        imageInfo.width = bitmapDecodeFileCompat2.getWidth();
        imageInfo.height = bitmapDecodeFileCompat2.getHeight();
        imageInfo.bitmap = bitmapDecodeFileCompat2;
        imageInfo.mimeType = "bitmap";
        imageInfo.rotation = getRotation(contentResolver, str);
        return imageInfo;
    }
}
