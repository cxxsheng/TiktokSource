package com.bytedance.bdturing.livedetect.camera;

import X.C0X8L;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdturing.livedetect.yuv.TuringYuv;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* loaded from: classes14.dex */
public class ImageUtil {
    public static ImageDataWrapper buildBitmap(C0X8L c0x8l) {
        int i = c0x8l.LJ;
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            return i420ToBitmap(c0x8l);
        }
        return nv21ToBitmap(c0x8l);
    }

    public static Bitmap rgbBytesToBitmap(byte[] bArr) {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray = null;
        if (bArr != null) {
            try {
                if (bArr.length > 0) {
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(bArr, 0, bArr.length);
                    return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdt.liv283.cam1.ImageUtil", "rgbBytesToBitmap", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray;
    }

    public static ImageDataWrapper i420ToBitmap(C0X8L c0x8l) {
        try {
            byte[] bArr = c0x8l.LIZ;
            int i = c0x8l.LIZIZ;
            int i2 = c0x8l.LIZJ;
            return TuringYuv.I420ToBitmap(bArr, new byte[i * i2 * 4], i, i2, c0x8l.LIZLLL);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.liv283.cam1.ImageUtil", "i420ToBitmap", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x003b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static byte[] bitmapToRgbBytes(android.graphics.Bitmap r8) throws java.lang.Throwable {
        /*
            java.lang.String r7 = "1"
            java.lang.String r6 = "java/lang/Exception"
            java.lang.String r5 = "bitmapToRgbBytes"
            java.lang.String r4 = "c.b.bdt.liv283.cam1.ImageUtil"
            r3 = 0
            if (r8 == 0) goto L47
            java.io.ByteArrayOutputStream r2 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Exception -> L1f java.lang.Throwable -> L38
            r2.<init>()     // Catch: java.lang.Exception -> L1f java.lang.Throwable -> L38
            android.graphics.Bitmap$CompressFormat r1 = android.graphics.Bitmap.CompressFormat.JPEG     // Catch: java.lang.Exception -> L1d java.lang.Throwable -> L35
            r0 = 95
            r8.compress(r1, r0, r2)     // Catch: java.lang.Exception -> L1d java.lang.Throwable -> L35
            byte[] r1 = r2.toByteArray()     // Catch: java.lang.Exception -> L1d java.lang.Throwable -> L35
            r3 = r2
            goto L48
        L1d:
            r0 = move-exception
            goto L21
        L1f:
            r0 = move-exception
            r2 = r3
        L21:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L35
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)     // Catch: java.lang.Throwable -> L35
            if (r2 == 0) goto L34
            r2.close()     // Catch: java.lang.Exception -> L2d
            return r3
        L2d:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L34:
            return r3
        L35:
            r1 = move-exception
            r3 = r2
            goto L39
        L38:
            r1 = move-exception
        L39:
            if (r3 == 0) goto L46
            r3.close()     // Catch: java.lang.Exception -> L3f
            throw r1
        L3f:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L46:
            throw r1
        L47:
            r1 = r3
        L48:
            if (r3 == 0) goto L55
            r3.close()     // Catch: java.lang.Exception -> L4e
            return r1
        L4e:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L55:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdturing.livedetect.camera.ImageUtil.bitmapToRgbBytes(android.graphics.Bitmap):byte[]");
    }

    public static ImageDataWrapper nv21ToBitmap(C0X8L c0x8l) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream;
        Bitmap bitmapScaleBitmap = null;
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.liv283.cam1.ImageUtil", "nv21ToBitmap", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        try {
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    new YuvImage(c0x8l.LIZ, 17, c0x8l.LIZIZ, c0x8l.LIZJ, null).compressToJpeg(new Rect(0, 0, c0x8l.LIZIZ, c0x8l.LIZJ), 95, byteArrayOutputStream);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    bitmapScaleBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(byteArray, 0, byteArray.length);
                    byteArrayOutputStream.close();
                    if (bitmapScaleBitmap != null && c0x8l != null) {
                        int i = c0x8l.LIZLLL;
                        if (i > 0) {
                            bitmapScaleBitmap = rotateBitmap(bitmapScaleBitmap, i);
                        }
                        bitmapScaleBitmap = scaleBitmap(bitmapScaleBitmap, 0);
                    }
                } catch (Exception e2) {
                    e = e2;
                    CatcherTrace.reportThrowable(e, "c.b.bdt.liv283.cam1.ImageUtil", "nv21ToBitmap", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    if (byteArrayOutputStream != null) {
                        byteArrayOutputStream.close();
                    }
                    ImageDataWrapper imageDataWrapper = new ImageDataWrapper();
                    imageDataWrapper.bitmap = bitmapScaleBitmap;
                    return imageDataWrapper;
                }
            } catch (Throwable th) {
                if (byteArrayOutputStream != null) {
                    try {
                        byteArrayOutputStream.close();
                        throw th;
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.bdt.liv283.cam1.ImageUtil", "nv21ToBitmap", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                        throw th;
                    }
                }
                throw th;
            }
        } catch (Exception e4) {
            e = e4;
            byteArrayOutputStream = null;
        } catch (Throwable th2) {
            throw th2;
        }
        ImageDataWrapper imageDataWrapper2 = new ImageDataWrapper();
        imageDataWrapper2.bitmap = bitmapScaleBitmap;
        return imageDataWrapper2;
    }

    public static Bitmap rotateBitmap(Bitmap bitmap, int i) {
        Matrix matrix = new Matrix();
        matrix.postRotate(i);
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    public static void saveBitmap(Bitmap bitmap, String str) throws IOException {
        File file = new File(str);
        try {
            if (!file.exists() && bitmap != null && !TextUtils.isEmpty(str)) {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                bitmap.compress(Bitmap.CompressFormat.JPEG, 95, fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.close();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.liv283.cam1.ImageUtil", "sabit", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static Bitmap scaleBitmap(Bitmap bitmap, int i) {
        Matrix matrix = new Matrix();
        if (i == 0) {
            matrix.setScale(-1.0f, 1.0f);
        } else if (1 == i) {
            matrix.setScale(1.0f, -1.0f);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    public static Bitmap RGBAToBitmap(byte[] bArr, int i, int i2) {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = null;
        try {
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(bArr));
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.liv283.cam1.ImageUtil", "RGBAToBitmap", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        }
    }
}
