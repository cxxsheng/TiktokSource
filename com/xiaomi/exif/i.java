package com.xiaomi.exif;

import O.O;
import X.C1A32;
import X.C21742819wN;
import X.C2375891Hsm;
import X.C2375931Hsq;
import X.C2376001Hsx;
import android.content.res.AssetManager;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Pair;
import androidx.exifinterface.media.ExifInterface;
import com.GlobalProxyLancet;
import com.adobe.xmp.XMPException;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.EnvExperiment;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.TimeZone;
import java.util.regex.Pattern;
import java.util.zip.CRC32;

/* loaded from: classes41.dex */
public final class i {
    public static final byte[] A;
    public static final byte[] B;
    public static final byte[] C;
    public static final byte[] D;
    public static final byte[] E;
    public static final byte[] F;
    public static final byte[] G;
    public static final byte[] H;
    public static final byte[] I;

    /* renamed from: J, reason: collision with root package name */
    public static final byte[] f14206J;
    public static final byte[] K;
    public static final byte[] L;
    public static final byte[] M;
    public static final byte[] N;

    /* renamed from: O, reason: collision with root package name */
    public static final byte[] f14207O;
    public static final byte[] P;
    public static final String[] Q;
    public static final int[] R;
    public static final byte[] S;
    public static final f T;
    public static final f[][] U;
    public static final f[] V;
    public static final HashMap[] W;

    /* renamed from: X, reason: collision with root package name */
    public static final HashMap[] f14208X;

    /* renamed from: Y, reason: collision with root package name */
    public static final HashSet f14209Y;
    public static final HashMap Z;
    public static final Charset a0;
    public static final byte[] b0;
    public static final byte[] c0;
    public static final Pattern d0;
    public static final Pattern e0;
    public static final Pattern f0;
    public static final int[] v;
    public static final int[] w;
    public static final byte[] x;
    public static final byte[] y;
    public static final byte[] z;
    public String a;
    public FileDescriptor b;
    public AssetManager.AssetInputStream c;
    public int d;
    public final boolean e;
    public final HashMap[] f;
    public final com.xiaomi.exif.identifier.d g;
    public final HashSet h;
    public ByteOrder i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public int f14210m;
    public int n;
    public byte[] o;
    public int p;
    public int q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f14211t;
    public boolean u;

    static {
        Arrays.asList(1, 6, 3, 8);
        Arrays.asList(2, 7, 4, 5);
        v = new int[]{8, 8, 8};
        w = new int[]{8};
        x = new byte[]{-1, -40, -1};
        y = new byte[]{102, 116, 121, 112};
        z = new byte[]{109, 105, 102, 49};
        A = new byte[]{104, 101, 105, 99};
        B = new byte[]{79, 76, 89, 77, 80, 0};
        C = new byte[]{79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
        D = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10};
        E = new byte[]{101, 88, 73, 102};
        F = new byte[]{73, 72, 68, 82};
        G = new byte[]{73, 69, 78, 68};
        H = new byte[]{82, 73, 70, 70};
        I = new byte[]{87, 69, 66, 80};
        f14206J = new byte[]{69, 88, 73, 70};
        K = new byte[]{-99, 1, 42};
        L = "VP8X".getBytes(Charset.defaultCharset());
        M = "VP8L".getBytes(Charset.defaultCharset());
        N = "VP8 ".getBytes(Charset.defaultCharset());
        f14207O = "ANIM".getBytes(Charset.defaultCharset());
        P = "ANMF".getBytes(Charset.defaultCharset());
        Q = new String[]{"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
        R = new int[]{0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
        S = new byte[]{65, 83, 67, 73, 73, 0, 0, 0};
        f[] fVarArr = {new f("NewSubfileType", 254, 4), new f("SubfileType", 255, 4), new f("ImageWidth", 256, 3, 4), new f("ImageLength", 257, 3, 4), new f("BitsPerSample", 258, 3), new f("Compression", 259, 3), new f("PhotometricInterpretation", 262, 3), new f("ImageDescription", 270, 2), new f("Make", 271, 2), new f("Model", 272, 2), new f("StripOffsets", 273, 3, 4), new f("Orientation", 274, 3), new f("SamplesPerPixel", 277, 3), new f("RowsPerStrip", 278, 3, 4), new f("StripByteCounts", 279, 3, 4), new f("XResolution", 282, 5), new f("YResolution", 283, 5), new f("PlanarConfiguration", 284, 3), new f("ResolutionUnit", 296, 3), new f("TransferFunction", 301, 3), new f("Software", 305, 2), new f("DateTime", 306, 2), new f("Artist", 315, 2), new f("WhitePoint", 318, 5), new f("PrimaryChromaticities", 319, 5), new f("SubIFDPointer", 330, 4), new f("JPEGInterchangeFormat", MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID, 4), new f("JPEGInterchangeFormatLength", MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE, 4), new f("YCbCrCoefficients", 529, 5), new f("YCbCrSubSampling", 530, 3), new f("YCbCrPositioning", 531, 3), new f("ReferenceBlackWhite", 532, 5), new f("Copyright", 33432, 2), new f("ExposureTime", 33434, 5), new f("FNumber", 33437, 5), new f("ExifIFDPointer", 34665, 4), new f("GPSInfoIFDPointer", 34853, 4), new f("PhotographicSensitivity", 34855, 3), new f("SensorTopBorder", 4, 4), new f("SensorLeftBorder", 5, 4), new f("SensorBottomBorder", 6, 4), new f("SensorRightBorder", 7, 4), new f("ISO", 23, 3), new f("JpgFromRaw", 46, 7), new f("Xmp", 700, 1), new f("XiaomiComment", 39321, 2), new f("XiaomiProduct", 39424, 2), new f("SmartFusion", 34970, 1), new f("FocalLength", 37386, 5), new f("FocalLengthIn35mmFilm", 41989, 3), new f("DNGVersion", 50706, 1)};
        f[] fVarArr2 = {new f("ExposureTime", 33434, 5), new f("FNumber", 33437, 5), new f("ExposureProgram", 34850, 3), new f("SpectralSensitivity", 34852, 2), new f("PhotographicSensitivity", 34855, 3), new f("OECF", 34856, 7), new f("SensitivityType", 34864, 3), new f("StandardOutputSensitivity", 34865, 4), new f("RecommendedExposureIndex", 34866, 4), new f("ISOSpeed", 34867, 4), new f("ISOSpeedLatitudeyyy", 34868, 4), new f("ISOSpeedLatitudezzz", 34869, 4), new f("focusPoint", 34960, 2), new f("motionPhoto", 34967, 1), new f("livePhoto", 39425, 1), new f("depthMapVersion", 34968, 3), new f("docPhoto", 34969, 1), new f("ExifVersion", 36864, 2), new f("DateTimeOriginal", 36867, 2), new f("DateTimeDigitized", 36868, 2), new f("OffsetTime", 36880, 2), new f("OffsetTimeOriginal", 36881, 2), new f("OffsetTimeDigitized", 36882, 2), new f("ComponentsConfiguration", 37121, 7), new f("CompressedBitsPerPixel", 37122, 5), new f("ShutterSpeedValue", 37377, 10), new f("ApertureValue", 37378, 5), new f("BrightnessValue", 37379, 10), new f("ExposureBiasValue", 37380, 10), new f("MaxApertureValue", 37381, 5), new f("SubjectDistance", 37382, 5), new f("MeteringMode", 37383, 3), new f("LightSource", 37384, 3), new f("Flash", 37385, 3), new f("FocalLength", 37386, 5), new f("SubjectArea", 37396, 3), new f("MakerNote", 37500, 7), new f("UserComment", 37510, 7), new f("SubSecTime", 37520, 2), new f("SubSecTimeOriginal", 37521, 2), new f("SubSecTimeDigitized", 37522, 2), new f("FlashpixVersion", 40960, 7), new f("ColorSpace", 40961, 3), new f("PixelXDimension", 40962, 3, 4), new f("PixelYDimension", 40963, 3, 4), new f("RelatedSoundFile", 40964, 2), new f("InteroperabilityIFDPointer", 40965, 4), new f("FlashEnergy", 41483, 5), new f("SpatialFrequencyResponse", 41484, 7), new f("FocalPlaneXResolution", 41486, 5), new f("FocalPlaneYResolution", 41487, 5), new f("FocalPlaneResolutionUnit", 41488, 3), new f("SubjectLocation", 41492, 3), new f("ExposureIndex", 41493, 5), new f("SensingMethod", 41495, 3), new f("FileSource", 41728, 7), new f("SceneType", 41729, 7), new f("CFAPattern", 41730, 7), new f("CustomRendered", 41985, 3), new f("ExposureMode", 41986, 3), new f("WhiteBalance", 41987, 3), new f("DigitalZoomRatio", 41988, 5), new f("FocalLengthIn35mmFilm", 41989, 3), new f("SceneCaptureType", 41990, 3), new f("GainControl", 41991, 3), new f("Contrast", 41992, 3), new f("Saturation", 41993, 3), new f("Sharpness", 41994, 3), new f("DeviceSettingDescription", 41995, 7), new f("SubjectDistanceRange", 41996, 3), new f("ImageUniqueID", 42016, 2), new f(ExifInterface.TAG_CAMARA_OWNER_NAME, 42032, 2), new f("BodySerialNumber", 42033, 2), new f("LensSpecification", 42034, 5), new f("LensMake", 42035, 2), new f("LensModel", 42036, 2), new f("Gamma", 42240, 5), new f("mtType", 42243, 4), new f("DNGVersion", 50706, 1), new f("DefaultCropSize", 50720, 3, 4), new f("XiaomiComment", 39321, 2), new f("XiaomiProduct", 39424, 2), new f("SmartFusion", 34970, 1), new f("AiCompositionInfo", 34972, 2), new f("algoComment", 39594, 1), new f("mode", 42593, 2), new f("algorithmComment", 34953, 2), new f("aiType", 34965, 3), new f("frontMirror", 34966, 3), new f("depthMapBlurLevel", 34961, 3), new f("portraitLightingPattern", 34964, 3), new f("waterMark", 34962, 1), new f("waterMarkTime", 34963, 1), new f("themeCustomize", 34964, 2), new f("themeCustomize", 34973, 2), new f("XiaomiAuxiliaryInfo", 34974, 2), new f("XiaomiCvSessionkeyType", 34975, 1)};
        f[] fVarArr3 = {new f("GPSVersionID", 0, 1), new f("GPSLatitudeRef", 1, 2), new f("GPSLatitude", 2, 5, 10), new f("GPSLongitudeRef", 3, 2), new f("GPSLongitude", 4, 5, 10), new f("GPSAltitudeRef", 5, 1), new f("GPSAltitude", 6, 5), new f("GPSTimeStamp", 7, 5), new f("GPSSatellites", 8, 2), new f("GPSStatus", 9, 2), new f("GPSMeasureMode", 10, 2), new f("GPSDOP", 11, 5), new f("GPSSpeedRef", 12, 2), new f("GPSSpeed", 13, 5), new f("GPSTrackRef", 14, 2), new f("GPSTrack", 15, 5), new f("GPSImgDirectionRef", 16, 2), new f("GPSImgDirection", 17, 5), new f("GPSMapDatum", 18, 2), new f("GPSDestLatitudeRef", 19, 2), new f("GPSDestLatitude", 20, 5), new f("GPSDestLongitudeRef", 21, 2), new f("GPSDestLongitude", 22, 5), new f("GPSDestBearingRef", 23, 2), new f("GPSDestBearing", 24, 5), new f("GPSDestDistanceRef", 25, 2), new f("GPSDestDistance", 26, 5), new f("GPSProcessingMethod", 27, 7), new f("GPSAreaInformation", 28, 7), new f("GPSDateStamp", 29, 2), new f("GPSDifferential", 30, 3), new f("GPSHPositioningError", 31, 5)};
        f[] fVarArr4 = {new f("InteroperabilityIndex", 1, 2), new f("InteroperabilityVersion", 2, 7)};
        int i = 0;
        f[] fVarArr5 = {new f("NewSubfileType", 254, 4), new f("SubfileType", 255, 4), new f("ThumbnailImageWidth", 256, 3, 4), new f("ThumbnailImageLength", 257, 3, 4), new f("BitsPerSample", 258, 3), new f("Compression", 259, 3), new f("PhotometricInterpretation", 262, 3), new f("ImageDescription", 270, 2), new f("Make", 271, 2), new f("Model", 272, 2), new f("StripOffsets", 273, 3, 4), new f("ThumbnailOrientation", 274, 3), new f("SamplesPerPixel", 277, 3), new f("RowsPerStrip", 278, 3, 4), new f("StripByteCounts", 279, 3, 4), new f("XResolution", 282, 5), new f("YResolution", 283, 5), new f("PlanarConfiguration", 284, 3), new f("ResolutionUnit", 296, 3), new f("TransferFunction", 301, 3), new f("Software", 305, 2), new f("DateTime", 306, 2), new f("Artist", 315, 2), new f("WhitePoint", 318, 5), new f("PrimaryChromaticities", 319, 5), new f("SubIFDPointer", 330, 4), new f("JPEGInterchangeFormat", MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID, 4), new f("JPEGInterchangeFormatLength", MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE, 4), new f("YCbCrCoefficients", 529, 5), new f("YCbCrSubSampling", 530, 3), new f("YCbCrPositioning", 531, 3), new f("ReferenceBlackWhite", 532, 5), new f("Xmp", 700, 1), new f("Copyright", 33432, 2), new f("ExifIFDPointer", 34665, 4), new f("GPSInfoIFDPointer", 34853, 4), new f("DNGVersion", 50706, 1), new f("DefaultCropSize", 50720, 3, 4)};
        T = new f("StripOffsets", 273, 3);
        U = new f[][]{fVarArr, fVarArr2, fVarArr3, fVarArr4, fVarArr5, fVarArr, new f[]{new f("ThumbnailImage", 256, 7), new f("CameraSettingsIFDPointer", 8224, 4), new f("ImageProcessingIFDPointer", 8256, 4)}, new f[]{new f("PreviewImageStart", 257, 4), new f("PreviewImageLength", 258, 4)}, new f[]{new f("AspectFrame", 4371, 3)}, new f[]{new f("ColorSpace", 55, 3)}};
        V = new f[]{new f("SubIFDPointer", 330, 4), new f("ExifIFDPointer", 34665, 4), new f("GPSInfoIFDPointer", 34853, 4), new f("InteroperabilityIFDPointer", 40965, 4), new f("CameraSettingsIFDPointer", 8224, 1), new f("ImageProcessingIFDPointer", 8256, 1)};
        W = new HashMap[10];
        f14208X = new HashMap[10];
        f14209Y = new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"));
        Z = new HashMap();
        Charset charsetForName = Charset.forName("US-ASCII");
        a0 = charsetForName;
        b0 = "Exif\u0000\u0000".getBytes(charsetForName);
        c0 = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        "ICC_PROFILE\u0000\u0001\u0001".getBytes(charsetForName);
        Locale locale = Locale.US;
        new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        while (true) {
            f[][] fVarArr6 = U;
            if (i >= fVarArr6.length) {
                HashMap map = Z;
                f[] fVarArr7 = V;
                map.put(Integer.valueOf(fVarArr7[0].a), 5);
                map.put(Integer.valueOf(fVarArr7[1].a), 1);
                map.put(Integer.valueOf(fVarArr7[2].a), 2);
                map.put(Integer.valueOf(fVarArr7[3].a), 3);
                map.put(Integer.valueOf(fVarArr7[4].a), 7);
                map.put(Integer.valueOf(fVarArr7[5].a), 8);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(".*[1-9].*");
                d0 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                e0 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                f0 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            W[i] = new HashMap();
            f14208X[i] = new HashMap();
            for (f fVar : fVarArr6[i]) {
                W[i].put(Integer.valueOf(fVar.a), fVar);
                f14208X[i].put(fVar.b, fVar);
            }
            i++;
        }
    }

    public final void a() {
        String strA = a("DateTimeOriginal");
        if (strA != null && a("DateTime") == null) {
            this.f[0].put("DateTime", e.b(strA));
        }
        if (a("ImageWidth") == null) {
            this.f[0].put("ImageWidth", e.a(new long[]{0}, this.i));
        }
        if (a("ImageLength") == null) {
            this.f[0].put("ImageLength", e.a(new long[]{0}, this.i));
        }
        if (a("Orientation") == null) {
            if (this.d != 5 || b("ThumbnailOrientation") == null) {
                this.f[0].put("Orientation", e.a(new long[]{0}, this.i));
            } else {
                this.f[0].put("Orientation", b("ThumbnailOrientation"));
            }
        }
        if (a("LightSource") == null) {
            this.f[1].put("LightSource", e.a(new long[]{0}, this.i));
        }
    }

    public final void a(h hVar) throws IOException {
        String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata;
        String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2;
        String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata3;
        if (Build.VERSION.SDK_INT < 28) {
            throw new UnsupportedOperationException("Reading EXIF from HEIF files is supported from SDK 28 and above");
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                k.a(mediaMetadataRetriever, new b(hVar));
                String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 33);
                String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 34);
                String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 26);
                String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 17);
                if ("yes".equals(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata6)) {
                    strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 29);
                    strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 30);
                    strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 31);
                } else if ("yes".equals(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata7)) {
                    strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 18);
                    strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 19);
                    strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 24);
                } else {
                    strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata = null;
                    strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2 = null;
                    strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata3 = null;
                }
                if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata != null) {
                    this.f[0].put("ImageWidth", e.a(new int[]{Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata)}, this.i));
                }
                if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2 != null) {
                    this.f[0].put("ImageLength", e.a(new int[]{Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2)}, this.i));
                }
                if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata3 != null) {
                    int i = Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata3);
                    this.f[0].put("Orientation", e.a(new int[]{i != 90 ? i != 180 ? i != 270 ? 1 : 8 : 3 : 6}, this.i));
                }
                if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata4 != null && strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata5 != null) {
                    int i2 = Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata4);
                    int i3 = Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata5);
                    if (i3 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    hVar.a(i2);
                    byte[] bArr = new byte[6];
                    hVar.b += 6;
                    hVar.a.readFully(bArr);
                    int i4 = i2 + 6;
                    int i5 = i3 - 6;
                    if (Arrays.equals(bArr, b0)) {
                        byte[] bArr2 = new byte[i5];
                        hVar.b += i5;
                        hVar.a.readFully(bArr2);
                        this.q = i4;
                        h hVar2 = new h(bArr2);
                        d((c) hVar2);
                        a(hVar2, 0);
                    } else {
                        throw new IOException("Invalid identifier");
                    }
                }
                String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 33);
                String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 34);
                if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata8 != null && strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata9 != null) {
                    int i6 = Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata8);
                    int i7 = Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata9);
                    long j = i6;
                    hVar.a(j);
                    byte[] bArr3 = new byte[i7];
                    hVar.b += i7;
                    hVar.a.readFully(bArr3);
                    this.f[0].put("Xmp", new e(j, bArr3, 1, i7));
                }
            } catch (RuntimeException unused) {
                throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.");
            }
        } finally {
            mediaMetadataRetriever.release();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x0143, code lost:
    
        r18.c = r17.i;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0147, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0059 A[FALL_THROUGH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(com.xiaomi.exif.c r18, int r19, int r20) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.exif.i.a(com.xiaomi.exif.c, int, int):void");
    }

    public final void a(c cVar) throws IOException {
        cVar.c = ByteOrder.BIG_ENDIAN;
        byte[] bArr = D;
        cVar.a(bArr.length);
        int length = bArr.length;
        while (true) {
            try {
                int i = cVar.readInt();
                byte[] bArr2 = new byte[4];
                cVar.b += 4;
                cVar.a.readFully(bArr2);
                int i2 = length + 8;
                if (i2 == 16 && !Arrays.equals(bArr2, F)) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                }
                if (Arrays.equals(bArr2, G)) {
                    return;
                }
                if (Arrays.equals(bArr2, E)) {
                    byte[] bArr3 = new byte[i];
                    cVar.b += i;
                    cVar.a.readFully(bArr3);
                    int i3 = cVar.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArr2);
                    crc32.update(bArr3);
                    if (((int) crc32.getValue()) != i3) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: ");
                        sb.append(i3);
                        sb.append(", calculated CRC value: ");
                        sb.append(crc32.getValue());
                        throw new IOException(StringBuilderCache.release(sb));
                    }
                    this.q = i2;
                    h hVar = new h(bArr3);
                    d((c) hVar);
                    a(hVar, 0);
                    e();
                    f(new c(new ByteArrayInputStream(bArr3), ByteOrder.BIG_ENDIAN));
                    return;
                }
                int i4 = i + 4;
                cVar.a(i4);
                length = i2 + i4;
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt PNG file.");
            }
        }
    }

    public final void a(c cVar, HashMap map) throws IOException {
        e eVar = (e) map.get("JPEGInterchangeFormat");
        e eVar2 = (e) map.get("JPEGInterchangeFormatLength");
        if (eVar == null || eVar2 == null) {
            return;
        }
        int iB = eVar.b(this.i);
        int iB2 = eVar2.b(this.i);
        if (this.d == 7) {
            iB += this.r;
        }
        if (iB <= 0 || iB2 <= 0) {
            return;
        }
        this.j = true;
        if (this.a == null && this.c == null) {
            byte[] bArr = new byte[iB2];
            cVar.a(iB);
            cVar.b += iB2;
            cVar.a.readFully(bArr);
            this.o = bArr;
        }
        this.f14210m = iB;
        this.n = iB2;
    }

    public final void a(InputStream inputStream) {
        for (int i = 0; i < U.length; i++) {
            try {
                try {
                    this.f[i] = new HashMap();
                } catch (IOException | UnsupportedOperationException unused) {
                }
            } finally {
                a();
            }
        }
        if (!this.e) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
            this.d = a(bufferedInputStream);
            inputStream = bufferedInputStream;
        }
        int i2 = this.d;
        if (i2 != 4 && i2 != 9 && i2 != 13 && i2 != 14) {
            h hVar = new h(inputStream);
            if (!this.e) {
                int i3 = this.d;
                if (i3 == 12) {
                    a(hVar);
                } else if (i3 == 7) {
                    b(hVar);
                } else if (i3 == 10) {
                    d(hVar);
                } else {
                    c(hVar);
                }
            } else if (!e(hVar)) {
                return;
            }
            hVar.a(this.q);
            f(hVar);
        } else {
            c cVar = new c(inputStream, ByteOrder.BIG_ENDIAN);
            int i4 = this.d;
            if (i4 == 4) {
                a(cVar, 0, 0);
            } else if (i4 == 13) {
                a(cVar);
            } else if (i4 == 9) {
                b(cVar);
            } else if (i4 == 14) {
                c(cVar);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(com.xiaomi.exif.h r23, int r24) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 533
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.exif.i.a(com.xiaomi.exif.h, int):void");
    }

    public final void b(h hVar, int i) throws IOException {
        e eVarA;
        e eVarA2;
        e eVar = (e) this.f[i].get("DefaultCropSize");
        e eVar2 = (e) this.f[i].get("SensorTopBorder");
        e eVar3 = (e) this.f[i].get("SensorLeftBorder");
        e eVar4 = (e) this.f[i].get("SensorBottomBorder");
        e eVar5 = (e) this.f[i].get("SensorRightBorder");
        if (eVar != null) {
            if (eVar.a == 5) {
                g[] gVarArr = (g[]) eVar.d(this.i);
                if (gVarArr == null || gVarArr.length != 2) {
                    return;
                }
                eVarA = e.a(new g[]{gVarArr[0]}, this.i);
                eVarA2 = e.a(new g[]{gVarArr[1]}, this.i);
            } else {
                int[] iArr = (int[]) eVar.d(this.i);
                if (iArr != null && iArr.length == 2) {
                    eVarA = e.a(new int[]{iArr[0]}, this.i);
                    eVarA2 = e.a(new int[]{iArr[1]}, this.i);
                } else {
                    return;
                }
            }
            this.f[i].put("ImageWidth", eVarA);
            this.f[i].put("ImageLength", eVarA2);
            return;
        }
        if (eVar2 != null && eVar3 != null && eVar4 != null && eVar5 != null) {
            int iB = eVar2.b(this.i);
            int iB2 = eVar4.b(this.i);
            int iB3 = eVar5.b(this.i);
            int iB4 = eVar3.b(this.i);
            if (iB2 > iB && iB3 > iB4) {
                e eVarA3 = e.a(new int[]{iB2 - iB}, this.i);
                e eVarA4 = e.a(new int[]{iB3 - iB4}, this.i);
                this.f[i].put("ImageLength", eVarA3);
                this.f[i].put("ImageWidth", eVarA4);
                return;
            }
            return;
        }
        Object obj = this.f[i].get("ImageLength");
        Object obj2 = this.f[i].get("ImageWidth");
        if (obj == null || obj2 == null) {
            e eVar6 = (e) this.f[i].get("JPEGInterchangeFormat");
            Object obj3 = this.f[i].get("JPEGInterchangeFormatLength");
            if (eVar6 != null && obj3 != null) {
                int iB5 = eVar6.b(this.i);
                int iB6 = eVar6.b(this.i);
                hVar.a(iB5);
                byte[] bArr = new byte[iB6];
                hVar.b += iB6;
                hVar.a.readFully(bArr);
                a(new c(new ByteArrayInputStream(bArr), ByteOrder.BIG_ENDIAN), iB5, i);
            }
        }
    }

    public final void a(int i, String str, String str2) {
        if (this.f[i].isEmpty() || this.f[i].get(str) == null) {
            return;
        }
        HashMap map = this.f[i];
        map.put(str2, map.get(str));
        this.f[i].remove(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x012a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(java.io.InputStream r16, java.io.OutputStream r17) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.exif.i.a(java.io.InputStream, java.io.OutputStream):void");
    }

    public final void a(int i, int i2) {
        if (this.f[i].isEmpty() || this.f[i2].isEmpty()) {
            return;
        }
        e eVar = (e) this.f[i].get("ImageLength");
        e eVar2 = (e) this.f[i].get("ImageWidth");
        e eVar3 = (e) this.f[i2].get("ImageLength");
        e eVar4 = (e) this.f[i2].get("ImageWidth");
        if (eVar == null || eVar2 == null || eVar3 == null || eVar4 == null) {
            return;
        }
        int iB = eVar.b(this.i);
        int iB2 = eVar2.b(this.i);
        int iB3 = eVar3.b(this.i);
        int iB4 = eVar4.b(this.i);
        if (iB >= iB3 || iB2 >= iB4) {
            return;
        }
        HashMap[] mapArr = this.f;
        HashMap map = mapArr[i];
        mapArr[i] = mapArr[i2];
        mapArr[i2] = map;
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x0347  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(com.xiaomi.exif.d r15) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 916
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.exif.i.a(com.xiaomi.exif.d):void");
    }

    public final C1A32 c() {
        e eVar = (e) this.f[0].get("Xmp");
        if (eVar == null) {
            return null;
        }
        try {
            byte[] bArr = eVar.d;
            C2375931Hsq c2375931Hsq = C21742819wN.LIZ;
            return C2375891Hsm.LIZIZ(bArr);
        } catch (XMPException unused) {
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0083  */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v4, types: [android.content.res.AssetManager$AssetInputStream, java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.io.Closeable, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final byte[] b() throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r7.j
            r6 = 0
            if (r0 != 0) goto L6
            return r6
        L6:
            byte[] r0 = r7.o
            if (r0 == 0) goto Lb
            return r0
        Lb:
            android.content.res.AssetManager$AssetInputStream r4 = r7.c     // Catch: java.lang.Throwable -> L6b java.lang.Exception -> L7a
            if (r4 == 0) goto L21
            boolean r0 = r4.markSupported()     // Catch: java.lang.Throwable -> L1d java.lang.Exception -> L1f
            if (r0 == 0) goto L19
            r4.reset()     // Catch: java.lang.Throwable -> L1d java.lang.Exception -> L1f
            goto L2c
        L19:
            com.xiaomi.exif.l.a(r4)
            return r6
        L1d:
            r0 = move-exception
            goto L71
        L1f:
            r5 = r6
            goto L7e
        L21:
            java.lang.String r0 = r7.a     // Catch: java.lang.Throwable -> L6b java.lang.Exception -> L7a
            if (r0 == 0) goto L2e
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L6b java.lang.Exception -> L7a
            java.lang.String r0 = r7.a     // Catch: java.lang.Throwable -> L6b java.lang.Exception -> L7a
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L6b java.lang.Exception -> L7a
        L2c:
            r5 = r6
            goto L40
        L2e:
            java.io.FileDescriptor r0 = r7.b     // Catch: java.lang.Throwable -> L6b java.lang.Exception -> L7a
            java.io.FileDescriptor r5 = android.system.Os.dup(r0)     // Catch: java.lang.Throwable -> L6b java.lang.Exception -> L7a
            int r2 = android.system.OsConstants.SEEK_SET     // Catch: java.lang.Throwable -> L6e java.lang.Exception -> L7d
            r0 = 0
            android.system.Os.lseek(r5, r0, r2)     // Catch: java.lang.Throwable -> L6e java.lang.Exception -> L7d
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L6e java.lang.Exception -> L7d
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L6e java.lang.Exception -> L7d
        L40:
            com.xiaomi.exif.c r3 = new com.xiaomi.exif.c     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L7e
            java.nio.ByteOrder r0 = java.nio.ByteOrder.BIG_ENDIAN     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L7e
            r3.<init>(r4, r0)     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L7e
            int r1 = r7.f14210m     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L7e
            int r0 = r7.q     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L7e
            int r1 = r1 + r0
            r3.a(r1)     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L7e
            int r2 = r7.n     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L7e
            byte[] r1 = new byte[r2]     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L7e
            int r0 = r3.b     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L7e
            int r0 = r0 + r2
            r3.b = r0     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L7e
            java.io.DataInputStream r0 = r3.a     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L7e
            r0.readFully(r1)     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L7e
            r7.o = r1     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L7e
            com.xiaomi.exif.l.a(r4)
            if (r5 == 0) goto L67
            com.xiaomi.exif.l.a(r5)
        L67:
            return r1
        L68:
            r0 = move-exception
            r6 = r4
            goto L6f
        L6b:
            r0 = move-exception
            r5 = r6
            goto L6f
        L6e:
            r0 = move-exception
        L6f:
            r4 = r6
            r6 = r5
        L71:
            com.xiaomi.exif.l.a(r4)
            if (r6 == 0) goto L79
            com.xiaomi.exif.l.a(r6)
        L79:
            throw r0
        L7a:
            r4 = r6
            r5 = r6
            goto L7e
        L7d:
            r4 = r6
        L7e:
            com.xiaomi.exif.l.a(r4)
            if (r5 == 0) goto L86
            com.xiaomi.exif.l.a(r5)
        L86:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.exif.i.b():byte[]");
    }

    public final void e() {
        a(0, 5);
        a(0, 4);
        a(5, 4);
        Object obj = this.f[1].get("PixelXDimension");
        Object obj2 = this.f[1].get("PixelYDimension");
        if (obj != null && obj2 != null) {
            this.f[0].put("ImageWidth", obj);
            this.f[0].put("ImageLength", obj2);
        }
        if (this.f[4].isEmpty()) {
            HashMap map = this.f[5];
            e eVar = (e) map.get("ImageLength");
            e eVar2 = (e) map.get("ImageWidth");
            if (eVar != null && eVar2 != null) {
                int iB = eVar.b(this.i);
                int iB2 = eVar2.b(this.i);
                if (iB <= 512 && iB2 <= 512) {
                    HashMap[] mapArr = this.f;
                    mapArr[4] = mapArr[5];
                    mapArr[5] = new HashMap();
                }
            }
        }
        HashMap map2 = this.f[4];
        e eVar3 = (e) map2.get("ImageLength");
        e eVar4 = (e) map2.get("ImageWidth");
        if (eVar3 != null && eVar4 != null) {
            eVar3.b(this.i);
            eVar4.b(this.i);
        }
        a(0, "ThumbnailOrientation", "Orientation");
        a(0, "ThumbnailImageLength", "ImageLength");
        a(0, "ThumbnailImageWidth", "ImageWidth");
        a(5, "ThumbnailOrientation", "Orientation");
        a(5, "ThumbnailImageLength", "ImageLength");
        a(5, "ThumbnailImageWidth", "ImageWidth");
        a(4, "Orientation", "ThumbnailOrientation");
        a(4, "ImageLength", "ThumbnailImageLength");
        a(4, "ImageWidth", "ThumbnailImageWidth");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f9 A[Catch: all -> 0x0126, Exception -> 0x012a, TryCatch #21 {Exception -> 0x012a, all -> 0x0126, blocks: (B:76:0x00f5, B:78:0x00f9, B:79:0x0108), top: B:144:0x00f5 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0108 A[Catch: all -> 0x0126, Exception -> 0x012a, TRY_LEAVE, TryCatch #21 {Exception -> 0x012a, all -> 0x0126, blocks: (B:76:0x00f5, B:78:0x00f9, B:79:0x0108), top: B:144:0x00f5 }] */
    /* JADX WARN: Type inference failed for: r4v13, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.exif.i.d():void");
    }

    public final void e(String str) {
        for (int i = 0; i < U.length; i++) {
            this.f[i].remove(str);
        }
    }

    public i(File file) throws Throwable {
        f[][] fVarArr = U;
        this.f = new HashMap[fVarArr.length];
        this.g = new com.xiaomi.exif.identifier.d();
        this.h = new HashSet(fVarArr.length);
        this.i = ByteOrder.BIG_ENDIAN;
        d(file.getAbsolutePath());
    }

    public static ByteOrder e(c cVar) throws IOException {
        short s = cVar.readShort();
        if (s != 18761) {
            if (s == 19789) {
                return ByteOrder.BIG_ENDIAN;
            }
            throw new IOException(O.C("Invalid byte order: ", Integer.toHexString(s)));
        }
        return ByteOrder.LITTLE_ENDIAN;
    }

    public final void a(C1A32 c1a32) {
        try {
            C2376001Hsx c2376001Hsx = new C2376001Hsx();
            c2376001Hsx.LJI(64, true);
            c2376001Hsx.LJI(16, true);
            byte[] bArrLIZ = C21742819wN.LIZ(c1a32, c2376001Hsx);
            if (bArrLIZ.length > 65502) {
                return;
            }
            this.f[0].put("Xmp", new e(0L, bArrLIZ, 1, bArrLIZ.length));
            ((com.xiaomi.exif.identifier.b) this.g.a.get(com.xiaomi.exif.identifier.e.class)).a(bArrLIZ);
            this.u = true;
        } catch (XMPException unused) {
        }
    }

    public final e b(String str) {
        if (ExifInterface.TAG_ISO_SPEED_RATINGS.equals(str)) {
            str = "PhotographicSensitivity";
        }
        for (int i = 0; i < U.length; i++) {
            e eVar = (e) this.f[i].get(str);
            if (eVar != null) {
                return eVar;
            }
        }
        return null;
    }

    public final void d(String str) throws Throwable {
        FileInputStream fileInputStream;
        if (str != null) {
            FileInputStream fileInputStream2 = null;
            this.c = null;
            this.a = str;
            try {
                fileInputStream = new FileInputStream(str);
            } catch (Throwable th) {
                th = th;
            }
            try {
                try {
                    Os.lseek(fileInputStream.getFD(), 0L, OsConstants.SEEK_CUR);
                    this.b = fileInputStream.getFD();
                } catch (Exception unused) {
                    this.b = null;
                }
                a(fileInputStream);
                l.a(fileInputStream);
                return;
            } catch (Throwable th2) {
                th = th2;
                fileInputStream2 = fileInputStream;
                l.a(fileInputStream2);
                throw th;
            }
        }
        throw new NullPointerException("filename cannot be null");
    }

    public i(String str) throws Throwable {
        f[][] fVarArr = U;
        this.f = new HashMap[fVarArr.length];
        this.g = new com.xiaomi.exif.identifier.d();
        this.h = new HashSet(fVarArr.length);
        this.i = ByteOrder.BIG_ENDIAN;
        if (str != null) {
            d(str);
            return;
        }
        throw new NullPointerException("filename cannot be null");
    }

    public final void c(h hVar) throws IOException {
        e eVar;
        d((c) hVar);
        a(hVar, 0);
        b(hVar, 0);
        b(hVar, 5);
        b(hVar, 4);
        e();
        if (this.d == 8 && (eVar = (e) this.f[1].get("MakerNote")) != null) {
            h hVar2 = new h(eVar.d);
            hVar2.c = this.i;
            hVar2.a(6);
            a(hVar2, 9);
            Object obj = this.f[9].get("ColorSpace");
            if (obj != null) {
                this.f[1].put("ColorSpace", obj);
            }
        }
    }

    public final void d(c cVar) throws IOException {
        ByteOrder byteOrderE = e(cVar);
        this.i = byteOrderE;
        cVar.c = byteOrderE;
        int unsignedShort = cVar.readUnsignedShort();
        int i = this.d;
        if (i != 7 && i != 10 && unsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(unsignedShort));
        }
        int i2 = cVar.readInt();
        if (i2 >= 8) {
            int i3 = i2 - 8;
            if (i3 > 0) {
                cVar.a(i3);
                return;
            }
            return;
        }
        throw new IOException("Invalid first Ifd offset: " + i2);
    }

    public final boolean e(h hVar) throws IOException {
        byte[] bArr = b0;
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        hVar.b += length;
        hVar.a.readFully(bArr2);
        if (!Arrays.equals(bArr2, bArr)) {
            return false;
        }
        byte[] bArrA = hVar.a();
        this.q = bArr.length;
        h hVar2 = new h(bArrA);
        d((c) hVar2);
        a(hVar2, 0);
        return true;
    }

    public i(InputStream inputStream) throws IOException, ErrnoException {
        f[][] fVarArr = U;
        this.f = new HashMap[fVarArr.length];
        this.g = new com.xiaomi.exif.identifier.d();
        this.h = new HashSet(fVarArr.length);
        this.i = ByteOrder.BIG_ENDIAN;
        if (inputStream != null) {
            FileDescriptor fd = null;
            this.a = null;
            this.e = false;
            if (inputStream instanceof AssetManager.AssetInputStream) {
                this.c = (AssetManager.AssetInputStream) inputStream;
                this.b = null;
            } else if (inputStream instanceof FileInputStream) {
                FileInputStream fileInputStream = (FileInputStream) inputStream;
                try {
                    Os.lseek(fileInputStream.getFD(), 0L, OsConstants.SEEK_CUR);
                    this.c = null;
                    fd = fileInputStream.getFD();
                } catch (Exception unused) {
                }
                this.b = fd;
            } else {
                this.c = null;
                this.b = fd;
            }
            a(inputStream);
            return;
        }
        throw new NullPointerException("inputStream cannot be null");
    }

    public final void c(c cVar) throws IOException {
        cVar.c = ByteOrder.LITTLE_ENDIAN;
        cVar.a(H.length);
        int i = cVar.readInt() + 8;
        byte[] bArr = I;
        cVar.a(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                cVar.b += 4;
                cVar.a.readFully(bArr2);
                int i2 = cVar.readInt();
                int i3 = length + 8;
                if (Arrays.equals(f14206J, bArr2)) {
                    byte[] bArr3 = new byte[i2];
                    cVar.b += i2;
                    cVar.a.readFully(bArr3);
                    this.q = i3;
                    h hVar = new h(bArr3);
                    d((c) hVar);
                    a(hVar, 0);
                    f(new c(new ByteArrayInputStream(bArr3), ByteOrder.BIG_ENDIAN));
                    return;
                }
                if (i2 % 2 == 1) {
                    i2++;
                }
                length = i3 + i2;
                if (length != i) {
                    if (length <= i) {
                        cVar.a(i2);
                    } else {
                        throw new IOException("Encountered WebP file with invalid chunk size");
                    }
                } else {
                    return;
                }
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt WebP file.");
            }
        }
    }

    public final void d(h hVar) throws IOException {
        c(hVar);
        e eVar = (e) this.f[0].get("JpgFromRaw");
        if (eVar != null) {
            a(new c(new ByteArrayInputStream(eVar.d), ByteOrder.BIG_ENDIAN), (int) eVar.c, 5);
        }
        Object obj = this.f[0].get("ISO");
        Object obj2 = this.f[1].get("PhotographicSensitivity");
        if (obj != null && obj2 == null) {
            this.f[1].put("PhotographicSensitivity", obj);
        }
    }

    public static Pair c(String str) throws NumberFormatException {
        int iIntValue;
        int iIntValue2;
        if (str.contains(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
            String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP, -1);
            Pair pairC = c(strArrSplit[0]);
            if (((Integer) pairC.first).intValue() == 2) {
                return pairC;
            }
            for (int i = 1; i < strArrSplit.length; i++) {
                Pair pairC2 = c(strArrSplit[i]);
                if (!((Integer) pairC2.first).equals(pairC.first) && !((Integer) pairC2.second).equals(pairC.first)) {
                    iIntValue = -1;
                } else {
                    iIntValue = ((Integer) pairC.first).intValue();
                }
                if (((Integer) pairC.second).intValue() != -1 && (((Integer) pairC2.first).equals(pairC.second) || ((Integer) pairC2.second).equals(pairC.second))) {
                    iIntValue2 = ((Integer) pairC.second).intValue();
                } else {
                    iIntValue2 = -1;
                }
                if (iIntValue == -1 && iIntValue2 == -1) {
                    return new Pair(2, -1);
                }
                if (iIntValue == -1) {
                    pairC = new Pair(Integer.valueOf(iIntValue2), -1);
                } else if (iIntValue2 == -1) {
                    pairC = new Pair(Integer.valueOf(iIntValue), -1);
                }
            }
            return pairC;
        }
        if (str.contains("/")) {
            String[] strArrSplit2 = str.split("/", -1);
            if (strArrSplit2.length == 2) {
                try {
                    long j = (long) Double.parseDouble(strArrSplit2[0]);
                    long j2 = (long) Double.parseDouble(strArrSplit2[1]);
                    if (j >= 0 && j2 >= 0) {
                        if (j <= 2147483647L && j2 <= 2147483647L) {
                            return new Pair(10, 5);
                        }
                        return new Pair(5, -1);
                    }
                    return new Pair(10, -1);
                } catch (NumberFormatException unused) {
                }
            }
            return new Pair(2, -1);
        }
        try {
            try {
                long j3 = Long.parseLong(str);
                if (j3 >= 0 && j3 <= EnvExperiment.INTERVAL_MASK) {
                    return new Pair(3, 4);
                }
                if (j3 < 0) {
                    return new Pair(9, -1);
                }
                return new Pair(4, -1);
            } catch (NumberFormatException unused2) {
                return new Pair(2, -1);
            }
        } catch (NumberFormatException unused3) {
            Double.parseDouble(str);
            return new Pair(12, -1);
        }
    }

    public final String a(String str) {
        g[] gVarArr;
        byte[] bArrA;
        if ("algoComment".equals(str) && (bArrA = ((com.xiaomi.exif.identifier.b) this.g.a.get(com.xiaomi.exif.identifier.a.class)).a()) != null && bArrA.length > 0) {
            return String.valueOf(bArrA);
        }
        e eVarB = b(str);
        if (eVarB != null) {
            if (!f14209Y.contains(str)) {
                return eVarB.c(this.i);
            }
            if (str.equals("GPSTimeStamp")) {
                int i = eVarB.a;
                if ((i != 5 && i != 10) || (gVarArr = (g[]) eVarB.d(this.i)) == null || gVarArr.length != 3) {
                    return null;
                }
                g gVar = gVarArr[0];
                Integer numValueOf = Integer.valueOf((int) (gVar.a / gVar.b));
                g gVar2 = gVarArr[1];
                Integer numValueOf2 = Integer.valueOf((int) (gVar2.a / gVar2.b));
                g gVar3 = gVarArr[2];
                return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (gVar3.a / gVar3.b)));
            }
            try {
                return Double.toString(eVarB.a(this.i));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public final void b(h hVar) throws IOException {
        long j;
        Object obj;
        Object obj2;
        e eVar;
        int[] iArr;
        int i;
        int i2;
        int i3;
        int i4;
        c(hVar);
        e eVar2 = (e) this.f[1].get("MakerNote");
        if (eVar2 != null) {
            h hVar2 = new h(eVar2.d);
            hVar2.c = this.i;
            byte[] bArr = B;
            int length = bArr.length;
            byte[] bArr2 = new byte[length];
            hVar2.b += length;
            hVar2.a.readFully(bArr2);
            hVar2.a(0L);
            byte[] bArr3 = C;
            int length2 = bArr3.length;
            byte[] bArr4 = new byte[length2];
            hVar2.b += length2;
            hVar2.a.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                j = 8;
            } else {
                if (Arrays.equals(bArr4, bArr3)) {
                    j = 12;
                }
                a(hVar2, 6);
                obj = this.f[7].get("PreviewImageStart");
                obj2 = this.f[7].get("PreviewImageLength");
                if (obj != null && obj2 != null) {
                    this.f[5].put("JPEGInterchangeFormat", obj);
                    this.f[5].put("JPEGInterchangeFormatLength", obj2);
                }
                eVar = (e) this.f[8].get("AspectFrame");
                if (eVar == null && (iArr = (int[]) eVar.d(this.i)) != null && iArr.length == 4 && (i = iArr[2]) > (i2 = iArr[0]) && (i3 = iArr[3]) > (i4 = iArr[1])) {
                    int i5 = (i - i2) + 1;
                    int i6 = (i3 - i4) + 1;
                    if (i5 < i6) {
                        int i7 = i5 + i6;
                        i6 = i7 - i6;
                        i5 = i7 - i6;
                    }
                    e eVarA = e.a(new int[]{i5}, this.i);
                    e eVarA2 = e.a(new int[]{i6}, this.i);
                    this.f[0].put("ImageWidth", eVarA);
                    this.f[0].put("ImageLength", eVarA2);
                    return;
                }
                return;
            }
            hVar2.a(j);
            a(hVar2, 6);
            obj = this.f[7].get("PreviewImageStart");
            obj2 = this.f[7].get("PreviewImageLength");
            if (obj != null) {
                this.f[5].put("JPEGInterchangeFormat", obj);
                this.f[5].put("JPEGInterchangeFormatLength", obj2);
            }
            eVar = (e) this.f[8].get("AspectFrame");
            if (eVar == null) {
            }
        }
    }

    public final void f(c cVar) throws IOException {
        long[] jArr;
        e eVar;
        HashMap map = this.f[4];
        e eVar2 = (e) map.get("Compression");
        if (eVar2 != null) {
            int iB = eVar2.b(this.i);
            this.p = iB;
            if (iB != 1) {
                if (iB != 6) {
                    if (iB != 7) {
                        return;
                    }
                } else {
                    a(cVar, map);
                    return;
                }
            }
            e eVar3 = (e) map.get("BitsPerSample");
            if (eVar3 == null) {
                return;
            }
            int[] iArr = (int[]) eVar3.d(this.i);
            int[] iArr2 = v;
            if (!Arrays.equals(iArr2, iArr)) {
                if (this.d != 3 || (eVar = (e) map.get("PhotometricInterpretation")) == null) {
                    return;
                }
                int iB2 = eVar.b(this.i);
                if (iB2 == 1) {
                    if (!Arrays.equals(iArr, w)) {
                        return;
                    }
                } else if (iB2 != 6 || !Arrays.equals(iArr, iArr2)) {
                    return;
                }
            }
            e eVar4 = (e) map.get("StripOffsets");
            e eVar5 = (e) map.get("StripByteCounts");
            if (eVar4 == null || eVar5 == null) {
                return;
            }
            Object objD = eVar4.d(this.i);
            long[] jArr2 = null;
            if (objD instanceof int[]) {
                int[] iArr3 = (int[]) objD;
                jArr = new long[iArr3.length];
                for (int i = 0; i < iArr3.length; i++) {
                    jArr[i] = iArr3[i];
                }
            } else if (objD instanceof long[]) {
                jArr = (long[]) objD;
            } else {
                jArr = null;
            }
            Object objD2 = eVar5.d(this.i);
            if (objD2 instanceof int[]) {
                int[] iArr4 = (int[]) objD2;
                jArr2 = new long[iArr4.length];
                for (int i2 = 0; i2 < iArr4.length; i2++) {
                    jArr2[i2] = iArr4[i2];
                }
            } else if (objD2 instanceof long[]) {
                jArr2 = (long[]) objD2;
            }
            if (jArr == null || jArr.length == 0 || jArr2 == null || jArr2.length == 0 || jArr.length != jArr2.length) {
                return;
            }
            long j = 0;
            for (long j2 : jArr2) {
                j += j2;
            }
            int i3 = (int) j;
            byte[] bArr = new byte[i3];
            this.l = true;
            this.k = true;
            this.j = true;
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < jArr.length; i6++) {
                int i7 = (int) jArr[i6];
                int i8 = (int) jArr2[i6];
                if (i6 < jArr.length - 1 && i7 + i8 != jArr[i6 + 1]) {
                    this.l = false;
                }
                int i9 = i7 - i5;
                if (i9 < 0) {
                    return;
                }
                try {
                    cVar.a(i9);
                    int i10 = i5 + i9;
                    byte[] bArr2 = new byte[i8];
                    cVar.b += i8;
                    cVar.a.readFully(bArr2);
                    i5 = i10 + i8;
                    System.arraycopy(bArr2, 0, bArr, i4, i8);
                    i4 += i8;
                } catch (EOFException unused) {
                    return;
                }
            }
            this.o = bArr;
            if (!this.l) {
                return;
            }
            this.f14210m = (int) jArr[0];
            this.n = i3;
            return;
        }
        this.p = 6;
        a(cVar, map);
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x015a, code lost:
    
        r2 = new com.xiaomi.exif.c(new java.io.ByteArrayInputStream(r4), java.nio.ByteOrder.BIG_ENDIAN);
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0166, code lost:
    
        r0 = e(r2);
        r15.i = r0;
        r2.c = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0174, code lost:
    
        if (r2.readShort() != 42) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0176, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0178, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0179, code lost:
    
        com.xiaomi.exif.l.a(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x017c, code lost:
    
        if (r0 == false) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x017e, code lost:
    
        return 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0180, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0182, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0183, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0184, code lost:
    
        com.xiaomi.exif.l.a(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0187, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0188, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0189, code lost:
    
        com.xiaomi.exif.l.a(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x018c, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:?, code lost:
    
        return 0;
     */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0190 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0118 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x012d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int a(java.io.BufferedInputStream r16) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 407
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.exif.i.a(java.io.BufferedInputStream):int");
    }

    public final void b(c cVar) throws IOException {
        cVar.a(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        cVar.b += 4;
        cVar.a.readFully(bArr);
        cVar.b += 4;
        cVar.a.readFully(bArr2);
        cVar.b += 4;
        cVar.a.readFully(bArr3);
        int i = ByteBuffer.wrap(bArr).getInt();
        int i2 = ByteBuffer.wrap(bArr2).getInt();
        int i3 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i2];
        cVar.a(i - cVar.b);
        cVar.b += i2;
        cVar.a.readFully(bArr4);
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr4);
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        a(new c(byteArrayInputStream, byteOrder), i, 5);
        cVar.a(i3 - cVar.b);
        cVar.c = byteOrder;
        int i4 = cVar.readInt();
        for (int i5 = 0; i5 < i4; i5++) {
            int unsignedShort = cVar.readUnsignedShort();
            int unsignedShort2 = cVar.readUnsignedShort();
            if (unsignedShort == T.a) {
                short s = cVar.readShort();
                short s2 = cVar.readShort();
                e eVarA = e.a(new int[]{s}, this.i);
                e eVarA2 = e.a(new int[]{s2}, this.i);
                this.f[0].put("ImageLength", eVarA);
                this.f[0].put("ImageWidth", eVarA2);
                return;
            }
            cVar.a(unsignedShort2);
        }
    }

    public final void a(BufferedInputStream bufferedInputStream, BufferedOutputStream bufferedOutputStream) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        c cVar = new c(bufferedInputStream, byteOrder);
        d dVar = new d(bufferedOutputStream, byteOrder);
        l.a(cVar, dVar, D.length);
        if (this.q == 0) {
            int i = cVar.readInt();
            dVar.a(i);
            l.a(cVar, dVar, i + 8);
        } else {
            l.a(cVar, dVar, (r1 - r3.length) - 8);
            cVar.a(cVar.readInt() + 8);
        }
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
        } catch (Throwable th) {
            th = th;
            byteArrayOutputStream = null;
        }
        try {
            d dVar2 = new d(byteArrayOutputStream, byteOrder);
            a(dVar2);
            byte[] byteArray = ((ByteArrayOutputStream) dVar2.a).toByteArray();
            dVar.a.write(byteArray);
            CRC32 crc32 = new CRC32();
            crc32.update(byteArray, 4, byteArray.length - 4);
            dVar.a((int) crc32.getValue());
            l.a(byteArrayOutputStream);
            l.a(cVar, dVar);
        } catch (Throwable th2) {
            th = th2;
            l.a(byteArrayOutputStream);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(java.lang.String r18, java.lang.String r19) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 748
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.exif.i.a(java.lang.String, java.lang.String):void");
    }

    public final void b(BufferedInputStream bufferedInputStream, BufferedOutputStream bufferedOutputStream) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        byte[] bArr;
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        c cVar = new c(bufferedInputStream, byteOrder);
        d dVar = new d(bufferedOutputStream, byteOrder);
        byte[] bArr2 = H;
        l.a(cVar, dVar, bArr2.length);
        byte[] bArr3 = I;
        cVar.a(bArr3.length + 4);
        try {
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
            } catch (Throwable th) {
                th = th;
                byteArrayOutputStream = null;
            }
        } catch (Exception e) {
            e = e;
        }
        try {
            d dVar2 = new d(byteArrayOutputStream, byteOrder);
            int i7 = this.q;
            if (i7 != 0) {
                l.a(cVar, dVar2, (i7 - ((bArr2.length + 4) + bArr3.length)) - 8);
                cVar.a(4);
                cVar.a(cVar.readInt());
                a(dVar2);
            } else {
                byte[] bArr4 = new byte[4];
                cVar.b += 4;
                cVar.a.readFully(bArr4);
                byte[] bArr5 = L;
                boolean z2 = false;
                if (Arrays.equals(bArr4, bArr5)) {
                    int i8 = cVar.readInt();
                    if (i8 % 2 == 1) {
                        i6 = i8 + 1;
                    } else {
                        i6 = i8;
                    }
                    byte[] bArr6 = new byte[i6];
                    cVar.b += i6;
                    cVar.a.readFully(bArr6);
                    byte b = (byte) (bArr6[0] | 8);
                    bArr6[0] = b;
                    if (((b >> 1) & 1) == 1) {
                        z2 = true;
                    }
                    dVar2.a.write(bArr5);
                    dVar2.a(i8);
                    dVar2.a.write(bArr6);
                    if (z2) {
                        byte[] bArr7 = f14207O;
                        do {
                            bArr = new byte[4];
                            cVar.b += 4;
                            cVar.a.readFully(bArr);
                            int i9 = cVar.readInt();
                            dVar2.a.write(bArr);
                            dVar2.a(i9);
                            if (i9 % 2 == 1) {
                                i9++;
                            }
                            l.a(cVar, dVar2, i9);
                        } while (!Arrays.equals(bArr, bArr7));
                        while (true) {
                            byte[] bArr8 = new byte[4];
                            try {
                                cVar.readFully(bArr8);
                                if (!Arrays.equals(bArr8, P)) {
                                    break;
                                }
                                int i10 = cVar.readInt();
                                dVar2.a.write(bArr8);
                                dVar2.a(i10);
                                if (i10 % 2 == 1) {
                                    i10++;
                                }
                                l.a(cVar, dVar2, i10);
                            } catch (EOFException unused) {
                            }
                        }
                    } else {
                        byte[] bArr9 = N;
                        byte[] bArr10 = M;
                        while (true) {
                            byte[] bArr11 = new byte[4];
                            cVar.b += 4;
                            cVar.a.readFully(bArr11);
                            int i11 = cVar.readInt();
                            dVar2.a.write(bArr11);
                            dVar2.a(i11);
                            if (i11 % 2 == 1) {
                                i11++;
                            }
                            l.a(cVar, dVar2, i11);
                            if (Arrays.equals(bArr11, bArr9) || (bArr10 != null && Arrays.equals(bArr11, bArr10))) {
                                break;
                            }
                        }
                    }
                    a(dVar2);
                } else {
                    byte[] bArr12 = N;
                    if (Arrays.equals(bArr4, bArr12) || Arrays.equals(bArr4, M)) {
                        int i12 = cVar.readInt();
                        if (i12 % 2 == 1) {
                            i = i12 + 1;
                        } else {
                            i = i12;
                        }
                        byte[] bArr13 = new byte[3];
                        if (Arrays.equals(bArr4, bArr12)) {
                            cVar.b += 3;
                            cVar.a.readFully(bArr13);
                            byte[] bArr14 = new byte[3];
                            cVar.b += 3;
                            cVar.a.readFully(bArr14);
                            if (Arrays.equals(K, bArr14)) {
                                i2 = cVar.readInt();
                                i3 = (i2 << 18) >> 18;
                                i4 = (i2 << 2) >> 18;
                                i -= 10;
                                i5 = 0;
                            } else {
                                throw new IOException("Error checking VP8 signature");
                            }
                        } else if (Arrays.equals(bArr4, M)) {
                            if (cVar.readByte() == 47) {
                                i2 = cVar.readInt();
                                i3 = ((i2 << 18) >> 18) + 1;
                                i4 = ((i2 << 4) >> 18) + 1;
                                i5 = i2 & 8;
                                i -= 5;
                            } else {
                                throw new IOException("Error checking VP8L signature");
                            }
                        } else {
                            i2 = 0;
                            i3 = 0;
                            i4 = 0;
                            i5 = 0;
                        }
                        dVar2.a.write(bArr5);
                        dVar2.a(10);
                        byte[] bArr15 = new byte[10];
                        byte b2 = (byte) (bArr15[0] | 8);
                        bArr15[0] = b2;
                        bArr15[0] = (byte) (b2 | (i5 << 4));
                        int i13 = i3 - 1;
                        int i14 = i4 - 1;
                        bArr15[4] = (byte) i13;
                        bArr15[5] = (byte) (i13 >> 8);
                        bArr15[6] = (byte) (i13 >> 16);
                        bArr15[7] = (byte) i14;
                        bArr15[8] = (byte) (i14 >> 8);
                        bArr15[9] = (byte) (i14 >> 16);
                        dVar2.a.write(bArr15);
                        dVar2.a.write(bArr4);
                        dVar2.a(i12);
                        if (Arrays.equals(bArr4, bArr12)) {
                            dVar2.a.write(bArr13);
                            dVar2.a.write(K);
                        } else {
                            if (Arrays.equals(bArr4, M)) {
                                dVar2.write(47);
                            }
                            l.a(cVar, dVar2, i);
                            a(dVar2);
                        }
                        dVar2.a(i2);
                        l.a(cVar, dVar2, i);
                        a(dVar2);
                    }
                }
            }
            l.a(cVar, dVar2);
            int size = byteArrayOutputStream.size();
            byte[] bArr16 = I;
            dVar.a(size + bArr16.length);
            dVar.a.write(bArr16);
            byteArrayOutputStream.writeTo(dVar);
            l.a(byteArrayOutputStream);
        } catch (Exception e2) {
            e = e2;
            throw new IOException("Failed to save WebP file", e);
        } catch (Throwable th2) {
            th = th2;
            l.a(byteArrayOutputStream);
            throw th;
        }
    }

    public static void a(byte b, c cVar, d dVar, byte[] bArr, com.xiaomi.exif.identifier.b bVar) throws IOException {
        boolean z2;
        int unsignedShort = cVar.readUnsignedShort();
        int length = unsignedShort - 2;
        if (length >= 0) {
            byte[] bArrB = bVar.b();
            int length2 = bArrB.length;
            byte[] bArr2 = new byte[length2];
            if (length >= bArrB.length && bVar.a() != null && bVar.a().length > 0) {
                z2 = true;
                try {
                    cVar.b += length2;
                    cVar.a.readFully(bArr2);
                    if (Arrays.equals(bArr2, bArrB)) {
                        cVar.a(length - bArrB.length);
                        return;
                    }
                } catch (IOException unused) {
                }
            } else {
                z2 = false;
            }
            dVar.a.write(-1);
            dVar.a.write(b);
            dVar.a((short) unsignedShort);
            if (z2) {
                length -= bArrB.length;
                dVar.a.write(bArr2);
            }
            while (length > 0) {
                int i = cVar.read(bArr, 0, Math.min(length, bArr.length));
                if (i >= 0) {
                    dVar.a.write(bArr, 0, i);
                    length -= i;
                } else {
                    return;
                }
            }
            return;
        }
        throw new IOException("Invalid length");
    }
}
