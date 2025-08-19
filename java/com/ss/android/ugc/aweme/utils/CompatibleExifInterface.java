package java.com.ss.android.ugc.aweme.utils;

import X.C21741119w6;
import X.C21741219w7;
import X.C21741319w8;
import X.C21741419w9;
import X.C21741519wA;
import X.C21741719wC;
import X.C21742019wF;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import android.util.Pair;
import androidx.exifinterface.media.ExifInterface;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.EnvExperiment;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.CRC32;

/* loaded from: classes41.dex */
public final class CompatibleExifInterface {
    public static final boolean LJIJ = Log.isLoggable("ExifInterface", 3);
    public static final List<Integer> LJIJI = Arrays.asList(1, 6, 3, 8);
    public static final List<Integer> LJIJJ = Arrays.asList(2, 7, 4, 5);
    public static final int[] LJIJJLI = {8, 8, 8};
    public static final int[] LJIL = {8};
    public static final byte[] LJJ = {-1, -40, -1};
    public static final byte[] LJJI = {102, 116, 121, 112};
    public static final byte[] LJJIFFI = {109, 105, 102, 49};
    public static final byte[] LJJII = {104, 101, 105, 99};
    public static final byte[] LJJIII = {97, 118, 105, 102};
    public static final byte[] LJJIIJ = {97, 118, 105, 115};
    public static final byte[] LJJIIJZLJL = {79, 76, 89, 77, 80, 0};
    public static final byte[] LJJIIZ = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
    public static final byte[] LJJIIZI = {-119, 80, 78, 71, 13, 10, 26, 10};
    public static final int LJJIJ = LJIJJ(101, 88, 73, 102);
    public static final int LJJIJIIJI = LJIJJ(73, 72, 68, 82);
    public static final int LJJIJIIJIL = LJIJJ(73, 69, 78, 68);
    public static final byte[] LJJIJIL = {82, 73, 70, 70};
    public static final byte[] LJJIJL = {87, 69, 66, 80};
    public static final byte[] LJJIJLIJ = {69, 88, 73, 70};
    public static final byte[] LJJIL = {-99, 1, 42};
    public static final byte[] LJJIZ = "VP8X".getBytes(Charset.defaultCharset());
    public static final byte[] LJJJ = "VP8L".getBytes(Charset.defaultCharset());
    public static final byte[] LJJJI = "VP8 ".getBytes(Charset.defaultCharset());
    public static final byte[] LJJJIL = "ANIM".getBytes(Charset.defaultCharset());
    public static final byte[] LJJJJ = "ANMF".getBytes(Charset.defaultCharset());
    public static final String[] LJJJJI = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
    public static final int[] LJJJJIZL = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
    public static final byte[] LJJJJJ = {65, 83, 67, 73, 73, 0, 0, 0};
    public static final C21742019wF LJJJJJL;
    public static final C21742019wF[][] LJJJJL;
    public static final C21742019wF[] LJJJJLI;
    public static final HashMap<Integer, C21742019wF>[] LJJJJLL;
    public static final HashMap<String, C21742019wF>[] LJJJJZ;
    public static final Set<String> LJJJJZI;
    public static final HashMap<Integer, Integer> LJJJLIIL;
    public static final Charset LJJJLL;
    public static final byte[] LJJJLZIJ;
    public static final byte[] LJJJZ;
    public static final Pattern LJJL;
    public static final Pattern LJJLI;
    public static final Pattern LJJLIIIIJ;
    public String LIZ;
    public FileDescriptor LIZIZ;
    public int LIZJ;
    public final HashMap<String, C21741119w6>[] LIZLLL;
    public final Set<Integer> LJ;
    public ByteOrder LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public byte[] LJIIJJI;
    public int LJIIL;
    public int LJIILIIL;
    public int LJIILJJIL;
    public int LJIILL;
    public int LJIILLIIL;
    public boolean LJIIZILJ;

    public static int LJIJJ(int i, int i2, int i3, int i4) {
        return ((i & 255) << 24) | ((i2 & 255) << 16) | ((i3 & 255) << 8) | (i4 & 255);
    }

    static {
        C21742019wF[] c21742019wFArr = {new C21742019wF("NewSubfileType", 254, 4), new C21742019wF("SubfileType", 255, 4), new C21742019wF("ImageWidth", 256, 3, 4), new C21742019wF("ImageLength", 257, 3, 4), new C21742019wF("BitsPerSample", 258, 3), new C21742019wF("Compression", 259, 3), new C21742019wF("PhotometricInterpretation", 262, 3), new C21742019wF("ImageDescription", 270, 2), new C21742019wF("Make", 271, 2), new C21742019wF("Model", 272, 2), new C21742019wF("StripOffsets", 273, 3, 4), new C21742019wF("Orientation", 274, 3), new C21742019wF("SamplesPerPixel", 277, 3), new C21742019wF("RowsPerStrip", 278, 3, 4), new C21742019wF("StripByteCounts", 279, 3, 4), new C21742019wF("XResolution", 282, 5), new C21742019wF("YResolution", 283, 5), new C21742019wF("PlanarConfiguration", 284, 3), new C21742019wF("ResolutionUnit", 296, 3), new C21742019wF("TransferFunction", 301, 3), new C21742019wF("Software", 305, 2), new C21742019wF("DateTime", 306, 2), new C21742019wF("Artist", 315, 2), new C21742019wF("WhitePoint", 318, 5), new C21742019wF("PrimaryChromaticities", 319, 5), new C21742019wF("SubIFDPointer", 330, 4), new C21742019wF("JPEGInterchangeFormat", MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID, 4), new C21742019wF("JPEGInterchangeFormatLength", MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE, 4), new C21742019wF("YCbCrCoefficients", 529, 5), new C21742019wF("YCbCrSubSampling", 530, 3), new C21742019wF("YCbCrPositioning", 531, 3), new C21742019wF("ReferenceBlackWhite", 532, 5), new C21742019wF("Copyright", 33432, 2), new C21742019wF("ExifIFDPointer", 34665, 4), new C21742019wF("GPSInfoIFDPointer", 34853, 4), new C21742019wF("SensorTopBorder", 4, 4), new C21742019wF("SensorLeftBorder", 5, 4), new C21742019wF("SensorBottomBorder", 6, 4), new C21742019wF("SensorRightBorder", 7, 4), new C21742019wF("ISO", 23, 3), new C21742019wF("JpgFromRaw", 46, 7), new C21742019wF("Xmp", 700, 1)};
        C21742019wF[] c21742019wFArr2 = {new C21742019wF("ExposureTime", 33434, 5), new C21742019wF("FNumber", 33437, 5), new C21742019wF("ExposureProgram", 34850, 3), new C21742019wF("SpectralSensitivity", 34852, 2), new C21742019wF("PhotographicSensitivity", 34855, 3), new C21742019wF("OECF", 34856, 7), new C21742019wF("SensitivityType", 34864, 3), new C21742019wF("StandardOutputSensitivity", 34865, 4), new C21742019wF("RecommendedExposureIndex", 34866, 4), new C21742019wF("ISOSpeed", 34867, 4), new C21742019wF("ISOSpeedLatitudeyyy", 34868, 4), new C21742019wF("ISOSpeedLatitudezzz", 34869, 4), new C21742019wF("ExifVersion", 36864, 2), new C21742019wF("DateTimeOriginal", 36867, 2), new C21742019wF("DateTimeDigitized", 36868, 2), new C21742019wF("OffsetTime", 36880, 2), new C21742019wF("OffsetTimeOriginal", 36881, 2), new C21742019wF("OffsetTimeDigitized", 36882, 2), new C21742019wF("ComponentsConfiguration", 37121, 7), new C21742019wF("CompressedBitsPerPixel", 37122, 5), new C21742019wF("ShutterSpeedValue", 37377, 10), new C21742019wF("ApertureValue", 37378, 5), new C21742019wF("BrightnessValue", 37379, 10), new C21742019wF("ExposureBiasValue", 37380, 10), new C21742019wF("MaxApertureValue", 37381, 5), new C21742019wF("SubjectDistance", 37382, 5), new C21742019wF("MeteringMode", 37383, 3), new C21742019wF("LightSource", 37384, 3), new C21742019wF("Flash", 37385, 3), new C21742019wF("FocalLength", 37386, 5), new C21742019wF("SubjectArea", 37396, 3), new C21742019wF("MakerNote", 37500, 7), new C21742019wF("UserComment", 37510, 7), new C21742019wF("SubSecTime", 37520, 2), new C21742019wF("SubSecTimeOriginal", 37521, 2), new C21742019wF("SubSecTimeDigitized", 37522, 2), new C21742019wF("FlashpixVersion", 40960, 7), new C21742019wF("ColorSpace", 40961, 3), new C21742019wF("PixelXDimension", 40962, 3, 4), new C21742019wF("PixelYDimension", 40963, 3, 4), new C21742019wF("RelatedSoundFile", 40964, 2), new C21742019wF("InteroperabilityIFDPointer", 40965, 4), new C21742019wF("FlashEnergy", 41483, 5), new C21742019wF("SpatialFrequencyResponse", 41484, 7), new C21742019wF("FocalPlaneXResolution", 41486, 5), new C21742019wF("FocalPlaneYResolution", 41487, 5), new C21742019wF("FocalPlaneResolutionUnit", 41488, 3), new C21742019wF("SubjectLocation", 41492, 3), new C21742019wF("ExposureIndex", 41493, 5), new C21742019wF("SensingMethod", 41495, 3), new C21742019wF("FileSource", 41728, 7), new C21742019wF("SceneType", 41729, 7), new C21742019wF("CFAPattern", 41730, 7), new C21742019wF("CustomRendered", 41985, 3), new C21742019wF("ExposureMode", 41986, 3), new C21742019wF("WhiteBalance", 41987, 3), new C21742019wF("DigitalZoomRatio", 41988, 5), new C21742019wF("FocalLengthIn35mmFilm", 41989, 3), new C21742019wF("SceneCaptureType", 41990, 3), new C21742019wF("GainControl", 41991, 3), new C21742019wF("Contrast", 41992, 3), new C21742019wF("Saturation", 41993, 3), new C21742019wF("Sharpness", 41994, 3), new C21742019wF("DeviceSettingDescription", 41995, 7), new C21742019wF("SubjectDistanceRange", 41996, 3), new C21742019wF("ImageUniqueID", 42016, 2), new C21742019wF(ExifInterface.TAG_CAMARA_OWNER_NAME, 42032, 2), new C21742019wF("BodySerialNumber", 42033, 2), new C21742019wF("LensSpecification", 42034, 5), new C21742019wF("LensMake", 42035, 2), new C21742019wF("LensModel", 42036, 2), new C21742019wF("Gamma", 42240, 5), new C21742019wF("DNGVersion", 50706, 1), new C21742019wF("DefaultCropSize", 50720, 3, 4)};
        C21742019wF[] c21742019wFArr3 = {new C21742019wF("GPSVersionID", 0, 1), new C21742019wF("GPSLatitudeRef", 1, 2), new C21742019wF("GPSLatitude", 2, 5, 10), new C21742019wF("GPSLongitudeRef", 3, 2), new C21742019wF("GPSLongitude", 4, 5, 10), new C21742019wF("GPSAltitudeRef", 5, 1), new C21742019wF("GPSAltitude", 6, 5), new C21742019wF("GPSTimeStamp", 7, 5), new C21742019wF("GPSSatellites", 8, 2), new C21742019wF("GPSStatus", 9, 2), new C21742019wF("GPSMeasureMode", 10, 2), new C21742019wF("GPSDOP", 11, 5), new C21742019wF("GPSSpeedRef", 12, 2), new C21742019wF("GPSSpeed", 13, 5), new C21742019wF("GPSTrackRef", 14, 2), new C21742019wF("GPSTrack", 15, 5), new C21742019wF("GPSImgDirectionRef", 16, 2), new C21742019wF("GPSImgDirection", 17, 5), new C21742019wF("GPSMapDatum", 18, 2), new C21742019wF("GPSDestLatitudeRef", 19, 2), new C21742019wF("GPSDestLatitude", 20, 5), new C21742019wF("GPSDestLongitudeRef", 21, 2), new C21742019wF("GPSDestLongitude", 22, 5), new C21742019wF("GPSDestBearingRef", 23, 2), new C21742019wF("GPSDestBearing", 24, 5), new C21742019wF("GPSDestDistanceRef", 25, 2), new C21742019wF("GPSDestDistance", 26, 5), new C21742019wF("GPSProcessingMethod", 27, 7), new C21742019wF("GPSAreaInformation", 28, 7), new C21742019wF("GPSDateStamp", 29, 2), new C21742019wF("GPSDifferential", 30, 3), new C21742019wF("GPSHPositioningError", 31, 5)};
        C21742019wF[] c21742019wFArr4 = {new C21742019wF("InteroperabilityIndex", 1, 2)};
        C21742019wF[] c21742019wFArr5 = {new C21742019wF("NewSubfileType", 254, 4), new C21742019wF("SubfileType", 255, 4), new C21742019wF("ThumbnailImageWidth", 256, 3, 4), new C21742019wF("ThumbnailImageLength", 257, 3, 4), new C21742019wF("BitsPerSample", 258, 3), new C21742019wF("Compression", 259, 3), new C21742019wF("PhotometricInterpretation", 262, 3), new C21742019wF("ImageDescription", 270, 2), new C21742019wF("Make", 271, 2), new C21742019wF("Model", 272, 2), new C21742019wF("StripOffsets", 273, 3, 4), new C21742019wF("ThumbnailOrientation", 274, 3), new C21742019wF("SamplesPerPixel", 277, 3), new C21742019wF("RowsPerStrip", 278, 3, 4), new C21742019wF("StripByteCounts", 279, 3, 4), new C21742019wF("XResolution", 282, 5), new C21742019wF("YResolution", 283, 5), new C21742019wF("PlanarConfiguration", 284, 3), new C21742019wF("ResolutionUnit", 296, 3), new C21742019wF("TransferFunction", 301, 3), new C21742019wF("Software", 305, 2), new C21742019wF("DateTime", 306, 2), new C21742019wF("Artist", 315, 2), new C21742019wF("WhitePoint", 318, 5), new C21742019wF("PrimaryChromaticities", 319, 5), new C21742019wF("SubIFDPointer", 330, 4), new C21742019wF("JPEGInterchangeFormat", MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID, 4), new C21742019wF("JPEGInterchangeFormatLength", MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE, 4), new C21742019wF("YCbCrCoefficients", 529, 5), new C21742019wF("YCbCrSubSampling", 530, 3), new C21742019wF("YCbCrPositioning", 531, 3), new C21742019wF("ReferenceBlackWhite", 532, 5), new C21742019wF("Copyright", 33432, 2), new C21742019wF("ExifIFDPointer", 34665, 4), new C21742019wF("GPSInfoIFDPointer", 34853, 4), new C21742019wF("DNGVersion", 50706, 1), new C21742019wF("DefaultCropSize", 50720, 3, 4)};
        LJJJJJL = new C21742019wF("StripOffsets", 273, 3);
        LJJJJL = new C21742019wF[][]{c21742019wFArr, c21742019wFArr2, c21742019wFArr3, c21742019wFArr4, c21742019wFArr5, c21742019wFArr, new C21742019wF[]{new C21742019wF("ThumbnailImage", 256, 7), new C21742019wF("CameraSettingsIFDPointer", 8224, 4), new C21742019wF("ImageProcessingIFDPointer", 8256, 4)}, new C21742019wF[]{new C21742019wF("PreviewImageStart", 257, 4), new C21742019wF("PreviewImageLength", 258, 4)}, new C21742019wF[]{new C21742019wF("AspectFrame", 4371, 3)}, new C21742019wF[]{new C21742019wF("ColorSpace", 55, 3)}};
        LJJJJLI = new C21742019wF[]{new C21742019wF("SubIFDPointer", 330, 4), new C21742019wF("ExifIFDPointer", 34665, 4), new C21742019wF("GPSInfoIFDPointer", 34853, 4), new C21742019wF("InteroperabilityIFDPointer", 40965, 4), new C21742019wF("CameraSettingsIFDPointer", 8224, 1), new C21742019wF("ImageProcessingIFDPointer", 8256, 1)};
        LJJJJLL = new HashMap[10];
        LJJJJZ = new HashMap[10];
        LJJJJZI = Collections.unmodifiableSet(new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance")));
        LJJJLIIL = new HashMap<>();
        Charset charsetForName = Charset.forName("US-ASCII");
        LJJJLL = charsetForName;
        LJJJLZIJ = "Exif\u0000\u0000".getBytes(charsetForName);
        LJJJZ = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        int i = 0;
        while (true) {
            C21742019wF[][] c21742019wFArr6 = LJJJJL;
            if (i < c21742019wFArr6.length) {
                LJJJJLL[i] = new HashMap<>();
                LJJJJZ[i] = new HashMap<>();
                for (C21742019wF c21742019wF : c21742019wFArr6[i]) {
                    LJJJJLL[i].put(Integer.valueOf(c21742019wF.LIZ), c21742019wF);
                    LJJJJZ[i].put(c21742019wF.LIZIZ, c21742019wF);
                }
                i++;
            } else {
                HashMap<Integer, Integer> map = LJJJLIIL;
                C21742019wF[] c21742019wFArr7 = LJJJJLI;
                map.put(Integer.valueOf(c21742019wFArr7[0].LIZ), 5);
                map.put(Integer.valueOf(c21742019wFArr7[1].LIZ), 1);
                map.put(Integer.valueOf(c21742019wFArr7[2].LIZ), 2);
                map.put(Integer.valueOf(c21742019wFArr7[3].LIZ), 3);
                map.put(Integer.valueOf(c21742019wFArr7[4].LIZ), 7);
                map.put(Integer.valueOf(c21742019wFArr7[5].LIZ), 8);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(".*[1-9].*");
                LJJL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                LJJLI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                LJJLIIIIJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
        }
    }

    public final byte[] LIZLLL() {
        C21741119w6 c21741119w6LJFF = LJFF("Xmp");
        if (c21741119w6LJFF != null) {
            return c21741119w6LJFF.LIZLLL;
        }
        return null;
    }

    public final double[] LJIIIIZZ() {
        String strLIZJ = LIZJ("GPSLatitude");
        String strLIZJ2 = LIZJ("GPSLatitudeRef");
        String strLIZJ3 = LIZJ("GPSLongitude");
        String strLIZJ4 = LIZJ("GPSLongitudeRef");
        if (strLIZJ != null && strLIZJ2 != null && strLIZJ3 != null && strLIZJ4 != null) {
            try {
                return new double[]{LIZIZ(strLIZJ, strLIZJ2), LIZIZ(strLIZJ3, strLIZJ4)};
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        return null;
    }

    public final void LJJI() {
        int i = 0;
        while (true) {
            HashMap<String, C21741119w6>[] mapArr = this.LIZLLL;
            if (i < mapArr.length) {
                Iterator<Map.Entry<String, C21741119w6>> it = mapArr[i].entrySet().iterator();
                while (it.hasNext()) {
                    it.next().getValue();
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final void LIZ() {
        String strLIZJ = LIZJ("DateTimeOriginal");
        if (strLIZJ != null && LIZJ("DateTime") == null) {
            this.LIZLLL[0].put("DateTime", C21741119w6.LIZ(strLIZJ));
        }
        if (LIZJ("ImageWidth") == null) {
            this.LIZLLL[0].put("ImageWidth", C21741119w6.LIZIZ(0L, this.LJFF));
        }
        if (LIZJ("ImageLength") == null) {
            this.LIZLLL[0].put("ImageLength", C21741119w6.LIZIZ(0L, this.LJFF));
        }
        if (LIZJ("Orientation") == null) {
            this.LIZLLL[0].put("Orientation", C21741119w6.LIZIZ(0L, this.LJFF));
        }
        if (LIZJ("LightSource") == null) {
            this.LIZLLL[1].put("LightSource", C21741119w6.LIZIZ(0L, this.LJFF));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0058 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0063 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final byte[] LJIILL() throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r6.LJI
            r5 = 0
            if (r0 != 0) goto L6
            return r5
        L6:
            byte[] r0 = r6.LJIIJJI
            if (r0 == 0) goto Lb
            return r0
        Lb:
            java.lang.String r0 = r6.LIZ     // Catch: java.lang.Throwable -> L4d java.lang.Exception -> L5c
            if (r0 == 0) goto L18
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L4d java.lang.Exception -> L5c
            java.lang.String r0 = r6.LIZ     // Catch: java.lang.Throwable -> L4d java.lang.Exception -> L5c
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L4d java.lang.Exception -> L5c
            r4 = r5
            goto L2a
        L18:
            java.io.FileDescriptor r0 = r6.LIZIZ     // Catch: java.lang.Throwable -> L4d java.lang.Exception -> L5c
            java.io.FileDescriptor r4 = android.system.Os.dup(r0)     // Catch: java.lang.Throwable -> L4d java.lang.Exception -> L5c
            int r2 = android.system.OsConstants.SEEK_SET     // Catch: java.lang.Exception -> L4b java.lang.Throwable -> L50
            r0 = 0
            android.system.Os.lseek(r4, r0, r2)     // Catch: java.lang.Exception -> L4b java.lang.Throwable -> L50
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: java.lang.Exception -> L4b java.lang.Throwable -> L50
            r3.<init>(r4)     // Catch: java.lang.Exception -> L4b java.lang.Throwable -> L50
        L2a:
            X.19w7 r2 = new X.19w7     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L5e
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L5e
            int r1 = r6.LJIIIZ     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L5e
            int r0 = r6.LJIILIIL     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L5e
            int r1 = r1 + r0
            r2.LIZ(r1)     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L5e
            int r0 = r6.LJIIJ     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L5e
            byte[] r0 = new byte[r0]     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L5e
            r2.readFully(r0)     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L5e
            r6.LJIIJJI = r0     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L5e
            X.C21741419w9.LIZ(r3)
            if (r4 == 0) goto L48
            android.system.Os.close(r4)     // Catch: java.lang.Exception -> L48
        L48:
            return r0
        L49:
            r0 = move-exception
            goto L52
        L4b:
            r3 = r5
            goto L5e
        L4d:
            r0 = move-exception
            r4 = r5
            goto L53
        L50:
            r0 = move-exception
            r3 = r5
        L52:
            r5 = r3
        L53:
            X.C21741419w9.LIZ(r5)
            if (r4 == 0) goto L5b
            android.system.Os.close(r4)     // Catch: java.lang.Exception -> L5b
        L5b:
            throw r0
        L5c:
            r3 = r5
            r4 = r5
        L5e:
            X.C21741419w9.LIZ(r3)
            if (r4 == 0) goto L66
            android.system.Os.close(r4)     // Catch: java.lang.Exception -> L66
        L66:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: java.com.ss.android.ugc.aweme.utils.CompatibleExifInterface.LJIILL():byte[]");
    }

    public final void LJJIL() throws Throwable {
        LJJIJL(0, 5);
        LJJIJL(0, 4);
        LJJIJL(5, 4);
        C21741119w6 c21741119w6 = this.LIZLLL[1].get("PixelXDimension");
        C21741119w6 c21741119w62 = this.LIZLLL[1].get("PixelYDimension");
        if (c21741119w6 != null && c21741119w62 != null) {
            this.LIZLLL[0].put("ImageWidth", c21741119w6);
            this.LIZLLL[0].put("ImageLength", c21741119w62);
        }
        if (this.LIZLLL[4].isEmpty() && LJIJJLI(this.LIZLLL[5])) {
            HashMap<String, C21741119w6>[] mapArr = this.LIZLLL;
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap<>();
        }
        LJIJJLI(this.LIZLLL[4]);
        LJJIIJZLJL(0, "ThumbnailOrientation", "Orientation");
        LJJIIJZLJL(0, "ThumbnailImageLength", "ImageLength");
        LJJIIJZLJL(0, "ThumbnailImageWidth", "ImageWidth");
        LJJIIJZLJL(5, "ThumbnailOrientation", "Orientation");
        LJJIIJZLJL(5, "ThumbnailImageLength", "ImageLength");
        LJJIIJZLJL(5, "ThumbnailImageWidth", "ImageWidth");
        LJJIIJZLJL(4, "Orientation", "ThumbnailOrientation");
        LJJIIJZLJL(4, "ImageLength", "ThumbnailImageLength");
        LJJIIJZLJL(4, "ImageWidth", "ThumbnailImageWidth");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e3 A[Catch: all -> 0x010c, Exception -> 0x010f, TryCatch #20 {Exception -> 0x010f, all -> 0x010c, blocks: (B:65:0x00df, B:67:0x00e3, B:68:0x00f1, B:69:0x00f6), top: B:125:0x00df }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00f6 A[Catch: all -> 0x010c, Exception -> 0x010f, TRY_LEAVE, TryCatch #20 {Exception -> 0x010f, all -> 0x010c, blocks: (B:65:0x00df, B:67:0x00e3, B:68:0x00f1, B:69:0x00f6), top: B:125:0x00df }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0145  */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.io.Closeable, java.io.FileOutputStream, java.io.OutputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIZ() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: java.com.ss.android.ugc.aweme.utils.CompatibleExifInterface.LJJIIZ():void");
    }

    public final double LJ(String str) {
        C21741119w6 c21741119w6LJFF = LJFF(str);
        if (c21741119w6LJFF == null) {
            return Double.NaN;
        }
        try {
            return c21741119w6LJFF.LJI(this.LJFF);
        } catch (NumberFormatException unused) {
            return Double.NaN;
        }
    }

    public final boolean LJIJI(String str) {
        if (LJFF(str) != null) {
            return true;
        }
        return false;
    }

    public final void LJJIIJ(String str) {
        for (int i = 0; i < LJJJJL.length; i++) {
            this.LIZLLL[i].remove(str);
        }
    }

    public static ByteOrder LJJIFFI(C21741219w7 c21741219w7) throws IOException {
        short s = c21741219w7.readShort();
        if (s != 18761) {
            if (s == 19789) {
                return ByteOrder.BIG_ENDIAN;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Invalid byte order: ");
            sb.append(Integer.toHexString(s));
            throw new IOException(StringBuilderCache.release(sb));
        }
        return ByteOrder.LITTLE_ENDIAN;
    }

    public final C21741119w6 LJFF(String str) {
        if (ExifInterface.TAG_ISO_SPEED_RATINGS.equals(str)) {
            str = "PhotographicSensitivity";
        }
        for (int i = 0; i < LJJJJL.length; i++) {
            C21741119w6 c21741119w6 = this.LIZLLL[i].get(str);
            if (c21741119w6 != null) {
                return c21741119w6;
            }
        }
        return null;
    }

    public final boolean LJIJJLI(HashMap<String, C21741119w6> map) throws Throwable {
        C21741119w6 c21741119w6 = map.get("ImageLength");
        C21741119w6 c21741119w62 = map.get("ImageWidth");
        if (c21741119w6 != null && c21741119w62 != null) {
            int iLJII = c21741119w6.LJII(this.LJFF);
            int iLJII2 = c21741119w62.LJII(this.LJFF);
            if (iLJII <= 512 && iLJII2 <= 512) {
                return true;
            }
            return false;
        }
        return false;
    }

    public CompatibleExifInterface(FileDescriptor fileDescriptor) throws Throwable {
        FileInputStream fileInputStream;
        C21742019wF[][] c21742019wFArr = LJJJJL;
        this.LIZLLL = new HashMap[c21742019wFArr.length];
        this.LJ = new HashSet(c21742019wFArr.length);
        this.LJFF = ByteOrder.BIG_ENDIAN;
        if (fileDescriptor != null) {
            FileInputStream fileInputStream2 = null;
            this.LIZ = null;
            boolean z = true;
            try {
                Os.lseek(fileDescriptor, 0L, OsConstants.SEEK_CUR);
                this.LIZIZ = fileDescriptor;
                try {
                    fileDescriptor = Os.dup(fileDescriptor);
                } catch (Exception e) {
                    throw new IOException("Failed to duplicate file descriptor", e);
                }
            } catch (Exception unused) {
                this.LIZIZ = null;
                z = false;
            }
            try {
                fileInputStream = new FileInputStream(fileDescriptor);
            } catch (Throwable th) {
                th = th;
            }
            try {
                LJIL(fileInputStream);
                C21741419w9.LIZ(fileInputStream);
                if (z) {
                    try {
                        Os.close(fileDescriptor);
                        return;
                    } catch (Exception unused2) {
                        return;
                    }
                }
                return;
            } catch (Throwable th2) {
                th = th2;
                fileInputStream2 = fileInputStream;
                C21741419w9.LIZ(fileInputStream2);
                if (z) {
                    try {
                        Os.close(fileDescriptor);
                    } catch (Exception unused3) {
                    }
                }
                throw th;
            }
        }
        throw new NullPointerException("fileDescriptor cannot be null");
    }

    public final String LIZJ(String str) {
        C21741719wC[] c21741719wCArr;
        C21741119w6 c21741119w6LJFF = LJFF(str);
        if (c21741119w6LJFF == null) {
            return null;
        }
        if (str.equals("GPSTimeStamp")) {
            int i = c21741119w6LJFF.LIZ;
            if ((i != 5 && i != 10) || (c21741719wCArr = (C21741719wC[]) c21741119w6LJFF.LJIIIZ(this.LJFF)) == null || c21741719wCArr.length != 3) {
                return null;
            }
            C21741719wC c21741719wC = c21741719wCArr[0];
            C21741719wC c21741719wC2 = c21741719wCArr[1];
            C21741719wC c21741719wC3 = c21741719wCArr[2];
            return String.format("%02d:%02d:%02d", Integer.valueOf((int) (c21741719wC.LIZ / c21741719wC.LIZIZ)), Integer.valueOf((int) (c21741719wC2.LIZ / c21741719wC2.LIZIZ)), Integer.valueOf((int) (c21741719wC3.LIZ / c21741719wC3.LIZIZ)));
        }
        if (LJJJJZI.contains(str)) {
            try {
                return Double.toString(c21741119w6LJFF.LJI(this.LJFF));
            } catch (NumberFormatException unused) {
                return null;
            }
        }
        return c21741119w6LJFF.LJIIIIZZ(this.LJFF);
    }

    public final void LJIILIIL(C21741519wA c21741519wA) throws Throwable {
        C21741119w6 c21741119w6;
        LJJ(c21741519wA);
        LJJIII(c21741519wA, 0);
        LJJIJLIJ(c21741519wA, 0);
        LJJIJLIJ(c21741519wA, 5);
        LJJIJLIJ(c21741519wA, 4);
        LJJIL();
        if (this.LIZJ == 8 && (c21741119w6 = this.LIZLLL[1].get("MakerNote")) != null) {
            C21741519wA c21741519wA2 = new C21741519wA(c21741119w6.LIZLLL);
            c21741519wA2.c = this.LJFF;
            c21741519wA2.LIZ(6);
            LJJIII(c21741519wA2, 9);
            C21741119w6 c21741119w62 = this.LIZLLL[9].get("ColorSpace");
            if (c21741119w62 != null) {
                this.LIZLLL[1].put("ColorSpace", c21741119w62);
            }
        }
    }

    public final void LJIILJJIL(C21741519wA c21741519wA) throws Throwable {
        LJIILIIL(c21741519wA);
        C21741119w6 c21741119w6 = this.LIZLLL[0].get("JpgFromRaw");
        if (c21741119w6 != null) {
            LJII(new C21741219w7(c21741119w6.LIZLLL), (int) c21741119w6.LIZJ, 5);
        }
        C21741119w6 c21741119w62 = this.LIZLLL[0].get("ISO");
        C21741119w6 c21741119w63 = this.LIZLLL[1].get("PhotographicSensitivity");
        if (c21741119w62 != null && c21741119w63 == null) {
            this.LIZLLL[1].put("PhotographicSensitivity", c21741119w62);
        }
    }

    public final void LJIILLIIL(C21741219w7 c21741219w7) throws Throwable {
        c21741219w7.c = ByteOrder.LITTLE_ENDIAN;
        c21741219w7.LIZ(LJJIJIL.length);
        int i = c21741219w7.readInt() + 8;
        byte[] bArr = LJJIJL;
        c21741219w7.LIZ(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                c21741219w7.readFully(bArr2);
                int i2 = c21741219w7.readInt();
                int i3 = length + 4 + 4;
                if (Arrays.equals(LJJIJLIJ, bArr2)) {
                    byte[] bArrCopyOfRange = new byte[i2];
                    c21741219w7.readFully(bArrCopyOfRange);
                    byte[] bArr3 = LJJJLZIJ;
                    if (C21741419w9.LJ(bArrCopyOfRange, bArr3)) {
                        bArrCopyOfRange = Arrays.copyOfRange(bArrCopyOfRange, bArr3.length, i2 - bArr3.length);
                    }
                    this.LJIILIIL = i3;
                    LJJII(bArrCopyOfRange, 0);
                    LJJIJIL(new C21741219w7(bArrCopyOfRange));
                    return;
                }
                if (i2 % 2 == 1) {
                    i2++;
                }
                length = i3 + i2;
                if (length != i) {
                    if (length <= i) {
                        c21741219w7.LIZ(i2);
                    } else {
                        throw new IOException("Encountered WebP file with invalid chunk size");
                    }
                } else {
                    return;
                }
            } catch (EOFException e) {
                throw new IOException("Encountered corrupt WebP file.", e);
            }
        }
    }

    public final void LJJ(C21741219w7 c21741219w7) throws IOException {
        ByteOrder byteOrderLJJIFFI = LJJIFFI(c21741219w7);
        this.LJFF = byteOrderLJJIFFI;
        c21741219w7.c = byteOrderLJJIFFI;
        int unsignedShort = c21741219w7.readUnsignedShort();
        int i = this.LIZJ;
        if (i != 7 && i != 10 && unsignedShort != 42) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Invalid start code: ");
            sb.append(Integer.toHexString(unsignedShort));
            throw new IOException(StringBuilderCache.release(sb));
        }
        int i2 = c21741219w7.readInt();
        if (i2 >= 8) {
            int i3 = i2 - 8;
            if (i3 > 0) {
                c21741219w7.LIZ(i3);
                return;
            }
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Invalid first Ifd offset: ");
        sb2.append(i2);
        throw new IOException(StringBuilderCache.release(sb2));
    }

    public CompatibleExifInterface(String str) throws Throwable {
        FileInputStream fileInputStream;
        C21742019wF[][] c21742019wFArr = LJJJJL;
        this.LIZLLL = new HashMap[c21742019wFArr.length];
        this.LJ = new HashSet(c21742019wFArr.length);
        this.LJFF = ByteOrder.BIG_ENDIAN;
        if (str != null) {
            this.LIZ = str;
            FileInputStream fileInputStream2 = null;
            try {
                fileInputStream = new FileInputStream(str);
            } catch (Throwable th) {
                th = th;
            }
            try {
                try {
                    Os.lseek(fileInputStream.getFD(), 0L, OsConstants.SEEK_CUR);
                    this.LIZIZ = fileInputStream.getFD();
                } catch (Exception unused) {
                    this.LIZIZ = null;
                }
                LJIL(fileInputStream);
                C21741419w9.LIZ(fileInputStream);
                return;
            } catch (Throwable th2) {
                th = th2;
                fileInputStream2 = fileInputStream;
                C21741419w9.LIZ(fileInputStream2);
                throw th;
            }
        }
        throw new NullPointerException("filename cannot be null");
    }

    public final void LJIIJ(C21741519wA c21741519wA) throws Throwable {
        int[] iArr;
        int i;
        int i2;
        int i3;
        int i4;
        LJIILIIL(c21741519wA);
        C21741119w6 c21741119w6 = this.LIZLLL[1].get("MakerNote");
        if (c21741119w6 != null) {
            C21741519wA c21741519wA2 = new C21741519wA(c21741119w6.LIZLLL);
            c21741519wA2.c = this.LJFF;
            byte[] bArr = LJJIIJZLJL;
            byte[] bArr2 = new byte[bArr.length];
            c21741519wA2.readFully(bArr2);
            c21741519wA2.LIZIZ(0L);
            byte[] bArr3 = LJJIIZ;
            byte[] bArr4 = new byte[bArr3.length];
            c21741519wA2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                c21741519wA2.LIZIZ(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                c21741519wA2.LIZIZ(12L);
            }
            LJJIII(c21741519wA2, 6);
            C21741119w6 c21741119w62 = this.LIZLLL[7].get("PreviewImageStart");
            C21741119w6 c21741119w63 = this.LIZLLL[7].get("PreviewImageLength");
            if (c21741119w62 != null && c21741119w63 != null) {
                this.LIZLLL[5].put("JPEGInterchangeFormat", c21741119w62);
                this.LIZLLL[5].put("JPEGInterchangeFormatLength", c21741119w63);
            }
            C21741119w6 c21741119w64 = this.LIZLLL[8].get("AspectFrame");
            if (c21741119w64 != null && (iArr = (int[]) c21741119w64.LJIIIZ(this.LJFF)) != null && iArr.length == 4 && (i = iArr[2]) > (i2 = iArr[0]) && (i3 = iArr[3]) > (i4 = iArr[1])) {
                int i5 = (i - i2) + 1;
                int i6 = (i3 - i4) + 1;
                if (i5 < i6) {
                    int i7 = i5 + i6;
                    i6 = i7 - i6;
                    i5 = i7 - i6;
                }
                C21741119w6 c21741119w6LJ = C21741119w6.LJ(i5, this.LJFF);
                C21741119w6 c21741119w6LJ2 = C21741119w6.LJ(i6, this.LJFF);
                this.LIZLLL[0].put("ImageWidth", c21741119w6LJ);
                this.LIZLLL[0].put("ImageLength", c21741119w6LJ2);
            }
        }
    }

    public final void LJIIJJI(C21741219w7 c21741219w7) throws Throwable {
        c21741219w7.c = ByteOrder.BIG_ENDIAN;
        int i = c21741219w7.b;
        c21741219w7.LIZ(LJJIIZI.length);
        while (true) {
            try {
                int i2 = c21741219w7.readInt();
                int i3 = c21741219w7.readInt();
                int i4 = c21741219w7.b - i;
                if (i4 == 16 && i3 != LJJIJIIJI) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appear as the first chunk");
                }
                if (i3 != LJJIJIIJIL) {
                    if (i3 == LJJIJ) {
                        this.LJIILIIL = i4;
                        byte[] bArr = new byte[i2];
                        c21741219w7.readFully(bArr);
                        int i5 = c21741219w7.readInt();
                        CRC32 crc32 = new CRC32();
                        crc32.update(i3 >>> 24);
                        crc32.update(i3 >>> 16);
                        crc32.update(i3 >>> 8);
                        crc32.update(i3);
                        crc32.update(bArr);
                        if (((int) crc32.getValue()) == i5) {
                            LJJII(bArr, 0);
                            LJJIL();
                            LJJIJIL(new C21741219w7(bArr));
                            return;
                        } else {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: ");
                            sb.append(i5);
                            sb.append(", calculated CRC value: ");
                            sb.append(crc32.getValue());
                            throw new IOException(StringBuilderCache.release(sb));
                        }
                    }
                    c21741219w7.LIZ(i2 + 4);
                } else {
                    return;
                }
            } catch (EOFException e) {
                throw new IOException("Encountered corrupt PNG file.", e);
            }
        }
    }

    public final void LJIIL(C21741219w7 c21741219w7) throws Throwable {
        c21741219w7.LIZ(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        c21741219w7.readFully(bArr);
        c21741219w7.readFully(bArr2);
        c21741219w7.readFully(bArr3);
        int i = ByteBuffer.wrap(bArr).getInt();
        int i2 = ByteBuffer.wrap(bArr2).getInt();
        int i3 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i2];
        c21741219w7.LIZ(i - c21741219w7.b);
        c21741219w7.readFully(bArr4);
        LJII(new C21741219w7(bArr4), i, 5);
        c21741219w7.LIZ(i3 - c21741219w7.b);
        c21741219w7.c = ByteOrder.BIG_ENDIAN;
        int i4 = c21741219w7.readInt();
        for (int i5 = 0; i5 < i4; i5++) {
            int unsignedShort = c21741219w7.readUnsignedShort();
            int unsignedShort2 = c21741219w7.readUnsignedShort();
            if (unsignedShort == LJJJJJL.LIZ) {
                short s = c21741219w7.readShort();
                short s2 = c21741219w7.readShort();
                C21741119w6 c21741119w6LJ = C21741119w6.LJ(s, this.LJFF);
                C21741119w6 c21741119w6LJ2 = C21741119w6.LJ(s2, this.LJFF);
                this.LIZLLL[0].put("ImageLength", c21741119w6LJ);
                this.LIZLLL[0].put("ImageWidth", c21741119w6LJ2);
                return;
            }
            c21741219w7.LIZ(unsignedShort2);
        }
    }

    public final void LJIL(InputStream inputStream) {
        for (int i = 0; i < LJJJJL.length; i++) {
            try {
                this.LIZLLL[i] = new HashMap<>();
            } catch (IOException | UnsupportedOperationException unused) {
                LIZ();
                if (!LJIJ) {
                    return;
                }
            } catch (Throwable th) {
                LIZ();
                if (LJIJ) {
                    LJJI();
                }
                throw th;
            }
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
        int iLJIIIZ = LJIIIZ(bufferedInputStream);
        this.LIZJ = iLJIIIZ;
        if (iLJIIIZ != 4 && iLJIIIZ != 9 && iLJIIIZ != 13 && iLJIIIZ != 14) {
            C21741519wA c21741519wA = new C21741519wA(bufferedInputStream);
            int i2 = this.LIZJ;
            if (i2 != 12 && i2 != 15) {
                if (i2 != 7) {
                    if (i2 == 10) {
                        LJIILJJIL(c21741519wA);
                    } else {
                        LJIILIIL(c21741519wA);
                    }
                } else {
                    LJIIJ(c21741519wA);
                }
            } else {
                LJI(c21741519wA, i2);
            }
            c21741519wA.LIZIZ(this.LJIILIIL);
            LJJIJIL(c21741519wA);
        } else {
            C21741219w7 c21741219w7 = new C21741219w7(bufferedInputStream);
            int i3 = this.LIZJ;
            if (i3 == 4) {
                LJII(c21741219w7, 0, 0);
            } else if (i3 == 13) {
                LJIIJJI(c21741219w7);
            } else if (i3 == 9) {
                LJIIL(c21741219w7);
            } else if (i3 == 14) {
                LJIILLIIL(c21741219w7);
            }
        }
        LIZ();
        if (!LJIJ) {
            return;
        }
        LJJI();
    }

    public final void LJJIJIL(C21741219w7 c21741219w7) throws Throwable {
        C21741119w6 c21741119w6;
        HashMap<String, C21741119w6> map = this.LIZLLL[4];
        C21741119w6 c21741119w62 = map.get("Compression");
        if (c21741119w62 != null) {
            int iLJII = c21741119w62.LJII(this.LJFF);
            this.LJIIL = iLJII;
            if (iLJII != 1) {
                if (iLJII != 6) {
                    if (iLJII != 7) {
                        return;
                    }
                } else {
                    LJIJ(c21741219w7, map);
                    return;
                }
            }
            C21741119w6 c21741119w63 = map.get("BitsPerSample");
            if (c21741119w63 == null) {
                return;
            }
            int[] iArr = (int[]) c21741119w63.LJIIIZ(this.LJFF);
            int[] iArr2 = LJIJJLI;
            if (!Arrays.equals(iArr2, iArr)) {
                if (this.LIZJ != 3 || (c21741119w6 = map.get("PhotometricInterpretation")) == null) {
                    return;
                }
                int iLJII2 = c21741119w6.LJII(this.LJFF);
                if (iLJII2 == 1) {
                    if (!Arrays.equals(iArr, LJIL)) {
                        return;
                    }
                } else if (iLJII2 != 6 || !Arrays.equals(iArr, iArr2)) {
                    return;
                }
            }
            C21741119w6 c21741119w64 = map.get("StripOffsets");
            C21741119w6 c21741119w65 = map.get("StripByteCounts");
            if (c21741119w64 == null || c21741119w65 == null) {
                return;
            }
            long[] jArrLIZIZ = C21741419w9.LIZIZ(c21741119w64.LJIIIZ(this.LJFF));
            long[] jArrLIZIZ2 = C21741419w9.LIZIZ(c21741119w65.LJIIIZ(this.LJFF));
            if (jArrLIZIZ == null || jArrLIZIZ.length == 0 || jArrLIZIZ2 == null || jArrLIZIZ2.length == 0 || jArrLIZIZ.length != jArrLIZIZ2.length) {
                return;
            }
            long j = 0;
            for (long j2 : jArrLIZIZ2) {
                j += j2;
            }
            int i = (int) j;
            byte[] bArr = new byte[i];
            this.LJIIIIZZ = true;
            this.LJII = true;
            this.LJI = true;
            int i2 = 0;
            int i3 = 0;
            for (int i4 = 0; i4 < jArrLIZIZ.length; i4++) {
                int i5 = (int) jArrLIZIZ[i4];
                int i6 = (int) jArrLIZIZ2[i4];
                if (i4 < jArrLIZIZ.length - 1 && i5 + i6 != jArrLIZIZ[i4 + 1]) {
                    this.LJIIIIZZ = false;
                }
                int i7 = i5 - i2;
                if (i7 < 0) {
                    return;
                }
                try {
                    c21741219w7.LIZ(i7);
                    int i8 = i2 + i7;
                    byte[] bArr2 = new byte[i6];
                    c21741219w7.readFully(bArr2);
                    i2 = i8 + i6;
                    System.arraycopy(bArr2, 0, bArr, i3, i6);
                    i3 += i6;
                } catch (EOFException unused) {
                    return;
                }
            }
            this.LJIIJJI = bArr;
            if (!this.LJIIIIZZ) {
                return;
            }
            this.LJIIIZ = (int) jArrLIZIZ[0];
            this.LJIIJ = i;
            return;
        }
        this.LJIIL = 6;
        LJIJ(c21741219w7, map);
    }

    public static Pair<Integer, Integer> LJIIZILJ(String str) throws NumberFormatException {
        int iIntValue;
        int iIntValue2;
        if (str.contains(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
            String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP, -1);
            Pair<Integer, Integer> pairLJIIZILJ = LJIIZILJ(strArrSplit[0]);
            if (((Integer) pairLJIIZILJ.first).intValue() == 2) {
                return pairLJIIZILJ;
            }
            for (int i = 1; i < strArrSplit.length; i++) {
                Pair<Integer, Integer> pairLJIIZILJ2 = LJIIZILJ(strArrSplit[i]);
                if (!((Integer) pairLJIIZILJ2.first).equals(pairLJIIZILJ.first) && !((Integer) pairLJIIZILJ2.second).equals(pairLJIIZILJ.first)) {
                    iIntValue = -1;
                } else {
                    iIntValue = ((Integer) pairLJIIZILJ.first).intValue();
                }
                if (((Integer) pairLJIIZILJ.second).intValue() != -1 && (((Integer) pairLJIIZILJ2.first).equals(pairLJIIZILJ.second) || ((Integer) pairLJIIZILJ2.second).equals(pairLJIIZILJ.second))) {
                    iIntValue2 = ((Integer) pairLJIIZILJ.second).intValue();
                } else {
                    iIntValue2 = -1;
                }
                if (iIntValue == -1 && iIntValue2 == -1) {
                    return new Pair<>(2, -1);
                }
                if (iIntValue == -1) {
                    pairLJIIZILJ = new Pair<>(Integer.valueOf(iIntValue2), -1);
                } else if (iIntValue2 == -1) {
                    pairLJIIZILJ = new Pair<>(Integer.valueOf(iIntValue), -1);
                }
            }
            return pairLJIIZILJ;
        }
        if (str.contains("/")) {
            String[] strArrSplit2 = str.split("/", -1);
            if (strArrSplit2.length == 2) {
                try {
                    long j = (long) Double.parseDouble(strArrSplit2[0]);
                    long j2 = (long) Double.parseDouble(strArrSplit2[1]);
                    if (j >= 0 && j2 >= 0) {
                        if (j <= 2147483647L && j2 <= 2147483647L) {
                            return new Pair<>(10, 5);
                        }
                        return new Pair<>(5, -1);
                    }
                    return new Pair<>(10, -1);
                } catch (NumberFormatException unused) {
                }
            }
            return new Pair<>(2, -1);
        }
        try {
            try {
                Long lValueOf = Long.valueOf(Long.parseLong(str));
                if (lValueOf.longValue() >= 0 && lValueOf.longValue() <= EnvExperiment.INTERVAL_MASK) {
                    return new Pair<>(3, 4);
                }
                if (lValueOf.longValue() < 0) {
                    return new Pair<>(9, -1);
                }
                return new Pair<>(4, -1);
            } catch (NumberFormatException unused2) {
                return new Pair<>(2, -1);
            }
        } catch (NumberFormatException unused3) {
            Double.parseDouble(str);
            return new Pair<>(12, -1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0166 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v15, types: [java.com.ss.android.ugc.aweme.utils.CompatibleExifInterface] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.com.ss.android.ugc.aweme.utils.CompatibleExifInterface] */
    /* JADX WARN: Type inference failed for: r5v1, types: [X.19w7, java.io.InputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJIIIZ(java.io.BufferedInputStream r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: java.com.ss.android.ugc.aweme.utils.CompatibleExifInterface.LJIIIZ(java.io.BufferedInputStream):int");
    }

    public final void LJJIZ(C21741319w8 c21741319w8) throws IOException {
        short s;
        C21742019wF[][] c21742019wFArr = LJJJJL;
        int[] iArr = new int[c21742019wFArr.length];
        int[] iArr2 = new int[c21742019wFArr.length];
        for (C21742019wF c21742019wF : LJJJJLI) {
            LJJIIJ(c21742019wF.LIZIZ);
        }
        if (this.LJI) {
            if (this.LJII) {
                LJJIIJ("StripOffsets");
                LJJIIJ("StripByteCounts");
            } else {
                LJJIIJ("JPEGInterchangeFormat");
                LJJIIJ("JPEGInterchangeFormatLength");
            }
        }
        for (int i = 0; i < LJJJJL.length; i++) {
            Iterator<Map.Entry<String, C21741119w6>> it = this.LIZLLL[i].entrySet().iterator();
            while (it.hasNext()) {
                if (it.next().getValue() == null) {
                    it.remove();
                }
            }
        }
        if (!this.LIZLLL[1].isEmpty()) {
            this.LIZLLL[0].put(LJJJJLI[1].LIZIZ, C21741119w6.LIZIZ(0L, this.LJFF));
        }
        if (!this.LIZLLL[2].isEmpty()) {
            this.LIZLLL[0].put(LJJJJLI[2].LIZIZ, C21741119w6.LIZIZ(0L, this.LJFF));
        }
        if (!this.LIZLLL[3].isEmpty()) {
            this.LIZLLL[1].put(LJJJJLI[3].LIZIZ, C21741119w6.LIZIZ(0L, this.LJFF));
        }
        if (this.LJI) {
            if (this.LJII) {
                this.LIZLLL[4].put("StripOffsets", C21741119w6.LJ(0, this.LJFF));
                this.LIZLLL[4].put("StripByteCounts", C21741119w6.LJ(this.LJIIJ, this.LJFF));
            } else {
                this.LIZLLL[4].put("JPEGInterchangeFormat", C21741119w6.LIZIZ(0L, this.LJFF));
                this.LIZLLL[4].put("JPEGInterchangeFormatLength", C21741119w6.LIZIZ(this.LJIIJ, this.LJFF));
            }
        }
        for (int i2 = 0; i2 < LJJJJL.length; i2++) {
            Iterator<Map.Entry<String, C21741119w6>> it2 = this.LIZLLL[i2].entrySet().iterator();
            int i3 = 0;
            while (it2.hasNext()) {
                C21741119w6 value = it2.next().getValue();
                value.getClass();
                int i4 = LJJJJIZL[value.LIZ] * value.LIZIZ;
                if (i4 > 4) {
                    i3 += i4;
                }
            }
            iArr2[i2] = iArr2[i2] + i3;
        }
        int size = 8;
        for (int i5 = 0; i5 < LJJJJL.length; i5++) {
            if (!this.LIZLLL[i5].isEmpty()) {
                iArr[i5] = size;
                size += (this.LIZLLL[i5].size() * 12) + 2 + 4 + iArr2[i5];
            }
        }
        if (this.LJI) {
            if (this.LJII) {
                this.LIZLLL[4].put("StripOffsets", C21741119w6.LJ(size, this.LJFF));
            } else {
                this.LIZLLL[4].put("JPEGInterchangeFormat", C21741119w6.LIZIZ(size, this.LJFF));
            }
            this.LJIIIZ = size;
            size += this.LJIIJ;
        }
        if (this.LIZJ == 4) {
            size += 8;
        }
        if (LJIJ) {
            for (int i6 = 0; i6 < LJJJJL.length; i6++) {
            }
        }
        if (!this.LIZLLL[1].isEmpty()) {
            this.LIZLLL[0].put(LJJJJLI[1].LIZIZ, C21741119w6.LIZIZ(iArr[1], this.LJFF));
        }
        if (!this.LIZLLL[2].isEmpty()) {
            this.LIZLLL[0].put(LJJJJLI[2].LIZIZ, C21741119w6.LIZIZ(iArr[2], this.LJFF));
        }
        if (!this.LIZLLL[3].isEmpty()) {
            this.LIZLLL[1].put(LJJJJLI[3].LIZIZ, C21741119w6.LIZIZ(iArr[3], this.LJFF));
        }
        int i7 = this.LIZJ;
        if (i7 != 4) {
            if (i7 != 13) {
                if (i7 == 14) {
                    c21741319w8.write(LJJIJLIJ);
                    c21741319w8.LIZIZ(size);
                }
            } else {
                c21741319w8.LIZIZ(size);
                c21741319w8.LIZIZ(LJJIJ);
            }
        } else if (size <= 65535) {
            c21741319w8.LJ(size);
            c21741319w8.write(LJJJLZIJ);
        } else {
            throw new IllegalStateException("Size of exif data (" + size + " bytes) exceeds the max size of a JPEG APP1 segment (65536 bytes)");
        }
        if (this.LJFF == ByteOrder.BIG_ENDIAN) {
            s = 19789;
        } else {
            s = 18761;
        }
        c21741319w8.LIZJ(s);
        c21741319w8.b = this.LJFF;
        c21741319w8.LJ(42);
        c21741319w8.LIZLLL(8L);
        for (int i8 = 0; i8 < LJJJJL.length; i8++) {
            if (!this.LIZLLL[i8].isEmpty()) {
                c21741319w8.LJ(this.LIZLLL[i8].size());
                int size2 = iArr[i8] + 2 + (this.LIZLLL[i8].size() * 12) + 4;
                for (Map.Entry<String, C21741119w6> entry : this.LIZLLL[i8].entrySet()) {
                    int i9 = LJJJJZ[i8].get(entry.getKey()).LIZ;
                    C21741119w6 value2 = entry.getValue();
                    value2.getClass();
                    int i10 = LJJJJIZL[value2.LIZ] * value2.LIZIZ;
                    c21741319w8.LJ(i9);
                    c21741319w8.LJ(value2.LIZ);
                    c21741319w8.LIZIZ(value2.LIZIZ);
                    if (i10 > 4) {
                        c21741319w8.LIZLLL(size2);
                        size2 += i10;
                    } else {
                        c21741319w8.write(value2.LIZLLL);
                        if (i10 < 4) {
                            do {
                                c21741319w8.LIZ(0);
                                i10++;
                            } while (i10 < 4);
                        }
                    }
                }
                if (i8 == 0 && !this.LIZLLL[4].isEmpty()) {
                    c21741319w8.LIZLLL(iArr[4]);
                } else {
                    c21741319w8.LIZLLL(0L);
                }
                Iterator<Map.Entry<String, C21741119w6>> it3 = this.LIZLLL[i8].entrySet().iterator();
                while (it3.hasNext()) {
                    byte[] bArr = it3.next().getValue().LIZLLL;
                    if (bArr.length > 4) {
                        c21741319w8.write(bArr, 0, bArr.length);
                    }
                }
            }
        }
        if (this.LJI) {
            c21741319w8.write(LJIILL());
        }
        if (this.LIZJ == 14 && size % 2 == 1) {
            c21741319w8.LIZ(0);
        }
        c21741319w8.b = ByteOrder.BIG_ENDIAN;
    }

    public final void LJJII(byte[] bArr, int i) throws IOException {
        C21741519wA c21741519wA = new C21741519wA(bArr);
        LJJ(c21741519wA);
        LJJIII(c21741519wA, i);
    }

    public final void LJIJ(C21741219w7 c21741219w7, HashMap<String, C21741119w6> map) throws Throwable {
        C21741119w6 c21741119w6 = map.get("JPEGInterchangeFormat");
        C21741119w6 c21741119w62 = map.get("JPEGInterchangeFormatLength");
        if (c21741119w6 != null && c21741119w62 != null) {
            int iLJII = c21741119w6.LJII(this.LJFF);
            int iLJII2 = c21741119w62.LJII(this.LJFF);
            if (this.LIZJ == 7) {
                iLJII += this.LJIILJJIL;
            }
            if (iLJII > 0 && iLJII2 > 0) {
                this.LJI = true;
                if (this.LIZ == null && this.LIZIZ == null) {
                    byte[] bArr = new byte[iLJII2];
                    c21741219w7.LIZ(iLJII);
                    c21741219w7.readFully(bArr);
                    this.LJIIJJI = bArr;
                }
                this.LJIIIZ = iLJII;
                this.LJIIJ = iLJII2;
            }
        }
    }

    public final void LJJIJ(InputStream inputStream, OutputStream outputStream) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        C21741219w7 c21741219w7 = new C21741219w7(inputStream);
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        C21741319w8 c21741319w8 = new C21741319w8(outputStream, byteOrder);
        byte[] bArr = LJJIIZI;
        C21741419w9.LIZJ(c21741219w7, c21741319w8, bArr.length);
        int i = this.LJIILIIL;
        if (i == 0) {
            int i2 = c21741219w7.readInt();
            c21741319w8.LIZIZ(i2);
            C21741419w9.LIZJ(c21741219w7, c21741319w8, i2 + 4 + 4);
        } else {
            C21741419w9.LIZJ(c21741219w7, c21741319w8, ((i - bArr.length) - 4) - 4);
            c21741219w7.LIZ(c21741219w7.readInt() + 4 + 4);
        }
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
        } catch (Throwable th) {
            th = th;
            byteArrayOutputStream = null;
        }
        try {
            C21741319w8 c21741319w82 = new C21741319w8(byteArrayOutputStream, byteOrder);
            LJJIZ(c21741319w82);
            byte[] byteArray = ((ByteArrayOutputStream) c21741319w82.a).toByteArray();
            c21741319w8.write(byteArray);
            CRC32 crc32 = new CRC32();
            crc32.update(byteArray, 4, byteArray.length - 4);
            c21741319w8.LIZIZ((int) crc32.getValue());
            C21741419w9.LIZ(byteArrayOutputStream);
            C21741419w9.LIZLLL(c21741219w7, c21741319w8);
        } catch (Throwable th2) {
            th = th2;
            C21741419w9.LIZ(byteArrayOutputStream);
            throw th;
        }
    }

    public final void LJJIJL(int i, int i2) throws Throwable {
        if (!this.LIZLLL[i].isEmpty() && !this.LIZLLL[i2].isEmpty()) {
            C21741119w6 c21741119w6 = this.LIZLLL[i].get("ImageLength");
            C21741119w6 c21741119w62 = this.LIZLLL[i].get("ImageWidth");
            C21741119w6 c21741119w63 = this.LIZLLL[i2].get("ImageLength");
            C21741119w6 c21741119w64 = this.LIZLLL[i2].get("ImageWidth");
            if (c21741119w6 != null && c21741119w62 != null && c21741119w63 != null && c21741119w64 != null) {
                int iLJII = c21741119w6.LJII(this.LJFF);
                int iLJII2 = c21741119w62.LJII(this.LJFF);
                int iLJII3 = c21741119w63.LJII(this.LJFF);
                int iLJII4 = c21741119w64.LJII(this.LJFF);
                if (iLJII < iLJII3 && iLJII2 < iLJII4) {
                    HashMap<String, C21741119w6>[] mapArr = this.LIZLLL;
                    HashMap<String, C21741119w6> map = mapArr[i];
                    mapArr[i] = mapArr[i2];
                    mapArr[i2] = map;
                }
            }
        }
    }

    public static double LIZIZ(String str, String str2) {
        try {
            String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP, -1);
            String[] strArrSplit2 = strArrSplit[0].split("/", -1);
            double d = Double.parseDouble(strArrSplit2[0].trim()) / Double.parseDouble(strArrSplit2[1].trim());
            String[] strArrSplit3 = strArrSplit[1].split("/", -1);
            double d2 = Double.parseDouble(strArrSplit3[0].trim()) / Double.parseDouble(strArrSplit3[1].trim());
            String[] strArrSplit4 = strArrSplit[2].split("/", -1);
            double d3 = d + (d2 / 60.0d) + ((Double.parseDouble(strArrSplit4[0].trim()) / Double.parseDouble(strArrSplit4[1].trim())) / 3600.0d);
            if (!str2.equals("S") && !str2.equals("W")) {
                if (!str2.equals("N") && !str2.equals("E")) {
                    throw new IllegalArgumentException();
                }
                return d3;
            }
            return -d3;
        } catch (ArrayIndexOutOfBoundsException | NumberFormatException e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final void LJI(final C21741519wA c21741519wA, int i) throws IOException {
        String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata;
        String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2;
        String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata3;
        int i2;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 28) {
            if (i == 15 && i3 < 31) {
                throw new UnsupportedOperationException("Reading EXIF from AVIF files is supported from SDK 31 and above");
            }
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
                try {
                    mediaMetadataRetriever.setDataSource(new MediaDataSource() { // from class: X.19wD
                        public long a;

                        @Override // java.io.Closeable, java.lang.AutoCloseable
                        public final void close() {
                        }

                        @Override // android.media.MediaDataSource
                        public final long getSize() {
                            return -1L;
                        }

                        @Override // android.media.MediaDataSource
                        public final int readAt(long j, byte[] bArr, int i4, int i5) {
                            if (i5 == 0) {
                                return 0;
                            }
                            if (j < 0) {
                                return -1;
                            }
                            try {
                                long j2 = this.a;
                                if (j2 != j) {
                                    if (j2 >= 0 && j >= j2 + c21741519wA.available()) {
                                        return -1;
                                    }
                                    c21741519wA.LIZIZ(j);
                                    this.a = j;
                                }
                                if (i5 > c21741519wA.available()) {
                                    i5 = c21741519wA.available();
                                }
                                int i6 = c21741519wA.read(bArr, i4, i5);
                                if (i6 >= 0) {
                                    this.a += i6;
                                    return i6;
                                }
                            } catch (IOException unused) {
                            }
                            this.a = -1L;
                            return -1;
                        }
                    });
                    String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 33);
                    String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 34);
                    String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 26);
                    String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 17);
                    if ("yes".equals(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata6)) {
                        strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 29);
                        strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 30);
                        strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 31);
                    } else if ("yes".equals(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata7)) {
                        strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 18);
                        strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 19);
                        strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 24);
                    } else {
                        strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata = null;
                        strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2 = null;
                        strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata3 = null;
                    }
                    if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata != null) {
                        this.LIZLLL[0].put("ImageWidth", C21741119w6.LJ(Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata), this.LJFF));
                    }
                    if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata3 != null) {
                        this.LIZLLL[0].put("ImageLength", C21741119w6.LJ(Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata3), this.LJFF));
                    }
                    if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2 != null) {
                        int i4 = Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2);
                        if (i4 != 90) {
                            if (i4 != 180) {
                                if (i4 != 270) {
                                    i2 = 1;
                                } else {
                                    i2 = 8;
                                }
                            } else {
                                i2 = 3;
                            }
                        } else {
                            i2 = 6;
                        }
                        this.LIZLLL[0].put("Orientation", C21741119w6.LJ(i2, this.LJFF));
                    }
                    if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata4 != null && strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata5 != null) {
                        int i5 = Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata4);
                        int i6 = Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata5);
                        if (i6 > 6) {
                            c21741519wA.LIZIZ(i5);
                            byte[] bArr = new byte[6];
                            c21741519wA.readFully(bArr);
                            int i7 = i5 + 6;
                            int i8 = i6 - 6;
                            if (Arrays.equals(bArr, LJJJLZIJ)) {
                                byte[] bArr2 = new byte[i8];
                                c21741519wA.readFully(bArr2);
                                this.LJIILIIL = i7;
                                LJJII(bArr2, 0);
                            } else {
                                throw new IOException("Invalid identifier");
                            }
                        } else {
                            throw new IOException("Invalid exif length");
                        }
                    }
                    String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 41);
                    String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 42);
                    if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata8 != null && strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata9 != null) {
                        int i9 = Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata8);
                        int i10 = Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata9);
                        long j = i9;
                        c21741519wA.LIZIZ(j);
                        byte[] bArr3 = new byte[i10];
                        c21741519wA.readFully(bArr3);
                        if (LIZJ("Xmp") == null) {
                            this.LIZLLL[0].put("Xmp", new C21741119w6(1, j, bArr3, i10));
                        }
                    }
                    try {
                        return;
                    } catch (IOException unused) {
                        return;
                    }
                } finally {
                    try {
                        mediaMetadataRetriever.release();
                    } catch (IOException unused2) {
                    }
                }
            } catch (RuntimeException e) {
                throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.", e);
            }
        }
        throw new UnsupportedOperationException("Reading EXIF from HEIC files is supported from SDK 28 and above");
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIZI(java.io.InputStream r15, java.io.OutputStream r16) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: java.com.ss.android.ugc.aweme.utils.CompatibleExifInterface.LJJIIZI(java.io.InputStream, java.io.OutputStream):void");
    }

    public final void LJJIJLIJ(C21741519wA c21741519wA, int i) throws Throwable {
        C21741119w6 c21741119w6LJ;
        C21741119w6 c21741119w6LJ2;
        C21741119w6 c21741119w6 = this.LIZLLL[i].get("DefaultCropSize");
        C21741119w6 c21741119w62 = this.LIZLLL[i].get("SensorTopBorder");
        C21741119w6 c21741119w63 = this.LIZLLL[i].get("SensorLeftBorder");
        C21741119w6 c21741119w64 = this.LIZLLL[i].get("SensorBottomBorder");
        C21741119w6 c21741119w65 = this.LIZLLL[i].get("SensorRightBorder");
        if (c21741119w6 != null) {
            if (c21741119w6.LIZ == 5) {
                C21741719wC[] c21741719wCArr = (C21741719wC[]) c21741119w6.LJIIIZ(this.LJFF);
                if (c21741719wCArr != null && c21741719wCArr.length == 2) {
                    c21741119w6LJ = C21741119w6.LIZLLL(new C21741719wC[]{c21741719wCArr[0]}, this.LJFF);
                    c21741119w6LJ2 = C21741119w6.LIZLLL(new C21741719wC[]{c21741719wCArr[1]}, this.LJFF);
                } else {
                    return;
                }
            } else {
                int[] iArr = (int[]) c21741119w6.LJIIIZ(this.LJFF);
                if (iArr != null && iArr.length == 2) {
                    c21741119w6LJ = C21741119w6.LJ(iArr[0], this.LJFF);
                    c21741119w6LJ2 = C21741119w6.LJ(iArr[1], this.LJFF);
                } else {
                    return;
                }
            }
            this.LIZLLL[i].put("ImageWidth", c21741119w6LJ);
            this.LIZLLL[i].put("ImageLength", c21741119w6LJ2);
            return;
        }
        if (c21741119w62 != null && c21741119w63 != null && c21741119w64 != null && c21741119w65 != null) {
            int iLJII = c21741119w62.LJII(this.LJFF);
            int iLJII2 = c21741119w64.LJII(this.LJFF);
            int iLJII3 = c21741119w65.LJII(this.LJFF);
            int iLJII4 = c21741119w63.LJII(this.LJFF);
            if (iLJII2 <= iLJII || iLJII3 <= iLJII4) {
                return;
            }
            C21741119w6 c21741119w6LJ3 = C21741119w6.LJ(iLJII2 - iLJII, this.LJFF);
            C21741119w6 c21741119w6LJ4 = C21741119w6.LJ(iLJII3 - iLJII4, this.LJFF);
            this.LIZLLL[i].put("ImageLength", c21741119w6LJ3);
            this.LIZLLL[i].put("ImageWidth", c21741119w6LJ4);
            return;
        }
        C21741119w6 c21741119w66 = this.LIZLLL[i].get("ImageLength");
        C21741119w6 c21741119w67 = this.LIZLLL[i].get("ImageWidth");
        if (c21741119w66 != null && c21741119w67 != null) {
            return;
        }
        C21741119w6 c21741119w68 = this.LIZLLL[i].get("JPEGInterchangeFormat");
        C21741119w6 c21741119w69 = this.LIZLLL[i].get("JPEGInterchangeFormatLength");
        if (c21741119w68 == null || c21741119w69 == null) {
            return;
        }
        int iLJII5 = c21741119w68.LJII(this.LJFF);
        int iLJII6 = c21741119w68.LJII(this.LJFF);
        c21741519wA.LIZIZ(iLJII5);
        byte[] bArr = new byte[iLJII6];
        c21741519wA.readFully(bArr);
        LJII(new C21741219w7(bArr), iLJII5, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0115  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIII(X.C21741519wA r23, int r24) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 637
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: java.com.ss.android.ugc.aweme.utils.CompatibleExifInterface.LJJIII(X.19wA, int):void");
    }

    public final void LJJIJIIJI(InputStream inputStream, OutputStream outputStream) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        byte[] bArr;
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        C21741219w7 c21741219w7 = new C21741219w7(inputStream, byteOrder);
        C21741319w8 c21741319w8 = new C21741319w8(outputStream, byteOrder);
        byte[] bArr2 = LJJIJIL;
        C21741419w9.LIZJ(c21741219w7, c21741319w8, bArr2.length);
        byte[] bArr3 = LJJIJL;
        c21741219w7.LIZ(bArr3.length + 4);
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
            C21741319w8 c21741319w82 = new C21741319w8(byteArrayOutputStream, byteOrder);
            int i6 = this.LJIILIIL;
            if (i6 != 0) {
                C21741419w9.LIZJ(c21741219w7, c21741319w82, ((i6 - ((bArr2.length + 4) + bArr3.length)) - 4) - 4);
                c21741219w7.LIZ(4);
                int i7 = c21741219w7.readInt();
                if (i7 % 2 != 0) {
                    i7++;
                }
                c21741219w7.LIZ(i7);
                LJJIZ(c21741319w82);
            } else {
                byte[] bArr4 = new byte[4];
                c21741219w7.readFully(bArr4);
                byte[] bArr5 = LJJIZ;
                boolean z = true;
                boolean z2 = false;
                if (Arrays.equals(bArr4, bArr5)) {
                    int i8 = c21741219w7.readInt();
                    if (i8 % 2 == 1) {
                        i5 = i8 + 1;
                    } else {
                        i5 = i8;
                    }
                    byte[] bArr6 = new byte[i5];
                    c21741219w7.readFully(bArr6);
                    byte b = (byte) (8 | bArr6[0]);
                    bArr6[0] = b;
                    if (((b >> 1) & 1) == 1) {
                        z2 = true;
                    }
                    c21741319w82.write(bArr5);
                    c21741319w82.LIZIZ(i8);
                    c21741319w82.write(bArr6);
                    if (z2) {
                        byte[] bArr7 = LJJJIL;
                        do {
                            bArr = new byte[4];
                            c21741219w7.readFully(bArr);
                            int i9 = c21741219w7.readInt();
                            c21741319w82.write(bArr);
                            c21741319w82.LIZIZ(i9);
                            if (i9 % 2 == 1) {
                                i9++;
                            }
                            C21741419w9.LIZJ(c21741219w7, c21741319w82, i9);
                        } while (!Arrays.equals(bArr, bArr7));
                        while (true) {
                            byte[] bArr8 = new byte[4];
                            try {
                                c21741219w7.readFully(bArr8);
                                if (!Arrays.equals(bArr8, LJJJJ)) {
                                    break;
                                }
                                int i10 = c21741219w7.readInt();
                                c21741319w82.write(bArr8);
                                c21741319w82.LIZIZ(i10);
                                if (i10 % 2 == 1) {
                                    i10++;
                                }
                                C21741419w9.LIZJ(c21741219w7, c21741319w82, i10);
                            } catch (EOFException unused) {
                            }
                        }
                        LJJIZ(c21741319w82);
                    } else {
                        byte[] bArr9 = LJJJI;
                        byte[] bArr10 = LJJJ;
                        while (true) {
                            byte[] bArr11 = new byte[4];
                            c21741219w7.readFully(bArr11);
                            int i11 = c21741219w7.readInt();
                            c21741319w82.write(bArr11);
                            c21741319w82.LIZIZ(i11);
                            if (i11 % 2 == 1) {
                                i11++;
                            }
                            C21741419w9.LIZJ(c21741219w7, c21741319w82, i11);
                            if (Arrays.equals(bArr11, bArr9) || (bArr10 != null && Arrays.equals(bArr11, bArr10))) {
                                break;
                            }
                        }
                        LJJIZ(c21741319w82);
                    }
                } else {
                    byte[] bArr12 = LJJJI;
                    if (Arrays.equals(bArr4, bArr12) || Arrays.equals(bArr4, LJJJ)) {
                        int i12 = c21741219w7.readInt();
                        if (i12 % 2 == 1) {
                            i = i12 + 1;
                        } else {
                            i = i12;
                        }
                        byte[] bArr13 = new byte[3];
                        if (Arrays.equals(bArr4, bArr12)) {
                            c21741219w7.readFully(bArr13);
                            byte[] bArr14 = new byte[3];
                            c21741219w7.readFully(bArr14);
                            if (Arrays.equals(LJJIL, bArr14)) {
                                i4 = c21741219w7.readInt();
                                i3 = i4 & 16383;
                                i2 = (i4 >> 16) & 16383;
                                i -= 10;
                                z = false;
                            } else {
                                throw new IOException("Error checking VP8 signature");
                            }
                        } else if (Arrays.equals(bArr4, LJJJ)) {
                            if (c21741219w7.readByte() == 47) {
                                i4 = c21741219w7.readInt();
                                i3 = (i4 & 16383) + 1;
                                i2 = ((268419072 & i4) >>> 14) + 1;
                                if ((i4 & 268435456) == 0) {
                                    z = false;
                                }
                                i -= 5;
                            } else {
                                throw new IOException("Error checking VP8L signature");
                            }
                        } else {
                            i2 = 0;
                            z = false;
                            i3 = 0;
                            i4 = 0;
                        }
                        c21741319w82.write(bArr5);
                        c21741319w82.LIZIZ(10);
                        byte[] bArr15 = new byte[10];
                        if (z) {
                            bArr15[0] = (byte) (bArr15[0] | 16);
                        }
                        bArr15[0] = (byte) (bArr15[0] | 8);
                        int i13 = i3 - 1;
                        int i14 = i2 - 1;
                        bArr15[4] = (byte) i13;
                        bArr15[5] = (byte) (i13 >> 8);
                        bArr15[6] = (byte) (i13 >> 16);
                        bArr15[7] = (byte) i14;
                        bArr15[8] = (byte) (i14 >> 8);
                        bArr15[9] = (byte) (i14 >> 16);
                        c21741319w82.write(bArr15);
                        c21741319w82.write(bArr4);
                        c21741319w82.LIZIZ(i12);
                        if (Arrays.equals(bArr4, bArr12)) {
                            c21741319w82.write(bArr13);
                            c21741319w82.write(LJJIL);
                            c21741319w82.LIZIZ(i4);
                        } else if (Arrays.equals(bArr4, LJJJ)) {
                            c21741319w82.write(47);
                            c21741319w82.LIZIZ(i4);
                        }
                        C21741419w9.LIZJ(c21741219w7, c21741319w82, i);
                        LJJIZ(c21741319w82);
                    }
                }
            }
            C21741419w9.LIZLLL(c21741219w7, c21741319w82);
            int size = byteArrayOutputStream.size();
            byte[] bArr16 = LJJIJL;
            c21741319w8.LIZIZ(size + bArr16.length);
            c21741319w8.write(bArr16);
            byteArrayOutputStream.writeTo(c21741319w8);
            C21741419w9.LIZ(byteArrayOutputStream);
        } catch (Exception e2) {
            e = e2;
            throw new IOException("Failed to save WebP file", e);
        } catch (Throwable th2) {
            th = th2;
            C21741419w9.LIZ(byteArrayOutputStream);
            throw th;
        }
    }

    public final void LJJIJIIJIL(String str, String str2) {
        C21742019wF c21742019wF;
        int i;
        C21741119w6 c21741119w6;
        String strRelease;
        boolean zFind;
        boolean zFind2;
        C21741719wC c21741719wC;
        long j;
        long j2;
        long j3;
        String strReplaceAll = str2;
        String str3 = str;
        if (ExifInterface.TAG_ISO_SPEED_RATINGS.equals(str3)) {
            str3 = "PhotographicSensitivity";
        }
        if (strReplaceAll != null) {
            if (LJJJJZI.contains(str3) && !strReplaceAll.contains("/")) {
                try {
                    double d = Double.parseDouble(strReplaceAll);
                    long j4 = 1;
                    if (d < 9.223372036854776E18d && d > -9.223372036854776E18d) {
                        double dAbs = Math.abs(d);
                        long j5 = 0;
                        long j6 = 1;
                        double d2 = dAbs;
                        long j7 = 0;
                        while (true) {
                            double d3 = d2 % 1.0d;
                            long j8 = (long) (d2 - d3);
                            j2 = j7 + (j8 * j4);
                            j3 = (j8 * j5) + j6;
                            d2 = 1.0d / d3;
                            j7 = j4;
                            if (Math.abs(dAbs - (j2 / j3)) <= 1.0E-8d * dAbs) {
                                break;
                            }
                            j4 = j2;
                            j6 = j5;
                            j5 = j3;
                        }
                        if (d < 0.0d) {
                            j2 = -j2;
                        }
                        c21741719wC = new C21741719wC(j2, j3);
                    } else {
                        if (d > 0.0d) {
                            j = Long.MAX_VALUE;
                        } else {
                            j = Long.MIN_VALUE;
                        }
                        c21741719wC = new C21741719wC(j, 1L);
                    }
                    strReplaceAll = c21741719wC.toString();
                } catch (NumberFormatException unused) {
                    return;
                }
            } else if (str3.equals("GPSTimeStamp")) {
                try {
                    Matcher matcher = LJJL.matcher(strReplaceAll);
                    if (matcher != null && matcher.find()) {
                        strReplaceAll = Integer.parseInt(matcher.group(1)) + "/1," + Integer.parseInt(matcher.group(2)) + "/1," + Integer.parseInt(matcher.group(3)) + "/1";
                    } else {
                        return;
                    }
                } catch (IllegalArgumentException unused2) {
                    return;
                }
            } else if ("DateTime".equals(str3) || "DateTimeOriginal".equals(str3) || "DateTimeDigitized".equals(str3)) {
                try {
                    zFind = LJJLI.matcher(strReplaceAll).find();
                } catch (IllegalArgumentException unused3) {
                    zFind = false;
                }
                try {
                    zFind2 = LJJLIIIIJ.matcher(strReplaceAll).find();
                } catch (IllegalArgumentException unused4) {
                    zFind2 = false;
                }
                if (strReplaceAll.length() == 19) {
                    if (!zFind) {
                        if (!zFind2) {
                            return;
                        }
                    } else if (zFind2) {
                    }
                    strReplaceAll = strReplaceAll.replaceAll(Constants.ACCEPT_TIME_SEPARATOR_SERVER, Constants.COLON_SEPARATOR);
                } else {
                    return;
                }
            }
        }
        for (int i2 = 0; i2 < LJJJJL.length; i2++) {
            if ((i2 != 4 || this.LJI) && ((!str3.equals("Xmp") || i2 != 5 || !this.LJIIZILJ) && (c21742019wF = LJJJJZ[i2].get(str3)) != null)) {
                if (strReplaceAll == null) {
                    this.LIZLLL[i2].remove(str3);
                } else {
                    Pair<Integer, Integer> pairLJIIZILJ = LJIIZILJ(strReplaceAll);
                    int i3 = -1;
                    if (c21742019wF.LIZJ != ((Integer) pairLJIIZILJ.first).intValue() && c21742019wF.LIZJ != ((Integer) pairLJIIZILJ.second).intValue()) {
                        int i4 = c21742019wF.LIZLLL;
                        if (i4 != -1 && (i4 == ((Integer) pairLJIIZILJ.first).intValue() || c21742019wF.LIZLLL == ((Integer) pairLJIIZILJ.second).intValue())) {
                            i = c21742019wF.LIZLLL;
                        } else {
                            i = c21742019wF.LIZJ;
                            if (i != 1 && i != 7 && i != 2) {
                                if (LJIJ) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("Given tag (");
                                    sb.append(str3);
                                    sb.append(") value didn't match with one of expected formats: ");
                                    String[] strArr = LJJJJI;
                                    sb.append(strArr[c21742019wF.LIZJ]);
                                    String strRelease2 = "";
                                    if (c21742019wF.LIZLLL == -1) {
                                        strRelease = "";
                                    } else {
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append(", ");
                                        sb2.append(strArr[c21742019wF.LIZLLL]);
                                        strRelease = StringBuilderCache.release(sb2);
                                    }
                                    sb.append(strRelease);
                                    sb.append(" (guess: ");
                                    sb.append(strArr[((Integer) pairLJIIZILJ.first).intValue()]);
                                    if (((Integer) pairLJIIZILJ.second).intValue() != -1) {
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append(", ");
                                        sb3.append(strArr[((Integer) pairLJIIZILJ.second).intValue()]);
                                        strRelease2 = StringBuilderCache.release(sb3);
                                    }
                                    sb.append(strRelease2);
                                    sb.append(")");
                                    StringBuilderCache.release(sb);
                                }
                            }
                        }
                    } else {
                        i = c21742019wF.LIZJ;
                    }
                    switch (i) {
                        case 1:
                            HashMap<String, C21741119w6> map = this.LIZLLL[i2];
                            if (strReplaceAll.length() == 1 && strReplaceAll.charAt(0) >= '0' && strReplaceAll.charAt(0) <= '1') {
                                c21741119w6 = new C21741119w6(1, 1, new byte[]{(byte) (strReplaceAll.charAt(0) - '0')});
                            } else {
                                byte[] bytes = strReplaceAll.getBytes(LJJJLL);
                                c21741119w6 = new C21741119w6(1, bytes.length, bytes);
                            }
                            map.put(str3, c21741119w6);
                            break;
                        case 2:
                        case 7:
                            this.LIZLLL[i2].put(str3, C21741119w6.LIZ(strReplaceAll));
                            break;
                        case 3:
                            String[] strArrSplit = strReplaceAll.split(Constants.ACCEPT_TIME_SEPARATOR_SP, -1);
                            int[] iArr = new int[strArrSplit.length];
                            for (int i5 = 0; i5 < strArrSplit.length; i5++) {
                                iArr[i5] = Integer.parseInt(strArrSplit[i5]);
                            }
                            this.LIZLLL[i2].put(str3, C21741119w6.LJFF(iArr, this.LJFF));
                            break;
                        case 4:
                            String[] strArrSplit2 = strReplaceAll.split(Constants.ACCEPT_TIME_SEPARATOR_SP, -1);
                            long[] jArr = new long[strArrSplit2.length];
                            for (int i6 = 0; i6 < strArrSplit2.length; i6++) {
                                jArr[i6] = Long.parseLong(strArrSplit2[i6]);
                            }
                            this.LIZLLL[i2].put(str3, C21741119w6.LIZJ(jArr, this.LJFF));
                            break;
                        case 5:
                            int i7 = -1;
                            String[] strArrSplit3 = strReplaceAll.split(Constants.ACCEPT_TIME_SEPARATOR_SP, -1);
                            C21741719wC[] c21741719wCArr = new C21741719wC[strArrSplit3.length];
                            int i8 = 0;
                            while (i8 < strArrSplit3.length) {
                                String[] strArrSplit4 = strArrSplit3[i8].split("/", i7);
                                c21741719wCArr[i8] = new C21741719wC((long) Double.parseDouble(strArrSplit4[0]), (long) Double.parseDouble(strArrSplit4[1]));
                                i8++;
                                i7 = -1;
                            }
                            this.LIZLLL[i2].put(str3, C21741119w6.LIZLLL(c21741719wCArr, this.LJFF));
                            break;
                        case 9:
                            String[] strArrSplit5 = strReplaceAll.split(Constants.ACCEPT_TIME_SEPARATOR_SP, -1);
                            int length = strArrSplit5.length;
                            int[] iArr2 = new int[length];
                            for (int i9 = 0; i9 < strArrSplit5.length; i9++) {
                                iArr2[i9] = Integer.parseInt(strArrSplit5[i9]);
                            }
                            HashMap<String, C21741119w6> map2 = this.LIZLLL[i2];
                            ByteOrder byteOrder = this.LJFF;
                            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[LJJJJIZL[9] * length]);
                            byteBufferWrap.order(byteOrder);
                            for (int i10 = 0; i10 < length; i10++) {
                                byteBufferWrap.putInt(iArr2[i10]);
                            }
                            map2.put(str3, new C21741119w6(9, length, byteBufferWrap.array()));
                            break;
                        case 10:
                            String[] strArrSplit6 = strReplaceAll.split(Constants.ACCEPT_TIME_SEPARATOR_SP, -1);
                            int length2 = strArrSplit6.length;
                            C21741719wC[] c21741719wCArr2 = new C21741719wC[length2];
                            int i11 = 0;
                            while (i11 < strArrSplit6.length) {
                                String[] strArrSplit7 = strArrSplit6[i11].split("/", i3);
                                c21741719wCArr2[i11] = new C21741719wC((long) Double.parseDouble(strArrSplit7[0]), (long) Double.parseDouble(strArrSplit7[1]));
                                i11++;
                                i3 = -1;
                            }
                            HashMap<String, C21741119w6> map3 = this.LIZLLL[i2];
                            ByteOrder byteOrder2 = this.LJFF;
                            ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(new byte[LJJJJIZL[10] * length2]);
                            byteBufferWrap2.order(byteOrder2);
                            for (int i12 = 0; i12 < length2; i12++) {
                                C21741719wC c21741719wC2 = c21741719wCArr2[i12];
                                byteBufferWrap2.putInt((int) c21741719wC2.LIZ);
                                byteBufferWrap2.putInt((int) c21741719wC2.LIZIZ);
                            }
                            map3.put(str3, new C21741119w6(10, length2, byteBufferWrap2.array()));
                            break;
                        case 12:
                            String[] strArrSplit8 = strReplaceAll.split(Constants.ACCEPT_TIME_SEPARATOR_SP, -1);
                            int length3 = strArrSplit8.length;
                            double[] dArr = new double[length3];
                            for (int i13 = 0; i13 < strArrSplit8.length; i13++) {
                                dArr[i13] = Double.parseDouble(strArrSplit8[i13]);
                            }
                            HashMap<String, C21741119w6> map4 = this.LIZLLL[i2];
                            ByteOrder byteOrder3 = this.LJFF;
                            ByteBuffer byteBufferWrap3 = ByteBuffer.wrap(new byte[LJJJJIZL[12] * length3]);
                            byteBufferWrap3.order(byteOrder3);
                            for (int i14 = 0; i14 < length3; i14++) {
                                byteBufferWrap3.putDouble(dArr[i14]);
                            }
                            map4.put(str3, new C21741119w6(12, length3, byteBufferWrap3.array()));
                            break;
                    }
                }
            }
        }
    }

    public final void LJJIIJZLJL(int i, String str, String str2) {
        if (!this.LIZLLL[i].isEmpty() && this.LIZLLL[i].get(str) != null) {
            HashMap<String, C21741119w6> map = this.LIZLLL[i];
            map.put(str2, map.get(str));
            this.LIZLLL[i].remove(str);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x012a, code lost:
    
        r19.c = r18.LJFF;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x012e, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005a A[FALL_THROUGH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(X.C21741219w7 r19, int r20, int r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 426
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: java.com.ss.android.ugc.aweme.utils.CompatibleExifInterface.LJII(X.19w7, int, int):void");
    }
}
