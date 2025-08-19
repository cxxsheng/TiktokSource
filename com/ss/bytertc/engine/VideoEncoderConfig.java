package com.ss.bytertc.engine;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;

/* loaded from: classes31.dex */
public class VideoEncoderConfig {
    public EncoderPreference encodePreference;
    public int frameRate;
    public int height;
    public int maxBitrate;
    public int minBitrate;
    public CodecMode preferCodecMode;
    public VideoCodecType preferCodecName;
    public int width;
    public static final VideoDimensions VD_120x120 = new VideoDimensions(120, 120);
    public static final VideoDimensions VD_160x120 = new VideoDimensions(BalanceExecutionNormalLow.ID, 120);
    public static final VideoDimensions VD_180x180 = new VideoDimensions(180, 180);
    public static final VideoDimensions VD_240x180 = new VideoDimensions(ReportExperiment.MASK_REPORT, 180);
    public static final VideoDimensions VD_320x180 = new VideoDimensions(320, 180);
    public static final VideoDimensions VD_240x240 = new VideoDimensions(ReportExperiment.MASK_REPORT, ReportExperiment.MASK_REPORT);
    public static final VideoDimensions VD_320x240 = new VideoDimensions(320, ReportExperiment.MASK_REPORT);
    public static final VideoDimensions VD_424x240 = new VideoDimensions(424, ReportExperiment.MASK_REPORT);
    public static final VideoDimensions VD_360x360 = new VideoDimensions(360, 360);
    public static final VideoDimensions VD_480x360 = new VideoDimensions(480, 360);
    public static final VideoDimensions VD_640x360 = new VideoDimensions(640, 360);
    public static final VideoDimensions VD_480x480 = new VideoDimensions(480, 480);
    public static final VideoDimensions VD_640x480 = new VideoDimensions(640, 480);
    public static final VideoDimensions VD_840x480 = new VideoDimensions(840, 480);
    public static final VideoDimensions VD_960x540 = new VideoDimensions(960, 540);
    public static final VideoDimensions VD_960x720 = new VideoDimensions(960, OpenOptimizeTakePhotoMaxW.OPTION_W);
    public static final VideoDimensions VD_1280x720 = new VideoDimensions(OpenOptimizeTakePhotoMaxH.OPTION_H, OpenOptimizeTakePhotoMaxW.OPTION_W);
    public static final VideoDimensions VD_1920x1080 = new VideoDimensions(1920, 1080);
    public static final VideoDimensions VD_2540x1440 = new VideoDimensions(2540, 1440);
    public static final VideoDimensions VD_3840x2160 = new VideoDimensions(3840, 2160);

    public boolean isValid() {
        return true;
    }

    public enum CodecMode {
        CODEC_MODE_AUTO(0),
        CODEC_MODE_HARDWARE(1),
        CODEC_MODE_SOFTWARE(2);

        public int value;

        public int getValue() {
            return this.value;
        }

        public static CodecMode convertFromInt(int i) {
            return values()[i];
        }

        CodecMode(int i) {
            this.value = i;
        }
    }

    public enum EncoderPreference {
        DISABLED(0),
        MAINTAIN_FRAMERATE(1),
        MAINTAIN_QUALITY(2),
        AUTO(3);

        public int value;

        public int getValue() {
            return this.value;
        }

        public static EncoderPreference convertFromInt(int i) {
            return values()[i];
        }

        EncoderPreference(int i) {
            this.value = i;
        }
    }

    public enum FrameRate {
        FRAME_RATE_FPS_1(1),
        FRAME_RATE_FPS_7(7),
        FRAME_RATE_FPS_10(10),
        FRAME_RATE_FPS_15(15),
        FRAME_RATE_FPS_24(24),
        FRAME_RATE_FPS_30(30),
        FRAME_RATE_FPS_60(60);

        public int value;

        public int getValue() {
            return this.value;
        }

        FrameRate(int i) {
            this.value = i;
        }
    }

    public enum VideoCodecType {
        CODEC_TYPE_AUTO(0),
        CODEC_TYPE_H264(1),
        CODEC_TYPE_BYTEVC1(2),
        CODEC_TYPE_VP8(3);

        public int value;

        public int getValue() {
            return this.value;
        }

        public static VideoCodecType convertFromInt(int i) {
            return values()[i];
        }

        VideoCodecType(int i) {
            this.value = i;
        }
    }

    public static class VideoDimensions {
        public int height;
        public int width;

        public VideoDimensions() {
        }

        public VideoDimensions(int i, int i2) {
            this.width = i;
            this.height = i2;
        }
    }

    public VideoEncoderConfig() {
        this.maxBitrate = -1;
        this.encodePreference = EncoderPreference.MAINTAIN_FRAMERATE;
        this.preferCodecName = VideoCodecType.CODEC_TYPE_AUTO;
        this.preferCodecMode = CodecMode.CODEC_MODE_AUTO;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoEncoderConfig{width=");
        sb.append(this.width);
        sb.append("height=");
        sb.append(this.height);
        sb.append(", frameRate=");
        sb.append(this.frameRate);
        sb.append(", maxBitrate=");
        sb.append(this.maxBitrate);
        sb.append(", minBitrate=");
        sb.append(this.minBitrate);
        sb.append(", preferCodecName=");
        sb.append(this.preferCodecName);
        sb.append(", preferCodecName=");
        sb.append(this.preferCodecName);
        sb.append(", encodePreference=");
        sb.append(this.encodePreference);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public static VideoEncoderConfig create(int i, int i2, int i3, int i4, int i5) {
        return new VideoEncoderConfig(i, i2, i3, i4, i5);
    }

    public VideoEncoderConfig(int i, int i2, int i3, int i4, int i5) {
        this.maxBitrate = -1;
        this.encodePreference = EncoderPreference.MAINTAIN_FRAMERATE;
        this.preferCodecName = VideoCodecType.CODEC_TYPE_AUTO;
        this.preferCodecMode = CodecMode.CODEC_MODE_AUTO;
        this.width = i;
        this.height = i2;
        this.frameRate = i3;
        this.maxBitrate = i4;
        this.minBitrate = i5;
    }

    public VideoEncoderConfig(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this.maxBitrate = -1;
        this.encodePreference = EncoderPreference.MAINTAIN_FRAMERATE;
        this.preferCodecName = VideoCodecType.CODEC_TYPE_AUTO;
        this.preferCodecMode = CodecMode.CODEC_MODE_AUTO;
        this.width = i;
        this.height = i2;
        this.frameRate = i3;
        this.maxBitrate = i4;
        this.minBitrate = i5;
        this.encodePreference = EncoderPreference.convertFromInt(i8);
        this.preferCodecName = VideoCodecType.convertFromInt(i6);
        this.preferCodecMode = CodecMode.convertFromInt(i7);
    }
}
