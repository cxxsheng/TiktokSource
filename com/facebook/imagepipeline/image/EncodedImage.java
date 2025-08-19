package com.facebook.imagepipeline.image;

import X.C1791730wcK;
import X.C1888690z8i;
import android.graphics.ColorSpace;
import android.graphics.Rect;
import com.facebook.common.internal.Preconditions;
import com.facebook.common.internal.Supplier;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.common.memory.PooledByteBufferInputStream;
import com.facebook.common.references.CloseableReference;
import com.facebook.imageformat.DefaultImageFormats;
import com.facebook.imageformat.ImageFormat;
import com.ss.android.ugc.aweme.ab.ImageOptAB;
import com.ss.android.ugc.aweme.lancet.FrescoLancet;
import com.ss.android.ugc.aweme.lancet.miuiwidget.MiuiOptLancet;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.Set;

/* loaded from: classes32.dex */
public class EncodedImage implements Closeable {
    public static boolean E;
    public static boolean F;
    public String A;
    public int B;
    public int C;
    public int D;
    public final CloseableReference<PooledByteBuffer> a;
    public final Supplier<FileInputStream> b;
    public ImageFormat c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public C1791730wcK j;
    public ColorSpace k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f8165m;
    public int n;
    public Rect o;
    public Map<String, String> p;
    public boolean q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f8166t;
    public boolean u;
    public int v;
    public int w;
    public boolean x;
    public int y;
    public long z;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        com_facebook_imagepipeline_image_EncodedImage_com_ss_android_ugc_aweme_lancet_FrescoLancet_close(this);
    }

    public void parseMetaData() throws IOException {
        com_facebook_imagepipeline_image_EncodedImage_com_ss_android_ugc_aweme_lancet_FrescoLancet_parseMetaData(this);
    }

    public static boolean isOptHeifParse() {
        return F;
    }

    public C1791730wcK getBytesRange() {
        return this.j;
    }

    public int getDecodeStatus() {
        return this.n;
    }

    public Map<String, String> getExtraInfo() {
        return this.p;
    }

    public int getHeicCustomDecoder() {
        return this.y;
    }

    public int getHeifDecError() {
        return this.D;
    }

    public Rect getRegionToDecode() {
        return this.o;
    }

    public int getSampleSize() {
        return this.h;
    }

    public long getThumbDecodeDuration() {
        return this.z;
    }

    public int getThumbHeight() {
        return this.w;
    }

    public int getThumbWidth() {
        return this.v;
    }

    public String getUri() {
        return this.A;
    }

    public int getViewHeight() {
        return this.C;
    }

    public int getViewWidth() {
        return this.B;
    }

    public boolean hasAlpha() {
        return this.l;
    }

    public boolean is10Bit() {
        return this.f8165m;
    }

    public boolean isDecodeThumb() {
        return this.u;
    }

    public boolean isHeicSysFirst() {
        return this.x;
    }

    public boolean isHitBitmapMemoryCache() {
        return this.f8166t;
    }

    public boolean isHitDiskCache() {
        return this.r;
    }

    public boolean isHitEncodeMemoryCache() {
        return this.s;
    }

    public boolean isRequestNetwork() {
        return this.q;
    }

    public void com_facebook_imagepipeline_image_EncodedImage__close$___twin___() {
        CloseableReference.closeSafely(this.a);
    }

    public CloseableReference<PooledByteBuffer> getByteBufferRef() {
        return CloseableReference.cloneOrNull(this.a);
    }

    public ColorSpace getColorSpace() throws IOException {
        LIZ();
        return this.k;
    }

    public int getExifOrientation() throws IOException {
        LIZ();
        return this.e;
    }

    public int getHeight() throws IOException {
        LIZ();
        return this.g;
    }

    public ImageFormat getImageFormat() throws IOException {
        LIZ();
        return this.c;
    }

    public int getRotationAngle() throws IOException {
        LIZ();
        return this.d;
    }

    public int getWidth() throws IOException {
        LIZ();
        return this.f;
    }

    public final void LIZ() throws IOException {
        if (this.f < 0 || this.g < 0) {
            parseMetaData();
        }
    }

    public long getNativePtr() {
        try {
            return this.a.get().getNativePtr();
        } catch (Throwable unused) {
            return -1L;
        }
    }

    public int getNativeSize() {
        try {
            return this.a.get().size();
        } catch (Throwable unused) {
            return -1;
        }
    }

    public void hitBitmapMemoryCache() {
        this.s = false;
        this.f8166t = true;
        this.r = false;
        this.q = false;
    }

    public void hitDisCache() {
        this.s = false;
        this.f8166t = false;
        this.r = true;
        this.q = false;
    }

    public void hitEncodeMemoryCache() {
        this.s = true;
        this.f8166t = false;
        this.r = false;
        this.q = false;
    }

    public void setRequestNetwork() {
        this.s = false;
        this.f8166t = false;
        this.r = false;
        this.q = true;
    }

    public int getSize() {
        CloseableReference<PooledByteBuffer> closeableReference = this.a;
        if (closeableReference != null && closeableReference.get() != null) {
            return this.a.get().size();
        }
        return this.i;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean isValid() {
        /*
            r1 = this;
            monitor-enter(r1)
            com.facebook.common.references.CloseableReference<com.facebook.common.memory.PooledByteBuffer> r0 = r1.a     // Catch: java.lang.Throwable -> L12
            boolean r0 = com.facebook.common.references.CloseableReference.isValid(r0)     // Catch: java.lang.Throwable -> L12
            if (r0 != 0) goto Lf
            com.facebook.common.internal.Supplier<java.io.FileInputStream> r0 = r1.b     // Catch: java.lang.Throwable -> L12
            if (r0 != 0) goto Lf
            r0 = 0
            goto L10
        Lf:
            r0 = 1
        L10:
            monitor-exit(r1)
            return r0
        L12:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.imagepipeline.image.EncodedImage.isValid():boolean");
    }

    public EncodedImage cloneOrNull() {
        EncodedImage encodedImage;
        Supplier<FileInputStream> supplier = this.b;
        if (supplier != null) {
            encodedImage = new EncodedImage(supplier, this.i);
        } else {
            CloseableReference closeableReferenceCloneOrNull = CloseableReference.cloneOrNull(this.a);
            if (closeableReferenceCloneOrNull == null) {
                encodedImage = null;
            } else {
                try {
                    encodedImage = new EncodedImage((CloseableReference<PooledByteBuffer>) closeableReferenceCloneOrNull);
                } finally {
                    CloseableReference.closeSafely((CloseableReference<?>) closeableReferenceCloneOrNull);
                }
            }
            if (encodedImage != null) {
            }
            return encodedImage;
        }
        encodedImage.copyMetaDataFrom(this);
        return encodedImage;
    }

    public InputStream getInputStream() {
        Supplier<FileInputStream> supplier = this.b;
        if (supplier != null) {
            return supplier.get();
        }
        CloseableReference closeableReferenceCloneOrNull = CloseableReference.cloneOrNull(this.a);
        if (closeableReferenceCloneOrNull != null) {
            try {
                return new PooledByteBufferInputStream((PooledByteBuffer) closeableReferenceCloneOrNull.get());
            } finally {
                CloseableReference.closeSafely((CloseableReference<?>) closeableReferenceCloneOrNull);
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0030, code lost:
    
        X.C1888770z8q.LIZ(r10);
        r10.read(r11);
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0205, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x003f, code lost:
    
        if ("WEBP".charAt(r9) != r11[r9]) goto L273;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0041, code lost:
    
        r9 = r9 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0043, code lost:
    
        if (r9 < 4) goto L299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x025c, code lost:
    
        r0 = X.C1888930z96.LIZ(r9, 2, false) - 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0261, code lost:
    
        if (r0 <= 6) goto L172;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0263, code lost:
    
        r8 = X.C1888930z96.LIZ(r9, 4, false);
        r7 = X.C1888930z96.LIZ(r9, 2, false);
        r1 = (r0 - 4) - 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0272, code lost:
    
        if (r8 != 1165519206) goto L172;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0274, code lost:
    
        if (r7 != 0) goto L172;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0276, code lost:
    
        if (r1 == 0) goto L172;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x0278, code lost:
    
        r0 = X.C1888790z8s.LIZ(r1, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0045, code lost:
    
        r10.read(r11);
        r9 = new java.lang.StringBuilder();
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004e, code lost:
    
        r9.append((char) r11[r1]);
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0056, code lost:
    
        if (r1 < 4) goto L301;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0058, code lost:
    
        r1 = r9.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0062, code lost:
    
        if ("VP8 ".equals(r1) == false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0064, code lost:
    
        r9 = X.C1888770z8q.LIZIZ(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006f, code lost:
    
        if ("VP8L".equals(r1) == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0071, code lost:
    
        r9 = X.C1888770z8q.LIZJ(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007c, code lost:
    
        if ("VP8X".equals(r1) == false) goto L273;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007e, code lost:
    
        r10.skip(8);
        r9 = new android.util.Pair<>(java.lang.Integer.valueOf(X.C1888770z8q.LIZLLL(r10) + 1), java.lang.Integer.valueOf(X.C1888770z8q.LIZLLL(r10) + 1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x009c, code lost:
    
        r10.close();
     */
    /* JADX WARN: Removed duplicated region for block: B:129:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x02dd A[Catch: IOException -> 0x0368, TryCatch #13 {IOException -> 0x0368, blocks: (B:183:0x02d9, B:185:0x02dd, B:187:0x02e1, B:190:0x02e7, B:192:0x02eb, B:194:0x02ef, B:196:0x02fb, B:198:0x0307, B:200:0x030b, B:202:0x0317, B:204:0x031d, B:208:0x0326, B:210:0x032a, B:212:0x032e, B:214:0x0332, B:216:0x0336, B:218:0x033a, B:220:0x033e, B:222:0x0342, B:225:0x0350, B:227:0x0354), top: B:280:0x02d9 }] */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0326 A[Catch: IOException -> 0x0368, TRY_ENTER, TryCatch #13 {IOException -> 0x0368, blocks: (B:183:0x02d9, B:185:0x02dd, B:187:0x02e1, B:190:0x02e7, B:192:0x02eb, B:194:0x02ef, B:196:0x02fb, B:198:0x0307, B:200:0x030b, B:202:0x0317, B:204:0x031d, B:208:0x0326, B:210:0x032a, B:212:0x032e, B:214:0x0332, B:216:0x0336, B:218:0x033a, B:220:0x033e, B:222:0x0342, B:225:0x0350, B:227:0x0354), top: B:280:0x02d9 }] */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x036f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void com_facebook_imagepipeline_image_EncodedImage__parseMetaData$___twin___() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 909
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.imagepipeline.image.EncodedImage.com_facebook_imagepipeline_image_EncodedImage__parseMetaData$___twin___():void");
    }

    public static void setOptHeifParse(boolean z) {
        F = z;
    }

    public static void setUseUltimateOptHeifBitmap(boolean z) {
        E = z;
    }

    public void setBytesRange(C1791730wcK c1791730wcK) {
        this.j = c1791730wcK;
    }

    public void setDecodeStatus(int i) {
        this.n = i;
    }

    public void setExifOrientation(int i) {
        this.e = i;
    }

    public void setHeicCustomDecoder(int i) {
        this.y = i;
    }

    public void setHeicSysFirst(boolean z) {
        this.x = z;
    }

    public void setHeifDecError(int i) {
        this.D = i;
    }

    public void setHeight(int i) {
        this.g = i;
    }

    public void setImageFormat(ImageFormat imageFormat) {
        this.c = imageFormat;
    }

    public void setIsDecodeThumb(boolean z) {
        this.u = z;
    }

    public void setRotationAngle(int i) {
        this.d = i;
    }

    public void setSampleSize(int i) {
        this.h = i;
    }

    public void setThumbDecodeDuration(long j) {
        this.z = j;
    }

    public void setThumbHeight(int i) {
        this.w = i;
    }

    public void setThumbWidth(int i) {
        this.v = i;
    }

    public void setUri(String str) {
        this.A = str;
    }

    public void setViewHeight(int i) {
        this.C = i;
    }

    public void setViewWidth(int i) {
        this.B = i;
    }

    public void setWidth(int i) {
        this.f = i;
    }

    public static void closeSafely(EncodedImage encodedImage) {
        if (encodedImage != null) {
            encodedImage.close();
        }
    }

    public static EncodedImage cloneOrNull(EncodedImage encodedImage) {
        if (encodedImage != null) {
            return encodedImage.cloneOrNull();
        }
        return null;
    }

    public static boolean isMetaDataAvailable(EncodedImage encodedImage) {
        if (encodedImage.d >= 0 && encodedImage.f >= 0 && encodedImage.g >= 0) {
            return true;
        }
        return false;
    }

    public static boolean isValid(EncodedImage encodedImage) {
        if (encodedImage != null && encodedImage.isValid()) {
            return true;
        }
        return false;
    }

    public void setExtraInfo(Map<String, String> map) {
        this.p = map;
        CloseableReference<PooledByteBuffer> closeableReference = this.a;
        if (closeableReference != null && (closeableReference.get() instanceof C1888690z8i)) {
            ((C1888690z8i) this.a.get()).setExtraInfo(map);
        }
    }

    public EncodedImage(Supplier<FileInputStream> supplier) {
        this.c = ImageFormat.UNKNOWN;
        this.d = -1;
        this.f = -1;
        this.g = -1;
        this.h = 1;
        this.i = -1;
        this.l = true;
        this.z = -1L;
        Preconditions.checkNotNull(supplier);
        this.a = null;
        this.b = supplier;
    }

    public static void com_facebook_imagepipeline_image_EncodedImage_com_ss_android_ugc_aweme_lancet_FrescoLancet_close(EncodedImage encodedImage) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            encodedImage.com_facebook_imagepipeline_image_EncodedImage__close$___twin___();
            return;
        }
        if (ImageOptAB.LIZIZ()) {
            FrescoLancet.HASH_SET.remove(Integer.valueOf(encodedImage.hashCode()));
        }
        encodedImage.com_facebook_imagepipeline_image_EncodedImage__close$___twin___();
    }

    public static void com_facebook_imagepipeline_image_EncodedImage_com_ss_android_ugc_aweme_lancet_FrescoLancet_parseMetaData(EncodedImage encodedImage) throws IOException {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            encodedImage.com_facebook_imagepipeline_image_EncodedImage__parseMetaData$___twin___();
            return;
        }
        if (ImageOptAB.LIZIZ()) {
            Integer numValueOf = Integer.valueOf(encodedImage.hashCode());
            Set<Integer> set = FrescoLancet.HASH_SET;
            if (!set.contains(numValueOf)) {
                encodedImage.com_facebook_imagepipeline_image_EncodedImage__parseMetaData$___twin___();
                set.add(numValueOf);
                return;
            }
            return;
        }
        encodedImage.com_facebook_imagepipeline_image_EncodedImage__parseMetaData$___twin___();
    }

    public EncodedImage(CloseableReference<PooledByteBuffer> closeableReference) {
        this.c = ImageFormat.UNKNOWN;
        this.d = -1;
        this.f = -1;
        this.g = -1;
        this.h = 1;
        this.i = -1;
        this.l = true;
        this.z = -1L;
        Preconditions.checkArgument(CloseableReference.isValid(closeableReference));
        PooledByteBuffer pooledByteBuffer = closeableReference.get();
        if (pooledByteBuffer instanceof C1888690z8i) {
            this.a = closeableReference.m680clone();
            C1888690z8i c1888690z8i = (C1888690z8i) pooledByteBuffer;
            this.p = c1888690z8i.getExtraInfo();
            if (c1888690z8i.isHitEncodeMemoryCache) {
                hitEncodeMemoryCache();
                c1888690z8i.setHitEncodeMemoryCache(false);
            } else if (c1888690z8i.isHitBitmapMemoryCache) {
                hitBitmapMemoryCache();
                c1888690z8i.setHitBitmapMemoryCache(false);
            }
        } else {
            this.a = CloseableReference.of(new C1888690z8i(closeableReference.m680clone()));
        }
        this.b = null;
    }

    public void copyMetaDataFrom(EncodedImage encodedImage) {
        this.c = encodedImage.getImageFormat();
        this.f = encodedImage.getWidth();
        this.g = encodedImage.getHeight();
        this.d = encodedImage.getRotationAngle();
        this.e = encodedImage.getExifOrientation();
        this.h = encodedImage.getSampleSize();
        this.i = encodedImage.getSize();
        this.j = encodedImage.getBytesRange();
        this.k = encodedImage.getColorSpace();
        this.l = encodedImage.hasAlpha();
        this.n = encodedImage.getDecodeStatus();
        this.o = encodedImage.getRegionToDecode();
        this.p = encodedImage.getExtraInfo();
        this.q = encodedImage.q;
        this.r = encodedImage.r;
        this.s = encodedImage.s;
        this.f8166t = encodedImage.f8166t;
        this.A = encodedImage.A;
        this.B = encodedImage.B;
        this.C = encodedImage.C;
        this.f8165m = encodedImage.is10Bit();
    }

    public String getFirstBytesAsHexString(int i) {
        CloseableReference<PooledByteBuffer> byteBufferRef = getByteBufferRef();
        if (byteBufferRef == null) {
            return "";
        }
        int iMin = Math.min(getSize(), i);
        byte[] bArr = new byte[iMin];
        try {
            PooledByteBuffer pooledByteBuffer = byteBufferRef.get();
            if (pooledByteBuffer == null) {
                return "";
            }
            pooledByteBuffer.read(0, bArr, 0, iMin);
            byteBufferRef.close();
            StringBuilder sb = new StringBuilder(iMin * 2);
            for (int i2 = 0; i2 < iMin; i2++) {
                sb.append(String.format("%02X", Byte.valueOf(bArr[i2])));
            }
            return sb.toString();
        } finally {
            byteBufferRef.close();
        }
    }

    public boolean isCompleteAt(int i) {
        int i2;
        ImageFormat imageFormat = this.c;
        ImageFormat imageFormat2 = DefaultImageFormats.JPEG;
        if ((imageFormat != imageFormat2 && imageFormat != DefaultImageFormats.WEBP_ANIMATED && imageFormat != DefaultImageFormats.DNG) || this.b != null) {
            return true;
        }
        Preconditions.checkNotNull(this.a);
        PooledByteBuffer pooledByteBuffer = this.a.get();
        ImageFormat imageFormat3 = this.c;
        if (imageFormat3 == imageFormat2) {
            if (pooledByteBuffer.read(i - 2) == -1 && pooledByteBuffer.read(i - 1) == -39) {
                return true;
            }
            return false;
        }
        if (imageFormat3 != DefaultImageFormats.WEBP_ANIMATED || (i2 = this.n) == 0 || i2 == 3) {
            return true;
        }
        return false;
    }

    public EncodedImage(Supplier<FileInputStream> supplier, int i) {
        this(supplier);
        this.i = i;
    }
}
