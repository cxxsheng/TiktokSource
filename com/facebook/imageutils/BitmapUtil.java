package com.facebook.imageutils;

import X.C1792720wdv;
import X.C1888800z8t;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.os.Build;
import androidx.core.util.Pools;
import com.GlobalProxyLancet;
import com.facebook.common.internal.Preconditions;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes32.dex */
public final class BitmapUtil {
    public static final Pools.SynchronizedPool<ByteBuffer> LIZ = new Pools.SynchronizedPool<>(12);
    public static final float LIZIZ = 2048.0f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    public static int getSizeInBytes(Bitmap bitmap) {
        if (bitmap == 0) {
            return 0;
        }
        try {
            bitmap = bitmap.getAllocationByteCount();
            return bitmap;
        } catch (NullPointerException unused) {
            return bitmap.getByteCount();
        }
    }

    public static int LIZIZ(Bitmap.Config config) {
        switch (C1792720wdv.LIZ[config.ordinal()]) {
            case 1:
                return 4;
            case 2:
                return 1;
            case 3:
            case 4:
                return 2;
            case 5:
                return 8;
            case 6:
                return 4;
            default:
                throw new UnsupportedOperationException("The provided Bitmap.Config is not supported");
        }
    }

    public static C1888800z8t LIZ(InputStream inputStream) {
        Preconditions.checkNotNull(inputStream);
        Pools.SynchronizedPool<ByteBuffer> synchronizedPool = LIZ;
        ByteBuffer byteBufferAcquire = synchronizedPool.acquire();
        if (byteBufferAcquire == null) {
            byteBufferAcquire = ByteBuffer.allocate(16384);
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        try {
            options.inTempStorage = byteBufferAcquire.array();
            ColorSpace colorSpace = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(inputStream, null, options);
            if (Build.VERSION.SDK_INT >= 26) {
                colorSpace = options.outColorSpace;
            }
            C1888800z8t c1888800z8t = new C1888800z8t(options.outWidth, options.outHeight, colorSpace);
            synchronizedPool.release(byteBufferAcquire);
            return c1888800z8t;
        } catch (Throwable th) {
            LIZ.release(byteBufferAcquire);
            throw th;
        }
    }
}
