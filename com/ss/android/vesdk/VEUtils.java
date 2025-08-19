package com.ss.android.vesdk;

import O.O;
import X.AbstractC1757240vih;
import X.C1755910vgY;
import X.C1763960vtX;
import X.C1763970vtY;
import X.C1765080vvL;
import X.C1765120vvP;
import X.C1765150vvS;
import X.C1765160vvT;
import X.C1765300vvh;
import X.C1765520vw3;
import X.C1766350vxO;
import X.InterfaceC1097150eY2;
import X.InterfaceC1756050vgm;
import X.InterfaceC1756150vgw;
import X.InterfaceC1756330vhE;
import X.InterfaceC1760420vnp;
import X.InterfaceC1765250vvc;
import X.InterfaceC1765290vvg;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMetadataRetriever;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttve.model.VEMVAudioAlgorithmResult;
import com.ss.android.ttve.model.VEMusicWaveBean;
import com.ss.android.ttve.model.VETransformResult;
import com.ss.android.ttve.nativePort.OnTEAudioStreamVCDataReceivedListener;
import com.ss.android.ttve.nativePort.TEAudioMetricsCallback;
import com.ss.android.ttve.nativePort.TEAudioStreamVCUtils;
import com.ss.android.ttve.nativePort.TEAudioUtilsCallback;
import com.ss.android.ttve.nativePort.TEAudioWavePointReceivedListener;
import com.ss.android.ttve.nativePort.TEEffectUtils;
import com.ss.android.ttve.nativePort.TEImageFactory;
import com.ss.android.ttve.nativePort.TEVideoUtils;
import com.ss.android.ttve.nativePort.TEVideoUtilsCallback;
import com.ss.android.ttvecamera.TEFrameSizei;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.vesdk.VERecordData;
import com.ss.android.vesdk.VESize;
import com.ss.android.vesdk.algorithm.VEBachAlgorithmParam;
import com.ss.android.vesdk.algorithm.VEBachQRCodeParam;
import com.ss.android.vesdk.algorithm.VEBachQRCodeResult;
import com.ss.android.vesdk.algorithm.VEFaceDetectCropResult;
import com.ss.android.vesdk.algorithm.VEScanResult;
import com.ss.android.vesdk.utils.BitmapLoader;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class VEUtils {
    public static InterfaceC1097150eY2 dumpInfoCallback;

    /* loaded from: classes10.dex */
    public enum CompatibleMode {
        Legacy,
        Skip_invalid,
        Fill_silence
    }

    /* loaded from: classes11.dex */
    public enum ImgType {
        Img_png,
        Img_jpeg,
        Img_webp,
        Img_heif
    }

    /* loaded from: classes11.dex */
    public enum Resolution {
        RES_RANDOM,
        RES_720P,
        RES_1080P,
        RES_4K
    }

    /* loaded from: classes9.dex */
    public interface VETexDescMidProductListener {
        void saveMidProductToBitmap(String str, int i);
    }

    public static String getVideoEncodeTypeByID(int i) {
        return i != 2 ? i != 5 ? i != 13 ? i != 28 ? i != 140 ? i != 168 ? i != 174 ? "unknown" : "bytevc1" : "vp9" : "vp8" : "h264" : "mpeg4" : "h263" : "mpeg2";
    }

    public static void setVEExecFFmpegAndDumpInfoCommandCallback(InterfaceC1097150eY2 interfaceC1097150eY2) {
    }

    /* loaded from: classes5.dex */
    public enum AVFileType {
        type_Unknown(-1),
        type_AudioVideo(0),
        type_Video(1),
        type_Audio(2),
        type_Image(3),
        type_Camera(4),
        type_Color(5),
        type_ImageVideo(6);

        public int value;

        public int getValue() {
            return this.value;
        }

        AVFileType(int i) {
            this.value = i;
        }
    }

    public static void releaseVEMetadataCheckCallBack() {
        TEVideoUtils.nativeReleaseVEMetadataCheckCallBack();
    }

    public static boolean clearResizeImageWithEffectCache() {
        return TEEffectUtils.resizeImageWithEffect(null, null, true);
    }

    public static int initAREffect() {
        return TEVideoUtils.initAREffect();
    }

    public static boolean isSupportGLES3() {
        return TEVideoUtils.isSupportGLES3();
    }

    public static int registerDecoderForEffect() {
        return TEVideoUtils.registerDecoderForEffect();
    }

    public static int releaseGetFramesReader() {
        return TEVideoUtils.releaseGetFramesReader();
    }

    public static class VEAudioFileInfo {
        public int bitRate;
        public int channelSize;
        public int codecId;
        public int duration;
        public int sampleFormat;
        public int sampleRate;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("VEAudioFileInfo{sampleRate=");
            sb.append(this.sampleRate);
            sb.append(", channelSize=");
            sb.append(this.channelSize);
            sb.append(", sampleFormat=");
            sb.append(this.sampleFormat);
            sb.append(", duration=");
            sb.append(this.duration);
            sb.append(", bitRate=");
            sb.append(this.bitRate);
            sb.append(", codecId=");
            sb.append(this.codecId);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
    }

    /* loaded from: classes11.dex */
    public static class VEVideoFileInfo {
        public boolean bHDR;
        public int bitDepth;
        public int bitrate;
        public int codec;
        public int duration;
        public float floatFPS;
        public String formatName;
        public int fps;
        public int height;
        public int keyFrameCount;
        public int maxDuration;
        public int rotation;
        public int width;
        public int HDRType = -1;
        public int Color_Space = -1;
        public int Color_Primary = -1;
        public int Color_Range = -1;
        public int isSupportImport = -1;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("width = ");
            sb.append(this.width);
            sb.append(", height = ");
            sb.append(this.height);
            sb.append(", rotation = ");
            sb.append(this.rotation);
            sb.append(", duration = ");
            sb.append(this.duration);
            sb.append(", bitrate = ");
            sb.append(this.bitrate);
            sb.append(", fps = ");
            sb.append(this.fps);
            sb.append(", codec = ");
            sb.append(this.codec);
            sb.append(", keyFrameCount = ");
            sb.append(this.keyFrameCount);
            sb.append(", maxDuration = ");
            sb.append(this.maxDuration);
            sb.append(", formatName = ");
            sb.append(this.formatName);
            sb.append(", HDRType = ");
            sb.append(this.HDRType);
            return StringBuilderCache.release(sb);
        }
    }

    public static boolean isSupportHDRCapability() {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        if (eGLDisplayEglGetDisplay == EGL14.EGL_NO_DISPLAY) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("eglGetDisplay() returned error 0x");
            sb.append(EGL14.eglGetError());
            C1765120vvP.LJIIIIZZ("VEUtils", StringBuilderCache.release(sb));
            return false;
        }
        int[] iArr = new int[2];
        if (EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1)) {
            String strEglQueryString = EGL14.eglQueryString(eGLDisplayEglGetDisplay, 12373);
            EGL14.eglTerminate(eGLDisplayEglGetDisplay);
            String[] strArr = {"EGL_KHR_gl_colorspace", "EGL_EXT_gl_colorspace_bt2020_pq"};
            int i = 0;
            while (strEglQueryString.contains(strArr[i])) {
                i++;
                if (i >= 2) {
                    C1765120vvP.LJI("VEUtils", "This device supports the HDR capability");
                    return true;
                }
            }
            return false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("eglInitialize() returned error 0x");
        sb2.append(EGL14.eglGetError());
        C1765120vvP.LJIIIIZZ("VEUtils", StringBuilderCache.release(sb2));
        throw new RuntimeException("eglInitialize failed");
    }

    public static void clearCacheDiskDir(boolean z) {
        TEVideoUtils.clearCacheDiskDir(z);
    }

    public static void setFrameCacheDiskDir(String str) {
        TEVideoUtils.setFrameCacheDiskDir(str);
    }

    public static int checkAudioFile(String str) {
        return TEVideoUtils.checkAudioFile(str);
    }

    public static int checkMVResourceIntegrity(String str) {
        return TEVideoUtils.checkMVResourceIntegrity(str);
    }

    public static int checkMp3File(String str) {
        return TEVideoUtils.checkMp3File(str);
    }

    public static String decodeSpade(String str) {
        return TEVideoUtils.nativeDecodeSpade(str);
    }

    public static boolean fileEncrypted(String str) {
        return TEVideoUtils.fileEncrypted(str);
    }

    public static String findBestRemuxSuffix(String str) {
        return TEVideoUtils.findBestRemuxSuffix(str);
    }

    public static int getFileType(String str) {
        return TEVideoUtils.getFileType(str);
    }

    public static String getInfostickerConvertTotemplate(String str) {
        return TEVideoUtils.getInfostickerConvertTotemplate(str);
    }

    public static HashMap<String, String> getMetaData(String str) {
        return TEVideoUtils.getMetaData(str);
    }

    public static String getMimeType(String str) {
        return TEVideoUtils.getMimeType(str);
    }

    public static String getScriptSegmentPreload(String str) {
        return TEEffectUtils.getScriptSegmentPreload(str);
    }

    public static long isStreamVCAudioPath(String str) {
        return TEAudioStreamVCUtils.isStreamVCAudioPath(str);
    }

    public static boolean saveTexDescToLocal(String str) {
        return saveTexDescToLocal(str, null, null);
    }

    public static List<VEScanResult> scanPicture(VEBachAlgorithmParam vEBachAlgorithmParam) {
        return TEVideoUtils.scanPicture(vEBachAlgorithmParam);
    }

    public static int isCanImport(String str) throws JSONException {
        C1763960vtX.LIZJ("iesve_veutils_if_video_support_import", 1, null);
        return TEVideoUtils.isCanImport(str);
    }

    public static VEFaceDetectCropResult scanPicture(C1765300vvh c1765300vvh) {
        return TEVideoUtils.scanPicture(c1765300vvh);
    }

    public static int setGlobalAllowedPaths(String[] strArr) {
        if (strArr != null && strArr.length > 0) {
            return TEEffectUtils.setGlobalAllowedPaths(strArr);
        }
        return -1;
    }

    public static int cancelStreamVCConnet(long j) {
        if (j == -1) {
            C1765120vvP.LIZJ("VEUtils", "cancelStreamVCConnet handle is -1");
            return -1;
        }
        return TEAudioStreamVCUtils.cancelStreamVCConnet(j);
    }

    public static int destroyStreamVCHandle(long j) {
        if (j == -1) {
            C1765120vvP.LIZJ("VEUtils", "destroyStreamVCHandle handle is -1");
            return -1;
        }
        return TEAudioStreamVCUtils.destroyStreamVCHandle(j);
    }

    public static VEVideoFileInfo getVEVideoFileInfo(String str) {
        VEVideoFileInfo vEVideoFileInfo = (VEVideoFileInfo) TEVideoUtils.getVEVideoFileInfo(str);
        if (vEVideoFileInfo == null) {
            C1765120vvP.LIZJ("VEUtils", "getVEVideoFileInfo error!!!");
            return null;
        }
        return vEVideoFileInfo;
    }

    public static VEVideoFileInfo getVideoFileInfo(String str) {
        VEVideoFileInfo vEVideoFileInfo = (VEVideoFileInfo) TEVideoUtils.getVideoFileInfo(str, null);
        if (vEVideoFileInfo == null) {
            C1765120vvP.LIZJ("VEUtils", "getVideoFileInfo error!!!");
            return null;
        }
        return vEVideoFileInfo;
    }

    public static long getVideoReverseSize(String str) {
        if (getVideoFileInfo(str) == null) {
            return -1L;
        }
        return ((r0.duration / 1000) * 5000) / 1024;
    }

    public static int restartStreamVCConnet(long j) {
        if (j == -1) {
            C1765120vvP.LIZJ("VEUtils", "restartStreamVCConnet handle is -1");
            return -1;
        }
        return TEAudioStreamVCUtils.restartStreamVCConnet(j);
    }

    public static VEBachQRCodeResult scanPicture(VEBachQRCodeParam vEBachQRCodeParam) {
        return TEVideoUtils.scanPicture(vEBachQRCodeParam);
    }

    public static String getSafeString(String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            try {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("%[^n]+n").matcher(str).find()) {
                    str = str.replace("%", "*");
                    return str;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ve.VEUtils", "getSafeString", "java/lang/Exception", ProfileManager.VERSION);
                C1765120vvP.LIZJ("VEUtils", O.C("Error when get safe string: ", e.getMessage()));
            }
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C1765160vvT getAVFileInfoFromXml(String str) {
        int aVFileInfoFromXml = TEVideoUtils.getAVFileInfoFromXml(str, new int[38]);
        if (aVFileInfoFromXml == 0) {
            C1765160vvT c1765160vvT = new C1765160vvT();
            c1765160vvT.LIZ.getClass();
            c1765160vvT.LIZ.getClass();
            c1765160vvT.LIZ.getClass();
            c1765160vvT.LIZ.getClass();
            c1765160vvT.LIZ.getClass();
            c1765160vvT.LIZ.getClass();
            c1765160vvT.LIZ.getClass();
            c1765160vvT.LIZ.getClass();
            c1765160vvT.LIZ.getClass();
            int i = 0;
            do {
                c1765160vvT.LIZIZ[i] = new Object() { // from class: X.0vvb
                };
                c1765160vvT.LIZIZ[i].getClass();
                c1765160vvT.LIZIZ[i].getClass();
                c1765160vvT.LIZIZ[i].getClass();
                c1765160vvT.LIZIZ[i].getClass();
                i++;
            } while (i < 4);
            return c1765160vvT;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getAVFileInfoFromXml error with code=");
        sb.append(aVFileInfoFromXml);
        C1765120vvP.LIZJ("VEUtils", StringBuilderCache.release(sb));
        return null;
    }

    public static List<VEAudioFileInfo> getAudioFileInfoForAllTracks(String str) {
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 32, 4);
        int audioFileInfoForAllTracks = TEVideoUtils.getAudioFileInfoForAllTracks(str, iArr);
        if (audioFileInfoForAllTracks >= 0) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < audioFileInfoForAllTracks; i++) {
                VEAudioFileInfo vEAudioFileInfo = new VEAudioFileInfo();
                int[] iArr2 = iArr[i];
                vEAudioFileInfo.sampleRate = iArr2[0];
                vEAudioFileInfo.channelSize = iArr2[1];
                vEAudioFileInfo.sampleFormat = iArr2[2];
                vEAudioFileInfo.duration = iArr2[3];
                arrayList.add(vEAudioFileInfo);
            }
            return arrayList;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getAudioFileInfoForAllTracks error with code=");
        sb.append(audioFileInfoForAllTracks);
        C1765120vvP.LIZJ("VEUtils", StringBuilderCache.release(sb));
        return new ArrayList(0);
    }

    public static int isByteVC110Bit(String str) throws IOException {
        try {
            MediaExtractor mediaExtractor = new MediaExtractor();
            mediaExtractor.setDataSource(str);
            for (int i = 0; i < mediaExtractor.getTrackCount(); i++) {
                MediaFormat trackFormat = mediaExtractor.getTrackFormat(i);
                if (TextUtils.equals(trackFormat.getString("mime"), "video/hevc") && trackFormat.containsKey("csd-0")) {
                    ByteBuffer byteBuffer = trackFormat.getByteBuffer("csd-0");
                    byte[] bArr = new byte[byteBuffer.capacity()];
                    byteBuffer.get(bArr);
                    mediaExtractor.release();
                    return TEVideoUtils.isByteVC110Bit(bArr);
                }
            }
            mediaExtractor.release();
            return -200;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.VEUtils", "isByteVC110Bit", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return -200;
        }
    }

    public static String ms2TimeFormat(int i) {
        Locale locale = Locale.ENGLISH;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long j = i;
        return String.format(locale, "%02d:%02d:%02d.%03d", Long.valueOf(timeUnit.toHours(j)), Long.valueOf(timeUnit.toMinutes(j) - TimeUnit.HOURS.toMinutes(timeUnit.toHours(j))), Long.valueOf(timeUnit.toSeconds(j) - TimeUnit.MINUTES.toSeconds(timeUnit.toMinutes(j))), Long.valueOf(j - TimeUnit.SECONDS.toMillis(timeUnit.toSeconds(j))));
    }

    public static VEAudioFileInfo getAudioFileInfo(String str) {
        int[] iArr = new int[16];
        int audioFileInfo = TEVideoUtils.getAudioFileInfo(str, iArr);
        if (audioFileInfo == 0) {
            VEAudioFileInfo vEAudioFileInfo = new VEAudioFileInfo();
            vEAudioFileInfo.sampleRate = iArr[0];
            vEAudioFileInfo.channelSize = iArr[1];
            vEAudioFileInfo.sampleFormat = iArr[2];
            vEAudioFileInfo.duration = iArr[3];
            vEAudioFileInfo.bitRate = iArr[4];
            vEAudioFileInfo.codecId = iArr[5];
            return vEAudioFileInfo;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getAudioFileInfo error with code=");
        sb.append(audioFileInfo);
        C1765120vvP.LIZJ("VEUtils", StringBuilderCache.release(sb));
        return null;
    }

    public static int ConvertBitmapToRGBA(Bitmap bitmap, String str) {
        return TEVideoUtils.ConverBitmapToRGBA(bitmap, str);
    }

    public static int concatVideo(String[] strArr, String str) {
        return TEVideoUtils.concat(strArr, str);
    }

    public static int getAudioFileInfoForAllTracks(String str, int[][] iArr) {
        return TEVideoUtils.getAudioFileInfoForAllTracks(str, iArr);
    }

    public static String getFileName(String str, String str2) {
        return TEVideoUtils.getFileName(str, str2);
    }

    public static String getMD5FileName(String str, String str2) {
        return TEVideoUtils.getMD5FileName(str, str2);
    }

    public static boolean isSamiAutomationValid(double d, String str) {
        return TEVideoUtils.isSamiAutomationValid(d, str);
    }

    public static int remuxVideo(String str, String str2) {
        return TEVideoUtils.remuxVideo(str, str2);
    }

    public static boolean resizeImageWithEffect(Bitmap bitmap, Bitmap bitmap2) {
        return TEEffectUtils.resizeImageWithEffect(bitmap, bitmap2, false);
    }

    public static int execFFmpegCommand(String str, final InterfaceC1765250vvc interfaceC1765250vvc) {
        return TEVideoUtils.executeFFmpegCommand(str, new TEVideoUtils.ExecuteCommandListener() { // from class: X.0vvV
            @Override // com.ss.android.ttve.nativePort.TEVideoUtils.ExecuteCommandListener
            public final void onProgressChanged(int i) {
                InterfaceC1765250vvc interfaceC1765250vvc2 = interfaceC1765250vvc;
                if (interfaceC1765250vvc2 != null) {
                    interfaceC1765250vvc2.onProgressChanged(i);
                }
            }
        });
    }

    public static VEMVAlgorithmConfig getMVAlgorithmConfigs(String str, List<String> list) {
        if (!TextUtils.isEmpty(str) && list != null && list.size() > 0) {
            return (VEMVAlgorithmConfig) TEVideoUtils.getMVAlgorithmConfigs(str, list);
        }
        return null;
    }

    public static String getMVAlgorithmConfigsWithMultiImage(String str, List<String> list) {
        if (!TextUtils.isEmpty(str) && list != null && list.size() > 0) {
            return TEVideoUtils.getMVAlgorithmConfigsWithMultiImage(str, list);
        }
        return null;
    }

    public static int getQREncodedData(String str, final InterfaceC1756150vgw interfaceC1756150vgw) {
        return TEEffectUtils.getQREncodedData(str, null, new TEEffectUtils.ImageListener() { // from class: X.0vgx
            @Override // com.ss.android.ttve.nativePort.TEEffectUtils.ImageListener
            public final void onData(int[] iArr, int i, int i2, int i3) {
                InterfaceC1756150vgw interfaceC1756150vgw2 = interfaceC1756150vgw;
                if (interfaceC1756150vgw2 != null) {
                    interfaceC1756150vgw2.LIZ(iArr, i, i2, Bitmap.Config.ARGB_8888);
                }
            }
        });
    }

    public static int startStreamVCConnet(long j, String str) {
        if (j == -1) {
            C1765120vvP.LIZJ("VEUtils", "startStreamVCConnet handle is -1");
            return -1;
        }
        return TEAudioStreamVCUtils.startStreamVCConnet(j, str);
    }

    public static int stopStreamVCConnet(long j, boolean z) {
        if (j == -1) {
            C1765120vvP.LIZJ("VEUtils", "stopStreamVCConnet handle is -1");
            return -1;
        }
        return TEAudioStreamVCUtils.stopStreamVCConnet(j, z);
    }

    public static int extractVideo(String str, String str2) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("extractVideo... inFile:");
        sb.append(getSafeString(str));
        sb.append(", outFile:");
        sb.append(getSafeString(str2));
        C1765120vvP.LIZ("VEUtils", StringBuilderCache.release(sb));
        int iIsCanImport = isCanImport(str);
        if (iIsCanImport != 0) {
            C1765120vvP.LJIIIIZZ("VEUtils", "input file is not supported!");
            return iIsCanImport;
        }
        return TEVideoUtils.extractVideo(str, str2);
    }

    public static VESize getFitSize(VESize vESize, VESize vESize2) {
        VESize vESize3 = new VESize(vESize.width, vESize.height);
        int i = vESize.width;
        int i2 = vESize2.height;
        int i3 = i * i2;
        int i4 = vESize2.width;
        int i5 = vESize.height;
        if (i3 > i4 * i5) {
            vESize3.width = (i4 * i5) / i2;
            return vESize3;
        }
        vESize3.height = (i * i2) / i4;
        return vESize3;
    }

    public static int getMusicDefaultAlgorithm(String str, String str2) {
        if (str != null && str2 != null && !"".equals(str2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getMusicDefaultAlgorithm musicPath: ");
            sb.append(str);
            sb.append(" algorithmPath: ");
            sb.append(str2);
            C1765120vvP.LJI("VEUtils", StringBuilderCache.release(sb));
            return TEVideoUtils.getMusicDefaultAlgorithm(str, str2);
        }
        C1765120vvP.LIZJ("VEUtils", "getMusicDefaultAlgorithm failed path is wrong");
        return -100;
    }

    public static int extractVideoByCommand(String str, String str2) throws JSONException {
        if (VEConfigCenter.getInstance().getValue("ve_disable_ffmpeg_command", false).booleanValue()) {
            return TEVideoUtils.extractVideo(str, str2);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("extractVideoByCommand... inFile:");
        sb.append(getSafeString(str));
        sb.append(", outFile:");
        sb.append(getSafeString(str2));
        C1765120vvP.LJI("VEUtils", StringBuilderCache.release(sb));
        int iIsCanImport = isCanImport(str);
        if (iIsCanImport != 0) {
            C1765120vvP.LJIIIIZZ("VEUtils", "input file is not supported!");
            return iIsCanImport;
        }
        if (str.contains(" ")) {
            str = str.replace(" ", "\\ ");
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ffmpeg -i ");
        sb2.append(str);
        sb2.append(" -vcodec copy -an ");
        sb2.append(str2);
        return execFFmpegCommand(StringBuilderCache.release(sb2), null);
    }

    public static int getAudioFileInfo(String str, int[] iArr) throws JSONException, IOException, IllegalArgumentException {
        C1763960vtX.LIZJ("iesve_veutils_get_audio_info", 1, null);
        int audioFileInfo = TEVideoUtils.getAudioFileInfo(str, iArr);
        if (str.endsWith(".aac")) {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(str);
            String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 12);
            if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata != null && strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata.startsWith("audio/aac")) {
                C1765120vvP.LJIIIIZZ("VEUtils", "getAudioFileInfo use Android sys to get aac duration because ffmpeg is not accurate");
                iArr[3] = Integer.parseInt(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 9));
            }
            try {
                mediaMetadataRetriever.release();
                return audioFileInfo;
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ve.VEUtils", "gaufii", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return audioFileInfo;
    }

    public static String getFileBestStreamAudio(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        int fileAudio = TEVideoUtils.getFileAudio(str, str2, arrayList, true);
        if (fileAudio != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getFileBestStreamAudio error ");
            sb.append(fileAudio);
            C1765120vvP.LIZJ("VEUtils", StringBuilderCache.release(sb));
            return null;
        }
        if (arrayList.size() > 0) {
            if (arrayList.size() > 1) {
                C1765120vvP.LJIIIIZZ("VEUtils", "getFileBestStreamAudio, find more than one stream");
            }
            return (String) arrayList.get(0);
        }
        C1765120vvP.LIZJ("VEUtils", "getFileBestStreamAudio error, outFiles.size == 0 ");
        return null;
    }

    public static VESize getMaxByRatio(List<VESize> list, VESize.Ratio ratio) {
        VESize vESize = new VESize(0, 0);
        for (VESize vESize2 : list) {
            if (ratio != null) {
                if ((ratio == VESize.Ratio.RATIO_4_3 && vESize2.width * 3 == vESize2.height * 4) || ((ratio == VESize.Ratio.RATIO_16_9 && vESize2.width * 9 == vESize2.height * 16) || (ratio == VESize.Ratio.RATIO_1_1 && vESize2.width == vESize2.height))) {
                    int i = vESize2.width;
                    if (i > vESize.width) {
                        vESize.width = i;
                        vESize.height = vESize2.height;
                    }
                }
            } else {
                int i2 = vESize2.width;
                if (i2 > vESize.width) {
                    vESize.width = i2;
                    vESize.height = vESize2.height;
                }
            }
        }
        return vESize;
    }

    public static String getSizesShortStr(List<VESize> list, int i) {
        StringBuilder sb = new StringBuilder();
        for (VESize vESize : list) {
            if (Math.min(vESize.width, vESize.height) >= i) {
                sb.append(vESize.width);
                sb.append("x");
                sb.append(vESize.height);
                sb.append(',');
            }
        }
        if (sb.length() == 0) {
            return "";
        }
        return sb.substring(0, sb.length() - 1);
    }

    public static int getVideoFileInfo(String str, int[] iArr) throws JSONException {
        C1763960vtX.LIZJ("iesve_veutils_get_video_info", 1, null);
        VEVideoFileInfo vEVideoFileInfo = (VEVideoFileInfo) TEVideoUtils.getVideoFileInfo(str, null);
        if (vEVideoFileInfo == null) {
            C1765120vvP.LIZJ("VEUtils", "getVideoFileInfo2 error!!!");
            return -1;
        }
        switch (Math.min(iArr.length, 12)) {
            case 12:
                iArr[11] = vEVideoFileInfo.bitDepth;
            case 11:
                iArr[10] = vEVideoFileInfo.maxDuration;
            case 10:
                iArr[9] = vEVideoFileInfo.keyFrameCount;
            case 9:
                iArr[8] = vEVideoFileInfo.codec;
            case 8:
                iArr[7] = vEVideoFileInfo.fps;
            case 7:
                iArr[6] = vEVideoFileInfo.bitrate;
            case 4:
            case 5:
            case 6:
                iArr[3] = vEVideoFileInfo.duration;
            case 3:
                iArr[2] = vEVideoFileInfo.rotation;
            case 2:
                iArr[1] = vEVideoFileInfo.height;
            case 1:
                iArr[0] = vEVideoFileInfo.width;
                return 0;
            default:
                return 0;
        }
    }

    public static int reverseAudio(String str, String str2) {
        if (str.contains(" ")) {
            str = str.replace(" ", "\\ ");
        }
        if (VEConfigCenter.getInstance().getValue("ve_disable_ffmpeg_command", false).booleanValue()) {
            return TEVideoUtils.reverseAudio(str, str2);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ffmpeg -i ");
        sb.append(str);
        sb.append(" -af areverse ");
        sb.append(str2);
        return execFFmpegCommand(StringBuilderCache.release(sb), null);
    }

    public static int reverseAudioSafe(String str, String str2) {
        String strReplace = str;
        if (strReplace.contains(" ")) {
            strReplace = strReplace.replace(" ", "\\ ");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strReplace);
        sb.append(".wav");
        String strRelease = StringBuilderCache.release(sb);
        if (VEConfigCenter.getInstance().getValue("ve_disable_ffmpeg_command", false).booleanValue() && TEVideoUtils.transCodeAudio(strReplace, strReplace, -1, -1, -1, "") == 0) {
            return TEVideoUtils.reverseAudio(strReplace, str2);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ffmpeg -i ");
        sb2.append(strReplace);
        sb2.append(" ");
        sb2.append(strRelease);
        int iExecFFmpegCommand = execFFmpegCommand(StringBuilderCache.release(sb2), null);
        if (iExecFFmpegCommand == 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("ffmpeg -i ");
            sb3.append(strRelease);
            sb3.append(" -af areverse ");
            sb3.append(str2);
            return execFFmpegCommand(StringBuilderCache.release(sb3), null);
        }
        return iExecFFmpegCommand;
    }

    public static int convertVideo2Webp(C1765150vvS c1765150vvS, final InterfaceC1765250vvc interfaceC1765250vvc) {
        StringBuilder sb = new StringBuilder("ffmpeg");
        if (c1765150vvS.LIZ.contains(" ")) {
            c1765150vvS.LIZ = c1765150vvS.LIZ.replace(" ", "\\ ");
        }
        if (VEConfigCenter.getInstance().getValue("ve_disable_ffmpeg_command", false).booleanValue()) {
            return TEVideoUtils.convertVideo2Webp(c1765150vvS.LJFF, c1765150vvS.LJI, c1765150vvS.LIZ, c1765150vvS.LIZLLL, c1765150vvS.LJ, c1765150vvS.LIZJ, c1765150vvS.LIZIZ, new TEVideoUtils.ExecuteCommandListener() { // from class: X.0vvY
                @Override // com.ss.android.ttve.nativePort.TEVideoUtils.ExecuteCommandListener
                public final void onProgressChanged(int i) {
                    InterfaceC1765250vvc interfaceC1765250vvc2 = interfaceC1765250vvc;
                    if (interfaceC1765250vvc2 != null) {
                        interfaceC1765250vvc2.onProgressChanged(i);
                    }
                }
            });
        }
        if (c1765150vvS.LJFF > 0 || c1765150vvS.LJI > 0) {
            sb.append(" -accurate_seek -ss ");
            sb.append(ms2TimeFormat(c1765150vvS.LJFF));
            sb.append(" -t ");
            sb.append(ms2TimeFormat(c1765150vvS.LJI));
        }
        sb.append(" -y -i ");
        sb.append(c1765150vvS.LIZ);
        sb.append(" -vf scale=");
        sb.append(c1765150vvS.LIZLLL);
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(c1765150vvS.LJ);
        sb.append(" -r ");
        sb.append(c1765150vvS.LIZJ);
        sb.append(" -loop 0 ");
        sb.append(c1765150vvS.LIZIZ);
        return execFFmpegCommand(sb.toString(), interfaceC1765250vvc);
    }

    public static int convertVideo2Gif(C1765150vvS c1765150vvS, final InterfaceC1765250vvc interfaceC1765250vvc) {
        int iExecFFmpegCommand;
        int width;
        String str;
        if (c1765150vvS.LIZ.contains(" ")) {
            c1765150vvS.LIZ = c1765150vvS.LIZ.replace(" ", "\\ ");
        }
        boolean zBooleanValue = VEConfigCenter.getInstance().getValue("ve_disable_ffmpeg_command", false).booleanValue();
        if (zBooleanValue) {
            iExecFFmpegCommand = TEVideoUtils.generatePalettegen(c1765150vvS.LIZ, c1765150vvS.LIZJ, c1765150vvS.LIZLLL, null);
        } else {
            iExecFFmpegCommand = execFFmpegCommand(String.format(Locale.US, "ffmpeg -y -i %s -vf fps=%d,scale=%d:-1:flags=lanczos,palettegen %s", c1765150vvS.LIZ, Integer.valueOf(c1765150vvS.LIZJ), Integer.valueOf(c1765150vvS.LIZLLL), null), null);
        }
        if (iExecFFmpegCommand != 0) {
            return iExecFFmpegCommand;
        }
        VEVideoFileInfo videoFileInfo = getVideoFileInfo(c1765150vvS.LIZ);
        if (videoFileInfo == null) {
            return -1;
        }
        int i = videoFileInfo.width;
        TEImageFactory.ImageInfo imageInfo = TEImageFactory.getImageInfo(null, null);
        float f = i / 540.0f;
        if (imageInfo != null && imageInfo.getWidth() > 0) {
            width = imageInfo.getWidth();
        } else {
            width = 278;
        }
        int i2 = (int) (width * f);
        if (TextUtils.isEmpty(null)) {
            str = String.format(Locale.US, "ffmpeg -y -i %s -i %s -filter_complex setpts=%f*PTS,fps=%d,scale=%d:-1:flags=lanczos[x];[x][1:v]paletteuse %s", c1765150vvS.LIZ, null, Float.valueOf(0.4f), Integer.valueOf(c1765150vvS.LIZJ), Integer.valueOf(c1765150vvS.LIZLLL), c1765150vvS.LIZIZ);
        } else {
            str = String.format(Locale.US, "ffmpeg -y -i %s -i %s -i %s -filter_complex [1:v]scale=%d:-1[o1];[0:v]setpts=%f*PTS,fps=%d[o0];[o0][o1]overlay=x=%d:y=H-h-%d,scale=%d:-1:flags=lanczos[x];[x][2:v]paletteuse %s", c1765150vvS.LIZ, null, null, Integer.valueOf(i2), Float.valueOf(0.4f), Integer.valueOf(c1765150vvS.LIZJ), 0, 0, Integer.valueOf(c1765150vvS.LIZLLL), c1765150vvS.LIZIZ);
        }
        if (zBooleanValue) {
            int iConvertVideo2Gif = TEVideoUtils.convertVideo2Gif(c1765150vvS.LIZ, null, null, i2, 0.4f, c1765150vvS.LIZJ, 0, 0, c1765150vvS.LIZLLL, c1765150vvS.LIZIZ, new TEVideoUtils.ExecuteCommandListener() { // from class: X.0vvX
                @Override // com.ss.android.ttve.nativePort.TEVideoUtils.ExecuteCommandListener
                public final void onProgressChanged(int i3) {
                    InterfaceC1765250vvc interfaceC1765250vvc2 = interfaceC1765250vvc;
                    if (interfaceC1765250vvc2 != null) {
                        interfaceC1765250vvc2.onProgressChanged(i3);
                    }
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File((String) null));
            return iConvertVideo2Gif;
        }
        int iExecFFmpegCommand2 = execFFmpegCommand(str, interfaceC1765250vvc);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File((String) null));
        return iExecFFmpegCommand2;
    }

    public static int ConvertRGBAToPNG(String str, String str2, Resolution resolution) {
        return ConvertRGBAToIMG(str, str2, resolution, ImgType.Img_png);
    }

    public static int decryptVideo(String str, String str2, String str3) {
        return TEVideoUtils.decryptVideo(str, str2, str3);
    }

    public static int getFileAudio(String str, String str2, ArrayList<String> arrayList) {
        return TEVideoUtils.getFileAudio(str, str2, arrayList, false);
    }

    public static void saveBitmapToPath(Bitmap bitmap, String str, Bitmap.CompressFormat compressFormat) throws Throwable {
        saveBitmapToPath(bitmap, str, compressFormat, 100);
    }

    public static int execFFmpegCommandAndDumpInfo(String str, final InterfaceC1765250vvc interfaceC1765250vvc, InterfaceC1097150eY2 interfaceC1097150eY2) {
        return TEVideoUtils.executeFFmpegCommandAndDumpInfo(str, new TEVideoUtils.ExecuteCommandListener() { // from class: X.0vvW
            @Override // com.ss.android.ttve.nativePort.TEVideoUtils.ExecuteCommandListener
            public final void onProgressChanged(int i) {
                InterfaceC1765250vvc interfaceC1765250vvc2 = interfaceC1765250vvc;
                if (interfaceC1765250vvc2 != null) {
                    interfaceC1765250vvc2.onProgressChanged(i);
                }
            }
        }, new TEVideoUtils.ExecuteCommandAndDumpInfoListener() { // from class: X.0vve
            @Override // com.ss.android.ttve.nativePort.TEVideoUtils.ExecuteCommandAndDumpInfoListener
            public final void updateFFmpegInfo(String str2) {
            }
        });
    }

    public static VEMusicWaveBean getMusicWaveData(String str, int i, int i2) {
        return getMusicWaveData(str, i, i2, 10, 0, 0);
    }

    public static VEMusicWaveBean getResampleMusicWaveData(float[] fArr, int i, int i2) {
        if (fArr.length == 0) {
            return null;
        }
        return TEVideoUtils.getResampleMusicWaveData(fArr, i, i2);
    }

    public static boolean isLivePhotoForJPEGFile(String str, String str2, boolean z) {
        if (z) {
            if (str2 == null) {
                return false;
            }
        } else if (str2 == null) {
            str2 = "";
        }
        return TEVideoUtils.isLivePhotoForJPEGFile(str, str2, z);
    }

    public static boolean saveTexDescToLocal(String str, Bitmap bitmap, VETexDescMidProductListener vETexDescMidProductListener) {
        if (str.isEmpty()) {
            return false;
        }
        return TEVideoUtils.saveTexDescToLocal(str, bitmap, vETexDescMidProductListener);
    }

    public static int isCanTransCode(String str, int i, int i2) {
        int iIsCanTransCode = TEVideoUtils.isCanTransCode(str, i, i2);
        if (iIsCanTransCode != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isCanTransCode not supported!  path=");
            sb.append(getSafeString(str));
            C1765120vvP.LJIIIIZZ("VEUtils", StringBuilderCache.release(sb));
        }
        return iIsCanTransCode;
    }

    public static int mixAudio(ArrayList<String> arrayList, String str, VEMixAudioListener vEMixAudioListener) {
        TEAudioUtilsCallback tEAudioUtilsCallback = new TEAudioUtilsCallback();
        tEAudioUtilsCallback.setListener(vEMixAudioListener);
        int iMixAudio = TEVideoUtils.mixAudio(arrayList, str, tEAudioUtilsCallback);
        C1763970vtY.LJFF(4, iMixAudio, "te_composition_audio_ret");
        C1763970vtY.LJIIIZ(4);
        return iMixAudio;
    }

    public static int setMetaData(String str, String str2, Map<String, String> map) {
        if (!str.isEmpty() && !str2.isEmpty() && !map.isEmpty()) {
            return TEVideoUtils.nativeSetMetaData(str, str2, map);
        }
        C1765120vvP.LIZJ("VEUtils", "path is null or metadata is null");
        return -1;
    }

    public static int mux(String str, String str2, String str3) throws JSONException {
        String str4;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            C1763960vtX.LIZJ("iesve_veutils_combine_audio_and_video_start", 1, null);
            int iMux = TEVideoUtils.mux(str, str2, str3);
            C1755910vgY c1755910vgY = new C1755910vgY();
            if (iMux == 0) {
                str4 = "succ";
            } else {
                str4 = "fail";
            }
            c1755910vgY.LIZJ("iesve_veutils_combine_audio_and_video_finish_result", str4);
            c1755910vgY.LIZJ("iesve_veutils_combine_audio_and_video_finish_reason", "");
            C1763960vtX.LIZJ("iesve_veutils_combine_audio_and_video_finish", 1, c1755910vgY);
            return iMux;
        }
        return -100;
    }

    public static VESize selectBestSize2(List<VESize> list, VESize vESize, VESize.Ratio ratio) {
        ArrayList arrayList = new ArrayList();
        for (VESize vESize2 : list) {
            arrayList.add(new TEFrameSizei(vESize2.width, vESize2.height));
        }
        return selectBestSize(arrayList, vESize, ratio);
    }

    public static int concatRecordData(VERecordData vERecordData, String str, String str2) {
        int size = vERecordData.getSegmentData().size();
        if (size <= 0) {
            C1765120vvP.LIZJ("VEUtils", "frag count is 0");
            return -100;
        }
        String[] strArr = new String[size];
        String[] strArr2 = new String[size];
        long[] jArr = new long[size];
        long[] jArr2 = new long[size];
        int i = 0;
        do {
            strArr[i] = vERecordData.getSegmentData().get(i).mVideo;
            jArr2[i] = vERecordData.getSegmentData().get(i).mVideoLength;
            strArr2[i] = vERecordData.getSegmentData().get(i).mAudio;
            jArr[i] = vERecordData.getSegmentData().get(i).mAudioLength;
            vERecordData.getSegmentData().get(i);
            i++;
        } while (i < size);
        vERecordData.concatVideo = str;
        vERecordData.concatAudio = str2;
        return TEVideoUtils.concatRecordFrag(strArr, jArr2, strArr2, jArr, vERecordData.isUseMusic(), 0, null, null, vERecordData.concatVideo, vERecordData.concatAudio);
    }

    public static int getVideoFrames(String str, int[] iArr, InterfaceC1760420vnp interfaceC1760420vnp) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getVideoFrames... ");
        sb.append(getSafeString(str));
        C1765120vvP.LJI("VEUtils", StringBuilderCache.release(sb));
        TEVideoUtilsCallback tEVideoUtilsCallback = new TEVideoUtilsCallback();
        tEVideoUtilsCallback.setListener(interfaceC1760420vnp);
        C1763960vtX.LIZJ("iesve_veutils_extract_video_frames", 1, null);
        return TEVideoUtils.getVideoFrames(str, iArr, 0, 0, false, (Object) tEVideoUtilsCallback, ROTATE_DEGREE.ROTATE_NONE.ordinal(), false);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0103  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.vesdk.VESize selectBestSize(java.util.List<com.ss.android.ttvecamera.TEFrameSizei> r14, com.ss.android.vesdk.VESize r15, com.ss.android.vesdk.VESize.Ratio r16) {
        /*
            Method dump skipped, instructions count: 412
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.vesdk.VEUtils.selectBestSize(java.util.List, com.ss.android.vesdk.VESize, com.ss.android.vesdk.VESize$Ratio):com.ss.android.vesdk.VESize");
    }

    public static int splitVideo(String str, String[] strArr, int[] iArr, boolean z) {
        return TEVideoUtils.splitVideo(str, strArr, iArr, z);
    }

    public static int trimToDraft(String str, int[] iArr, String str2, int[] iArr2) {
        return TEVideoUtils.trimVideoFile(str, iArr, str2, iArr2);
    }

    public static int ConvertRGBAToIMG(String str, String str2, Resolution resolution, ImgType imgType) {
        return TEVideoUtils.ConverRGBAToIMG(str, str2, resolution.ordinal(), imgType.ordinal());
    }

    public static int convertImage(String str, String str2, ImgType imgType, int i) {
        return resizeImage(str, str2, -1, -1, imgType, i, false);
    }

    public static long createStreamVCHandle(String str, String str2, String str3, OnTEAudioStreamVCDataReceivedListener onTEAudioStreamVCDataReceivedListener) {
        return TEAudioStreamVCUtils.createStreamVCHandle(str, str2, str3, "", onTEAudioStreamVCDataReceivedListener);
    }

    public static int detectAudioMetrics(String str, String str2, String str3, InterfaceC1765290vvg interfaceC1765290vvg) {
        TEAudioMetricsCallback tEAudioMetricsCallback = new TEAudioMetricsCallback();
        tEAudioMetricsCallback.setListener(interfaceC1765290vvg);
        return TEVideoUtils.detectAudioMetrics(str, str2, str3, tEAudioMetricsCallback);
    }

    public static int getQREncodedData(String str, int i, int i2, InterfaceC1756050vgm interfaceC1756050vgm) {
        return TEEffectUtils.getQREncodedData(str, i, i2, null, new TEEffectUtils.QrImageListener() { // from class: X.0vva
            @Override // com.ss.android.ttve.nativePort.TEEffectUtils.QrImageListener
            public final void onData(int[] iArr, int i3, int i4, int i5) {
            }
        });
    }

    public static int transCodeAudio(String str, String str2, int i, int i2) {
        return TEVideoUtils.transCodeAudioFile(str, 0, -1, str2, i, i2, -1);
    }

    public static int convertJpegToMp4(String str, String str2, int i, boolean z) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            return TEVideoUtils.convertJpegToMp4(str, str2, i, z);
        }
        return -100;
    }

    public static int isCanTransCodeWithResult(String str, int i, int i2, String[] strArr) {
        int iIsCanTransCodeWithResult = TEVideoUtils.isCanTransCodeWithResult(str, i, i2, strArr);
        if (iIsCanTransCodeWithResult != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isCanTransCodeWithResult not supported!  path=");
            sb.append(getSafeString(str));
            C1765120vvP.LJIIIIZZ("VEUtils", StringBuilderCache.release(sb));
        }
        return iIsCanTransCodeWithResult;
    }

    public static int cutVideo(String str, String str2, String str3, String str4) {
        String strReplace = str;
        if (strReplace.contains(" ")) {
            strReplace = strReplace.replace(" ", "\\ ");
        }
        if (VEConfigCenter.getInstance().getValue("ve_disable_ffmpeg_command", false).booleanValue()) {
            return TEVideoUtils.cutVideo(strReplace, str2, str3, str4);
        }
        return execFFmpegCommand(O.C("ffmpeg -i ", strReplace, " -ss ", str3, " -t ", str4, " -acodec copy -vcodec copy ", str2), null);
    }

    public static VESize calcTargetRes(int[] iArr, int[] iArr2, ROTATE_DEGREE[] rotate_degreeArr, int i) {
        int length;
        int iMin;
        int iMin2;
        int i2;
        VESize vESize = new VESize(-1, -1);
        if (iArr2 == null || iArr == null || rotate_degreeArr == null || (length = iArr.length) < 1) {
            return vESize;
        }
        float fMax = 0.0f;
        int i3 = 0;
        int iMax = 0;
        int iMax2 = 0;
        do {
            int i4 = iArr2[i3];
            int i5 = iArr[i3];
            ROTATE_DEGREE rotate_degree = rotate_degreeArr[i3];
            if (rotate_degree == ROTATE_DEGREE.ROTATE_90 || rotate_degree == ROTATE_DEGREE.ROTATE_270) {
                i5 = i4;
                i4 = i5;
            }
            fMax = Math.max(fMax, i4 / i5);
            iMax = Math.max(iMax, i5);
            iMax2 = Math.max(iMax2, i4);
            i3++;
        } while (i3 < length);
        if (length != 1) {
            fMax = Math.min(fMax, 1.7777778f);
        }
        if (fMax >= 1.0f) {
            iMin2 = Math.min(iMax, i);
            iMin = (int) (iMin2 * fMax);
        } else {
            iMin = Math.min(iMax2, i);
            iMin2 = (int) (iMin / fMax);
        }
        if (VEConfigCenter.getInstance().getValue("ve_enable_render_encode_resolution_align4", false).booleanValue()) {
            i2 = 4;
        } else {
            i2 = 16;
        }
        int i6 = -i2;
        vESize.width = ((iMin2 + i2) - 1) & i6;
        vESize.height = ((iMin + i2) - 1) & i6;
        return vESize;
    }

    public static int cropAudio(String str, String str2, long j, long j2) {
        if (VEConfigCenter.getInstance().getValue("ve_disable_ffmpeg_command", false).booleanValue()) {
            return TEVideoUtils.cropAudio(str, str2, j, j2);
        }
        StringBuilder sb = new StringBuilder("ffmpeg -i ");
        if (str.contains(" ")) {
            str = str.replace(" ", "\\ ");
        }
        sb.append(str);
        sb.append(" -ss ");
        sb.append(j / 1000);
        sb.append(" -t ");
        sb.append(j2 / 1000);
        sb.append(" -c copy ");
        sb.append(str2);
        C1765120vvP.LJI("VEUtils", sb.toString());
        return execFFmpegCommand(sb.toString(), null);
    }

    public static void dumpNV21(String str, int i, int i2, byte[] bArr) throws IOException {
        YuvImage yuvImage = new YuvImage(bArr, 17, i, i2, null);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        yuvImage.compressToJpeg(new Rect(0, 0, i, i2), 100, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(str);
            fileOutputStream.write(byteArray);
            fileOutputStream.flush();
            fileOutputStream.close();
            byteArrayOutputStream.close();
        } catch (FileNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.VEUtils", "dumpNV21", "java/io/FileNotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        } catch (IOException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.ve.VEUtils", "dumpNV21", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }

    public static TEFrameSizei getFitSize(List<TEFrameSizei> list, VESize vESize, int i, Comparator<TEFrameSizei> comparator) {
        TEFrameSizei tEFrameSizei = new TEFrameSizei(vESize.width, vESize.height);
        TEFrameSizei tEFrameSizei2 = null;
        float f = Float.MAX_VALUE;
        int i2 = UserPublishActiveness.INVALID_VALUE;
        for (TEFrameSizei tEFrameSizei3 : list) {
            if (comparator == null || comparator.compare(tEFrameSizei, tEFrameSizei3) == 0) {
                if (tEFrameSizei3.a == vESize.width && tEFrameSizei3.b == vESize.height) {
                    return new TEFrameSizei(tEFrameSizei3.a, tEFrameSizei3.b);
                }
                VESize fitSize = getFitSize(new VESize(tEFrameSizei3.a, tEFrameSizei3.b), vESize);
                float fAbs = Math.abs(((fitSize.width * 1.0f) / vESize.width) - 1.0f);
                int iAbs = Math.abs((fitSize.height * fitSize.width) - (tEFrameSizei3.a * tEFrameSizei3.b));
                if (fAbs < f || (fAbs == f && iAbs <= i2)) {
                    tEFrameSizei2 = new TEFrameSizei(tEFrameSizei3.a, tEFrameSizei3.b);
                    i2 = iAbs;
                    f = fAbs;
                }
            }
        }
        return tEFrameSizei2;
    }

    public static int curVideo(String str, ArrayList<String> arrayList, ArrayList<String> arrayList2, ArrayList<String> arrayList3) {
        if (arrayList.size() == arrayList2.size() && arrayList.size() == arrayList3.size() && arrayList2.size() == arrayList3.size()) {
            boolean zBooleanValue = VEConfigCenter.getInstance().getValue("ve_disable_ffmpeg_command", false).booleanValue();
            StringBuilder sb = new StringBuilder("ffmpeg -i ");
            if (str.contains(" ")) {
                str = str.replace(" ", "\\ ");
            }
            sb.append(str);
            int iCutVideo = 0;
            for (int i = 0; i < arrayList.size(); i++) {
                sb.append(" -ss ");
                sb.append(arrayList2.get(i));
                sb.append(" -t ");
                sb.append(arrayList3.get(i));
                sb.append(" -acodec copy -vcodec copy ");
                sb.append(arrayList.get(i));
                if (zBooleanValue) {
                    iCutVideo = TEVideoUtils.cutVideo(str, arrayList.get(i), arrayList2.get(i), arrayList3.get(i));
                }
            }
            if (zBooleanValue) {
                return iCutVideo;
            }
            return execFFmpegCommand(sb.toString(), null);
        }
        return -100;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x007c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void saveBitmapToPath(android.graphics.Bitmap r10, java.lang.String r11, android.graphics.Bitmap.CompressFormat r12, int r13) throws java.lang.Throwable {
        /*
            java.lang.String r5 = "1"
            java.lang.String r4 = "java/io/IOException"
            java.lang.String r3 = "sabittpat"
            java.lang.String r2 = "c.s.a.ve.VEUtils"
            java.lang.String r1 = "Bitmap "
            java.lang.String r0 = "saving"
            java.lang.String r0 = O.O.C(r1, r11, r0)
            java.lang.String r7 = "VEUtils"
            X.C1765120vvP.LJI(r7, r0)
            r9 = 0
            java.io.FileOutputStream r8 = new java.io.FileOutputStream     // Catch: java.io.IOException -> L50 java.lang.Throwable -> L95
            r8.<init>(r11)     // Catch: java.io.IOException -> L50 java.lang.Throwable -> L95
            java.io.BufferedOutputStream r6 = new java.io.BufferedOutputStream     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4c
            r6.<init>(r8)     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4c
            r10.compress(r12, r13, r6)     // Catch: java.lang.Throwable -> L46 java.io.IOException -> L48
            r6.flush()     // Catch: java.lang.Throwable -> L46 java.io.IOException -> L48
            r6.close()     // Catch: java.io.IOException -> L2a
            goto L31
        L2a:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L31:
            r8.close()     // Catch: java.io.IOException -> L35
            goto L3c
        L35:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L3c:
            java.lang.String r0 = " saved!"
            java.lang.String r0 = O.O.C(r1, r11, r0)
            X.C1765120vvP.LJI(r7, r0)
            return
        L46:
            r1 = move-exception
            goto L7a
        L48:
            r1 = move-exception
            goto L4e
        L4a:
            r1 = move-exception
            goto L89
        L4c:
            r1 = move-exception
            r6 = r9
        L4e:
            r9 = r8
            goto L52
        L50:
            r1 = move-exception
            r6 = r9
        L52:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r4, r5)     // Catch: java.lang.Throwable -> L78
            java.lang.String r0 = "Error when saving bitmap..."
            X.C1765120vvP.LIZJ(r7, r0)     // Catch: java.lang.Throwable -> L78
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)     // Catch: java.lang.Throwable -> L78
            if (r6 == 0) goto L6a
            r6.close()     // Catch: java.io.IOException -> L63
            goto L6a
        L63:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L6a:
            if (r9 == 0) goto L77
            r9.close()     // Catch: java.io.IOException -> L70
            return
        L70:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L77:
            return
        L78:
            r1 = move-exception
            r8 = r9
        L7a:
            if (r6 == 0) goto L87
            r6.close()     // Catch: java.io.IOException -> L80
            goto L87
        L80:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L87:
            if (r8 == 0) goto L96
        L89:
            r8.close()     // Catch: java.io.IOException -> L8d
            throw r1
        L8d:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            throw r1
        L95:
            r1 = move-exception
        L96:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.vesdk.VEUtils.saveBitmapToPath(android.graphics.Bitmap, java.lang.String, android.graphics.Bitmap$CompressFormat, int):void");
    }

    public static VERTAudioWaveformMgr createRTAudioWaveformMgr(int i, int i2, int i3, float f, int i4) {
        return new VERTAudioWaveformMgr(i, i2, i3, f, i4);
    }

    public static long createStreamVCHandle(String str, String str2, String str3, String str4, OnTEAudioStreamVCDataReceivedListener onTEAudioStreamVCDataReceivedListener) {
        return TEAudioStreamVCUtils.createStreamVCHandle(str, str2, str3, str4, onTEAudioStreamVCDataReceivedListener);
    }

    public static int findAudioSegmentStartTimeInOrigin(String str, int i, String str2, int i2, int i3) {
        return TEVideoUtils.findAudioSegmentStartTimeInOrigin(str, i, str2, i2, i3);
    }

    public static void setVEMetadataReadAllowlistConfig(boolean z, boolean z2, String str, String str2, VEMetadataCheckCallBack vEMetadataCheckCallBack) {
        if (vEMetadataCheckCallBack == null) {
            return;
        }
        TEVideoUtils.nativeSetVEMetadataReadAllowlistConfig(z, z2, str, str2, vEMetadataCheckCallBack);
    }

    public static void setVEMetadataWriteAllowlistConfig(boolean z, boolean z2, String str, String str2, VEMetadataCheckCallBack vEMetadataCheckCallBack) {
        if (vEMetadataCheckCallBack == null) {
            return;
        }
        TEVideoUtils.nativeSetVEMetadataWriteAllowlistConfig(z, z2, str, str2, vEMetadataCheckCallBack);
    }

    public static int getAudioFromRecordData(String str, VERecordData vERecordData, int i, int i2, int i3) {
        return getAudioFromRecordData(str, vERecordData, i, i2, i3, CompatibleMode.Legacy);
    }

    public static int getImageThumb(String str, int i, int i2, boolean z, InterfaceC1760420vnp interfaceC1760420vnp) {
        TEVideoUtilsCallback tEVideoUtilsCallback = new TEVideoUtilsCallback();
        tEVideoUtilsCallback.setListener(interfaceC1760420vnp);
        return TEVideoUtils.getImageThumb(str, i, i2, z, tEVideoUtilsCallback);
    }

    public static Bitmap getVideoFrame(String str, int i, int i2, int i3, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getVideoFrameWithBitmap...");
        sb.append(str);
        C1765120vvP.LJI("VEUtils", StringBuilderCache.release(sb));
        return TEVideoUtils.getVideoFrame(str, i, i2, i3, z);
    }

    public static int initStreamVCTotalFile(long j, String[] strArr, long[] jArr, long[] jArr2, String str) {
        if (j == -1) {
            C1765120vvP.LIZJ("VEUtils", "initStreamVCTotalFile handle is -1");
            return -1;
        }
        return TEAudioStreamVCUtils.initStreamVCTotalFile(j, strArr, jArr, jArr2, str);
    }

    public static int startStreamVCProcess(long j, String str, String str2, long j2, long j3) {
        if (j == -1) {
            C1765120vvP.LIZJ("VEUtils", "startStreamVCProcess handle is -1");
            return -1;
        }
        return TEAudioStreamVCUtils.startStreamVCProcess(j, str, str2, j2, j3);
    }

    public static VEMusicWaveBean getMusicWaveData(String str, int i, int i2, int i3, int i4) {
        return getMusicWaveData(str, i, i2, 10, i3, i4);
    }

    public static int concatJpegWithMp4(String str, String str2, String str3, int i, boolean z) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && i >= 33) {
            int iConvertJpegToMp4 = convertJpegToMp4(str, str3, i, z);
            if (iConvertJpegToMp4 != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("concatJpegWithMp4 error, convert failed ");
                sb.append(iConvertJpegToMp4);
                C1765120vvP.LIZJ("VEUtils", StringBuilderCache.release(sb));
                return iConvertJpegToMp4;
            }
            int iConcatVideo = concatVideo(new String[]{str3, str2}, str3);
            if (iConcatVideo != 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("concatJpegWithMp4 error, concatVideo failed ");
                sb2.append(iConcatVideo);
                C1765120vvP.LIZJ("VEUtils", StringBuilderCache.release(sb2));
            }
            return iConcatVideo;
        }
        return -100;
    }

    public static VEMVAudioAlgorithmResult getAudioBeatAlgorithmResult(String str, String str2, int i, int i2, int i3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getAudioBeatAlgorithmResult trimIn ");
        sb.append(i);
        sb.append(", trimOut ");
        sb.append(i2);
        sb.append(", mvTime ");
        sb.append(i3);
        C1765120vvP.LIZJ("VEUtils", StringBuilderCache.release(sb));
        VEMVAudioAlgorithmResult vEMVAudioAlgorithmResult = (VEMVAudioAlgorithmResult) TEVideoUtils.getAudioAlgorithmResult(str, str2, i, i2);
        vEMVAudioAlgorithmResult.resizeBeatTrackingNum(i2 - i, i3);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getAudioBeatAlgorithmResult time = ");
        sb2.append(Arrays.toString(vEMVAudioAlgorithmResult.bitsTime));
        C1765120vvP.LIZ("VEUtils", StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("getAudioBeatAlgorithmResult value = ");
        sb3.append(Arrays.toString(vEMVAudioAlgorithmResult.bitsValue));
        C1765120vvP.LIZ("VEUtils", StringBuilderCache.release(sb3));
        return vEMVAudioAlgorithmResult;
    }

    public static int saveCompressedImage(String str, String str2, int i, int i2, int i3) throws Throwable {
        boolean z;
        String strRelease;
        Bitmap.CompressFormat compressFormat;
        if (i > 0 && i2 > 0) {
            z = false;
        } else {
            z = true;
        }
        Bitmap bitmapLoadBitmap = BitmapLoader.loadBitmap(str, i, i2, BitmapLoader.ImageRotation.INVALID, true, true, z);
        if (bitmapLoadBitmap != null) {
            if (i3 == 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str2);
                sb.append("0.png");
                strRelease = StringBuilderCache.release(sb);
                compressFormat = Bitmap.CompressFormat.PNG;
            } else if (i3 == 1) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str2);
                sb2.append("0.jpeg");
                strRelease = StringBuilderCache.release(sb2);
                compressFormat = Bitmap.CompressFormat.JPEG;
            } else {
                C1765120vvP.LIZJ("VEUtils", "Target format is wrongly configured, generate compressed image failed!");
                return 1;
            }
            saveBitmapToPath(bitmapLoadBitmap, strRelease, compressFormat);
            return 0;
        }
        C1765120vvP.LIZJ("VEUtils", "Bitmap is empty, generate compressed image failed!");
        return 1;
    }

    public static int transCodeAudio(String str, String str2, int i, int i2, int i3) {
        String strReplace = str;
        if (VEConfigCenter.getInstance().getValue("ve_disable_ffmpeg_command", false).booleanValue()) {
            return TEVideoUtils.transCodeAudio(strReplace, str2, i, i2, i3, "");
        }
        StringBuilder sb = new StringBuilder("ffmpeg -i ");
        if (strReplace.contains(" ")) {
            strReplace = strReplace.replace(" ", "\\ ");
        }
        sb.append(strReplace);
        if (i != -1) {
            sb.append(" -ac ");
            sb.append(i);
        }
        if (i2 != -1) {
            sb.append(" -ab ");
            sb.append(i2);
        }
        if (i3 != -1) {
            sb.append(" -ar ");
            sb.append(i3);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(" ");
        sb2.append(str2);
        sb.append(StringBuilderCache.release(sb2));
        C1765120vvP.LJI("VEUtils", sb.toString());
        return execFFmpegCommand(sb.toString(), null);
    }

    public static VEMusicWaveBean getMusicWaveData(String str, int i, int i2, int i3, int i4, int i5) {
        if (i == 0) {
            i = C1765080vvL.LIZ;
        }
        VEMusicWaveBean audioWaveData = TEVideoUtils.getAudioWaveData(str, i, i2, i3, i4, i5);
        if (audioWaveData == null || audioWaveData.getWaveBean().length == 0) {
            return null;
        }
        return audioWaveData;
    }

    public static int resizeBitmap(Bitmap bitmap, String str, int i, int i2, ImgType imgType, int i3) {
        if (bitmap != null && !bitmap.isRecycled()) {
            return TEVideoUtils.resizeBitmap(bitmap, str, i, i2, imgType.ordinal(), i3);
        }
        C1765120vvP.LJIIIIZZ("VEUtils", "bitmap is invalid.");
        return -1;
    }

    public static int getVideoFrames3(String str, int[] iArr, int i, int i2, boolean z, InterfaceC1760420vnp interfaceC1760420vnp) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getVideoFrames3... ");
        sb.append(getSafeString(str));
        C1765120vvP.LJI("VEUtils", StringBuilderCache.release(sb));
        TEVideoUtilsCallback tEVideoUtilsCallback = new TEVideoUtilsCallback();
        tEVideoUtilsCallback.setListener(interfaceC1760420vnp);
        C1763960vtX.LIZJ("iesve_veutils_extract_video_frames", 1, null);
        return TEVideoUtils.getVideoFrames3(str, iArr, i, i2, z, tEVideoUtilsCallback);
    }

    public static int getVideoFramesByHWCodec(String str, int[] iArr, int i, int i2, boolean z, InterfaceC1760420vnp interfaceC1760420vnp) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getVideoFramesByHWCodec... ");
        sb.append(getSafeString(str));
        C1765120vvP.LJI("VEUtils", StringBuilderCache.release(sb));
        TEVideoUtilsCallback tEVideoUtilsCallback = new TEVideoUtilsCallback();
        tEVideoUtilsCallback.setListener(interfaceC1760420vnp);
        return TEVideoUtils.getVideoFrames(str, iArr, i, i2, z, (Object) tEVideoUtilsCallback, 0, true);
    }

    public static int transCodeAudio(String str, String str2, float f, int i, int i2, int i3) {
        return detachAudioFromVideos(str, new String[]{str2}, new long[]{-1}, new long[]{-1}, new long[]{-1}, new long[]{-1}, -1L, -1L, new float[]{f}, i, i2, i3, CompatibleMode.Legacy);
    }

    public static int getVideoFrames2(String str, int[] iArr, int i, int i2, boolean z, InterfaceC1760420vnp interfaceC1760420vnp) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getVideoFrames2...");
        sb.append(getSafeString(str));
        sb.append(", widht: ");
        sb.append(i);
        sb.append(", height: ");
        sb.append(i2);
        sb.append(", isRough: ");
        sb.append(z);
        C1765120vvP.LJI("VEUtils", StringBuilderCache.release(sb));
        TEVideoUtilsCallback tEVideoUtilsCallback = new TEVideoUtilsCallback();
        tEVideoUtilsCallback.setListener(interfaceC1760420vnp);
        C1763960vtX.LIZJ("iesve_veutils_extract_video_frames", 1, null);
        return TEVideoUtils.getVideoFrames2(str, iArr, i, i2, z, tEVideoUtilsCallback);
    }

    public static int getVideoThumb(VERecordData vERecordData, int i, int i2, int i3, boolean z, InterfaceC1760420vnp interfaceC1760420vnp) {
        ROTATE_DEGREE rotate_degree = ROTATE_DEGREE.ROTATE_NONE;
        String str = "";
        int i4 = 0;
        int iMin = 0;
        for (VERecordData.VERecordSegmentData vERecordSegmentData : vERecordData.getSegmentData()) {
            if (vERecordSegmentData.mEnable) {
                str = vERecordSegmentData.mVideo;
                rotate_degree = vERecordSegmentData.mRotate;
                int cutTrimOut = (int) ((vERecordSegmentData.getCutTrimOut() - vERecordSegmentData.getCutTrimIn()) / 1000);
                iMin = Math.min(cutTrimOut, ((int) (vERecordSegmentData.getCutTrimIn() / 1000)) + (i - i4));
                if (i >= i4 && i <= i4 + cutTrimOut) {
                    break;
                }
                i4 += cutTrimOut;
            }
        }
        if (!TextUtils.isEmpty(str) && iMin >= 0) {
            return getVideoFrames(str, new int[]{iMin}, i2, i3, z, interfaceC1760420vnp, rotate_degree);
        }
        C1765120vvP.LIZJ("VEUtils", "Timestamp is not in the valid time range!");
        return -100;
    }

    public static int transCodeAudio(String str, int i, int i2, String str2, int i3, int i4) throws JSONException {
        int iTransCodeAudioFile = TEVideoUtils.transCodeAudioFile(str, i, i2, str2, i3, i4, -1);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, iTransCodeAudioFile);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.VEUtils", "transCodeAudio", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (VEConfigCenter.getInstance().getValue("ve_enable_report_business", false).booleanValue()) {
            C1765520vw3.onEvent("vesdk_editor_get_audio_frame", jSONObject, "performance", false, true);
            return iTransCodeAudioFile;
        }
        C1765520vw3.onEvent("vesdk_editor_get_audio_frame", jSONObject, "performance");
        return iTransCodeAudioFile;
    }

    public static int getAudioFromRecordData(String str, VERecordData vERecordData, int i, int i2, int i3, CompatibleMode compatibleMode) {
        if (vERecordData != null && vERecordData.getSegmentData().size() > 0) {
            int size = vERecordData.getSegmentData().size();
            String[] strArr = new String[size];
            long[] jArr = new long[size];
            long[] jArr2 = new long[size];
            long[] jArr3 = new long[size];
            long[] jArr4 = new long[size];
            float[] fArr = new float[size];
            int i4 = 0;
            long j = 0;
            for (VERecordData.VERecordSegmentData vERecordSegmentData : vERecordData.getSegmentData()) {
                if (vERecordSegmentData.mEnable) {
                    strArr[i4] = vERecordSegmentData.mAudio;
                    jArr[i4] = (int) (vERecordSegmentData.getCutTrimIn() / 1000);
                    jArr2[i4] = (int) (vERecordSegmentData.getCutTrimOut() / 1000);
                    float f = vERecordSegmentData.mSpeed;
                    fArr[i4] = f;
                    jArr3[i4] = (int) (jArr[i4] * f);
                    long j2 = (int) (jArr2[i4] * f);
                    jArr4[i4] = j2;
                    j += j2 - jArr3[i4];
                    i4++;
                }
            }
            if (i4 == 0) {
                C1765120vvP.LIZJ("VEUtils", "getAudioFromRecordData There are no valid clips!");
                return -100;
            }
            return detachAudioFromVideos(str, (String[]) Arrays.copyOf(strArr, i4), Arrays.copyOf(jArr3, i4), Arrays.copyOf(jArr4, i4), 0L, j, Arrays.copyOf(fArr, i4), i, i2, i3, compatibleMode);
        }
        C1765120vvP.LIZJ("VEUtils", "Get AudioFromRecordData parameter error!");
        return -100;
    }

    public static int transCodeAudio(String str, String str2, int i, int i2, int i3, String str3) {
        if (VEConfigCenter.getInstance().getValue("ve_disable_ffmpeg_command", false).booleanValue()) {
            return TEVideoUtils.transCodeAudio(str, str2, i, i2, i3, str3);
        }
        StringBuilder sb = new StringBuilder("ffmpeg -i ");
        if (str.contains(" ")) {
            str = str.replace(" ", "\\ ");
        }
        sb.append(str);
        if (i != -1) {
            sb.append(" -ac ");
            sb.append(i);
        }
        if (i2 != -1) {
            sb.append(" -ab ");
            sb.append(i2);
        }
        if (i3 != -1) {
            sb.append(" -ar ");
            sb.append(i3);
        }
        sb.append(" -acodec ");
        sb.append(str3);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(" ");
        sb2.append(str2);
        sb.append(StringBuilderCache.release(sb2));
        C1765120vvP.LJI("VEUtils", sb.toString());
        return execFFmpegCommand(sb.toString(), null);
    }

    public static int getVideoFrames(String str, int[] iArr, int i, int i2, boolean z, InterfaceC1760420vnp interfaceC1760420vnp) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getVideoFrames... ");
        sb.append(getSafeString(str));
        C1765120vvP.LJI("VEUtils", StringBuilderCache.release(sb));
        return getVideoFrames(str, iArr, i, i2, z, interfaceC1760420vnp, ROTATE_DEGREE.ROTATE_NONE);
    }

    public static VETransformResult nativeTransformToIFrameAllStrategy(String str, int i, int i2, int i3, float f, float f2, float f3) {
        return TEVideoUtils.nativeTransformToIFrameAllStrategy(str, i, i2, i3, f, f2, f3);
    }

    public static int processAudioTuning(String[] strArr, int[] iArr, int[] iArr2, float f, float f2, String str, String str2) {
        return TEVideoUtils.processAudioTuning(strArr, iArr, iArr2, f, f2, str, str2);
    }

    public static int getVideoFrames(String str, int[] iArr, int i, int i2, boolean z, boolean z2, InterfaceC1760420vnp interfaceC1760420vnp) {
        return getVideoFrames(str, iArr, i, i2, z, z2, interfaceC1760420vnp, true);
    }

    public static int resizeImage(String str, String str2, int i, int i2, ImgType imgType, int i3, boolean z) {
        return TEVideoUtils.resizeImage(str, str2, i, i2, imgType.ordinal(), i3, z);
    }

    public static int getVideoFrameData(String str, int i, int i2, int i3, int i4, TEVideoUtils.FrameDataType frameDataType, VEFrameDataAvailableListerner vEFrameDataAvailableListerner) {
        TEVideoUtilsCallback tEVideoUtilsCallback = new TEVideoUtilsCallback();
        tEVideoUtilsCallback.setFrameDataListener(vEFrameDataAvailableListerner);
        return TEVideoUtils.getVideoFrameData(str, i, i2, i3, i4, frameDataType, tEVideoUtilsCallback);
    }

    public static int getVideoFrames(String str, int[] iArr, int i, int i2, boolean z, InterfaceC1760420vnp interfaceC1760420vnp, ROTATE_DEGREE rotate_degree) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getVideoFrames... ");
        sb.append(getSafeString(str));
        C1765120vvP.LJI("VEUtils", StringBuilderCache.release(sb));
        TEVideoUtilsCallback tEVideoUtilsCallback = new TEVideoUtilsCallback();
        tEVideoUtilsCallback.setListener(interfaceC1760420vnp);
        C1763960vtX.LIZJ("iesve_veutils_extract_video_frames", 1, null);
        return TEVideoUtils.getVideoFrames(str, iArr, i, i2, z, (Object) tEVideoUtilsCallback, rotate_degree.ordinal(), false);
    }

    public static int concat(AbstractC1757240vih abstractC1757240vih, boolean z, int i, String str, String str2, InterfaceC1756330vhE interfaceC1756330vhE, int i2) throws IOException {
        try {
            abstractC1757240vih.LIZIZ();
            abstractC1757240vih.LIZ();
            String strLIZLLL = abstractC1757240vih.LIZLLL();
            String strLIZJ = abstractC1757240vih.LIZJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLIZLLL);
            sb.append(".tmp");
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strLIZJ);
            sb2.append(".tmp");
            String strRelease2 = StringBuilderCache.release(sb2);
            VEFileUtils.deleteFile(strRelease);
            VEFileUtils.deleteFile(strRelease2);
            VEFileUtils.renameFile(strLIZLLL, strRelease);
            VEFileUtils.renameFile(strLIZJ, strRelease2);
            VERecordData vERecordDataCreate = VERecordData.create(abstractC1757240vih, z);
            if (vERecordDataCreate == null) {
                return -100;
            }
            int size = vERecordDataCreate.getSegmentData().size();
            int i3 = 0;
            if (size <= 0) {
                C1765120vvP.LIZJ("VEUtils", "frag count is 0");
                C1763970vtY.LJFF(0, -100L, "te_record_concat_ret");
                return -100;
            }
            System.currentTimeMillis();
            String[] strArr = new String[size];
            String[] strArr2 = new String[size];
            long[] jArr = new long[size];
            long[] jArr2 = new long[size];
            do {
                strArr[i3] = vERecordDataCreate.getSegmentData().get(i3).mVideo;
                jArr2[i3] = vERecordDataCreate.getSegmentData().get(i3).mVideoLength;
                strArr2[i3] = vERecordDataCreate.getSegmentData().get(i3).mAudio;
                jArr[i3] = vERecordDataCreate.getSegmentData().get(i3).mAudioLength;
                vERecordDataCreate.getSegmentData().get(i3);
                i3++;
            } while (i3 < size);
            vERecordDataCreate.concatVideo = strLIZLLL;
            vERecordDataCreate.concatAudio = strLIZJ;
            int iConcatRecordFrag = TEVideoUtils.concatRecordFrag(strArr, jArr2, strArr2, jArr, vERecordDataCreate.isUseMusic(), i, str, str2, vERecordDataCreate.concatVideo, vERecordDataCreate.concatAudio);
            if (!VEFileUtils.exists(strLIZLLL) && VEFileUtils.exists(strRelease)) {
                VEFileUtils.renameFile(strRelease, strLIZLLL);
                if (!VEFileUtils.exists(strLIZJ) && VEFileUtils.exists(strRelease2)) {
                    VEFileUtils.renameFile(strRelease2, strLIZJ);
                }
                C1766350vxO.LIZLLL("VEUtils", "Concat failed. Restore concat file.");
            }
            if (interfaceC1756330vhE != null) {
                interfaceC1756330vhE.LIZ(iConcatRecordFrag, strLIZLLL, strLIZJ);
            }
            return iConcatRecordFrag;
        } catch (VEException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.VEUtils", "concat", "com/ss/android/vesdk/VEException", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("No need to concat because: ");
            sb3.append(e.getMsgDes());
            C1766350vxO.LIZIZ("VEUtils", StringBuilderCache.release(sb3));
            return -100;
        }
    }

    public static int getMusicWaveDataAsync(String str, int i, TEAudioWavePointReceivedListener tEAudioWavePointReceivedListener, String str2, int i2, int i3, int i4, int i5) {
        return TEVideoUtils.getAudioWaveDataAsync(str, i, tEAudioWavePointReceivedListener, str2, i2, i3, i4, i5);
    }

    public static int resizeRGBAImage(String str, int i, int i2, String str2, int i3, int i4, ImgType imgType, int i5) {
        return TEVideoUtils.resizeRGBAImage(str, i, i2, str2, i3, i4, imgType.ordinal(), i5);
    }

    public static int concatRecordFrag(String[] strArr, String[] strArr2, boolean z, int i, String str, String str2, String str3, String str4) {
        long[] jArr = new long[strArr.length];
        Arrays.fill(jArr, -1L);
        long[] jArr2 = new long[strArr2.length];
        Arrays.fill(jArr2, -1L);
        return concatRecordFrag(strArr, jArr, strArr2, jArr2, z, i, str, str2, str3, str4);
    }

    public static int getVideoThumb(String str, int i, InterfaceC1760420vnp interfaceC1760420vnp, boolean z, int i2, int i3, long j, int i4) throws JSONException {
        TEVideoUtilsCallback tEVideoUtilsCallback = new TEVideoUtilsCallback();
        tEVideoUtilsCallback.setListener(interfaceC1760420vnp);
        C1763960vtX.LIZJ("iesve_veutils_extract_video_thumb", 1, null);
        return TEVideoUtils.getVideoThumb(str, i, tEVideoUtilsCallback, z, i2, i3, j, i4);
    }

    public static int getVideoFrames(String str, int[] iArr, int i, int i2, boolean z, boolean z2, InterfaceC1760420vnp interfaceC1760420vnp, boolean z3) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getVideoFrames... ");
        sb.append(getSafeString(str));
        C1765120vvP.LJI("VEUtils", StringBuilderCache.release(sb));
        TEVideoUtilsCallback tEVideoUtilsCallback = new TEVideoUtilsCallback();
        tEVideoUtilsCallback.setListener(interfaceC1760420vnp);
        C1763960vtX.LIZJ("iesve_veutils_extract_video_frames", 1, null);
        return TEVideoUtils.getVideoFrames(str, iArr, i, i2, z, z2, tEVideoUtilsCallback, z3);
    }

    public static int saveVideoFrames(String str, int[] iArr, int i, int i2, boolean z, String str2, String str3, int i3) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append(str3);
        int iSaveVideoFrames = TEVideoUtils.saveVideoFrames(str, iArr, i, i2, z, StringBuilderCache.release(sb), i3, 70);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, iSaveVideoFrames);
            jSONObject.put("has_effect", 0);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.VEUtils", "saveVideoFrames", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C1765520vw3.onEvent("vesdk_editor_get_frame", jSONObject, "performance");
        return iSaveVideoFrames;
    }

    public static int getVideoFrames(String str, int[] iArr, int i, int i2, boolean z, boolean z2, int i3, boolean z3, InterfaceC1760420vnp interfaceC1760420vnp) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getVideoFrames... ");
        sb.append(getSafeString(str));
        C1765120vvP.LJI("VEUtils", StringBuilderCache.release(sb));
        return TEVideoUtils.getVideoFramesMore(str, iArr, i, i2, z, z2, i3, z3, interfaceC1760420vnp);
    }

    public static int saveVideoFrames(String str, int[] iArr, int i, int i2, boolean z, String str2, String str3, int i3, int i4) throws Throwable {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append(str3);
        int iSaveVideoFrames = TEVideoUtils.saveVideoFrames(str, iArr, i, i2, z, StringBuilderCache.release(sb), i3, i4);
        if (iSaveVideoFrames != 0 && getFileType(str) == AVFileType.type_Image.getValue()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str2);
            sb2.append(str3);
            iSaveVideoFrames = saveCompressedImage(str, StringBuilderCache.release(sb2), i, i2, i3);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, iSaveVideoFrames);
            jSONObject.put("has_effect", 0);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.VEUtils", "saveVideoFrames", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C1765520vw3.onEvent("vesdk_editor_get_frame", jSONObject, "performance");
        return iSaveVideoFrames;
    }

    public static int detachAudioFromVideos(String str, String[] strArr, long[] jArr, long[] jArr2, long j, long j2, float[] fArr, int i, int i2, int i3) {
        return detachAudioFromVideos(str, strArr, jArr, jArr2, j, j2, fArr, i, i2, i3, CompatibleMode.Legacy);
    }

    public static int concatRecordFrag(String[] strArr, long[] jArr, String[] strArr2, long[] jArr2, boolean z, int i, String str, String str2, String str3, String str4) {
        for (String str5 : strArr) {
            if (!new File(str5).exists()) {
                return -114;
            }
        }
        for (String str6 : strArr2) {
            if (!new File(str6).exists()) {
                return -114;
            }
        }
        return TEVideoUtils.concatRecordFrag(strArr, jArr, strArr2, jArr2, z, i, str, str2, str3, str4);
    }

    public static int detachAudioFromVideos(String str, String[] strArr, long[] jArr, long[] jArr2, long j, long j2, float[] fArr, int i, int i2, int i3, CompatibleMode compatibleMode) {
        long[] jArr3 = new long[jArr.length];
        long[] jArr4 = new long[jArr.length];
        Arrays.fill(jArr3, -1L);
        Arrays.fill(jArr4, -1L);
        return detachAudioFromVideos(str, strArr, jArr, jArr2, jArr3, jArr4, j, j2, fArr, i, i2, i3, compatibleMode);
    }

    public static int detachAudioFromVideosCallback(String str, VEDetachAudioStreamListener vEDetachAudioStreamListener, String[] strArr, long[] jArr, long[] jArr2, long j, long j2, float[] fArr, int i, int i2, int i3) {
        long[] jArr3 = new long[jArr.length];
        long[] jArr4 = new long[jArr.length];
        Arrays.fill(jArr3, -1L);
        Arrays.fill(jArr4, -1L);
        return detachAudioFromVideosCallback(str, vEDetachAudioStreamListener, strArr, jArr, jArr2, jArr3, jArr4, j, j2, fArr, i, i2, i3);
    }

    public static int detachAudioFromVideosCallback(String str, VEDetachAudioStreamListener vEDetachAudioStreamListener, String[] strArr, long[] jArr, long[] jArr2, long[] jArr3, long[] jArr4, long j, long j2, float[] fArr, int i, int i2, int i3) throws JSONException {
        int iDetachAudioFromVideosCallback = TEVideoUtils.detachAudioFromVideosCallback(str, vEDetachAudioStreamListener, strArr, jArr, jArr2, jArr3, jArr4, j, j2, fArr, i, i2, i3);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, iDetachAudioFromVideosCallback);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.VEUtils", "detachAudioFromVideosCallback", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (VEConfigCenter.getInstance().getValue("ve_enable_report_business", false).booleanValue()) {
            C1765520vw3.onEvent("vesdk_editor_get_audio_frame", jSONObject, "performance", false, true);
            return iDetachAudioFromVideosCallback;
        }
        C1765520vw3.onEvent("vesdk_editor_get_audio_frame", jSONObject, "performance");
        return iDetachAudioFromVideosCallback;
    }

    public static int detachAudioFromVideos(String str, String[] strArr, long[] jArr, long[] jArr2, long[] jArr3, long[] jArr4, long j, long j2, float[] fArr, int i, int i2, int i3, CompatibleMode compatibleMode) throws JSONException {
        int iDetachAudioFromVideos = TEVideoUtils.detachAudioFromVideos(str, strArr, jArr, jArr2, jArr3, jArr4, j, j2, fArr, i, i2, i3, compatibleMode.ordinal());
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, iDetachAudioFromVideos);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.VEUtils", "detachAudioFromVideos", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (VEConfigCenter.getInstance().getValue("ve_enable_report_business", false).booleanValue()) {
            C1765520vw3.onEvent("vesdk_editor_get_audio_frame", jSONObject, "performance", false, true);
            return iDetachAudioFromVideos;
        }
        C1765520vw3.onEvent("vesdk_editor_get_audio_frame", jSONObject, "performance");
        return iDetachAudioFromVideos;
    }
}
