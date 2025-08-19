package com.bytedance.codecx.video;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import com.bytedance.codecx.base.CodecXLogging;
import com.bytedance.codecx.video.EglBase;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;

/* loaded from: classes43.dex */
public class MediaCodecVideoDecoderFactory {
    public boolean enableAgfxSurfaceTextureHelper;

    public static boolean isAv1Supported() {
        if (findCodecForType(CodecXVideoCodecStandard.AV1) != null) {
            return true;
        }
        CodecXLogging.e("MediaCodecVideoDecoderFactory", "this device can not supported av1 hw decoder");
        return false;
    }

    public static CodecXVideoCodecDesc[] getSupportedCodecs() {
        ArrayList arrayList = new ArrayList();
        CodecXVideoCodecStandard codecXVideoCodecStandard = CodecXVideoCodecStandard.H264;
        MediaCodecInfo mediaCodecInfoFindCodecForType = findCodecForType(codecXVideoCodecStandard);
        if (mediaCodecInfoFindCodecForType != null) {
            if (isH264HighProfileSupported(mediaCodecInfoFindCodecForType, codecXVideoCodecStandard)) {
                arrayList.add(new CodecXVideoCodecDesc(codecXVideoCodecStandard, CodecXVideoCodecProfile.ProfileHigh));
            }
            arrayList.add(new CodecXVideoCodecDesc(codecXVideoCodecStandard, CodecXVideoCodecProfile.ProfileBaseline));
        }
        return (CodecXVideoCodecDesc[]) arrayList.toArray(new CodecXVideoCodecDesc[arrayList.size()]);
    }

    public static void enableEglLock(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MediaCodecVideoDecoderFactory enableEglLock:");
        sb.append(z);
        CodecXLogging.e("MediaCodecVideoDecoderFactory", StringBuilderCache.release(sb));
        EglBase.EglLock.enableEglLock = z;
    }

    public static VideoDecoder createDecoder(CodecXVideoCodecDesc codecXVideoCodecDesc) {
        CodecXVideoCodecStandard standard = codecXVideoCodecDesc.getStandard();
        MediaCodecInfo mediaCodecInfoFindCodecForType = findCodecForType(standard);
        if (mediaCodecInfoFindCodecForType == null) {
            return null;
        }
        MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfoFindCodecForType.getCapabilitiesForType(standard.mimeType());
        for (int i : capabilitiesForType.colorFormats) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("support codecColorFormat:");
            sb.append(i);
            CodecXLogging.w("MediaCodecVideoDecoderFactory", StringBuilderCache.release(sb));
        }
        Integer numSelectColorFormat = MediaCodecUtils.selectColorFormat(MediaCodecUtils.DECODER_COLOR_FORMATS, capabilitiesForType);
        if (numSelectColorFormat == null) {
            return null;
        }
        return new AndroidVideoDecoder(new MediaCodecWrapperFactoryImpl(), mediaCodecInfoFindCodecForType.getName(), standard, numSelectColorFormat.intValue());
    }

    public static MediaCodecInfo findCodecForType(CodecXVideoCodecStandard codecXVideoCodecStandard) {
        MediaCodecInfo codecInfoAt;
        for (int i = 0; i < MediaCodecList.getCodecCount(); i++) {
            try {
                try {
                    codecInfoAt = MediaCodecList.getCodecInfoAt(i);
                } catch (IllegalArgumentException e) {
                    CatcherTrace.reportThrowable(e, "c.b.codecx.vi.MediaCodecVideoDecoderFactory", "findCodecForType", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                    CodecXLogging.e("MediaCodecVideoDecoderFactory", "Cannot retrieve decoder codec info", e);
                    codecInfoAt = null;
                }
                if (codecInfoAt != null && !codecInfoAt.isEncoder() && !isSoftwareDecoder(codecInfoAt) && isSupportedCodec(codecInfoAt, codecXVideoCodecStandard)) {
                    return codecInfoAt;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.codecx.vi.MediaCodecVideoDecoderFactory", "findCodecForType", "java/lang/Exception", ProfileManager.VERSION);
                CodecXLogging.e("MediaCodecVideoDecoderFactory", "findCodecForType got system error:", e2);
            }
        }
        return null;
    }

    public static boolean isSoftwareDecoder(MediaCodecInfo mediaCodecInfo) {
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
            if (!lowerCase.startsWith("omx.google.") && !lowerCase.startsWith("omx.ffmpeg.") && ((!lowerCase.startsWith("omx.sec.") || !lowerCase.contains(".sw.")) && !lowerCase.startsWith("c2.android.") && !lowerCase.equals("omx.qcom.video.decoder.hevcswvdec") && !lowerCase.startsWith("c2.google.") && (lowerCase.startsWith("omx.") || lowerCase.startsWith("c2.")))) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.codecx.vi.MediaCodecVideoDecoderFactory", "isSoftwareDecoder", "java/lang/Exception", ProfileManager.VERSION);
            CodecXLogging.e("MediaCodecVideoDecoderFactory", "check decoder softonly error.", e);
            return false;
        }
    }

    public static boolean isSupportedCodec(MediaCodecInfo mediaCodecInfo, CodecXVideoCodecStandard codecXVideoCodecStandard) {
        mediaCodecInfo.getName();
        if (!MediaCodecUtils.codecSupportsType(mediaCodecInfo, codecXVideoCodecStandard) || MediaCodecUtils.selectColorFormat(MediaCodecUtils.DECODER_COLOR_FORMATS, mediaCodecInfo.getCapabilitiesForType(codecXVideoCodecStandard.mimeType())) == null) {
            return false;
        }
        return true;
    }

    public static boolean isH264HighProfileSupported(MediaCodecInfo mediaCodecInfo, CodecXVideoCodecStandard codecXVideoCodecStandard) {
        String name = mediaCodecInfo.getName();
        if (name.startsWith("OMX.qcom.") || name.startsWith("OMX.Exynos.")) {
            return true;
        }
        MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(codecXVideoCodecStandard.mimeType());
        int i = 0;
        while (true) {
            MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr = capabilitiesForType.profileLevels;
            if (i >= codecProfileLevelArr.length) {
                return false;
            }
            if (8 == codecProfileLevelArr[i].profile) {
                return true;
            }
            i++;
        }
    }
}
