package com.ss.android.ugc.aweme.feed.model.live;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import java.io.Serializable;

/* loaded from: classes51.dex */
public class LiveStreamUrlExtra implements Serializable, Parcelable {
    public static final Parcelable.Creator<LiveStreamUrlExtra> CREATOR = new C445510HSg(LiveStreamUrlExtra.class);

    @SerializedName("anchor_interact_profile")
    public int anchorInteractProfile;

    @SerializedName("audience_interact_profile")
    public int audienceInteractProfile;

    @SerializedName("bitrate_adapt_strategy")
    public int bitrateAdaptStrategy;

    @SerializedName("default_bitrate")
    public int defaultBitrate;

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

    @SerializedName("ngb_push_url")
    public String ngbPushUrl;

    @SerializedName("ngb_push_url_postfix")
    public String ngbPushUrlPrefix;
    public int previewHeight;
    public int previewWidth;

    @SerializedName("video_profile")
    public int profile;

    @SerializedName("super_resolution")
    public SrConfig srConfig;

    @SerializedName("width")
    public int width;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.ngbPushUrl);
        parcel.writeString(this.ngbPushUrlPrefix);
        parcel.writeInt(this.height);
        parcel.writeInt(this.width);
        parcel.writeInt(this.minBitrate);
        parcel.writeInt(this.defaultBitrate);
        parcel.writeInt(this.maxBitrate);
        parcel.writeInt(this.profile);
        parcel.writeByte(this.hardwareEncode ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.bitrateAdaptStrategy);
        parcel.writeInt(this.fps);
        parcel.writeInt(this.anchorInteractProfile);
        parcel.writeInt(this.audienceInteractProfile);
        parcel.writeParcelable(this.srConfig, i);
        parcel.writeByte(this.enableH265 ? (byte) 1 : (byte) 0);
        parcel.writeFloat(this.gopSec);
        parcel.writeByte(this.enableBFrame ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isRoi ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isSwRoi ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.previewWidth);
        parcel.writeInt(this.previewHeight);
    }

    public int getAnchorInteractProfile() {
        return this.anchorInteractProfile;
    }

    public int getAudienceInteractProfile() {
        return this.audienceInteractProfile;
    }

    public int getBitrateAdaptStrategy() {
        return this.bitrateAdaptStrategy;
    }

    public float getGopSec() {
        return this.gopSec;
    }

    public String getNgbPushUrl() {
        return this.ngbPushUrl;
    }

    public String getNgbPushUrlPrefix() {
        return this.ngbPushUrlPrefix;
    }

    public int getProfile() {
        return this.profile;
    }

    public SrConfig getSrConfig() {
        return this.srConfig;
    }

    public boolean isEnableBFrame() {
        return this.enableBFrame;
    }

    public boolean isEnableH265() {
        return this.enableH265;
    }

    public boolean isHardwareEncode() {
        return this.hardwareEncode;
    }

    public boolean isRoi() {
        return this.isRoi;
    }

    public boolean isSwRoi() {
        return this.isSwRoi;
    }

    public static class SrConfig implements Serializable, Parcelable {
        public static final Parcelable.Creator<SrConfig> CREATOR = new C445510HSg(SrConfig.class);

        @SerializedName("antialiasing")
        public boolean antiAlias;

        @SerializedName("enable")
        public boolean enabled;

        @SerializedName("strength")
        public int strength;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeByte(this.enabled ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.antiAlias ? (byte) 1 : (byte) 0);
            parcel.writeInt(this.strength);
        }

        public SrConfig() {
            this(false, false, 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SrConfig{enabled=");
            sb.append(this.enabled);
            sb.append(", antiAlias=");
            sb.append(this.antiAlias);
            sb.append(", strength=");
            sb.append(this.strength);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        public SrConfig(Parcel parcel) {
            boolean z;
            this(false, false, 0);
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            this.enabled = z;
            this.antiAlias = parcel.readByte() != 0;
            this.strength = parcel.readInt();
        }

        public SrConfig(boolean z, boolean z2, int i) {
            this.enabled = z;
            this.antiAlias = z2;
            this.strength = i;
        }
    }

    public int getPreviewHeight() {
        int i = this.previewHeight;
        if (i == 0) {
            return OpenOptimizeTakePhotoMaxH.OPTION_H;
        }
        return i;
    }

    public int getPreviewWidth() {
        int i = this.previewWidth;
        if (i == 0) {
            return OpenOptimizeTakePhotoMaxW.OPTION_W;
        }
        return i;
    }

    public int getDefaultBitrate() {
        if (this.defaultBitrate == 0) {
            this.defaultBitrate = LivePhotoEditExperiments.DEFAULT;
        }
        return this.defaultBitrate;
    }

    public int getFPS() {
        if (this.fps == 0) {
            this.fps = 15;
        }
        return this.fps;
    }

    public int getHeight() {
        if (this.height == 0) {
            this.height = 640;
        }
        return this.height;
    }

    public int getMinBitrate() {
        if (this.minBitrate == 0) {
            this.minBitrate = CameraPositionSearchWaitTime.DEFAULT;
        }
        return this.minBitrate;
    }

    public int getWidth() {
        if (this.width == 0) {
            this.width = 360;
        }
        return this.width;
    }

    public int getMaxBitrate() {
        if (this.maxBitrate == 0) {
            this.maxBitrate = (getDefaultBitrate() * 2) - getMinBitrate();
        }
        return this.maxBitrate;
    }

    public LiveStreamUrlExtra() {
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
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamUrlExtra{ngbPushUrl='");
        sb.append(this.ngbPushUrl);
        sb.append('\'');
        sb.append(", ngbPushUrlPrefix='");
        sb.append(this.ngbPushUrlPrefix);
        sb.append('\'');
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", minBitrate=");
        sb.append(this.minBitrate);
        sb.append(", defaultBitrate=");
        sb.append(this.defaultBitrate);
        sb.append(", maxBitrate=");
        sb.append(this.maxBitrate);
        sb.append(", profile=");
        sb.append(this.profile);
        sb.append(", hardwareEncode=");
        sb.append(this.hardwareEncode);
        sb.append(", bitrateAdaptStrategy=");
        sb.append(this.bitrateAdaptStrategy);
        sb.append(", fps=");
        sb.append(this.fps);
        sb.append(", anchorInteractProfile=");
        sb.append(this.anchorInteractProfile);
        sb.append(", audienceInteractProfile=");
        sb.append(this.audienceInteractProfile);
        sb.append(", srConfig=");
        sb.append(this.srConfig);
        sb.append(", enableH265=");
        sb.append(this.enableH265);
        sb.append(", gopSec=");
        sb.append(this.gopSec);
        sb.append(", enableBFrame=");
        sb.append(this.enableBFrame);
        sb.append(", isRoi=");
        sb.append(this.isRoi);
        sb.append(", isSwRoi=");
        sb.append(this.isSwRoi);
        sb.append(", previewWidth=");
        sb.append(this.previewWidth);
        sb.append(", previewHeight=");
        sb.append(this.previewHeight);
        sb.append('}');
        return StringBuilderCache.release(sb);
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

    public LiveStreamUrlExtra(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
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
        this.ngbPushUrl = parcel.readString();
        this.ngbPushUrlPrefix = parcel.readString();
        this.height = parcel.readInt();
        this.width = parcel.readInt();
        this.minBitrate = parcel.readInt();
        this.defaultBitrate = parcel.readInt();
        this.maxBitrate = parcel.readInt();
        this.profile = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.hardwareEncode = z;
        this.bitrateAdaptStrategy = parcel.readInt();
        this.fps = parcel.readInt();
        this.anchorInteractProfile = parcel.readInt();
        this.audienceInteractProfile = parcel.readInt();
        this.srConfig = (SrConfig) parcel.readParcelable(SrConfig.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.enableH265 = z2;
        this.gopSec = parcel.readFloat();
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.enableBFrame = z3;
        if (parcel.readByte() != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.isRoi = z4;
        this.isSwRoi = parcel.readByte() != 0;
        this.previewWidth = parcel.readInt();
        this.previewHeight = parcel.readInt();
    }
}
