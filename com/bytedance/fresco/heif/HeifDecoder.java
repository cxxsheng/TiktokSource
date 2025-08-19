package com.bytedance.fresco.heif;

import X.C1888670z8g;
import X.C1889370z9o;
import X.InterfaceC1886110z4Y;
import X.InterfaceC1888230z7y;
import X.InterfaceC1888780z8r;
import X.InterfaceC1888870z90;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.coremedia.iso.boxes.FileTypeBox;
import com.facebook.common.logging.FLog;
import com.facebook.common.references.CloseableReference;
import com.facebook.common.references.ResourceReleaser;
import com.facebook.imageformat.ImageFormat;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.core.ImagePipelineConfig;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import com.facebook.imagepipeline.image.EncodedImage;
import com.facebook.imagepipeline.image.QualityInfo;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.io.IOException;

/* loaded from: classes32.dex */
public class HeifDecoder {
    public static final ImageFormat HEIF_FORMAT = new ImageFormat("HEIF_FORMAT", LiveAudienceAvatarConfig.V1);
    public static final ImageFormat VVIC_FORMAT = new ImageFormat("VVIC_FORMAT", "vvic");
    public static final ImageFormat HEIF_FORMAT_ANIMATED = new ImageFormat("HEIF_FORMAT_ANIMATED", LiveAudienceAvatarConfig.V1);
    public static boolean DEBUG = false;
    public static InterfaceC1888870z90 sBitmapFactory = new HeifBitmapFactoryImpl();
    public static boolean sHeifWppEnable = true;
    public static boolean mHeifDecodeLog = false;

    public static class HeifFormatChecker implements ImageFormat.FormatChecker {
        public static final int HEIF_HEADER_LENGTH;
        public static final String[] HEIF_HEADER_SUFFIXES;

        @Override // com.facebook.imageformat.ImageFormat.FormatChecker
        public int getHeaderSize() {
            return HEIF_HEADER_LENGTH;
        }

        static {
            String[] strArr = {LiveAudienceAvatarConfig.V1, "heix", "hevc", "hevx", "mif1", "msf1", "vvic"};
            HEIF_HEADER_SUFFIXES = strArr;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(FileTypeBox.TYPE);
            sb.append(strArr[0]);
            HEIF_HEADER_LENGTH = C1889370z9o.LIZ(StringBuilderCache.release(sb)).length;
        }

        @Override // com.facebook.imageformat.ImageFormat.FormatChecker
        public ImageFormat determineFormat(byte[] bArr, int i) {
            String heifHeader = getHeifHeader(bArr, i);
            if (!TextUtils.isEmpty(heifHeader)) {
                if ("vvic".equalsIgnoreCase(heifHeader)) {
                    return HeifDecoder.VVIC_FORMAT;
                }
                return HeifDecoder.HEIF_FORMAT;
            }
            return null;
        }

        public static String getHeifHeader(byte[] bArr, int i) {
            if (i < HEIF_HEADER_LENGTH || bArr[3] < 8) {
                return null;
            }
            for (String str : HEIF_HEADER_SUFFIXES) {
                int length = bArr.length;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(FileTypeBox.TYPE);
                sb.append(str);
                if (C1889370z9o.LIZIZ(bArr, length, HEIF_HEADER_LENGTH, C1889370z9o.LIZ(StringBuilderCache.release(sb))) > -1) {
                    if ("vvic".equalsIgnoreCase(str)) {
                        return "vvic";
                    }
                    return LiveAudienceAvatarConfig.V1;
                }
            }
            return null;
        }
    }

    public static class HeifFormatDecoder implements InterfaceC1886110z4Y {
        public boolean mDecodeHeicUseSystemApiFirst;
        public InterfaceC1888780z8r mPlatformDecoder;
        public InterfaceC1888230z7y mPooledByteBufferFactory;

        public boolean isDecodeHeicUseSystemApiFirst() {
            return this.mDecodeHeicUseSystemApiFirst;
        }

        public void setDecodeHeicUseSystemApiFirst(boolean z) {
            this.mDecodeHeicUseSystemApiFirst = z;
        }

        public HeifFormatDecoder(InterfaceC1888230z7y interfaceC1888230z7y) {
            this.mPooledByteBufferFactory = interfaceC1888230z7y;
        }

        public HeifFormatDecoder(boolean z) {
            this.mDecodeHeicUseSystemApiFirst = z;
        }

        @Override // X.InterfaceC1886110z4Y
        public CloseableImage decode(EncodedImage encodedImage, int i, QualityInfo qualityInfo, ImageDecodeOptions imageDecodeOptions) {
            if (!this.mDecodeHeicUseSystemApiFirst && !ImagePipelineConfig.getDefaultImageRequestConfig().isDecodeHeicUseSystemApiFirst()) {
                return decodeUseLibHeifFirst(encodedImage, i, qualityInfo, imageDecodeOptions);
            }
            return decodeUseSystemApiFirst(encodedImage, i, qualityInfo, imageDecodeOptions);
        }

        /* JADX WARN: Code restructure failed: missing block: B:48:0x0121, code lost:
        
            if (r4 != null) goto L49;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:35:0x00dc  */
        /* JADX WARN: Removed duplicated region for block: B:51:0x0129 A[Catch: all -> 0x0151, TryCatch #1 {all -> 0x0151, blocks: (B:6:0x003b, B:8:0x0041, B:10:0x0058, B:16:0x0097, B:33:0x00c3, B:49:0x0123, B:51:0x0129, B:52:0x012c, B:32:0x00c0, B:38:0x00e0, B:39:0x00e3, B:40:0x00e4, B:47:0x0109, B:46:0x00ff, B:25:0x00a3, B:30:0x00b2, B:42:0x00ea), top: B:64:0x003b, inners: #5, #7 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private com.facebook.imagepipeline.image.CloseableImage decodeUseSystemApiFirst(com.facebook.imagepipeline.image.EncodedImage r27, int r28, com.facebook.imagepipeline.image.QualityInfo r29, com.facebook.imagepipeline.common.ImageDecodeOptions r30) {
            /*
                Method dump skipped, instructions count: 378
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.fresco.heif.HeifDecoder.HeifFormatDecoder.decodeUseSystemApiFirst(com.facebook.imagepipeline.image.EncodedImage, int, com.facebook.imagepipeline.image.QualityInfo, com.facebook.imagepipeline.common.ImageDecodeOptions):com.facebook.imagepipeline.image.CloseableImage");
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x00d5, code lost:
        
            if (r0 == null) goto L40;
         */
        /* JADX WARN: Code restructure failed: missing block: B:65:0x01c1, code lost:
        
            if (r12 == 0) goto L72;
         */
        /* JADX WARN: Code restructure failed: missing block: B:81:0x0212, code lost:
        
            if (r0 == null) goto L102;
         */
        /* JADX WARN: Finally extract failed */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:16:0x009f A[Catch: all -> 0x0108, TRY_ENTER, TRY_LEAVE, TryCatch #7 {all -> 0x0108, blocks: (B:7:0x0044, B:16:0x009f), top: B:107:0x0044 }] */
        /* JADX WARN: Removed duplicated region for block: B:21:0x00bb  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x012e A[Catch: all -> 0x0244, TryCatch #1 {all -> 0x0244, blocks: (B:41:0x0128, B:43:0x012e, B:45:0x0146, B:49:0x0176, B:66:0x01c3, B:72:0x01d0, B:69:0x01ca, B:70:0x01cd, B:73:0x01e5, B:75:0x01eb, B:82:0x0214, B:84:0x021a, B:85:0x021d, B:78:0x01f7, B:80:0x01fd, B:59:0x01a2, B:64:0x01b3), top: B:97:0x0128, inners: #4 }] */
        /* JADX WARN: Removed duplicated region for block: B:49:0x0176 A[Catch: all -> 0x0244, TRY_ENTER, TryCatch #1 {all -> 0x0244, blocks: (B:41:0x0128, B:43:0x012e, B:45:0x0146, B:49:0x0176, B:66:0x01c3, B:72:0x01d0, B:69:0x01ca, B:70:0x01cd, B:73:0x01e5, B:75:0x01eb, B:82:0x0214, B:84:0x021a, B:85:0x021d, B:78:0x01f7, B:80:0x01fd, B:59:0x01a2, B:64:0x01b3), top: B:97:0x0128, inners: #4 }] */
        /* JADX WARN: Removed duplicated region for block: B:71:0x01ce A[PHI: r0 r12
          0x01ce: PHI (r0v21 android.graphics.Bitmap) = (r0v14 android.graphics.Bitmap), (r0v38 android.graphics.Bitmap) binds: [B:48:0x0174, B:66:0x01c3] A[DONT_GENERATE, DONT_INLINE]
          0x01ce: PHI (r12v1 ??) = (r12v0 ??), (r12v9 ??) binds: [B:48:0x0174, B:66:0x01c3] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:72:0x01d0 A[Catch: all -> 0x0244, PHI: r12
          0x01d0: PHI (r12v3 ??) = (r12v1 ??), (r12v7 ??), (r12v8 ??) binds: [B:71:0x01ce, B:60:0x01ae, B:65:0x01c1] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0244, blocks: (B:41:0x0128, B:43:0x012e, B:45:0x0146, B:49:0x0176, B:66:0x01c3, B:72:0x01d0, B:69:0x01ca, B:70:0x01cd, B:73:0x01e5, B:75:0x01eb, B:82:0x0214, B:84:0x021a, B:85:0x021d, B:78:0x01f7, B:80:0x01fd, B:59:0x01a2, B:64:0x01b3), top: B:97:0x0128, inners: #4 }] */
        /* JADX WARN: Removed duplicated region for block: B:75:0x01eb A[Catch: all -> 0x0244, TryCatch #1 {all -> 0x0244, blocks: (B:41:0x0128, B:43:0x012e, B:45:0x0146, B:49:0x0176, B:66:0x01c3, B:72:0x01d0, B:69:0x01ca, B:70:0x01cd, B:73:0x01e5, B:75:0x01eb, B:82:0x0214, B:84:0x021a, B:85:0x021d, B:78:0x01f7, B:80:0x01fd, B:59:0x01a2, B:64:0x01b3), top: B:97:0x0128, inners: #4 }] */
        /* JADX WARN: Removed duplicated region for block: B:77:0x01f5  */
        /* JADX WARN: Removed duplicated region for block: B:78:0x01f7 A[Catch: all -> 0x0244, TryCatch #1 {all -> 0x0244, blocks: (B:41:0x0128, B:43:0x012e, B:45:0x0146, B:49:0x0176, B:66:0x01c3, B:72:0x01d0, B:69:0x01ca, B:70:0x01cd, B:73:0x01e5, B:75:0x01eb, B:82:0x0214, B:84:0x021a, B:85:0x021d, B:78:0x01f7, B:80:0x01fd, B:59:0x01a2, B:64:0x01b3), top: B:97:0x0128, inners: #4 }] */
        /* JADX WARN: Removed duplicated region for block: B:84:0x021a A[Catch: all -> 0x0244, TryCatch #1 {all -> 0x0244, blocks: (B:41:0x0128, B:43:0x012e, B:45:0x0146, B:49:0x0176, B:66:0x01c3, B:72:0x01d0, B:69:0x01ca, B:70:0x01cd, B:73:0x01e5, B:75:0x01eb, B:82:0x0214, B:84:0x021a, B:85:0x021d, B:78:0x01f7, B:80:0x01fd, B:59:0x01a2, B:64:0x01b3), top: B:97:0x0128, inners: #4 }] */
        /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r12v1 */
        /* JADX WARN: Type inference failed for: r12v10, types: [android.graphics.BitmapRegionDecoder] */
        /* JADX WARN: Type inference failed for: r12v11 */
        /* JADX WARN: Type inference failed for: r12v12 */
        /* JADX WARN: Type inference failed for: r12v13 */
        /* JADX WARN: Type inference failed for: r12v3 */
        /* JADX WARN: Type inference failed for: r12v4 */
        /* JADX WARN: Type inference failed for: r12v7 */
        /* JADX WARN: Type inference failed for: r12v8 */
        /* JADX WARN: Type inference failed for: r12v9, types: [android.graphics.BitmapRegionDecoder] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private com.facebook.imagepipeline.image.CloseableImage decodeUseLibHeifFirst(com.facebook.imagepipeline.image.EncodedImage r29, int r30, com.facebook.imagepipeline.image.QualityInfo r31, com.facebook.imagepipeline.common.ImageDecodeOptions r32) {
            /*
                Method dump skipped, instructions count: 621
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.fresco.heif.HeifDecoder.HeifFormatDecoder.decodeUseLibHeifFirst(com.facebook.imagepipeline.image.EncodedImage, int, com.facebook.imagepipeline.image.QualityInfo, com.facebook.imagepipeline.common.ImageDecodeOptions):com.facebook.imagepipeline.image.CloseableImage");
        }
    }

    public static Rect getRegionToDecode(EncodedImage encodedImage, ImageDecodeOptions imageDecodeOptions) {
        Rect regionToDecode = encodedImage.getRegionToDecode();
        if (regionToDecode != null) {
            if (!imageDecodeOptions.useSmartCrop) {
                return imageDecodeOptions.regionToDecode;
            }
            return regionToDecode;
        }
        return imageDecodeOptions.regionToDecode;
    }

    public static BitmapFactory.Options getDecodeOptionsNoDecodeBound(EncodedImage encodedImage, Bitmap.Config config) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = encodedImage.getSampleSize();
        options.inDither = true;
        options.inPreferredConfig = config;
        options.inMutable = true;
        return options;
    }

    public static BitmapFactory.Options getDecodeOptionsForStream(EncodedImage encodedImage, Bitmap.Config config) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = encodedImage.getSampleSize();
        options.inJustDecodeBounds = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(encodedImage.getInputStream(), null, options);
        if (options.outWidth != -1 && options.outHeight != -1) {
            options.inJustDecodeBounds = false;
            options.inDither = true;
            options.inPreferredConfig = config;
            options.inMutable = true;
            return options;
        }
        throw new IllegalArgumentException(C1888670z8g.parseEncodedImageInfo(encodedImage));
    }

    public static BitmapFactory.Options getDecodeOptionsHasDecodeBound(EncodedImage encodedImage, Bitmap.Config config) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = encodedImage.getSampleSize();
        options.inJustDecodeBounds = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(encodedImage.getInputStream(), null, options);
        if (options.outWidth != -1 && options.outHeight != -1) {
            options.inJustDecodeBounds = false;
            options.inDither = true;
            options.inPreferredConfig = config;
            options.inMutable = true;
            return options;
        }
        throw new IllegalArgumentException(C1888670z8g.parseEncodedImageInfo(encodedImage));
    }

    public static Bitmap trimBitmap(Bitmap bitmap, EncodedImage encodedImage) throws IOException {
        int width = encodedImage.getWidth();
        int height = encodedImage.getHeight();
        int byteCount = bitmap.getByteCount();
        if (byteCount > 104857600) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(width);
            sb.append("x");
            sb.append(height);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Too large(");
            sb2.append(byteCount);
            sb2.append(")bytes bitmap.  dimension: ");
            sb2.append(strRelease);
            sb2.append(" sampleSize: ");
            sb2.append(encodedImage.getSampleSize());
            sb2.append(" Config: ");
            sb2.append(bitmap.getConfig());
            FLog.w("XGFrescoLog", StringBuilderCache.release(sb2));
            Pair<Integer, Integer> pairCalcDstWidthHeight = calcDstWidthHeight(width, height, byteCount);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap, ((Integer) pairCalcDstWidthHeight.first).intValue(), ((Integer) pairCalcDstWidthHeight.second).intValue(), false);
        }
        return bitmap;
    }

    public static class HeifBitmap extends CloseableStaticBitmap {
        public HeifBitmap(CloseableReference<Bitmap> closeableReference, QualityInfo qualityInfo, int i) {
            super(closeableReference, qualityInfo, i);
        }

        public HeifBitmap(Bitmap bitmap, ResourceReleaser<Bitmap> resourceReleaser, QualityInfo qualityInfo, int i, int i2, Rect rect, Rect rect2, int i3, ImageFormat imageFormat) {
            super(bitmap, resourceReleaser, qualityInfo, i, i2, rect, rect2, i3, imageFormat);
        }
    }

    public static Pair<Integer, Integer> calcDstWidthHeight(int i, int i2, int i3) {
        float f = i * i2 * (4194304.0f / i3);
        float f2 = i / i2;
        return new Pair<>(Integer.valueOf((int) Math.sqrt(f * f2)), Integer.valueOf((int) Math.sqrt(f / f2)));
    }
}
