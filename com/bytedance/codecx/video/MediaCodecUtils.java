package com.bytedance.codecx.video;

import android.media.MediaCodecInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes43.dex */
public class MediaCodecUtils {
    public static final String[] SOFTWARE_IMPLEMENTATION_PREFIXES = {"OMX.google.", "OMX.SEC."};
    public static final int[] DECODER_COLOR_FORMATS = {19, 21, 2141391872, 2141391873, 2141391874, 2141391875, 2141391876};
    public static final int[] ENCODER_COLOR_FORMATS = {19, 21, 2141391872, 2141391876};
    public static final int[] ENCODER_COLOR_FORMATS_FOR_HISI = {21, 19};
    public static final int[] TEXTURE_COLOR_FORMATS = getTextureColorFormats();

    public static int[] getTextureColorFormats() {
        return new int[]{2130708361};
    }

    /* renamed from: com.bytedance.codecx.video.MediaCodecUtils$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$bytedance$codecx$video$CodecXVideoCodecStandard;

        static {
            int[] iArr = new int[CodecXVideoCodecStandard.values().length];
            $SwitchMap$com$bytedance$codecx$video$CodecXVideoCodecStandard = iArr;
            try {
                iArr[CodecXVideoCodecStandard.VP8.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.codecx.vi.MediaCodecUtils$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$codecx$video$CodecXVideoCodecStandard[CodecXVideoCodecStandard.VP9.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.codecx.vi.MediaCodecUtils$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$codecx$video$CodecXVideoCodecStandard[CodecXVideoCodecStandard.H264.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.codecx.vi.MediaCodecUtils$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    public static boolean codecSupportsType(MediaCodecInfo mediaCodecInfo, CodecXVideoCodecStandard codecXVideoCodecStandard) {
        for (String str : mediaCodecInfo.getSupportedTypes()) {
            if (codecXVideoCodecStandard.mimeType().equals(str)) {
                return true;
            }
        }
        return false;
    }

    public static Integer selectColorFormat(int[] iArr, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        for (int i : iArr) {
            for (int i2 : codecCapabilities.colorFormats) {
                if (i2 == i) {
                    return Integer.valueOf(i2);
                }
            }
        }
        return null;
    }

    public static Map<String, String> getCodecProperties(CodecXVideoCodecStandard codecXVideoCodecStandard, boolean z) {
        int i = AnonymousClass1.$SwitchMap$com$bytedance$codecx$video$CodecXVideoCodecStandard[codecXVideoCodecStandard.ordinal()];
        if (i != 1 && i != 2) {
            if (i == 3) {
                return new HashMap();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unsupported codec: ");
            sb.append(codecXVideoCodecStandard);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        return new HashMap();
    }
}
