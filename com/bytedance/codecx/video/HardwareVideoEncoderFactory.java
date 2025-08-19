package com.bytedance.codecx.video;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import com.bytedance.codecx.base.CodecXDeviceInfoAndroid;
import com.bytedance.codecx.base.CodecXLogging;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import java.util.ArrayList;

/* loaded from: classes43.dex */
public class HardwareVideoEncoderFactory {

    /* renamed from: com.bytedance.codecx.video.HardwareVideoEncoderFactory$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$bytedance$codecx$video$CodecXVideoCodecStandard;

        static {
            int[] iArr = new int[CodecXVideoCodecStandard.values().length];
            $SwitchMap$com$bytedance$codecx$video$CodecXVideoCodecStandard = iArr;
            try {
                iArr[CodecXVideoCodecStandard.H264.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.codecx.vi.HardwareVideoEncoderFactory$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$codecx$video$CodecXVideoCodecStandard[CodecXVideoCodecStandard.ByteVC1.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.codecx.vi.HardwareVideoEncoderFactory$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$codecx$video$CodecXVideoCodecStandard[CodecXVideoCodecStandard.VP8.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.codecx.vi.HardwareVideoEncoderFactory$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$codecx$video$CodecXVideoCodecStandard[CodecXVideoCodecStandard.VP9.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.b.codecx.vi.HardwareVideoEncoderFactory$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    public static CodecXVideoCodecDesc[] getSupportedCodecs() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        CodecXVideoCodecStandard[] codecXVideoCodecStandardArr = {CodecXVideoCodecStandard.ByteVC1, CodecXVideoCodecStandard.H264, CodecXVideoCodecStandard.VP8};
        do {
            CodecXVideoCodecStandard codecXVideoCodecStandard = codecXVideoCodecStandardArr[i];
            MediaCodecInfo mediaCodecInfoFindCodecForType = findCodecForType(codecXVideoCodecStandard);
            if (mediaCodecInfoFindCodecForType != null) {
                if (codecXVideoCodecStandard == CodecXVideoCodecStandard.ByteVC1 && isSupportedCodec(mediaCodecInfoFindCodecForType, codecXVideoCodecStandard)) {
                    arrayList.add(new CodecXVideoCodecDesc(codecXVideoCodecStandard, CodecXVideoCodecProfile.ByteVC1ProfileMain));
                }
                if (codecXVideoCodecStandard == CodecXVideoCodecStandard.H264) {
                    if (isH264HighProfileSupported(mediaCodecInfoFindCodecForType)) {
                        arrayList.add(new CodecXVideoCodecDesc(codecXVideoCodecStandard, CodecXVideoCodecProfile.ProfileHigh));
                    }
                    arrayList.add(new CodecXVideoCodecDesc(codecXVideoCodecStandard, CodecXVideoCodecProfile.ProfileBaseline));
                }
                if (codecXVideoCodecStandard == CodecXVideoCodecStandard.VP8) {
                    arrayList.add(new CodecXVideoCodecDesc(codecXVideoCodecStandard, CodecXVideoCodecProfile.VP8ProfileMain));
                }
            }
            i++;
        } while (i < 3);
        return (CodecXVideoCodecDesc[]) arrayList.toArray(new CodecXVideoCodecDesc[arrayList.size()]);
    }

    public static boolean isHardwareSupportedInCurrentSdkByteVC1(MediaCodecInfo mediaCodecInfo) {
        String name = mediaCodecInfo.getName();
        if (name.startsWith("OMX.qcom.")) {
            return true;
        }
        name.startsWith("OMX.Exynos.");
        return true;
    }

    public static boolean isHardwareSupportedInCurrentSdkH264(MediaCodecInfo mediaCodecInfo) {
        String name = mediaCodecInfo.getName();
        if (name.startsWith("OMX.qcom.") || name.startsWith("OMX.sprd.")) {
            return true;
        }
        name.startsWith("OMX.Exynos.");
        return true;
    }

    public static boolean isHardwareSupportedInCurrentSdkVP8(MediaCodecInfo mediaCodecInfo) {
        String name = mediaCodecInfo.getName();
        if (name.startsWith("OMX.qcom.") || name.startsWith("OMX.Exynos.")) {
            return true;
        }
        name.startsWith("OMX.Intel.");
        return true;
    }

    public static boolean isInBlackList(MediaCodecInfo mediaCodecInfo) {
        String name = mediaCodecInfo.getName();
        if (!name.startsWith("OMX.Nvidia") && !name.startsWith("OMX.Intel") && !name.startsWith("OMX.TI.DUCATI1.VIDEO.H264E")) {
            return false;
        }
        return true;
    }

    public static MediaCodecInfo findCodecForType(CodecXVideoCodecStandard codecXVideoCodecStandard) {
        MediaCodecInfo codecInfoAt;
        try {
            int codecCount = MediaCodecList.getCodecCount();
            for (int i = 0; i < codecCount; i++) {
                try {
                    codecInfoAt = MediaCodecList.getCodecInfoAt(i);
                } catch (IllegalArgumentException e) {
                    CatcherTrace.reportThrowable(e, "c.b.codecx.vi.HardwareVideoEncoderFactory", "findCodecForType", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                    codecInfoAt = null;
                }
                if (codecInfoAt != null && codecInfoAt.isEncoder() && !isSoftwareOnly(codecInfoAt) && !isInBlackList(codecInfoAt) && isSupportedCodec(codecInfoAt, codecXVideoCodecStandard)) {
                    return codecInfoAt;
                }
            }
            return null;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.codecx.vi.HardwareVideoEncoderFactory", "findCodecForType", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static int getKeyFrameIntervalSec(CodecXVideoCodecStandard codecXVideoCodecStandard) {
        int i = AnonymousClass1.$SwitchMap$com$bytedance$codecx$video$CodecXVideoCodecStandard[codecXVideoCodecStandard.ordinal()];
        if (i == 1 || i == 2) {
            return OpenOptimizeTakePhotoMaxW.OPTION_W;
        }
        if (i != 3 && i != 4) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unsupported VideoCodecType ");
            sb.append(codecXVideoCodecStandard);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        return 100;
    }

    public static boolean isH264HighProfileSupported(MediaCodecInfo mediaCodecInfo) {
        String strGetDeviceModel = CodecXDeviceInfoAndroid.GetDeviceModel();
        String strGetDeviceBrand = CodecXDeviceInfoAndroid.GetDeviceBrand();
        if (CodecXDeviceInfoAndroid.GetCpuModel().contains("Amlogic") || ((strGetDeviceModel.equalsIgnoreCase("T730") && strGetDeviceBrand.equalsIgnoreCase("VHD")) || Build.VERSION.SDK_INT <= 23)) {
            return false;
        }
        return true;
    }

    public static VideoEncoder createEncoder(CodecXVideoCodecDesc codecXVideoCodecDesc) {
        int[] iArr;
        CodecXVideoCodecStandard standard = codecXVideoCodecDesc.getStandard();
        MediaCodecInfo mediaCodecInfoFindCodecForType = findCodecForType(standard);
        if (mediaCodecInfoFindCodecForType == null) {
            return null;
        }
        String name = mediaCodecInfoFindCodecForType.getName();
        String strMimeType = standard.mimeType();
        Integer numSelectColorFormat = MediaCodecUtils.selectColorFormat(MediaCodecUtils.TEXTURE_COLOR_FORMATS, mediaCodecInfoFindCodecForType.getCapabilitiesForType(strMimeType));
        if (numSelectColorFormat == null) {
            return null;
        }
        if (name.contains("OMX.hisi.")) {
            iArr = MediaCodecUtils.ENCODER_COLOR_FORMATS_FOR_HISI;
        } else {
            iArr = MediaCodecUtils.ENCODER_COLOR_FORMATS;
        }
        Integer numSelectColorFormat2 = MediaCodecUtils.selectColorFormat(iArr, mediaCodecInfoFindCodecForType.getCapabilitiesForType(strMimeType));
        if (numSelectColorFormat2 == null) {
            return null;
        }
        return new HardwareVideoEncoder(new MediaCodecWrapperFactoryImpl(), name, codecXVideoCodecDesc, numSelectColorFormat, numSelectColorFormat2, getKeyFrameIntervalSec(standard), getForcedKeyFrameIntervalMs(standard, name), mediaCodecInfoFindCodecForType.getCapabilitiesForType(strMimeType));
    }

    public static boolean isSoftwareOnly(MediaCodecInfo mediaCodecInfo) {
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                return mediaCodecInfo.isSoftwareOnly();
            }
            String name = mediaCodecInfo.getName();
            if (name == null) {
                return false;
            }
            String lowerCase = name.toLowerCase();
            if (lowerCase.startsWith("arc.")) {
                return false;
            }
            if (!lowerCase.startsWith("omx.google.") && !lowerCase.startsWith("omx.ffmpeg.") && ((!lowerCase.startsWith("omx.sec.") || !lowerCase.contains(".sw.")) && !lowerCase.startsWith("c2.android.") && !lowerCase.startsWith("c2.google.") && (lowerCase.startsWith("omx.") || lowerCase.startsWith("c2.")))) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.codecx.vi.HardwareVideoEncoderFactory", "isSoftwareOnly", "java/lang/Exception", ProfileManager.VERSION);
            CodecXLogging.e("HwVideoEncoderFactory", "check encoder softonly error.", e);
            return false;
        }
    }

    public static int getForcedKeyFrameIntervalMs(CodecXVideoCodecStandard codecXVideoCodecStandard, String str) {
        if (codecXVideoCodecStandard == CodecXVideoCodecStandard.VP8 && str.startsWith("OMX.qcom.")) {
            int i = Build.VERSION.SDK_INT;
            if (i == 23) {
                return 20000;
            }
            if (i > 23) {
                return 15000;
            }
            return 0;
        }
        return 0;
    }

    public static boolean isHardwareSupportedInCurrentSdk(MediaCodecInfo mediaCodecInfo, CodecXVideoCodecStandard codecXVideoCodecStandard) {
        int i = AnonymousClass1.$SwitchMap$com$bytedance$codecx$video$CodecXVideoCodecStandard[codecXVideoCodecStandard.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return false;
                }
                return isHardwareSupportedInCurrentSdkVP8(mediaCodecInfo);
            }
            return isHardwareSupportedInCurrentSdkByteVC1(mediaCodecInfo);
        }
        return isHardwareSupportedInCurrentSdkH264(mediaCodecInfo);
    }

    public static boolean isSupportedCodec(MediaCodecInfo mediaCodecInfo, CodecXVideoCodecStandard codecXVideoCodecStandard) {
        if (!MediaCodecUtils.codecSupportsType(mediaCodecInfo, codecXVideoCodecStandard)) {
            return false;
        }
        try {
            if (MediaCodecUtils.selectColorFormat(MediaCodecUtils.ENCODER_COLOR_FORMATS, mediaCodecInfo.getCapabilitiesForType(codecXVideoCodecStandard.mimeType())) == null) {
                return false;
            }
            return isHardwareSupportedInCurrentSdk(mediaCodecInfo, codecXVideoCodecStandard);
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.b.codecx.vi.HardwareVideoEncoderFactory", "isSupportedCodec", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean isBitrateModeSupported(MediaCodecInfo mediaCodecInfo, CodecXVideoCodecStandard codecXVideoCodecStandard, int i) {
        MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(codecXVideoCodecStandard.mimeType());
        if (capabilitiesForType == null) {
            CodecXLogging.e("HwVideoEncoderFactory", "get capability return null.");
            return false;
        }
        MediaCodecInfo.EncoderCapabilities encoderCapabilities = capabilitiesForType.getEncoderCapabilities();
        if (encoderCapabilities == null) {
            CodecXLogging.e("HwVideoEncoderFactory", "get EncoderCapabilities return null.");
            return false;
        }
        return encoderCapabilities.isBitrateModeSupported(i);
    }
}
