package com.bytedance.brotli;

import X.C495320JNv;
import com.GlobalProxyLancet;
import java.io.InputStream;
import java.nio.ByteBuffer;
import kotlin.jvm.JvmStatic;

/* loaded from: classes4.dex */
public final class Brotli {
    public static final Brotli INSTANCE = new Brotli();
    public static volatile boolean commonLoaded;
    public static volatile boolean decoderLoaded;
    public static volatile boolean encoderLoaded;

    @JvmStatic
    public static final native int nativeCompress(long j, byte[] bArr, int i, int i2, ByteBuffer byteBuffer);

    @JvmStatic
    public static final native byte[] nativeCompressBytes(byte[] bArr, int i);

    @JvmStatic
    public static final native long nativeCreateDec();

    @JvmStatic
    public static final native long nativeCreateEnc(int i);

    @JvmStatic
    public static final native int nativeDecompress(long j, byte[] bArr, int i, int i2, ByteBuffer byteBuffer);

    @JvmStatic
    public static final native byte[] nativeDecompressBytes(byte[] bArr);

    @JvmStatic
    public static final native void nativeDestroyDec(long j);

    @JvmStatic
    public static final native void nativeDestroyEnc(long j);

    @JvmStatic
    public static final void initDecoder() {
        if (decoderLoaded) {
            return;
        }
        synchronized (INSTANCE) {
            if (decoderLoaded) {
                return;
            }
            if (!commonLoaded) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("brotlicommon");
                commonLoaded = true;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("brotlidec");
            decoderLoaded = true;
        }
    }

    @JvmStatic
    public static final void initEncoder() {
        if (encoderLoaded) {
            return;
        }
        synchronized (INSTANCE) {
            if (encoderLoaded) {
                return;
            }
            if (!commonLoaded) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("brotlicommon");
                commonLoaded = true;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("brotlienc");
            encoderLoaded = true;
        }
    }

    @JvmStatic
    public static final byte[] decompress(byte[] bArr) {
        if (!decoderLoaded) {
            initDecoder();
        }
        return nativeDecompressBytes(bArr);
    }

    @JvmStatic
    public static final InputStream decompress(InputStream inputStream) {
        if (!decoderLoaded) {
            initDecoder();
        }
        return new C495320JNv(inputStream, nativeCreateDec(), false);
    }

    @JvmStatic
    public static final byte[] compress(byte[] bArr, int i) {
        initEncoder();
        return nativeCompressBytes(bArr, i);
    }

    @JvmStatic
    public static final InputStream compress(InputStream inputStream, int i) {
        initEncoder();
        return new C495320JNv(inputStream, nativeCreateEnc(i), true);
    }

    @JvmStatic
    public static final void destroy(long j, boolean z) {
        if (z) {
            nativeDestroyEnc(j);
        } else {
            nativeDestroyDec(j);
        }
    }

    @JvmStatic
    public static final int process(long j, boolean z, byte[] bArr, int i, int i2, ByteBuffer byteBuffer) {
        if (z) {
            return nativeCompress(j, bArr, i, i2, byteBuffer);
        }
        return nativeDecompress(j, bArr, i, i2, byteBuffer);
    }
}
