package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import kotlin.Pair;

@ProtoMessage("webcast.data.StreamUrl.StreamUrlExtra")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class StreamUrlExtra extends FlexModelBase<IStreamUrlExtra> implements IBaseStreamUrlExtra, IStreamUrlExtra {

    @SerializedName("adaption_info")
    public AdaptionInfo adaptionInfo;

    @SerializedName("anchor_interact_profile")
    public int anchorInteractProfile;

    @SerializedName("audience_interact_profile")
    public int audienceInteractProfile;

    @SerializedName("bitrate_adapt_strategy")
    public int bitrateAdaptStrategy;

    @SerializedName("default_bitrate")
    public int defaultBitrate;
    public boolean enableAudio;

    @SerializedName("bframe_enable")
    public boolean enableBFrame;

    @SerializedName("h265_enable")
    public boolean enableH265;

    @SerializedName("fps")
    public int fps;

    @SerializedName("gop_sec")
    public float gopSec;

    @SerializedName("hardware_encode")
    public boolean hardwareEncode;

    @SerializedName("height")
    public int height;

    @SerializedName("roi")
    public boolean isRoi;

    @SerializedName("sw_roi")
    public boolean isSwRoi;

    @SerializedName("max_bitrate")
    public int maxBitrate;

    @SerializedName("min_bitrate")
    public int minBitrate;

    @IgnoreProtoFieldCheck
    @SerializedName("ngb_push_url")
    public String ngbPushUrl;

    @IgnoreProtoFieldCheck
    @SerializedName("ngb_push_url_postfix")
    public String ngbPushUrlPrefix;
    public int previewHeight;
    public int previewWidth;

    @SerializedName("video_profile")
    public int profile;
    public Pair<Integer, Integer> ratio;

    @SerializedName("super_resolution")
    public SrConfig srConfig;

    @SerializedName("width")
    public int width;

    @ProtoMessage("webcast.data.StreamUrl.StreamUrlExtra.SuperResolution")
    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class SrConfig extends FlexModelBase<ISrConfig> implements ISrConfig {

        @SerializedName("antialiasing")
        public boolean antiAlias;

        @SerializedName("enable")
        public boolean enabled;

        @SerializedName("strength")
        public int strength;

        @Override // com.bytedance.android.livesdkapi.depend.model.live.ISrConfig
        public int getStrength() {
            return this.strength;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.ISrConfig
        public boolean isAntiAlias() {
            return this.antiAlias;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.ISrConfig
        public boolean isEnabled() {
            return this.enabled;
        }

        public SrConfig() {
            this(false, false, 0);
        }

        public void setAntiAlias(boolean z) {
            this.antiAlias = z;
        }

        public void setEnabled(boolean z) {
            this.enabled = z;
        }

        public void setStrength(int i) {
            this.strength = i;
        }

        public SrConfig(boolean z, boolean z2, int i) {
            super(ISrConfig.class);
            this.enabled = z;
            this.antiAlias = z2;
            this.strength = i;
        }
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IStreamUrlExtra
    public long getHeightFlex() {
        return this.height;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IStreamUrlExtra
    public long getWidthFlex() {
        return this.width;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IStreamUrlExtra
    public AdaptionInfo getAdaptionInfo() {
        return this.adaptionInfo;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrlExtra, com.bytedance.android.livesdkapi.depend.model.live.IStreamUrlExtra
    public int getAnchorInteractProfile() {
        return this.anchorInteractProfile;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrlExtra, com.bytedance.android.livesdkapi.depend.model.live.IStreamUrlExtra
    public int getAudienceInteractProfile() {
        return this.audienceInteractProfile;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrlExtra, com.bytedance.android.livesdkapi.depend.model.live.IStreamUrlExtra
    public int getBitrateAdaptStrategy() {
        return this.bitrateAdaptStrategy;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrlExtra, com.bytedance.android.livesdkapi.depend.model.live.IStreamUrlExtra
    public float getGopSec() {
        return this.gopSec;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IStreamUrlExtra
    public String getNgbPushUrl() {
        return this.ngbPushUrl;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IStreamUrlExtra
    public String getNgbPushUrlPrefix() {
        return this.ngbPushUrlPrefix;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrlExtra, com.bytedance.android.livesdkapi.depend.model.live.IStreamUrlExtra
    public int getProfile() {
        return this.profile;
    }

    public Pair<Integer, Integer> getRatio() {
        return this.ratio;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrlExtra, com.bytedance.android.livesdkapi.depend.model.live.IStreamUrlExtra
    public SrConfig getSrConfig() {
        return this.srConfig;
    }

    public boolean isEnableAudio() {
        return this.enableAudio;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrlExtra
    public boolean isEnableBFrame() {
        return this.enableBFrame;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrlExtra, com.bytedance.android.livesdkapi.depend.model.live.IStreamUrlExtra
    public boolean isEnableH265() {
        return this.enableH265;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrlExtra, com.bytedance.android.livesdkapi.depend.model.live.IStreamUrlExtra
    public boolean isHardwareEncode() {
        return this.hardwareEncode;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrlExtra, com.bytedance.android.livesdkapi.depend.model.live.IStreamUrlExtra
    public boolean isRoi() {
        return this.isRoi;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrlExtra, com.bytedance.android.livesdkapi.depend.model.live.IStreamUrlExtra
    public boolean isSwRoi() {
        return this.isSwRoi;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrlExtra
    public int getPreviewHeight() {
        int i = this.previewHeight;
        if (i == 0) {
            return OpenOptimizeTakePhotoMaxH.OPTION_H;
        }
        return i;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrlExtra
    public int getPreviewWidth() {
        int i = this.previewWidth;
        if (i == 0) {
            return OpenOptimizeTakePhotoMaxW.OPTION_W;
        }
        return i;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrlExtra, com.bytedance.android.livesdkapi.depend.model.live.IStreamUrlExtra
    public int getDefaultBitrate() {
        if (this.defaultBitrate == 0) {
            this.defaultBitrate = LivePhotoEditExperiments.DEFAULT;
        }
        return this.defaultBitrate;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrlExtra, com.bytedance.android.livesdkapi.depend.model.live.IStreamUrlExtra
    public int getFPS() {
        if (this.fps == 0) {
            this.fps = 15;
        }
        return this.fps;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrlExtra, com.bytedance.android.livesdkapi.depend.model.live.IStreamUrlExtra
    public int getHeight() {
        if (this.height == 0) {
            this.height = 640;
        }
        return this.height;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrlExtra, com.bytedance.android.livesdkapi.depend.model.live.IStreamUrlExtra
    public int getMinBitrate() {
        if (this.minBitrate == 0) {
            this.minBitrate = CameraPositionSearchWaitTime.DEFAULT;
        }
        return this.minBitrate;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrlExtra, com.bytedance.android.livesdkapi.depend.model.live.IStreamUrlExtra
    public int getWidth() {
        if (this.width == 0) {
            this.width = 360;
        }
        return this.width;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrlExtra, com.bytedance.android.livesdkapi.depend.model.live.IStreamUrlExtra
    public int getMaxBitrate() {
        if (this.maxBitrate == 0) {
            this.maxBitrate = (getDefaultBitrate() * 2) - getMinBitrate();
        }
        return this.maxBitrate;
    }

    public StreamUrlExtra() {
        super(IStreamUrlExtra.class);
        this.ngbPushUrl = "";
        this.ngbPushUrlPrefix = "";
        this.height = 640;
        this.width = 360;
        this.minBitrate = CameraPositionSearchWaitTime.DEFAULT;
        this.defaultBitrate = LivePhotoEditExperiments.DEFAULT;
        this.maxBitrate = 800;
        this.profile = 1;
        this.fps = 15;
        this.gopSec = 2.0f;
        this.enableBFrame = true;
        this.enableAudio = true;
    }

    public void setAnchorInteractProfile(int i) {
        this.anchorInteractProfile = i;
    }

    public void setAudienceInteractProfile(int i) {
        this.audienceInteractProfile = i;
    }

    @SerializedName("bitrate_adapt_strategy")
    public void setBitrateAdaptStrategy(int i) {
        this.bitrateAdaptStrategy = i;
    }

    public void setDefaultBitrate(int i) {
        this.defaultBitrate = i;
    }

    public void setEnableAudio(boolean z) {
        this.enableAudio = z;
    }

    @SerializedName("bframe_enable")
    public void setEnableBFrame(boolean z) {
        this.enableBFrame = z;
    }

    @SerializedName("h265_enable")
    public void setEnableH265(boolean z) {
        this.enableH265 = z;
    }

    public void setFPS(int i) {
        this.fps = i;
    }

    @SerializedName("gop_sec")
    public void setGopSec(float f) {
        this.gopSec = f;
    }

    public void setHardwareEncode(boolean z) {
        this.hardwareEncode = z;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public void setMaxBitrate(int i) {
        this.maxBitrate = i;
    }

    public void setMinBitrate(int i) {
        this.minBitrate = i;
    }

    public void setNgbPushUrl(String str) {
        this.ngbPushUrl = str;
    }

    public void setNgbPushUrlPrefix(String str) {
        this.ngbPushUrlPrefix = str;
    }

    public void setProfile(int i) {
        this.profile = i;
    }

    public void setRatio(Pair<Integer, Integer> pair) {
        this.ratio = pair;
    }

    @SerializedName("roi")
    public void setRoi(boolean z) {
        this.isRoi = z;
    }

    public void setSrConfig(SrConfig srConfig) {
        this.srConfig = srConfig;
    }

    @SerializedName("sw_roi")
    public void setSwRoi(boolean z) {
        this.isSwRoi = z;
    }

    public void setWidth(int i) {
        this.width = i;
    }
}
