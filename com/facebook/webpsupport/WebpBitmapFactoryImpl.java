package com.facebook.webpsupport;

import X.C1888740z8n;
import X.C1889090z9M;
import X.C1889360z9n;
import X.InterfaceC1888910z94;
import X.InterfaceC1889030z9G;
import X.InterfaceC1889060z9J;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.os.Build;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import java.io.BufferedInputStream;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes32.dex */
public class WebpBitmapFactoryImpl implements InterfaceC1888910z94 {
    public static final boolean IN_BITMAP_SUPPORTED = true;
    public static InterfaceC1889060z9J mBitmapCreator;
    public static InterfaceC1889030z9G mWebpErrorLogger;

    public static native Bitmap nativeDecodeByteArray(byte[] bArr, int i, int i2, BitmapFactory.Options options, float f, byte[] bArr2);

    public static native Bitmap nativeDecodeStream(InputStream inputStream, BitmapFactory.Options options, float f, byte[] bArr);

    public static native long nativeSeek(FileDescriptor fileDescriptor, long j, boolean z);

    public static void sendWebpErrorLog(String str) {
    }

    public void setWebpErrorLogger(InterfaceC1889030z9G interfaceC1889030z9G) {
    }

    @Override // X.InterfaceC1888910z94
    public void setBitmapCreator(InterfaceC1889060z9J interfaceC1889060z9J) {
        mBitmapCreator = interfaceC1889060z9J;
    }

    public static Bitmap hookDecodeFile(String str) {
        return hookDecodeFile(str, null);
    }

    public static Bitmap hookDecodeFileDescriptor(FileDescriptor fileDescriptor) {
        return hookDecodeFileDescriptor(fileDescriptor, null, null);
    }

    public static Bitmap hookDecodeStream(InputStream inputStream) {
        return hookDecodeStream(inputStream, null, null);
    }

    public static boolean shouldPremultiply(BitmapFactory.Options options) {
        if (options != null) {
            return options.inPremultiplied;
        }
        return true;
    }

    public static byte[] getInTempStorageFromOptions(BitmapFactory.Options options) {
        byte[] bArr;
        if (options != null && (bArr = options.inTempStorage) != null) {
            return bArr;
        }
        return new byte[8192];
    }

    public static Bitmap originalDecodeFile(String str) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str);
    }

    public static Bitmap originalDecodeFileDescriptor(FileDescriptor fileDescriptor) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFileDescriptor(fileDescriptor);
    }

    public static Bitmap originalDecodeStream(InputStream inputStream) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(inputStream);
    }

    public static void setPaddingDefaultValues(Rect rect) {
        if (rect != null) {
            rect.top = -1;
            rect.left = -1;
            rect.bottom = -1;
            rect.right = -1;
        }
    }

    public static InputStream wrapToMarkSupportedStream(InputStream inputStream) {
        if (!inputStream.markSupported()) {
            return new BufferedInputStream(inputStream, 20);
        }
        return inputStream;
    }

    public static float getScaleFromOptions(BitmapFactory.Options options) {
        float f = 1.0f;
        if (options == null) {
            return 1.0f;
        }
        int i = options.inSampleSize;
        if (i > 1) {
            f = 1.0f / i;
        }
        if (options.inScaled) {
            int i2 = options.inDensity;
            int i3 = options.inTargetDensity;
            int i4 = options.inScreenDensity;
            if (i2 != 0 && i3 != 0 && i2 != i4) {
                return i3 / i2;
            }
            return f;
        }
        return f;
    }

    public static Bitmap hookDecodeResource(Resources resources, int i) {
        return hookDecodeResource(resources, i, null);
    }

    public static Bitmap originalDecodeFile(String str, BitmapFactory.Options options) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str, options);
    }

    public Bitmap decodeFile(String str, BitmapFactory.Options options) {
        return hookDecodeFile(str, options);
    }

    public static Bitmap originalDecodeResource(Resources resources, int i) {
        return BitmapFactory.decodeResource(resources, i);
    }

    public static void setWebpBitmapOptions(Bitmap bitmap, BitmapFactory.Options options) {
        setDensityFromOptions(bitmap, options);
        if (options != null) {
            options.outMimeType = "image/webp";
        }
    }

    public static byte[] getWebpHeader(InputStream inputStream, BitmapFactory.Options options) throws IOException {
        byte[] bArr;
        inputStream.mark(20);
        if (options == null || (bArr = options.inTempStorage) == null || bArr.length < 20) {
            bArr = new byte[20];
        }
        try {
            inputStream.read(bArr, 0, 20);
            inputStream.reset();
            return bArr;
        } catch (IOException unused) {
            return null;
        }
    }

    public static Bitmap hookDecodeFile(String str, BitmapFactory.Options options) throws IOException {
        Bitmap bitmapHookDecodeStream = null;
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            try {
                bitmapHookDecodeStream = hookDecodeStream(fileInputStream, null, options);
                fileInputStream.close();
                return bitmapHookDecodeStream;
            } finally {
            }
        } catch (Exception unused) {
            return bitmapHookDecodeStream;
        }
    }

    public static void setDensityFromOptions(Bitmap bitmap, BitmapFactory.Options options) {
        if (bitmap != null && options != null) {
            int i = options.inDensity;
            if (i != 0) {
                bitmap.setDensity(i);
                int i2 = options.inTargetDensity;
                if (i2 != 0 && i != i2 && i != options.inScreenDensity && options.inScaled) {
                    bitmap.setDensity(i2);
                    return;
                }
                return;
            }
            if (!IN_BITMAP_SUPPORTED || options.inBitmap == null) {
                return;
            }
            int i3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().densityDpi;
            if (i3 != 0) {
                bitmap.setDensity(i3);
            } else {
                bitmap.setDensity(BalanceExecutionNormalLow.ID);
            }
        }
    }

    public static Bitmap hookDecodeByteArray(byte[] bArr, int i, int i2) {
        return hookDecodeByteArray(bArr, i, i2, null);
    }

    public static Bitmap originalDecodeByteArray(byte[] bArr, int i, int i2) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(bArr, i, i2);
    }

    public static Bitmap originalDecodeFileDescriptor(FileDescriptor fileDescriptor, Rect rect, BitmapFactory.Options options) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFileDescriptor(fileDescriptor, rect, options);
    }

    public static Bitmap originalDecodeResource(Resources resources, int i, BitmapFactory.Options options) {
        return BitmapFactory.decodeResource(resources, i, options);
    }

    public static Bitmap originalDecodeStream(InputStream inputStream, Rect rect, BitmapFactory.Options options) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(inputStream, rect, options);
    }

    public static void setBitmapSize(BitmapFactory.Options options, int i, int i2) {
        if (options != null) {
            options.outWidth = i;
            options.outHeight = i2;
        }
    }

    public Bitmap decodeFileDescriptor(FileDescriptor fileDescriptor, Rect rect, BitmapFactory.Options options) {
        return hookDecodeFileDescriptor(fileDescriptor, rect, options);
    }

    @Override // X.InterfaceC1888910z94
    public Bitmap decodeStream(InputStream inputStream, Rect rect, BitmapFactory.Options options) {
        return hookDecodeStream(inputStream, rect, options);
    }

    public static boolean setOutDimensions(BitmapFactory.Options options, int i, int i2) {
        if (options != null && options.inJustDecodeBounds) {
            options.outWidth = i;
            options.outHeight = i2;
            return true;
        }
        return false;
    }

    public static Bitmap createBitmap(int i, int i2, BitmapFactory.Options options) {
        Bitmap bitmap;
        if (IN_BITMAP_SUPPORTED && options != null && (bitmap = options.inBitmap) != null && bitmap.isMutable()) {
            return options.inBitmap;
        }
        return ((C1888740z8n) mBitmapCreator).createNakedBitmap(i, i2, Bitmap.Config.ARGB_8888);
    }

    public static Bitmap hookDecodeResource(Resources resources, int i, BitmapFactory.Options options) throws Resources.NotFoundException, IOException {
        TypedValue typedValue = new TypedValue();
        Bitmap bitmapHookDecodeResourceStream = null;
        try {
            InputStream inputStreamOpenRawResource = resources.openRawResource(i, typedValue);
            try {
                bitmapHookDecodeResourceStream = hookDecodeResourceStream(resources, typedValue, inputStreamOpenRawResource, null, options);
                if (inputStreamOpenRawResource != null) {
                    inputStreamOpenRawResource.close();
                }
            } finally {
            }
        } catch (Exception unused) {
        }
        if (IN_BITMAP_SUPPORTED && bitmapHookDecodeResourceStream == null && options != null && options.inBitmap != null) {
            throw new IllegalArgumentException("Problem decoding into existing bitmap");
        }
        return bitmapHookDecodeResourceStream;
    }

    public static Bitmap hookDecodeFileDescriptor(FileDescriptor fileDescriptor, Rect rect, BitmapFactory.Options options) throws IOException {
        C1889090z9M.ensure();
        long jNativeSeek = nativeSeek(fileDescriptor, 0L, false);
        if (jNativeSeek != -1) {
            InputStream inputStreamWrapToMarkSupportedStream = wrapToMarkSupportedStream(new FileInputStream(fileDescriptor));
            try {
                getWebpHeader(inputStreamWrapToMarkSupportedStream, options);
                nativeSeek(fileDescriptor, jNativeSeek, true);
                Bitmap bitmapOriginalDecodeFileDescriptor = originalDecodeFileDescriptor(fileDescriptor, rect, options);
                if (bitmapOriginalDecodeFileDescriptor == null) {
                    sendWebpErrorLog("webp_direct_decode_fd_failed_on_no_webp");
                }
                try {
                    return bitmapOriginalDecodeFileDescriptor;
                } catch (Throwable unused) {
                    return bitmapOriginalDecodeFileDescriptor;
                }
            } finally {
                try {
                    inputStreamWrapToMarkSupportedStream.close();
                } catch (Throwable unused2) {
                }
            }
        }
        Bitmap bitmapHookDecodeStream = hookDecodeStream(new FileInputStream(fileDescriptor), rect, options);
        setPaddingDefaultValues(rect);
        return bitmapHookDecodeStream;
    }

    public static Bitmap hookDecodeStream(InputStream inputStream, Rect rect, BitmapFactory.Options options) throws IOException {
        Bitmap bitmapOriginalDecodeStream;
        C1889090z9M.ensure();
        InputStream inputStreamWrapToMarkSupportedStream = wrapToMarkSupportedStream(inputStream);
        byte[] webpHeader = getWebpHeader(inputStreamWrapToMarkSupportedStream, options);
        if (Build.VERSION.SDK_INT == 28 && C1889360z9n.LIZJ(20, webpHeader) && options.inPreferredConfig == Bitmap.Config.ARGB_8888) {
            bitmapOriginalDecodeStream = nativeDecodeStream(inputStreamWrapToMarkSupportedStream, options, getScaleFromOptions(options), getInTempStorageFromOptions(options));
            if (bitmapOriginalDecodeStream == null) {
                sendWebpErrorLog("webp_direct_decode_stream");
            }
            setWebpBitmapOptions(bitmapOriginalDecodeStream, options);
            setPaddingDefaultValues(rect);
        } else {
            bitmapOriginalDecodeStream = originalDecodeStream(inputStreamWrapToMarkSupportedStream, rect, options);
            if (bitmapOriginalDecodeStream == null) {
                sendWebpErrorLog("webp_direct_decode_stream_failed_on_no_webp");
                return bitmapOriginalDecodeStream;
            }
        }
        return bitmapOriginalDecodeStream;
    }

    public Bitmap decodeByteArray(byte[] bArr, int i, int i2, BitmapFactory.Options options) {
        return hookDecodeByteArray(bArr, i, i2, options);
    }

    public static Bitmap hookDecodeByteArray(byte[] bArr, int i, int i2, BitmapFactory.Options options) {
        C1889090z9M.ensure();
        Bitmap bitmapOriginalDecodeByteArray = originalDecodeByteArray(bArr, i, i2, options);
        if (bitmapOriginalDecodeByteArray == null) {
            sendWebpErrorLog("webp_direct_decode_array_failed_on_no_webp");
        }
        return bitmapOriginalDecodeByteArray;
    }

    public static Bitmap originalDecodeByteArray(byte[] bArr, int i, int i2, BitmapFactory.Options options) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(bArr, i, i2, options);
    }

    public static Bitmap originalDecodeResourceStream(Resources resources, TypedValue typedValue, InputStream inputStream, Rect rect, BitmapFactory.Options options) {
        return BitmapFactory.decodeResourceStream(resources, typedValue, inputStream, rect, options);
    }

    public static Bitmap hookDecodeResourceStream(Resources resources, TypedValue typedValue, InputStream inputStream, Rect rect, BitmapFactory.Options options) {
        if (options == null) {
            options = new BitmapFactory.Options();
        }
        if (options.inDensity == 0 && typedValue != null) {
            int i = typedValue.density;
            if (i == 0) {
                options.inDensity = BalanceExecutionNormalLow.ID;
            } else if (i != 65535) {
                options.inDensity = i;
            }
        }
        if (options.inTargetDensity == 0 && resources != null) {
            options.inTargetDensity = resources.getDisplayMetrics().densityDpi;
        }
        return hookDecodeStream(inputStream, rect, options);
    }
}
