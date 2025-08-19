package com.facebook.imagepipeline.nativecode;

import X.C1889090z9M;
import com.facebook.common.internal.Preconditions;
import com.facebook.imageformat.DefaultImageFormats;
import com.facebook.imageformat.ImageFormat;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes32.dex */
public class WebpTranscoderImpl {
    public static native void nativeTranscodeWebpToJpeg(InputStream inputStream, OutputStream outputStream, int i);

    public static native void nativeTranscodeWebpToPng(InputStream inputStream, OutputStream outputStream);

    public boolean isWebpNativelySupported(ImageFormat imageFormat) {
        if (imageFormat == DefaultImageFormats.WEBP_SIMPLE || imageFormat == DefaultImageFormats.WEBP_LOSSLESS || imageFormat == DefaultImageFormats.WEBP_EXTENDED || imageFormat == DefaultImageFormats.WEBP_EXTENDED_WITH_ALPHA) {
            return true;
        }
        if (imageFormat == DefaultImageFormats.WEBP_ANIMATED) {
            return false;
        }
        throw new IllegalArgumentException("Image format is not a WebP.");
    }

    public void transcodeWebpToPng(InputStream inputStream, OutputStream outputStream) {
        C1889090z9M.ensure();
        Preconditions.checkNotNull(inputStream);
        Preconditions.checkNotNull(outputStream);
        nativeTranscodeWebpToPng(inputStream, outputStream);
    }

    public void transcodeWebpToJpeg(InputStream inputStream, OutputStream outputStream, int i) {
        C1889090z9M.ensure();
        Preconditions.checkNotNull(inputStream);
        Preconditions.checkNotNull(outputStream);
        nativeTranscodeWebpToJpeg(inputStream, outputStream, i);
    }
}
