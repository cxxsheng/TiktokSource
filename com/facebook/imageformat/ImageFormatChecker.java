package com.facebook.imageformat;

import X.C1780550wKI;
import X.C1785210wRo;
import com.bytedance.memoryx.StringBuilderCache;
import com.coremedia.iso.boxes.FileTypeBox;
import com.facebook.common.internal.Closeables;
import com.facebook.common.internal.Preconditions;
import com.facebook.imageformat.ImageFormat;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes32.dex */
public class ImageFormatChecker {
    public static ImageFormatChecker sInstance;
    public List<ImageFormat.FormatChecker> mCustomImageFormatCheckers;
    public final ImageFormat.FormatChecker mDefaultFormatChecker = new ImageFormat.FormatChecker() { // from class: X.0z9l
        public static final byte[] LIZIZ;
        public static final int LIZJ;
        public static final byte[] LIZLLL;
        public static final int LJ;
        public static final byte[] LJFF = C1889370z9o.LIZ("GIF87a");
        public static final byte[] LJI = C1889370z9o.LIZ("GIF89a");
        public static final byte[] LJII;
        public static final int LJIIIIZZ;
        public static final byte[] LJIIIZ;
        public static final int LJIIJ;
        public static final String[] LJIIJJI;
        public static final int LJIIL;
        public static final byte[] LJIILIIL;
        public static final byte[] LJIILJJIL;
        public final int LIZ;

        @Override // com.facebook.imageformat.ImageFormat.FormatChecker
        public final int getHeaderSize() {
            return this.LIZ;
        }

        {
            int i = 1;
            int[] iArr = {21, 20, LIZJ, LJ, 6, LJIIIIZZ, LJIIJ, LJIIL};
            Preconditions.checkArgument(true);
            int i2 = iArr[0];
            do {
                int i3 = iArr[i];
                i2 = i3 > i2 ? i3 : i2;
                i++;
            } while (i < 8);
            this.LIZ = i2;
        }

        static {
            byte[] bArr = {-1, -40, -1};
            LIZIZ = bArr;
            LIZJ = bArr.length;
            byte[] bArr2 = {-119, 80, 78, 71, 13, 10, 26, 10};
            LIZLLL = bArr2;
            LJ = bArr2.length;
            byte[] bArrLIZ = C1889370z9o.LIZ("BM");
            LJII = bArrLIZ;
            LJIIIIZZ = bArrLIZ.length;
            byte[] bArr3 = {0, 0, 1, 0};
            LJIIIZ = bArr3;
            LJIIJ = bArr3.length;
            String[] strArr = {LiveAudienceAvatarConfig.V1, "heix", "hevc", "hevx", "mif1", "msf1"};
            LJIIJJI = strArr;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(FileTypeBox.TYPE);
            sb.append(strArr[0]);
            LJIIL = C1889370z9o.LIZ(StringBuilderCache.release(sb)).length;
            LJIILIIL = new byte[]{73, 73, 42, 0};
            LJIILJJIL = new byte[]{77, 77, 0, 42};
        }

        /* JADX WARN: Removed duplicated region for block: B:70:0x00b9  */
        @Override // com.facebook.imageformat.ImageFormat.FormatChecker
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final com.facebook.imageformat.ImageFormat determineFormat(byte[] r8, int r9) {
            /*
                Method dump skipped, instructions count: 253
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C1889340z9l.determineFormat(byte[], int):com.facebook.imageformat.ImageFormat");
        }
    };
    public int mMaxHeaderLength;

    public int getMaxHeaderLength() {
        return this.mMaxHeaderLength;
    }

    public ImageFormatChecker() {
        updateMaxHeaderLength();
    }

    public static synchronized ImageFormatChecker getInstance() {
        if (sInstance == null) {
            sInstance = new ImageFormatChecker();
        }
        return sInstance;
    }

    private void updateMaxHeaderLength() {
        this.mMaxHeaderLength = this.mDefaultFormatChecker.getHeaderSize();
        List<ImageFormat.FormatChecker> list = this.mCustomImageFormatCheckers;
        if (list != null) {
            Iterator<ImageFormat.FormatChecker> it = list.iterator();
            while (it.hasNext()) {
                this.mMaxHeaderLength = Math.max(this.mMaxHeaderLength, it.next().getHeaderSize());
            }
        }
    }

    public void setCustomImageFormatCheckers(List<ImageFormat.FormatChecker> list) {
        this.mCustomImageFormatCheckers = list;
        updateMaxHeaderLength();
    }

    public static ImageFormat getImageFormat(InputStream inputStream) {
        return getInstance().determineImageFormat(inputStream);
    }

    public static ImageFormat getImageFormat_WrapIOException(InputStream inputStream) {
        try {
            return getImageFormat(inputStream);
        } catch (IOException e) {
            C1785210wRo.LIZIZ(e);
            throw null;
        }
    }

    public static ImageFormat getImageFormat(String str) throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(str);
            } catch (Throwable th) {
                th = th;
            }
        } catch (IOException unused) {
        }
        try {
            ImageFormat imageFormat = getImageFormat(fileInputStream);
            Closeables.closeQuietly(fileInputStream);
            return imageFormat;
        } catch (IOException unused2) {
            fileInputStream2 = fileInputStream;
            ImageFormat imageFormat2 = ImageFormat.UNKNOWN;
            Closeables.closeQuietly(fileInputStream2);
            return imageFormat2;
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            Closeables.closeQuietly(fileInputStream2);
            throw th;
        }
    }

    public ImageFormat determineImageFormat(InputStream inputStream) throws IOException {
        Preconditions.checkNotNull(inputStream);
        int i = this.mMaxHeaderLength;
        byte[] bArr = new byte[i];
        int headerFromStream = readHeaderFromStream(i, inputStream, bArr);
        List<ImageFormat.FormatChecker> list = this.mCustomImageFormatCheckers;
        if (list != null) {
            Iterator<ImageFormat.FormatChecker> it = list.iterator();
            while (it.hasNext()) {
                ImageFormat imageFormatDetermineFormat = it.next().determineFormat(bArr, headerFromStream);
                if (imageFormatDetermineFormat != null && imageFormatDetermineFormat != ImageFormat.UNKNOWN) {
                    return imageFormatDetermineFormat;
                }
            }
        }
        ImageFormat imageFormatDetermineFormat2 = this.mDefaultFormatChecker.determineFormat(bArr, headerFromStream);
        if (imageFormatDetermineFormat2 != null && imageFormatDetermineFormat2 != ImageFormat.UNKNOWN) {
            return imageFormatDetermineFormat2;
        }
        return ImageFormat.UNKNOWN;
    }

    public static int readHeaderFromStream(int i, InputStream inputStream, byte[] bArr) throws IOException {
        boolean z;
        Preconditions.checkNotNull(inputStream);
        Preconditions.checkNotNull(bArr);
        if (bArr.length >= i) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkArgument(z);
        if (inputStream.markSupported()) {
            try {
                inputStream.mark(i);
                return C1780550wKI.LIZIZ(inputStream, bArr, i);
            } finally {
                inputStream.reset();
            }
        }
        return C1780550wKI.LIZIZ(inputStream, bArr, i);
    }
}
