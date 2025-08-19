package com.bytedance.fresco.heif;

import O.O;
import X.C1888680z8h;
import X.C1888970z9A;
import X.C1889150z9S;
import X.InterfaceC1888870z90;
import X.InterfaceC1889060z9J;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fresco.nativeheif.Heif;
import com.bytedance.fresco.nativeheif.HeifData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.internal.Closeables;
import com.facebook.common.logging.FLog;
import com.facebook.imagepipeline.core.ImagePipelineConfig;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes32.dex */
public class HeifBitmapFactoryImpl implements InterfaceC1888870z90 {
    public static InterfaceC1889060z9J mBitmapCreator;

    public void setBitmapCreator(InterfaceC1889060z9J interfaceC1889060z9J) {
        mBitmapCreator = interfaceC1889060z9J;
    }

    @Override // X.InterfaceC1888870z90
    public Bitmap decodeStream(InputStream inputStream, Rect rect, BitmapFactory.Options options) {
        return decodeStream(inputStream, rect, options, null);
    }

    @Override // X.InterfaceC1888870z90
    public Bitmap decodeThumb(InputStream inputStream, Rect rect, BitmapFactory.Options options) {
        return decodeThumb(inputStream, rect, options, null);
    }

    public Bitmap decodeByteArray(byte[] bArr, int i, int i2, BitmapFactory.Options options) {
        int i3;
        Throwable th;
        HeifData rgba;
        Bitmap.Config config;
        if (bArr.length <= 0) {
            return null;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            if (options != null) {
                try {
                    if (options.inJustDecodeBounds) {
                        int[] iArrLIZLLL = C1888680z8h.LIZLLL(byteArrayInputStream);
                        if (iArrLIZLLL != null) {
                            options.outWidth = iArrLIZLLL[0];
                            options.outHeight = iArrLIZLLL[1];
                        }
                        return null;
                    }
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.b.fre.heif.HeifBitmapFactoryImpl", "decodeByteArray", "java/io/IOException", ProfileManager.VERSION);
                    Closeables.closeQuietly(byteArrayInputStream);
                    return null;
                }
            }
            byteArrayInputStream.reset();
            if (options != null) {
                try {
                    i3 = options.inSampleSize;
                } catch (Throwable th2) {
                    th = th2;
                    CatcherTrace.reportThrowable(th, "c.b.fre.heif.HeifBitmapFactoryImpl", "decodeByteArray", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("HeifFormatDecoder.decode exception:");
                    sb.append(Log.getStackTraceString(th));
                    FLog.e("HeifBitmapFactoryImpl", StringBuilderCache.release(sb));
                    return null;
                }
            } else {
                i3 = 1;
            }
            try {
                if (options != null && options.inPreferredConfig == Bitmap.Config.RGB_565) {
                    rgba = Heif.toRgb565(bArr, C1889150z9S.getTTHeifDecOpt(), bArr.length, C1889150z9S.isHeicUseWpp(), C1889150z9S.getHeicDecodeThreads(), C1889150z9S.isVvicUseWpp(), C1889150z9S.getVvicDecodeThreads(), i3, -1, -1, -1, -1);
                } else {
                    rgba = Heif.toRgba(bArr, C1889150z9S.getTTHeifDecOpt(), bArr.length, C1889150z9S.isHeicUseWpp(), C1889150z9S.getHeicDecodeThreads(), C1889150z9S.isVvicUseWpp(), C1889150z9S.getVvicDecodeThreads(), i3, -1, -1, -1, -1);
                }
                if (rgba != null) {
                    if (options == null) {
                        config = Bitmap.Config.ARGB_8888;
                    } else {
                        config = options.inPreferredConfig;
                    }
                    return rgba.newBitmap(config);
                }
            } catch (Throwable th3) {
                th = th3;
                CatcherTrace.reportThrowable(th, "c.b.fre.heif.HeifBitmapFactoryImpl", "decodeByteArray", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("HeifFormatDecoder.decode exception:");
                sb2.append(Log.getStackTraceString(th));
                FLog.e("HeifBitmapFactoryImpl", StringBuilderCache.release(sb2));
                return null;
            }
            return null;
        } finally {
            Closeables.closeQuietly(byteArrayInputStream);
        }
    }

    @Override // X.InterfaceC1888870z90
    public Bitmap decodeStream(InputStream inputStream, Rect rect, BitmapFactory.Options options, C1888970z9A c1888970z9A) throws IOException {
        InputStream inputStream2;
        int[] iArrLIZLLL;
        try {
            int iAvailable = inputStream.available();
            if (!inputStream.markSupported()) {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
                bufferedInputStream.mark(iAvailable);
                inputStream2 = bufferedInputStream;
            } else {
                inputStream2 = inputStream;
            }
            if (!C1889150z9S.isUseUltimateOptHeifBitmap() && !C1889150z9S.isUseNewOptHeifBitmap() && !C1889150z9S.isOptHeifParse()) {
                if (C1889150z9S.isOptHeifParse()) {
                    iArrLIZLLL = C1888680z8h.LIZLLL(inputStream2);
                } else {
                    iArrLIZLLL = C1888680z8h.LIZLLL(inputStream2);
                }
                if (options != null && options.inJustDecodeBounds) {
                    if (iArrLIZLLL != null) {
                        options.outWidth = iArrLIZLLL[0];
                        options.outHeight = iArrLIZLLL[1];
                    }
                    return null;
                }
                inputStream2.reset();
            }
            if (iAvailable <= 0) {
                return null;
            }
            if (C1889150z9S.isUseNewOptHeifBitmap()) {
                return decodeStreamNewOpt(inputStream2, iAvailable, rect, options, c1888970z9A);
            }
            if (!C1889150z9S.isUseOptHeifBitmap() && !ImagePipelineConfig.getInstance().isUseOptHeifBitmap()) {
                return decodeStreamBefore(inputStream2, rect, options, c1888970z9A);
            }
            return decodeStreamOpt(inputStream2, iAvailable, rect, options, c1888970z9A);
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.fre.heif.HeifBitmapFactoryImpl", "decodeStream", "java/io/IOException", ProfileManager.VERSION);
            return null;
        }
    }

    public Bitmap decodeThumb(InputStream inputStream, Rect rect, BitmapFactory.Options options, C1888970z9A c1888970z9A) {
        HeifData thumbRgba;
        if (options != null && options.inJustDecodeBounds) {
            try {
                int[] iArrLIZLLL = C1888680z8h.LIZLLL(inputStream);
                if (iArrLIZLLL != null) {
                    options.outWidth = iArrLIZLLL[0];
                    options.outHeight = iArrLIZLLL[1];
                }
                return null;
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.fre.heif.HeifBitmapFactoryImpl", "decodeThumb", "java/io/IOException", ProfileManager.VERSION);
                return null;
            }
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            try {
                byte[] bArr = new byte[8192];
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i);
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                if (byteArray.length > 0 && (thumbRgba = Heif.toThumbRgba(byteArray, byteArray.length)) != null) {
                    if (c1888970z9A != null) {
                        c1888970z9A.LIZ = thumbRgba.error;
                    }
                    Bitmap bitmapNewBitmap = thumbRgba.newBitmap(null);
                    try {
                        Closeables.close(byteArrayOutputStream, true);
                        return bitmapNewBitmap;
                    } catch (IOException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.fre.heif.HeifBitmapFactoryImpl", "decodeThumb", "java/io/IOException", ProfileManager.VERSION);
                        return bitmapNewBitmap;
                    }
                }
                Closeables.close(byteArrayOutputStream, true);
                return null;
            } catch (Throwable th) {
                try {
                    CatcherTrace.reportThrowable(th, "c.b.fre.heif.HeifBitmapFactoryImpl", "decodeThumb", "java/lang/Throwable", ProfileManager.VERSION);
                    new StringBuilder();
                    FLog.e("HeifBitmapFactoryImpl", O.C("HeifFormatDecoder.decodeThumb exception:", Log.getStackTraceString(th)));
                    Closeables.close(byteArrayOutputStream, true);
                    return null;
                } catch (Throwable th2) {
                    try {
                        Closeables.close(byteArrayOutputStream, true);
                        throw th2;
                    } catch (IOException e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.fre.heif.HeifBitmapFactoryImpl", "decodeThumb", "java/io/IOException", ProfileManager.VERSION);
                        throw th2;
                    }
                }
            }
        } catch (IOException e4) {
            CatcherTrace.reportThrowable(e4, "c.b.fre.heif.HeifBitmapFactoryImpl", "decodeThumb", "java/io/IOException", ProfileManager.VERSION);
            return null;
        }
    }

    public Bitmap decodeStreamBefore(InputStream inputStream, Rect rect, BitmapFactory.Options options, C1888970z9A c1888970z9A) {
        int i;
        HeifData rgba;
        String str;
        Bitmap.Config config;
        String str2;
        Rect rect2 = rect;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (rect2 == null) {
            rect2 = new Rect();
        }
        try {
            try {
                byte[] bArr = new byte[8192];
                while (true) {
                    int i2 = inputStream.read(bArr);
                    if (i2 == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i2);
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                if (byteArray.length > 0) {
                    if (options != null) {
                        i = options.inSampleSize;
                    } else {
                        i = 1;
                    }
                    if (options != null && options.inPreferredConfig == Bitmap.Config.RGB_565) {
                        rgba = Heif.toRgb565(byteArray, C1889150z9S.getTTHeifDecOpt(), byteArray.length, C1889150z9S.isHeicUseWpp(), C1889150z9S.getHeicDecodeThreads(), C1889150z9S.isVvicUseWpp(), C1889150z9S.getVvicDecodeThreads(), i, rect2.left, rect2.top, rect2.height(), rect2.width(), C1889150z9S.isFixVvicDecode());
                        if (HeifDecoder.mHeifDecodeLog) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("decodeStreamBefore: toRgb565 use ttheif::");
                            if (C1889150z9S.getTTHeifDecOpt()) {
                                str2 = "heif_decode_to_rgb565_opt|vvif_decode_to_rgb565_opt";
                            } else {
                                str2 = "heif_decode_to_rgb565|vvif_decode_to_rgb565";
                            }
                            sb.append(str2);
                            StringBuilderCache.release(sb);
                        }
                    } else {
                        rgba = Heif.toRgba(byteArray, C1889150z9S.getTTHeifDecOpt(), byteArray.length, C1889150z9S.isHeicUseWpp(), C1889150z9S.getHeicDecodeThreads(), C1889150z9S.isVvicUseWpp(), C1889150z9S.getVvicDecodeThreads(), i, rect2.left, rect2.top, rect2.height(), rect2.width(), C1889150z9S.isFixVvicDecode());
                        if (HeifDecoder.mHeifDecodeLog) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("decodeStreamBefore: toRgba use ttheif::");
                            if (C1889150z9S.getTTHeifDecOpt()) {
                                str = "heif_decode_to_rgba_opt|vvif_decode_to_rgba_opt";
                            } else {
                                str = "heif_decode_to_rgba|vvif_decode_to_rgba";
                            }
                            sb2.append(str);
                            StringBuilderCache.release(sb2);
                        }
                    }
                    if (rgba != null) {
                        if (c1888970z9A != null) {
                            c1888970z9A.LIZ = rgba.error;
                        }
                        if (options == null) {
                            config = Bitmap.Config.ARGB_8888;
                        } else {
                            config = options.inPreferredConfig;
                        }
                        Bitmap bitmapNewBitmap = rgba.newBitmap(config);
                        try {
                            Closeables.close(byteArrayOutputStream, true);
                            return bitmapNewBitmap;
                        } catch (IOException e) {
                            CatcherTrace.reportThrowable(e, "c.b.fre.heif.HeifBitmapFactoryImpl", "decodeStreamBefore", "java/io/IOException", ProfileManager.VERSION);
                            return bitmapNewBitmap;
                        }
                    }
                }
                Closeables.close(byteArrayOutputStream, true);
                return null;
            } catch (IOException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.fre.heif.HeifBitmapFactoryImpl", "decodeStreamBefore", "java/io/IOException", ProfileManager.VERSION);
                return null;
            }
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.fre.heif.HeifBitmapFactoryImpl", "decodeStreamBefore", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("HeifFormatDecoder.decodeStreamBefore exception:");
                sb3.append(Log.getStackTraceString(th));
                FLog.e("HeifBitmapFactoryImpl", StringBuilderCache.release(sb3));
                Closeables.close(byteArrayOutputStream, true);
                return null;
            } catch (Throwable th2) {
                try {
                    Closeables.close(byteArrayOutputStream, true);
                    throw th2;
                } catch (IOException e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.fre.heif.HeifBitmapFactoryImpl", "decodeStreamBefore", "java/io/IOException", ProfileManager.VERSION);
                    throw th2;
                }
            }
        }
    }

    @Override // X.InterfaceC1888870z90
    public Bitmap decodeByNativePtr(long j, int i, Rect rect, BitmapFactory.Options options, C1888970z9A c1888970z9A) {
        int i2;
        String str;
        String str2;
        Rect rect2 = rect;
        if (rect2 == null) {
            rect2 = new Rect();
        }
        if (options != null) {
            try {
                i2 = options.inSampleSize;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.fre.heif.HeifBitmapFactoryImpl", "decodeByNativePtr", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("HeifFormatDecoder.decodeByNativePtr exception:");
                sb.append(Log.getStackTraceString(th));
                FLog.e("HeifBitmapFactoryImpl", StringBuilderCache.release(sb));
                return null;
            }
        } else {
            i2 = 1;
        }
        if (options != null && options.inPreferredConfig == Bitmap.Config.RGB_565) {
            if (HeifDecoder.mHeifDecodeLog) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("decodeByNativePtr: toRgb565BitmapByNativePtr use ttheif::");
                if (C1889150z9S.getTTHeifDecOpt()) {
                    str2 = "heif_decode_to_rgb565_ext_opt|vvif_decode_to_rgb565_ext_opt";
                } else {
                    str2 = "heif_decode_to_rgb565_extern_buffer|vvif_decode_to_rgb565_extern_buffer";
                }
                sb2.append(str2);
                StringBuilderCache.release(sb2);
            }
            int[] iArr = new int[1];
            Bitmap rgb565BitmapByNativePtr = Heif.toRgb565BitmapByNativePtr(j, C1889150z9S.getTTHeifDecOpt(), i, c1888970z9A.LIZIZ, c1888970z9A.LIZJ, c1888970z9A.LIZLLL, C1889150z9S.isHeicUseWpp(), C1889150z9S.getHeicDecodeThreads(), C1889150z9S.isVvicUseWpp(), C1889150z9S.getVvicDecodeThreads(), i2, rect2.left, rect2.top, rect2.height(), rect2.width(), iArr);
            c1888970z9A.LIZ = iArr[0];
            return rgb565BitmapByNativePtr;
        }
        if (HeifDecoder.mHeifDecodeLog) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("decodeByNativePtr: toRgbaBitmapByNativePtr use ttheif::");
            if (C1889150z9S.getTTHeifDecOpt()) {
                str = "heif_decode_to_rgba_ext_opt|vvif_decode_to_rgba_ext_opt";
            } else {
                str = "heif_decode_to_rgba_extern_buffer|vvif_decode_to_rgba_extern_buffer";
            }
            sb3.append(str);
            StringBuilderCache.release(sb3);
        }
        int[] iArr2 = new int[1];
        Bitmap rgbaBitmapByNativePtr = Heif.toRgbaBitmapByNativePtr(j, C1889150z9S.getTTHeifDecOpt(), i, c1888970z9A.LIZIZ, c1888970z9A.LIZJ, c1888970z9A.LIZLLL, C1889150z9S.isHeicUseWpp(), C1889150z9S.getHeicDecodeThreads(), C1889150z9S.isVvicUseWpp(), C1889150z9S.getVvicDecodeThreads(), i2, rect2.left, rect2.top, rect2.height(), rect2.width(), iArr2);
        c1888970z9A.LIZ = iArr2[0];
        return rgbaBitmapByNativePtr;
    }

    public Bitmap decodeStreamOpt(InputStream inputStream, int i, Rect rect, BitmapFactory.Options options, C1888970z9A c1888970z9A) {
        int i2;
        String str;
        String str2;
        Rect rect2 = rect;
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i);
        if (rect2 == null) {
            rect2 = new Rect();
        }
        try {
            byte[] bArr = new byte[8192];
            while (true) {
                int i3 = inputStream.read(bArr);
                if (i3 == -1) {
                    break;
                }
                byteBufferAllocateDirect.put(bArr, 0, i3);
            }
            byteBufferAllocateDirect.flip();
            byteBufferAllocateDirect.compact();
            if (byteBufferAllocateDirect.limit() > 0) {
                if (options != null) {
                    i2 = options.inSampleSize;
                } else {
                    i2 = 1;
                }
                if (options != null && options.inPreferredConfig == Bitmap.Config.RGB_565) {
                    if (HeifDecoder.mHeifDecodeLog) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("decodeStreamOpt: toRgb565Bitmap use ttheif::");
                        if (C1889150z9S.getTTHeifDecOpt()) {
                            str2 = "heif_decode_to_rgb565_opt|vvif_decode_to_rgb565_opt";
                        } else {
                            str2 = "heif_decode_to_rgb565|vvif_decode_to_rgb565";
                        }
                        sb.append(str2);
                        StringBuilderCache.release(sb);
                    }
                    return Heif.toRgb565Bitmap(byteBufferAllocateDirect, C1889150z9S.getTTHeifDecOpt(), i, C1889150z9S.isHeicUseWpp(), C1889150z9S.getHeicDecodeThreads(), C1889150z9S.isVvicUseWpp(), C1889150z9S.getVvicDecodeThreads(), i2, rect2.left, rect2.top, rect2.height(), rect2.width());
                }
                if (HeifDecoder.mHeifDecodeLog) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("decodeStreamOpt: toRgbaBitmap use ttheif::");
                    if (C1889150z9S.getTTHeifDecOpt()) {
                        str = "heif_decode_to_rgba_opt|vvif_decode_to_rgba_opt";
                    } else {
                        str = "heif_decode_to_rgba|vvif_decode_to_rgba";
                    }
                    sb2.append(str);
                    StringBuilderCache.release(sb2);
                }
                return Heif.toRgbaBitmap(byteBufferAllocateDirect, C1889150z9S.getTTHeifDecOpt(), i, C1889150z9S.isHeicUseWpp(), C1889150z9S.getHeicDecodeThreads(), C1889150z9S.isVvicUseWpp(), C1889150z9S.getVvicDecodeThreads(), i2, rect2.left, rect2.top, rect2.height(), rect2.width());
            }
        } finally {
            try {
                byteBufferAllocateDirect.clear();
                return null;
            } finally {
            }
        }
        byteBufferAllocateDirect.clear();
        return null;
    }

    public Bitmap decodeStreamNewOpt(InputStream inputStream, int i, Rect rect, BitmapFactory.Options options, C1888970z9A c1888970z9A) {
        ByteBuffer byteBuffer;
        int i2;
        String str;
        String str2;
        Rect rect2 = rect;
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i);
        if (rect2 == null) {
            rect2 = new Rect();
        }
        try {
            byte[] bArr = new byte[8192];
            while (true) {
                int i3 = inputStream.read(bArr);
                if (i3 == -1) {
                    break;
                }
                byteBufferAllocateDirect.put(bArr, 0, i3);
            }
            byteBufferAllocateDirect.flip();
            byteBufferAllocateDirect.compact();
        } catch (Throwable th) {
            th = th;
            byteBuffer = byteBufferAllocateDirect;
        }
        if (byteBufferAllocateDirect.limit() > 0) {
            if (options != null) {
                i2 = options.inSampleSize;
            } else {
                i2 = 1;
            }
            try {
                if (options != null && options.inPreferredConfig == Bitmap.Config.RGB_565) {
                    if (HeifDecoder.mHeifDecodeLog) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("decodeStreamNewOpt: toRgb565BitmapOpt use ttheif::");
                        if (C1889150z9S.getTTHeifDecOpt()) {
                            str2 = "heif_decode_to_rgb565_ext_opt|vvif_decode_to_rgb565_ext_opt";
                        } else {
                            str2 = "heif_decode_to_rgb565_extern_buffer|vvif_decode_to_rgb565_extern_buffer";
                        }
                        sb.append(str2);
                        StringBuilderCache.release(sb);
                    }
                    int[] iArr = new int[1];
                    Bitmap rgb565BitmapOpt = Heif.toRgb565BitmapOpt(byteBufferAllocateDirect, C1889150z9S.getTTHeifDecOpt(), i, c1888970z9A.LIZIZ, c1888970z9A.LIZJ, c1888970z9A.LIZLLL, C1889150z9S.isHeicUseWpp(), C1889150z9S.getHeicDecodeThreads(), C1889150z9S.isVvicUseWpp(), C1889150z9S.getVvicDecodeThreads(), i2, rect2.left, rect2.top, rect2.height(), rect2.width(), iArr);
                    c1888970z9A.LIZ = iArr[0];
                    byteBufferAllocateDirect.clear();
                    return rgb565BitmapOpt;
                }
                if (HeifDecoder.mHeifDecodeLog) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("decodeStreamNewOpt: toRgbaBitmapOpt use ttheif::");
                    if (C1889150z9S.getTTHeifDecOpt()) {
                        str = "heif_decode_to_rgba_ext_opt|vvif_decode_to_rgba_ext_opt";
                    } else {
                        str = "heif_decode_to_rgba_extern_buffer|vvif_decode_to_rgba_extern_buffer";
                    }
                    sb2.append(str);
                    StringBuilderCache.release(sb2);
                }
                int[] iArr2 = new int[1];
                Bitmap rgbaBitmapOpt = Heif.toRgbaBitmapOpt(byteBufferAllocateDirect, C1889150z9S.getTTHeifDecOpt(), i, c1888970z9A.LIZIZ, c1888970z9A.LIZJ, c1888970z9A.LIZLLL, C1889150z9S.isHeicUseWpp(), C1889150z9S.getHeicDecodeThreads(), C1889150z9S.isVvicUseWpp(), C1889150z9S.getVvicDecodeThreads(), i2, rect2.left, rect2.top, rect2.height(), rect2.width(), iArr2);
                c1888970z9A.LIZ = iArr2[0];
                byteBufferAllocateDirect.clear();
                return rgbaBitmapOpt;
            } catch (Throwable th2) {
                th = th2;
                try {
                    CatcherTrace.reportThrowable(th, "c.b.fre.heif.HeifBitmapFactoryImpl", "decodeStreamNewOpt", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("HeifFormatDecoder.decodeStreamNewOpt exception:");
                    sb3.append(Log.getStackTraceString(th));
                    FLog.e("HeifBitmapFactoryImpl", StringBuilderCache.release(sb3));
                    byteBuffer.clear();
                    return null;
                } catch (Throwable th3) {
                    byteBuffer.clear();
                    throw th3;
                }
            }
        }
        byteBuffer = byteBufferAllocateDirect;
        byteBuffer.clear();
        return null;
    }

    @Override // X.InterfaceC1888870z90
    public Bitmap decodeThumbByNativePtr(long j, int i, int i2, int i3, Rect rect, BitmapFactory.Options options, C1888970z9A c1888970z9A) {
        try {
            return Heif.toThumbRgbaBitmapByNativePtr(j, i, i2, i3);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.fre.heif.HeifBitmapFactoryImpl", "decodeThumbByNativePtr", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("HeifFormatDecoder.decodeThumbByNativePtr exception:");
            sb.append(Log.getStackTraceString(th));
            FLog.e("HeifBitmapFactoryImpl", StringBuilderCache.release(sb));
            return null;
        }
    }
}
