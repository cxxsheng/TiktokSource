package com.ss.android.vesdk;

import O.O;
import X.C1765120vvP;
import X.C1766710vxy;
import X.C1766730vy0;
import X.C1766740vy1;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import com.ss.android.vesdk.runtime.VERuntime;
import com.ss.android.vesdk.settings.VEVideoCompileEncodeSettings;
import com.ss.android.vesdk.settings.VEVideoEncodeProfile;
import com.ss.android.vesdk.settings.VEVideoHWEncodeSettings;
import com.ss.android.vesdk.settings.VEVideoSWEncodeSettings;
import com.ss.android.vesdk.settings.VideoInvisibleWatermarkSettings;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class VEVideoEncodeSettings implements Parcelable {
    public static final Parcelable.Creator<VEVideoEncodeSettings> CREATOR = new Parcelable.Creator<VEVideoEncodeSettings>() { // from class: X.0vxx
        @Override // android.os.Parcelable.Creator
        public final VEVideoEncodeSettings[] newArray(int i) {
            return new VEVideoEncodeSettings[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VEVideoEncodeSettings createFromParcel(Parcel parcel) {
            return new VEVideoEncodeSettings(parcel);
        }
    };
    public int HwBps;
    public boolean banExtraDataLoop;
    public ENCODE_BITRATE_MODE bitrateMode;
    public int bps;
    public COMPILE_TYPE compileType;
    public boolean enableAvInterLeave;
    public boolean enableByteVCRemuxVideo;
    public boolean enableCopyWithMetadata;
    public boolean enableHdr10BitEncode;
    public boolean enableHwBufferEncode;
    public boolean enableInterLeave;
    public boolean enableRemuxVideo;
    public int enableRemuxVideoBitrate;
    public int enableRemuxVideoFPS;
    public boolean enableRemuxVideoForRotation;
    public boolean enableRemuxVideoForShoot;
    public int enableRemuxVideoRes;
    public boolean enableUploadDirectly;
    public int encodeProfile;
    public int encodeRotate;
    public int encodeStandard;
    public String externalSettingsJsonStr;
    public int fps;
    public int frameRate;
    public int gopSize;
    public boolean hasBFrame;
    public int iFrameInterval;
    public boolean ignoreJsonBitrate;
    public float image_compile_quality;
    public boolean isSupportHWEncoder;
    public int keyFrameDuration;
    public String mComment;
    public boolean mCompileSoftInfo;
    public String mDescription;
    public boolean mEnableInvisibleWatermark;
    public VEVideoEncodeFitMode mFitMode;
    public int[] mKeyFramePoints;
    public VEVideoEncodeMirrorMode mMirrorMode;
    public boolean mOptRemuxWithCopy;
    public boolean mReEncodeOpt;
    public boolean mRecordingMp4;
    public int mResolutionAlign;
    public int mTransitionFrameCount;
    public int mTransitionKeyFrameMode;
    public int mTransitionKeyFrameVersion;
    public boolean mTransitionKeyframeEnable;
    public VEVideoCompileEncodeSettings mVideoCompileEncodeSetting;
    public VideoInvisibleWatermarkSettings mVideoInvisibleWatermarkSettings;
    public int mVideoTrc;
    public VEVideoCompileEncodeSettings mVideoWatermarkCompileEncodeSetting;
    public VEWatermarkParam mWatermarkParam;
    public int maxCacheDuration;
    public int mvStillFramesPublishFps;
    public int mvStillFramesWatermarkFps;
    public VESize outputSize;
    public int publishFps;
    public String qualityScoreSequenceId;
    public VEQualityScoreType qualityScoreType;
    public int resizeMode;
    public float resizeX;
    public float resizeY;
    public int rotate;
    public float speed;
    public int swByteVC1Crf;
    public int swCRF;
    public double swFHDCrfRatio;
    public double swHFpsOffset;
    public long swMaxrate;
    public int swPreset;
    public int swQP;
    public double swQPOffset;
    public double swSDCrfRatio;
    public boolean uploadingWithSynthesisCancelWritefile;
    public boolean useSoftwareDecode;
    public VESize watermarkSize;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean IsIgnoreJsonBitrate() {
        return this.ignoreJsonBitrate;
    }

    public ENCODE_BITRATE_MODE getBitrateMode() {
        return this.bitrateMode;
    }

    public int getBps() {
        return this.bps;
    }

    public String getComment() {
        return this.mComment;
    }

    public COMPILE_TYPE getCompileType() {
        return this.compileType;
    }

    public String getDescription() {
        return this.mDescription;
    }

    public boolean getEnableCopyWithMetadata() {
        return this.enableCopyWithMetadata;
    }

    public boolean getEnableInvisibleWatermark() {
        return this.mEnableInvisibleWatermark;
    }

    public int getEnableRemuxVideoBitrate() {
        return this.enableRemuxVideoBitrate;
    }

    public int getEnableRemuxVideoRes() {
        return this.enableRemuxVideoRes;
    }

    public boolean getEnableUploadDirectly() {
        return this.enableUploadDirectly;
    }

    public int getEncodeProfile() {
        return this.encodeProfile;
    }

    public int getEncodeRotate() {
        return this.encodeRotate;
    }

    public int getEncodeStandard() {
        return this.encodeStandard;
    }

    public String getExternalSettingsJsonStr() {
        return this.externalSettingsJsonStr;
    }

    public VEVideoEncodeFitMode getFitMode() {
        return this.mFitMode;
    }

    public int getFps() {
        return this.fps;
    }

    public int getFrameRate() {
        return this.frameRate;
    }

    public int getGopSize() {
        return this.gopSize;
    }

    public int getHwBps() {
        return this.HwBps;
    }

    public int getIFrameInterval() {
        return this.iFrameInterval;
    }

    public int getKeyFrameDuration() {
        return this.keyFrameDuration;
    }

    public int[] getKeyFramePoints() {
        return this.mKeyFramePoints;
    }

    public int getMVStillFramesPublishFps() {
        return this.mvStillFramesPublishFps;
    }

    public int getMVStillFramesWatermarkFps() {
        return this.mvStillFramesWatermarkFps;
    }

    public int getMVideoTrc() {
        return this.mVideoTrc;
    }

    public int getMaxCacheDuration() {
        return this.maxCacheDuration;
    }

    public VEVideoEncodeMirrorMode getMirrorMode() {
        return this.mMirrorMode;
    }

    public int getPublishFps() {
        return this.publishFps;
    }

    public String getQualityScoreSequenceId() {
        return this.qualityScoreSequenceId;
    }

    public VEQualityScoreType getQualityScoreType() {
        return this.qualityScoreType;
    }

    public int getResizeMode() {
        return this.resizeMode;
    }

    public float getResizeX() {
        return this.resizeX;
    }

    public float getResizeY() {
        return this.resizeY;
    }

    public int getResolutionAlignment() {
        return this.mResolutionAlign;
    }

    public int getRotate() {
        return this.rotate;
    }

    public float getSpeed() {
        return this.speed;
    }

    public int getSwCRF() {
        return this.swCRF;
    }

    public long getSwMaxRate() {
        return this.swMaxrate;
    }

    public int getSwPreset() {
        return this.swPreset;
    }

    public int getSwQP() {
        return this.swQP;
    }

    public boolean getUploadingWithSynthesisCancelWritefile() {
        return this.uploadingWithSynthesisCancelWritefile;
    }

    public boolean getUseSoftwareDecode() {
        return this.useSoftwareDecode;
    }

    public VEVideoCompileEncodeSettings getVideoCompileEncodeSetting() {
        return this.mVideoCompileEncodeSetting;
    }

    public VideoInvisibleWatermarkSettings getVideoInvisibleWatermarkSettings() {
        return this.mVideoInvisibleWatermarkSettings;
    }

    public VESize getVideoRes() {
        return this.outputSize;
    }

    public VEVideoCompileEncodeSettings getWatermarkCompileEncodeSetting() {
        return this.mVideoWatermarkCompileEncodeSetting;
    }

    public VEWatermarkParam getWatermarkParam() {
        return this.mWatermarkParam;
    }

    public VESize getWatermarkVideoRes() {
        return this.watermarkSize;
    }

    public boolean isBanExtraDataLoop() {
        return this.banExtraDataLoop;
    }

    public boolean isCompileSoftInfo() {
        return this.mCompileSoftInfo;
    }

    public boolean isEnableAvInterLeave() {
        return this.enableAvInterLeave;
    }

    public boolean isEnableByteVCRemuxVideo() {
        return this.enableByteVCRemuxVideo;
    }

    public boolean isEnableHdr10BitEncode() {
        return this.enableHdr10BitEncode;
    }

    public boolean isEnableHwBufferEncode() {
        return this.enableHwBufferEncode;
    }

    public boolean isEnableInterLeave() {
        return this.enableInterLeave;
    }

    public boolean isEnableRemuxVideo() {
        return this.enableRemuxVideo;
    }

    public boolean isEnableRemuxVideoForRotation() {
        return this.enableRemuxVideoForRotation;
    }

    public boolean isEnableRemuxVideoForShoot() {
        return this.enableRemuxVideoForShoot;
    }

    public int isEnableRemuxVideoRes() {
        return this.enableRemuxVideoRes;
    }

    public boolean isHasBFrame() {
        return this.hasBFrame;
    }

    public boolean isOptRemuxWithCopy() {
        return this.mOptRemuxWithCopy;
    }

    public boolean isReEncodeOpt() {
        return this.mReEncodeOpt;
    }

    public boolean isRecordingMp4() {
        return this.mRecordingMp4;
    }

    public VEVideoEncodeSettings(VESize vESize, boolean z, int i, int i2, int i3, int i4, boolean z2) {
        this.mFitMode = VEVideoEncodeFitMode.CENTER_CROP;
        this.mMirrorMode = VEVideoEncodeMirrorMode.NO_MIRROR;
        this.resizeMode = 2;
        this.speed = 1.0f;
        this.outputSize = new VESize(576, 1024);
        this.watermarkSize = new VESize(-1, -1);
        this.externalSettingsJsonStr = null;
        this.bitrateMode = ENCODE_BITRATE_MODE.ENCODE_BITRATE_ABR;
        this.bps = 4194304;
        this.ignoreJsonBitrate = false;
        this.HwBps = -1;
        this.useSoftwareDecode = false;
        this.frameRate = 30;
        this.iFrameInterval = 1;
        this.swCRF = 19;
        this.swQPOffset = -1.0d;
        this.swHFpsOffset = 1.0d;
        this.swByteVC1Crf = 22;
        this.swSDCrfRatio = 1.0d;
        this.swFHDCrfRatio = 1.0d;
        this.swQP = 15;
        this.fps = -1;
        this.publishFps = -1;
        this.mvStillFramesPublishFps = -1;
        this.mvStillFramesWatermarkFps = -1;
        this.gopSize = 60;
        this.keyFrameDuration = -1;
        this.maxCacheDuration = -1;
        this.swPreset = ENCODE_PRESET.ENCODE_LEVEL_ULTRAFAST.ordinal();
        this.encodeStandard = ENCODE_STANDARD.ENCODE_STANDARD_H264.ordinal();
        this.encodeProfile = ENCODE_PROFILE.ENCODE_PROFILE_UNKNOWN.ordinal();
        this.swMaxrate = 15000000L;
        this.enableRemuxVideoRes = -1;
        this.enableRemuxVideoFPS = -1;
        this.enableRemuxVideoBitrate = -1;
        this.uploadingWithSynthesisCancelWritefile = false;
        this.enableUploadDirectly = false;
        this.enableCopyWithMetadata = false;
        this.hasBFrame = false;
        this.mEnableInvisibleWatermark = false;
        this.mVideoInvisibleWatermarkSettings = null;
        this.mRecordingMp4 = false;
        this.mTransitionKeyframeEnable = false;
        this.mTransitionKeyFrameVersion = -1;
        this.mTransitionFrameCount = 1;
        this.mTransitionKeyFrameMode = 0;
        this.mReEncodeOpt = false;
        this.mResolutionAlign = 16;
        this.mKeyFramePoints = null;
        this.banExtraDataLoop = false;
        this.image_compile_quality = 100.0f;
        this.encodeRotate = 0;
        this.qualityScoreType = VEQualityScoreType.VQScoreNone;
        this.qualityScoreSequenceId = "";
        this.outputSize = vESize;
        this.isSupportHWEncoder = z;
        this.fps = i;
        this.gopSize = i2;
        this.bps = i3;
        this.swPreset = i4;
        this.hasBFrame = z2;
        this.compileType = COMPILE_TYPE.COMPILE_TYPE_MP4;
        initFromVEConfigCenter();
    }

    public Float getImageCompileQuality() {
        return Float.valueOf(this.image_compile_quality);
    }

    public boolean isSupportHwEnc() {
        if (VEConfigCenter.getInstance().getValue("ve_enable_titan_sw_encode", false).booleanValue()) {
            return false;
        }
        return this.isSupportHWEncoder;
    }

    public int getBitrateValue() {
        int i = C1766740vy1.LIZ[this.bitrateMode.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return getBps();
                    }
                    throw new IllegalStateException("CompileTime BUG by SDK. Unhandled ENCODE_BITRATE_MODE enum value.");
                }
                return getSwQP();
            }
            return getSwCRF();
        }
        return getBps();
    }

    public static class Builder {
        public VEVideoEncodeSettings exportVideoEncodeSettings;
        public int mUsage;
        public Map<ENCODE_STANDARD, Integer> supportEncodeMaxPixels;

        public Builder overrideWithCloudConfig() {
            return this;
        }

        private void initBuilderFromVEConfigCenter() {
            this.exportVideoEncodeSettings.encodeStandard = VEConfigCenter.getInstance().getValue("ve_compile_codec_type", 0);
            if (!VEConfigCenter.getInstance().getValue("veabtest_aboffline_performance", false).booleanValue()) {
                this.supportEncodeMaxPixels.put(ENCODE_STANDARD.ENCODE_STANDARD_ByteVC1, Integer.valueOf(VEConfigCenter.getInstance().getValue("ve_compile_hw_bytevc1_max_pixel_count", 8294400)));
            }
            this.exportVideoEncodeSettings.enableByteVCRemuxVideo = VEConfigCenter.getInstance().getValue("vesdk_use_bytevcremux_in_publish", false).booleanValue();
        }

        private void overrideWithUserConfig() {
            VEVideoCompileEncodeSettings vEVideoCompileEncodeSettings = new VEVideoCompileEncodeSettings();
            VEVideoEncodeSettings vEVideoEncodeSettings = this.exportVideoEncodeSettings;
            boolean z = vEVideoEncodeSettings.isSupportHWEncoder;
            vEVideoCompileEncodeSettings.isSupportHWEncoder = z;
            vEVideoCompileEncodeSettings.useHWEncoder = z;
            vEVideoCompileEncodeSettings.enableHwBufferEncode = vEVideoEncodeSettings.enableHwBufferEncode;
            if (z) {
                VEVideoHWEncodeSettings vEVideoHWEncodeSettings = vEVideoCompileEncodeSettings.mHWEncodeSetting;
                vEVideoHWEncodeSettings.mBitrate = vEVideoEncodeSettings.bps;
                vEVideoHWEncodeSettings.mProfile = vEVideoEncodeSettings.encodeProfile;
                vEVideoHWEncodeSettings.mGop = vEVideoEncodeSettings.gopSize;
                vEVideoHWEncodeSettings.mCodecType = vEVideoEncodeSettings.encodeStandard;
            } else {
                vEVideoCompileEncodeSettings.mSWEncodeSetting.mBitrateMode = vEVideoEncodeSettings.bitrateMode.ordinal();
                VEVideoSWEncodeSettings vEVideoSWEncodeSettings = vEVideoCompileEncodeSettings.mSWEncodeSetting;
                VEVideoEncodeSettings vEVideoEncodeSettings2 = this.exportVideoEncodeSettings;
                vEVideoSWEncodeSettings.mBps = vEVideoEncodeSettings2.bps;
                vEVideoSWEncodeSettings.mCrf = vEVideoEncodeSettings2.swCRF;
                vEVideoSWEncodeSettings.mQPOffset = vEVideoEncodeSettings2.swQPOffset;
                vEVideoSWEncodeSettings.mHFpsOffset = vEVideoEncodeSettings2.swHFpsOffset;
                vEVideoSWEncodeSettings.mByteVC1Crf = vEVideoEncodeSettings2.swByteVC1Crf;
                vEVideoSWEncodeSettings.mSDCrfRatio = vEVideoEncodeSettings2.swSDCrfRatio;
                vEVideoSWEncodeSettings.mFHDCrfRatio = vEVideoEncodeSettings2.swFHDCrfRatio;
                vEVideoSWEncodeSettings.mMaxRate = vEVideoEncodeSettings2.swMaxrate;
                vEVideoSWEncodeSettings.mPreset = vEVideoEncodeSettings2.swPreset;
                vEVideoSWEncodeSettings.mProfile = vEVideoEncodeSettings2.encodeProfile;
                vEVideoSWEncodeSettings.mGop = vEVideoEncodeSettings2.gopSize;
            }
            VEVideoEncodeSettings vEVideoEncodeSettings3 = this.exportVideoEncodeSettings;
            vEVideoEncodeSettings3.mVideoCompileEncodeSetting = vEVideoCompileEncodeSettings;
            vEVideoEncodeSettings3.mVideoWatermarkCompileEncodeSetting = vEVideoCompileEncodeSettings;
        }

        public VEVideoEncodeSettings build() {
            adjustEncodeStandard(this.exportVideoEncodeSettings);
            if (!TextUtils.isEmpty(this.exportVideoEncodeSettings.externalSettingsJsonStr)) {
                parseExternalSettingsJsonStr(this.exportVideoEncodeSettings.externalSettingsJsonStr);
            } else {
                overrideWithUserConfig();
            }
            int value = VEConfigCenter.getInstance().getValue("ve_recorder_encode_gop_size", 0);
            if (this.mUsage == 1 && value > 0) {
                this.exportVideoEncodeSettings.gopSize = value;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("exportVideoEncodeSettings = ");
            sb.append(this.exportVideoEncodeSettings);
            C1765120vvP.LJI("VEVideoEncodeSettings", StringBuilderCache.release(sb));
            return this.exportVideoEncodeSettings;
        }

        public Builder enableHdr10BitEncode(boolean z) {
            this.exportVideoEncodeSettings.enableHdr10BitEncode = z;
            return this;
        }

        public Builder enableReEncodeOpt(boolean z) {
            this.exportVideoEncodeSettings.mReEncodeOpt = z;
            return this;
        }

        public Builder enableRecordingMp4(boolean z) {
            this.exportVideoEncodeSettings.mRecordingMp4 = z;
            return this;
        }

        public Builder opRemuxWithCopying(boolean z) {
            this.exportVideoEncodeSettings.mOptRemuxWithCopy = z;
            return this;
        }

        public Builder setBanExtraDataLoop(boolean z) {
            this.exportVideoEncodeSettings.banExtraDataLoop = z;
            return this;
        }

        public Builder setCompileSoftInfo(boolean z) {
            this.exportVideoEncodeSettings.mCompileSoftInfo = z;
            return this;
        }

        public Builder setCompileType(COMPILE_TYPE compile_type) {
            this.exportVideoEncodeSettings.compileType = compile_type;
            return this;
        }

        public Builder setEnableAvInterLeave(boolean z) {
            this.exportVideoEncodeSettings.enableAvInterLeave = z;
            return this;
        }

        public Builder setEnableRemuxVideo(boolean z) {
            this.exportVideoEncodeSettings.enableRemuxVideo = z;
            return this;
        }

        public Builder setEnableRemuxVideoBitrate(int i) {
            this.exportVideoEncodeSettings.enableRemuxVideoBitrate = i;
            return this;
        }

        public Builder setEnableRemuxVideoForByteVC(boolean z) {
            this.exportVideoEncodeSettings.enableByteVCRemuxVideo = z;
            return this;
        }

        public Builder setEnableRemuxVideoForRotation(boolean z) {
            this.exportVideoEncodeSettings.enableRemuxVideoForRotation = z;
            return this;
        }

        public Builder setEnableRemuxVideoForShoot(boolean z) {
            this.exportVideoEncodeSettings.enableRemuxVideoForShoot = z;
            return this;
        }

        public Builder setEnableRemuxVideoRes(int i) {
            this.exportVideoEncodeSettings.enableRemuxVideoRes = i;
            return this;
        }

        public Builder setEncodeRotate(int i) {
            this.exportVideoEncodeSettings.encodeRotate = i;
            return this;
        }

        public Builder setExternalSettings(String str) {
            this.exportVideoEncodeSettings.externalSettingsJsonStr = str;
            return this;
        }

        public Builder setFitMode(VEVideoEncodeFitMode vEVideoEncodeFitMode) {
            this.exportVideoEncodeSettings.mFitMode = vEVideoEncodeFitMode;
            return this;
        }

        public Builder setFps(int i) {
            VEVideoEncodeSettings vEVideoEncodeSettings = this.exportVideoEncodeSettings;
            vEVideoEncodeSettings.fps = i;
            vEVideoEncodeSettings.publishFps = -1;
            return this;
        }

        public Builder setFrameRate(int i) {
            this.exportVideoEncodeSettings.frameRate = i;
            return this;
        }

        public Builder setGopSize(int i) {
            this.exportVideoEncodeSettings.gopSize = i;
            return this;
        }

        public Builder setHasBFrame(boolean z) {
            this.exportVideoEncodeSettings.hasBFrame = z;
            return this;
        }

        public Builder setHwBps(int i) {
            this.exportVideoEncodeSettings.HwBps = i;
            return this;
        }

        public Builder setHwBufferEnc(boolean z) {
            this.exportVideoEncodeSettings.enableHwBufferEncode = z;
            return this;
        }

        public Builder setHwEnc(boolean z) {
            setSupportHwEnc(z);
            return this;
        }

        public Builder setIFrameInterval(int i) {
            this.exportVideoEncodeSettings.iFrameInterval = i;
            return this;
        }

        public Builder setIgnoreJsonBitrate(boolean z) {
            this.exportVideoEncodeSettings.ignoreJsonBitrate = z;
            return this;
        }

        public Builder setKeyFrameDuration(int i) {
            this.exportVideoEncodeSettings.keyFrameDuration = i;
            return this;
        }

        public Builder setKeyFramePoints(int[] iArr) {
            this.exportVideoEncodeSettings.mKeyFramePoints = iArr;
            return this;
        }

        public Builder setMVStillFramesPublishFps(int i) {
            this.exportVideoEncodeSettings.mvStillFramesPublishFps = i;
            return this;
        }

        public Builder setMVStillFramesWatermarkFps(int i) {
            this.exportVideoEncodeSettings.mvStillFramesWatermarkFps = i;
            return this;
        }

        public Builder setMaxCacheDuration(int i) {
            this.exportVideoEncodeSettings.maxCacheDuration = i;
            return this;
        }

        public Builder setMetaComment(String str) {
            this.exportVideoEncodeSettings.mComment = str;
            return this;
        }

        public Builder setMetaDescription(String str) {
            this.exportVideoEncodeSettings.mDescription = str;
            return this;
        }

        public Builder setMirrorMode(VEVideoEncodeMirrorMode vEVideoEncodeMirrorMode) {
            this.exportVideoEncodeSettings.mMirrorMode = vEVideoEncodeMirrorMode;
            return this;
        }

        public Builder setResizeMode(int i) {
            this.exportVideoEncodeSettings.resizeMode = i;
            return this;
        }

        public Builder setResizeX(float f) {
            this.exportVideoEncodeSettings.resizeX = f;
            return this;
        }

        public Builder setResizeY(float f) {
            this.exportVideoEncodeSettings.resizeY = f;
            return this;
        }

        public Builder setResolutionAlignment(int i) {
            this.exportVideoEncodeSettings.mResolutionAlign = i;
            return this;
        }

        public Builder setRotate(int i) {
            this.exportVideoEncodeSettings.rotate = i;
            return this;
        }

        public Builder setSpeed(float f) {
            this.exportVideoEncodeSettings.speed = f;
            return this;
        }

        public Builder setSupportHwEnc(boolean z) {
            this.exportVideoEncodeSettings.isSupportHWEncoder = z;
            return this;
        }

        public Builder setSwMaxrate(long j) {
            this.exportVideoEncodeSettings.swMaxrate = j;
            return this;
        }

        public Builder setUseSoftwareDecode(boolean z) {
            this.exportVideoEncodeSettings.useSoftwareDecode = z;
            return this;
        }

        public Builder setVideoBitrateMode(ENCODE_BITRATE_MODE encode_bitrate_mode) {
            this.exportVideoEncodeSettings.bitrateMode = encode_bitrate_mode;
            return this;
        }

        public Builder setVideoTrc(int i) {
            this.exportVideoEncodeSettings.mVideoTrc = i;
            return this;
        }

        public Builder setWatermarkParam(VEWatermarkParam vEWatermarkParam) {
            this.exportVideoEncodeSettings.mWatermarkParam = vEWatermarkParam;
            return this;
        }

        public Builder(VEVideoEncodeSettings vEVideoEncodeSettings) {
            this.supportEncodeMaxPixels = new HashMap();
            this.exportVideoEncodeSettings = vEVideoEncodeSettings;
        }

        public Builder setBps(int i) {
            VEVideoEncodeSettings vEVideoEncodeSettings = this.exportVideoEncodeSettings;
            vEVideoEncodeSettings.bitrateMode = ENCODE_BITRATE_MODE.ENCODE_BITRATE_ABR;
            vEVideoEncodeSettings.bps = i;
            return this;
        }

        public Builder setEncodePreset(ENCODE_PRESET encode_preset) {
            this.exportVideoEncodeSettings.swPreset = encode_preset.ordinal();
            return this;
        }

        public Builder setEncodeProfile(ENCODE_PROFILE encode_profile) {
            this.exportVideoEncodeSettings.encodeProfile = encode_profile.ordinal();
            return this;
        }

        public Builder setEncodeStandard(ENCODE_STANDARD encode_standard) {
            this.exportVideoEncodeSettings.encodeStandard = encode_standard.ordinal();
            return this;
        }

        public Builder setQP(int i) {
            VEVideoEncodeSettings vEVideoEncodeSettings = this.exportVideoEncodeSettings;
            vEVideoEncodeSettings.bitrateMode = ENCODE_BITRATE_MODE.ENCODE_BITRATE_QP;
            vEVideoEncodeSettings.swQP = i;
            return this;
        }

        public Builder setSWCRF(int i) {
            VEVideoEncodeSettings vEVideoEncodeSettings = this.exportVideoEncodeSettings;
            vEVideoEncodeSettings.bitrateMode = ENCODE_BITRATE_MODE.ENCODE_BITRATE_CRF;
            vEVideoEncodeSettings.swCRF = i;
            return this;
        }

        public Builder setVideoInvisibleWatermarkSettings(VideoInvisibleWatermarkSettings videoInvisibleWatermarkSettings) {
            boolean z;
            VEVideoEncodeSettings vEVideoEncodeSettings = this.exportVideoEncodeSettings;
            vEVideoEncodeSettings.mVideoInvisibleWatermarkSettings = videoInvisibleWatermarkSettings;
            if (videoInvisibleWatermarkSettings != null) {
                z = true;
            } else {
                z = false;
            }
            vEVideoEncodeSettings.mEnableInvisibleWatermark = z;
            return this;
        }

        public Builder(int i) {
            this.supportEncodeMaxPixels = new HashMap();
            this.mUsage = i;
            this.exportVideoEncodeSettings = new VEVideoEncodeSettings();
            initBuilderFromVEConfigCenter();
        }

        private void adjustEncodeStandard(VEVideoEncodeSettings vEVideoEncodeSettings) {
            Map<ENCODE_STANDARD, Integer> map = this.supportEncodeMaxPixels;
            ENCODE_STANDARD encode_standard = ENCODE_STANDARD.ENCODE_STANDARD_ByteVC1;
            if (map.containsKey(encode_standard)) {
                Integer num = this.supportEncodeMaxPixels.get(encode_standard);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("hw_bytevc1 objMaxPixelCount= ");
                sb.append(num);
                sb.append(" settings.encodeStandard= ");
                sb.append(vEVideoEncodeSettings.encodeStandard);
                C1765120vvP.LJI("VEVideoEncodeSettings", StringBuilderCache.release(sb));
                if (vEVideoEncodeSettings.encodeStandard == encode_standard.ordinal() && num != null) {
                    VESize vESize = this.exportVideoEncodeSettings.outputSize;
                    if (vESize.width * vESize.height > num.intValue()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("hw_bytevc1 change encode standard outputsize= ");
                        sb2.append(this.exportVideoEncodeSettings.outputSize.width);
                        sb2.append(" x ");
                        sb2.append(this.exportVideoEncodeSettings.outputSize.height);
                        C1765120vvP.LJI("VEVideoEncodeSettings", StringBuilderCache.release(sb2));
                        vEVideoEncodeSettings.encodeStandard = ENCODE_STANDARD.ENCODE_STANDARD_H264.ordinal();
                    }
                }
            }
        }

        private void parseExternalSettingsJsonStr(String str) {
            boolean z;
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ServerExternalSettingsJsonStr = ");
                sb.append(str);
                C1765120vvP.LJI("VEVideoEncodeSettings", StringBuilderCache.release(sb));
                JSONObject jSONObject = new JSONObject(str);
                JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "compile");
                boolean zOptBoolean = jSONObject.optBoolean("bytevc_remux_enable", false);
                VEVideoEncodeSettings vEVideoEncodeSettings = this.exportVideoEncodeSettings;
                if (!zOptBoolean && !vEVideoEncodeSettings.enableByteVCRemuxVideo) {
                    z = false;
                } else {
                    z = true;
                }
                vEVideoEncodeSettings.enableByteVCRemuxVideo = z;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("parseExternalSettingsJsonStr enableByteVCRemuxVideo= ");
                sb2.append(this.exportVideoEncodeSettings.enableByteVCRemuxVideo);
                sb2.append(" bytevcRemuxEnable= ");
                sb2.append(zOptBoolean);
                sb2.append(" VEConfig_Enable= ");
                sb2.append(VEConfigCenter.getInstance().getValue("vesdk_use_bytevcremux_in_publish", false));
                C1765120vvP.LJI("VEVideoEncodeSettings", StringBuilderCache.release(sb2));
                this.exportVideoEncodeSettings.mTransitionKeyframeEnable = jSONObject.optBoolean("transition_keyframe_enable", false);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("parseExternalSettingsJsonStr keyframe mTransitionKeyframeEnable=");
                sb3.append(this.exportVideoEncodeSettings.mTransitionKeyframeEnable);
                C1765120vvP.LJI("VEVideoEncodeSettings", StringBuilderCache.release(sb3));
                VERuntime.getInstance().enableTransitionKeyframe(this.exportVideoEncodeSettings.mTransitionKeyframeEnable);
                this.exportVideoEncodeSettings.mTransitionKeyFrameVersion = jSONObject.optInt("transition_keyframe_version", -1);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("parseExternalSettingsJsonStr keyframe mTransitionKeyFrameVersion=");
                sb4.append(this.exportVideoEncodeSettings.mTransitionKeyFrameVersion);
                C1765120vvP.LJI("VEVideoEncodeSettings", StringBuilderCache.release(sb4));
                VERuntime.getInstance().setTransitionKeyFrameVersion(this.exportVideoEncodeSettings.mTransitionKeyFrameVersion);
                this.exportVideoEncodeSettings.mTransitionKeyFrameMode = jSONObject.optInt("transition_keyframe_mode", 0);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("parseExternalSettingsJsonStr keyframe mTransitionKeyframeMode=");
                sb5.append(this.exportVideoEncodeSettings.mTransitionKeyFrameMode);
                C1765120vvP.LJI("VEVideoEncodeSettings", StringBuilderCache.release(sb5));
                VERuntime.getInstance().setTransitionKeyFrameMode(this.exportVideoEncodeSettings.mTransitionKeyFrameMode);
                this.exportVideoEncodeSettings.mTransitionFrameCount = jSONObject.optInt("transition_frame_count", 1);
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("parseExternalSettingsJsonStr mTransitionFrameCount=");
                sb6.append(this.exportVideoEncodeSettings.mTransitionFrameCount);
                C1765120vvP.LJI("VEVideoEncodeSettings", StringBuilderCache.release(sb6));
                VERuntime.getInstance().setTransitionFrameCount(this.exportVideoEncodeSettings.mTransitionFrameCount);
                this.exportVideoEncodeSettings.mVideoCompileEncodeSetting = parseJsonToSetting(jSONObject2);
                JSONObject jSONObject3 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "watermark_compile");
                this.exportVideoEncodeSettings.mVideoWatermarkCompileEncodeSetting = parseJsonToSetting(jSONObject3);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ve.VEVideoEncodeSettings$Builder", "parseExternalSettingsJsonStr", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("external json str parse error : ");
                sb7.append(e.getLocalizedMessage());
                C1765120vvP.LIZJ("VEVideoEncodeSettings", StringBuilderCache.release(sb7));
            }
        }

        private VEVideoCompileEncodeSettings parseJsonToSetting(JSONObject jSONObject) {
            int i;
            long j;
            int i2;
            int iOrdinal;
            int i3;
            VEVideoCompileEncodeSettings vEVideoCompileEncodeSettings = new VEVideoCompileEncodeSettings();
            try {
                VEVideoEncodeSettings vEVideoEncodeSettings = this.exportVideoEncodeSettings;
                vEVideoCompileEncodeSettings.isSupportHWEncoder = vEVideoEncodeSettings.isSupportHWEncoder;
                vEVideoCompileEncodeSettings.enableHwBufferEncode = vEVideoEncodeSettings.enableHwBufferEncode;
                String string = JSONObjectProtectorUtils.getString(jSONObject, "encode_mode");
                if ("unknown".equals(string) && this.mUsage == 2) {
                    vEVideoCompileEncodeSettings.useHWEncoder = this.exportVideoEncodeSettings.isSupportHWEncoder;
                } else {
                    vEVideoCompileEncodeSettings.useHWEncoder = "hw".equals(string);
                }
                VEVideoHWEncodeSettings jsonToHwCompileSetting = parseJsonToHwCompileSetting(jSONObject);
                vEVideoCompileEncodeSettings.mHWEncodeSetting = jsonToHwCompileSetting;
                jsonToHwCompileSetting.mCodecType = this.exportVideoEncodeSettings.encodeStandard;
                vEVideoCompileEncodeSettings.mSWEncodeSetting.mBitrateMode = ENCODE_BITRATE_MODE.ENCODE_BITRATE_CRF.ordinal();
                VEVideoSWEncodeSettings vEVideoSWEncodeSettings = vEVideoCompileEncodeSettings.mSWEncodeSetting;
                if (this.mUsage != 2 || JSONObjectProtectorUtils.getInt(JSONObjectProtectorUtils.getJSONObject(jSONObject, "sw"), "crf") != -1) {
                    i = JSONObjectProtectorUtils.getInt(JSONObjectProtectorUtils.getJSONObject(jSONObject, "sw"), "crf");
                } else {
                    VEVideoEncodeSettings vEVideoEncodeSettings2 = this.exportVideoEncodeSettings;
                    if (vEVideoEncodeSettings2.isSupportHWEncoder) {
                        i = vEVideoCompileEncodeSettings.mSWEncodeSetting.mCrf;
                    } else {
                        i = vEVideoEncodeSettings2.swCRF;
                    }
                }
                vEVideoSWEncodeSettings.mCrf = i;
                vEVideoCompileEncodeSettings.mSWEncodeSetting.mQPOffset = 0.0d;
                if (!JSONObjectProtectorUtils.getJSONObject(jSONObject, "sw").isNull("qpoffset")) {
                    vEVideoCompileEncodeSettings.mSWEncodeSetting.mQPOffset = JSONObjectProtectorUtils.getDouble(JSONObjectProtectorUtils.getJSONObject(jSONObject, "sw"), "qpoffset");
                }
                vEVideoCompileEncodeSettings.mSWEncodeSetting.mHFpsOffset = 0.0d;
                if (!JSONObjectProtectorUtils.getJSONObject(jSONObject, "sw").isNull("hfpsoffset")) {
                    vEVideoCompileEncodeSettings.mSWEncodeSetting.mHFpsOffset = JSONObjectProtectorUtils.getDouble(JSONObjectProtectorUtils.getJSONObject(jSONObject, "sw"), "hfpsoffset");
                }
                if (!JSONObjectProtectorUtils.getJSONObject(jSONObject, "sw").isNull("bytevc1_crf")) {
                    vEVideoCompileEncodeSettings.mSWEncodeSetting.mByteVC1Crf = JSONObjectProtectorUtils.getInt(JSONObjectProtectorUtils.getJSONObject(jSONObject, "sw"), "bytevc1_crf");
                }
                vEVideoCompileEncodeSettings.mSWEncodeSetting.mSDCrfRatio = 1.0d;
                if (!JSONObjectProtectorUtils.getJSONObject(jSONObject, "sw").isNull("sd_crf_ratio")) {
                    vEVideoCompileEncodeSettings.mSWEncodeSetting.mSDCrfRatio = JSONObjectProtectorUtils.getDouble(JSONObjectProtectorUtils.getJSONObject(jSONObject, "sw"), "sd_crf_ratio");
                }
                vEVideoCompileEncodeSettings.mSWEncodeSetting.mFHDCrfRatio = 1.0d;
                if (!JSONObjectProtectorUtils.getJSONObject(jSONObject, "sw").isNull("fhd_crf_ratio")) {
                    vEVideoCompileEncodeSettings.mSWEncodeSetting.mFHDCrfRatio = JSONObjectProtectorUtils.getDouble(JSONObjectProtectorUtils.getJSONObject(jSONObject, "sw"), "fhd_crf_ratio");
                }
                VEVideoSWEncodeSettings vEVideoSWEncodeSettings2 = vEVideoCompileEncodeSettings.mSWEncodeSetting;
                if (this.mUsage != 2 || JSONObjectProtectorUtils.getInt(JSONObjectProtectorUtils.getJSONObject(jSONObject, "sw"), "maxrate") != -1) {
                    j = JSONObjectProtectorUtils.getInt(JSONObjectProtectorUtils.getJSONObject(jSONObject, "sw"), "maxrate");
                } else {
                    VEVideoEncodeSettings vEVideoEncodeSettings3 = this.exportVideoEncodeSettings;
                    if (vEVideoEncodeSettings3.isSupportHWEncoder) {
                        j = vEVideoCompileEncodeSettings.mSWEncodeSetting.mMaxRate;
                    } else {
                        j = vEVideoEncodeSettings3.swMaxrate;
                    }
                }
                vEVideoSWEncodeSettings2.mMaxRate = j;
                VEVideoSWEncodeSettings vEVideoSWEncodeSettings3 = vEVideoCompileEncodeSettings.mSWEncodeSetting;
                if (this.mUsage != 2 || JSONObjectProtectorUtils.getInt(JSONObjectProtectorUtils.getJSONObject(jSONObject, "sw"), "preset") != -1) {
                    i2 = JSONObjectProtectorUtils.getInt(JSONObjectProtectorUtils.getJSONObject(jSONObject, "sw"), "preset");
                } else {
                    VEVideoEncodeSettings vEVideoEncodeSettings4 = this.exportVideoEncodeSettings;
                    if (vEVideoEncodeSettings4.isSupportHWEncoder) {
                        i2 = vEVideoCompileEncodeSettings.mSWEncodeSetting.mPreset;
                    } else {
                        i2 = vEVideoEncodeSettings4.swPreset;
                    }
                }
                vEVideoSWEncodeSettings3.mPreset = i2;
                VEVideoSWEncodeSettings vEVideoSWEncodeSettings4 = vEVideoCompileEncodeSettings.mSWEncodeSetting;
                if (this.mUsage != 2 || !"unknown".equals(JSONObjectProtectorUtils.getString(JSONObjectProtectorUtils.getJSONObject(jSONObject, "sw"), "profile"))) {
                    iOrdinal = VEVideoEncodeProfile.valueOfString(JSONObjectProtectorUtils.getString(JSONObjectProtectorUtils.getJSONObject(jSONObject, "sw"), "profile")).ordinal();
                } else {
                    VEVideoEncodeSettings vEVideoEncodeSettings5 = this.exportVideoEncodeSettings;
                    if (vEVideoEncodeSettings5.isSupportHWEncoder) {
                        iOrdinal = vEVideoCompileEncodeSettings.mSWEncodeSetting.mProfile;
                    } else {
                        iOrdinal = vEVideoEncodeSettings5.encodeProfile;
                    }
                }
                vEVideoSWEncodeSettings4.mProfile = iOrdinal;
                VEVideoSWEncodeSettings vEVideoSWEncodeSettings5 = vEVideoCompileEncodeSettings.mSWEncodeSetting;
                if (this.mUsage != 2 || JSONObjectProtectorUtils.getInt(JSONObjectProtectorUtils.getJSONObject(jSONObject, "sw"), "gop") != -1) {
                    i3 = JSONObjectProtectorUtils.getInt(JSONObjectProtectorUtils.getJSONObject(jSONObject, "sw"), "gop");
                } else {
                    VEVideoEncodeSettings vEVideoEncodeSettings6 = this.exportVideoEncodeSettings;
                    if (vEVideoEncodeSettings6.isSupportHWEncoder) {
                        i3 = vEVideoCompileEncodeSettings.mSWEncodeSetting.mGop;
                    } else {
                        i3 = vEVideoEncodeSettings6.gopSize;
                    }
                }
                vEVideoSWEncodeSettings5.mGop = i3;
                return vEVideoCompileEncodeSettings;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ve.VEVideoEncodeSettings$Builder", "parseJsonToSetting", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                C1765120vvP.LIZJ("VEVideoEncodeSettings", O.C("parseJsonToSetting : external json str parse error : ", e.getLocalizedMessage()));
                return vEVideoCompileEncodeSettings;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:104:0x024d A[Catch: JSONException -> 0x036d, TryCatch #0 {JSONException -> 0x036d, blocks: (B:3:0x0020, B:6:0x002d, B:8:0x0038, B:10:0x003e, B:12:0x0049, B:14:0x004d, B:16:0x0059, B:24:0x0071, B:26:0x007f, B:28:0x0091, B:30:0x0096, B:32:0x00a9, B:33:0x00ab, B:34:0x00af, B:57:0x015f, B:59:0x016d, B:61:0x017f, B:63:0x0184, B:65:0x0197, B:66:0x0199, B:68:0x019e, B:35:0x00c1, B:37:0x00cf, B:39:0x00e1, B:41:0x00e5, B:43:0x00f8, B:44:0x00fa, B:45:0x00fe, B:46:0x0110, B:48:0x011e, B:50:0x0130, B:52:0x0135, B:54:0x0148, B:55:0x014a, B:56:0x014d, B:67:0x019b, B:71:0x01b5, B:73:0x01c6, B:75:0x01cc, B:78:0x01e2, B:80:0x01f0, B:82:0x01f5, B:84:0x0201, B:85:0x0203, B:150:0x033c, B:86:0x0205, B:88:0x020f, B:90:0x0214, B:92:0x0220, B:93:0x0222, B:149:0x0332, B:94:0x0224, B:96:0x022e, B:98:0x0233, B:100:0x023f, B:101:0x0241, B:148:0x0328, B:102:0x0243, B:104:0x024d, B:106:0x0252, B:108:0x025e, B:109:0x0260, B:147:0x031e, B:110:0x0262, B:112:0x026e, B:114:0x0273, B:116:0x0281, B:117:0x0283, B:146:0x0312, B:118:0x0285, B:120:0x0291, B:122:0x0296, B:124:0x02a4, B:125:0x02a6, B:145:0x0307, B:126:0x02a8, B:128:0x02b4, B:130:0x02b9, B:132:0x02c7, B:133:0x02c9, B:144:0x02fc, B:134:0x02cb, B:136:0x02d7, B:138:0x02dc, B:140:0x02ea, B:141:0x02ec, B:143:0x02f1, B:142:0x02ee, B:153:0x034b, B:155:0x0356, B:157:0x035c, B:160:0x036a, B:158:0x035f, B:159:0x0362, B:76:0x01cf, B:77:0x01d2, B:13:0x004b, B:11:0x0041), top: B:165:0x0020 }] */
        /* JADX WARN: Removed duplicated region for block: B:112:0x026e A[Catch: JSONException -> 0x036d, TryCatch #0 {JSONException -> 0x036d, blocks: (B:3:0x0020, B:6:0x002d, B:8:0x0038, B:10:0x003e, B:12:0x0049, B:14:0x004d, B:16:0x0059, B:24:0x0071, B:26:0x007f, B:28:0x0091, B:30:0x0096, B:32:0x00a9, B:33:0x00ab, B:34:0x00af, B:57:0x015f, B:59:0x016d, B:61:0x017f, B:63:0x0184, B:65:0x0197, B:66:0x0199, B:68:0x019e, B:35:0x00c1, B:37:0x00cf, B:39:0x00e1, B:41:0x00e5, B:43:0x00f8, B:44:0x00fa, B:45:0x00fe, B:46:0x0110, B:48:0x011e, B:50:0x0130, B:52:0x0135, B:54:0x0148, B:55:0x014a, B:56:0x014d, B:67:0x019b, B:71:0x01b5, B:73:0x01c6, B:75:0x01cc, B:78:0x01e2, B:80:0x01f0, B:82:0x01f5, B:84:0x0201, B:85:0x0203, B:150:0x033c, B:86:0x0205, B:88:0x020f, B:90:0x0214, B:92:0x0220, B:93:0x0222, B:149:0x0332, B:94:0x0224, B:96:0x022e, B:98:0x0233, B:100:0x023f, B:101:0x0241, B:148:0x0328, B:102:0x0243, B:104:0x024d, B:106:0x0252, B:108:0x025e, B:109:0x0260, B:147:0x031e, B:110:0x0262, B:112:0x026e, B:114:0x0273, B:116:0x0281, B:117:0x0283, B:146:0x0312, B:118:0x0285, B:120:0x0291, B:122:0x0296, B:124:0x02a4, B:125:0x02a6, B:145:0x0307, B:126:0x02a8, B:128:0x02b4, B:130:0x02b9, B:132:0x02c7, B:133:0x02c9, B:144:0x02fc, B:134:0x02cb, B:136:0x02d7, B:138:0x02dc, B:140:0x02ea, B:141:0x02ec, B:143:0x02f1, B:142:0x02ee, B:153:0x034b, B:155:0x0356, B:157:0x035c, B:160:0x036a, B:158:0x035f, B:159:0x0362, B:76:0x01cf, B:77:0x01d2, B:13:0x004b, B:11:0x0041), top: B:165:0x0020 }] */
        /* JADX WARN: Removed duplicated region for block: B:120:0x0291 A[Catch: JSONException -> 0x036d, TryCatch #0 {JSONException -> 0x036d, blocks: (B:3:0x0020, B:6:0x002d, B:8:0x0038, B:10:0x003e, B:12:0x0049, B:14:0x004d, B:16:0x0059, B:24:0x0071, B:26:0x007f, B:28:0x0091, B:30:0x0096, B:32:0x00a9, B:33:0x00ab, B:34:0x00af, B:57:0x015f, B:59:0x016d, B:61:0x017f, B:63:0x0184, B:65:0x0197, B:66:0x0199, B:68:0x019e, B:35:0x00c1, B:37:0x00cf, B:39:0x00e1, B:41:0x00e5, B:43:0x00f8, B:44:0x00fa, B:45:0x00fe, B:46:0x0110, B:48:0x011e, B:50:0x0130, B:52:0x0135, B:54:0x0148, B:55:0x014a, B:56:0x014d, B:67:0x019b, B:71:0x01b5, B:73:0x01c6, B:75:0x01cc, B:78:0x01e2, B:80:0x01f0, B:82:0x01f5, B:84:0x0201, B:85:0x0203, B:150:0x033c, B:86:0x0205, B:88:0x020f, B:90:0x0214, B:92:0x0220, B:93:0x0222, B:149:0x0332, B:94:0x0224, B:96:0x022e, B:98:0x0233, B:100:0x023f, B:101:0x0241, B:148:0x0328, B:102:0x0243, B:104:0x024d, B:106:0x0252, B:108:0x025e, B:109:0x0260, B:147:0x031e, B:110:0x0262, B:112:0x026e, B:114:0x0273, B:116:0x0281, B:117:0x0283, B:146:0x0312, B:118:0x0285, B:120:0x0291, B:122:0x0296, B:124:0x02a4, B:125:0x02a6, B:145:0x0307, B:126:0x02a8, B:128:0x02b4, B:130:0x02b9, B:132:0x02c7, B:133:0x02c9, B:144:0x02fc, B:134:0x02cb, B:136:0x02d7, B:138:0x02dc, B:140:0x02ea, B:141:0x02ec, B:143:0x02f1, B:142:0x02ee, B:153:0x034b, B:155:0x0356, B:157:0x035c, B:160:0x036a, B:158:0x035f, B:159:0x0362, B:76:0x01cf, B:77:0x01d2, B:13:0x004b, B:11:0x0041), top: B:165:0x0020 }] */
        /* JADX WARN: Removed duplicated region for block: B:128:0x02b4 A[Catch: JSONException -> 0x036d, TryCatch #0 {JSONException -> 0x036d, blocks: (B:3:0x0020, B:6:0x002d, B:8:0x0038, B:10:0x003e, B:12:0x0049, B:14:0x004d, B:16:0x0059, B:24:0x0071, B:26:0x007f, B:28:0x0091, B:30:0x0096, B:32:0x00a9, B:33:0x00ab, B:34:0x00af, B:57:0x015f, B:59:0x016d, B:61:0x017f, B:63:0x0184, B:65:0x0197, B:66:0x0199, B:68:0x019e, B:35:0x00c1, B:37:0x00cf, B:39:0x00e1, B:41:0x00e5, B:43:0x00f8, B:44:0x00fa, B:45:0x00fe, B:46:0x0110, B:48:0x011e, B:50:0x0130, B:52:0x0135, B:54:0x0148, B:55:0x014a, B:56:0x014d, B:67:0x019b, B:71:0x01b5, B:73:0x01c6, B:75:0x01cc, B:78:0x01e2, B:80:0x01f0, B:82:0x01f5, B:84:0x0201, B:85:0x0203, B:150:0x033c, B:86:0x0205, B:88:0x020f, B:90:0x0214, B:92:0x0220, B:93:0x0222, B:149:0x0332, B:94:0x0224, B:96:0x022e, B:98:0x0233, B:100:0x023f, B:101:0x0241, B:148:0x0328, B:102:0x0243, B:104:0x024d, B:106:0x0252, B:108:0x025e, B:109:0x0260, B:147:0x031e, B:110:0x0262, B:112:0x026e, B:114:0x0273, B:116:0x0281, B:117:0x0283, B:146:0x0312, B:118:0x0285, B:120:0x0291, B:122:0x0296, B:124:0x02a4, B:125:0x02a6, B:145:0x0307, B:126:0x02a8, B:128:0x02b4, B:130:0x02b9, B:132:0x02c7, B:133:0x02c9, B:144:0x02fc, B:134:0x02cb, B:136:0x02d7, B:138:0x02dc, B:140:0x02ea, B:141:0x02ec, B:143:0x02f1, B:142:0x02ee, B:153:0x034b, B:155:0x0356, B:157:0x035c, B:160:0x036a, B:158:0x035f, B:159:0x0362, B:76:0x01cf, B:77:0x01d2, B:13:0x004b, B:11:0x0041), top: B:165:0x0020 }] */
        /* JADX WARN: Removed duplicated region for block: B:136:0x02d7 A[Catch: JSONException -> 0x036d, TryCatch #0 {JSONException -> 0x036d, blocks: (B:3:0x0020, B:6:0x002d, B:8:0x0038, B:10:0x003e, B:12:0x0049, B:14:0x004d, B:16:0x0059, B:24:0x0071, B:26:0x007f, B:28:0x0091, B:30:0x0096, B:32:0x00a9, B:33:0x00ab, B:34:0x00af, B:57:0x015f, B:59:0x016d, B:61:0x017f, B:63:0x0184, B:65:0x0197, B:66:0x0199, B:68:0x019e, B:35:0x00c1, B:37:0x00cf, B:39:0x00e1, B:41:0x00e5, B:43:0x00f8, B:44:0x00fa, B:45:0x00fe, B:46:0x0110, B:48:0x011e, B:50:0x0130, B:52:0x0135, B:54:0x0148, B:55:0x014a, B:56:0x014d, B:67:0x019b, B:71:0x01b5, B:73:0x01c6, B:75:0x01cc, B:78:0x01e2, B:80:0x01f0, B:82:0x01f5, B:84:0x0201, B:85:0x0203, B:150:0x033c, B:86:0x0205, B:88:0x020f, B:90:0x0214, B:92:0x0220, B:93:0x0222, B:149:0x0332, B:94:0x0224, B:96:0x022e, B:98:0x0233, B:100:0x023f, B:101:0x0241, B:148:0x0328, B:102:0x0243, B:104:0x024d, B:106:0x0252, B:108:0x025e, B:109:0x0260, B:147:0x031e, B:110:0x0262, B:112:0x026e, B:114:0x0273, B:116:0x0281, B:117:0x0283, B:146:0x0312, B:118:0x0285, B:120:0x0291, B:122:0x0296, B:124:0x02a4, B:125:0x02a6, B:145:0x0307, B:126:0x02a8, B:128:0x02b4, B:130:0x02b9, B:132:0x02c7, B:133:0x02c9, B:144:0x02fc, B:134:0x02cb, B:136:0x02d7, B:138:0x02dc, B:140:0x02ea, B:141:0x02ec, B:143:0x02f1, B:142:0x02ee, B:153:0x034b, B:155:0x0356, B:157:0x035c, B:160:0x036a, B:158:0x035f, B:159:0x0362, B:76:0x01cf, B:77:0x01d2, B:13:0x004b, B:11:0x0041), top: B:165:0x0020 }] */
        /* JADX WARN: Removed duplicated region for block: B:159:0x0362 A[Catch: JSONException -> 0x036d, TryCatch #0 {JSONException -> 0x036d, blocks: (B:3:0x0020, B:6:0x002d, B:8:0x0038, B:10:0x003e, B:12:0x0049, B:14:0x004d, B:16:0x0059, B:24:0x0071, B:26:0x007f, B:28:0x0091, B:30:0x0096, B:32:0x00a9, B:33:0x00ab, B:34:0x00af, B:57:0x015f, B:59:0x016d, B:61:0x017f, B:63:0x0184, B:65:0x0197, B:66:0x0199, B:68:0x019e, B:35:0x00c1, B:37:0x00cf, B:39:0x00e1, B:41:0x00e5, B:43:0x00f8, B:44:0x00fa, B:45:0x00fe, B:46:0x0110, B:48:0x011e, B:50:0x0130, B:52:0x0135, B:54:0x0148, B:55:0x014a, B:56:0x014d, B:67:0x019b, B:71:0x01b5, B:73:0x01c6, B:75:0x01cc, B:78:0x01e2, B:80:0x01f0, B:82:0x01f5, B:84:0x0201, B:85:0x0203, B:150:0x033c, B:86:0x0205, B:88:0x020f, B:90:0x0214, B:92:0x0220, B:93:0x0222, B:149:0x0332, B:94:0x0224, B:96:0x022e, B:98:0x0233, B:100:0x023f, B:101:0x0241, B:148:0x0328, B:102:0x0243, B:104:0x024d, B:106:0x0252, B:108:0x025e, B:109:0x0260, B:147:0x031e, B:110:0x0262, B:112:0x026e, B:114:0x0273, B:116:0x0281, B:117:0x0283, B:146:0x0312, B:118:0x0285, B:120:0x0291, B:122:0x0296, B:124:0x02a4, B:125:0x02a6, B:145:0x0307, B:126:0x02a8, B:128:0x02b4, B:130:0x02b9, B:132:0x02c7, B:133:0x02c9, B:144:0x02fc, B:134:0x02cb, B:136:0x02d7, B:138:0x02dc, B:140:0x02ea, B:141:0x02ec, B:143:0x02f1, B:142:0x02ee, B:153:0x034b, B:155:0x0356, B:157:0x035c, B:160:0x036a, B:158:0x035f, B:159:0x0362, B:76:0x01cf, B:77:0x01d2, B:13:0x004b, B:11:0x0041), top: B:165:0x0020 }] */
        /* JADX WARN: Removed duplicated region for block: B:16:0x0059 A[Catch: JSONException -> 0x036d, TryCatch #0 {JSONException -> 0x036d, blocks: (B:3:0x0020, B:6:0x002d, B:8:0x0038, B:10:0x003e, B:12:0x0049, B:14:0x004d, B:16:0x0059, B:24:0x0071, B:26:0x007f, B:28:0x0091, B:30:0x0096, B:32:0x00a9, B:33:0x00ab, B:34:0x00af, B:57:0x015f, B:59:0x016d, B:61:0x017f, B:63:0x0184, B:65:0x0197, B:66:0x0199, B:68:0x019e, B:35:0x00c1, B:37:0x00cf, B:39:0x00e1, B:41:0x00e5, B:43:0x00f8, B:44:0x00fa, B:45:0x00fe, B:46:0x0110, B:48:0x011e, B:50:0x0130, B:52:0x0135, B:54:0x0148, B:55:0x014a, B:56:0x014d, B:67:0x019b, B:71:0x01b5, B:73:0x01c6, B:75:0x01cc, B:78:0x01e2, B:80:0x01f0, B:82:0x01f5, B:84:0x0201, B:85:0x0203, B:150:0x033c, B:86:0x0205, B:88:0x020f, B:90:0x0214, B:92:0x0220, B:93:0x0222, B:149:0x0332, B:94:0x0224, B:96:0x022e, B:98:0x0233, B:100:0x023f, B:101:0x0241, B:148:0x0328, B:102:0x0243, B:104:0x024d, B:106:0x0252, B:108:0x025e, B:109:0x0260, B:147:0x031e, B:110:0x0262, B:112:0x026e, B:114:0x0273, B:116:0x0281, B:117:0x0283, B:146:0x0312, B:118:0x0285, B:120:0x0291, B:122:0x0296, B:124:0x02a4, B:125:0x02a6, B:145:0x0307, B:126:0x02a8, B:128:0x02b4, B:130:0x02b9, B:132:0x02c7, B:133:0x02c9, B:144:0x02fc, B:134:0x02cb, B:136:0x02d7, B:138:0x02dc, B:140:0x02ea, B:141:0x02ec, B:143:0x02f1, B:142:0x02ee, B:153:0x034b, B:155:0x0356, B:157:0x035c, B:160:0x036a, B:158:0x035f, B:159:0x0362, B:76:0x01cf, B:77:0x01d2, B:13:0x004b, B:11:0x0041), top: B:165:0x0020 }] */
        /* JADX WARN: Removed duplicated region for block: B:77:0x01d2 A[Catch: JSONException -> 0x036d, TryCatch #0 {JSONException -> 0x036d, blocks: (B:3:0x0020, B:6:0x002d, B:8:0x0038, B:10:0x003e, B:12:0x0049, B:14:0x004d, B:16:0x0059, B:24:0x0071, B:26:0x007f, B:28:0x0091, B:30:0x0096, B:32:0x00a9, B:33:0x00ab, B:34:0x00af, B:57:0x015f, B:59:0x016d, B:61:0x017f, B:63:0x0184, B:65:0x0197, B:66:0x0199, B:68:0x019e, B:35:0x00c1, B:37:0x00cf, B:39:0x00e1, B:41:0x00e5, B:43:0x00f8, B:44:0x00fa, B:45:0x00fe, B:46:0x0110, B:48:0x011e, B:50:0x0130, B:52:0x0135, B:54:0x0148, B:55:0x014a, B:56:0x014d, B:67:0x019b, B:71:0x01b5, B:73:0x01c6, B:75:0x01cc, B:78:0x01e2, B:80:0x01f0, B:82:0x01f5, B:84:0x0201, B:85:0x0203, B:150:0x033c, B:86:0x0205, B:88:0x020f, B:90:0x0214, B:92:0x0220, B:93:0x0222, B:149:0x0332, B:94:0x0224, B:96:0x022e, B:98:0x0233, B:100:0x023f, B:101:0x0241, B:148:0x0328, B:102:0x0243, B:104:0x024d, B:106:0x0252, B:108:0x025e, B:109:0x0260, B:147:0x031e, B:110:0x0262, B:112:0x026e, B:114:0x0273, B:116:0x0281, B:117:0x0283, B:146:0x0312, B:118:0x0285, B:120:0x0291, B:122:0x0296, B:124:0x02a4, B:125:0x02a6, B:145:0x0307, B:126:0x02a8, B:128:0x02b4, B:130:0x02b9, B:132:0x02c7, B:133:0x02c9, B:144:0x02fc, B:134:0x02cb, B:136:0x02d7, B:138:0x02dc, B:140:0x02ea, B:141:0x02ec, B:143:0x02f1, B:142:0x02ee, B:153:0x034b, B:155:0x0356, B:157:0x035c, B:160:0x036a, B:158:0x035f, B:159:0x0362, B:76:0x01cf, B:77:0x01d2, B:13:0x004b, B:11:0x0041), top: B:165:0x0020 }] */
        /* JADX WARN: Removed duplicated region for block: B:80:0x01f0 A[Catch: JSONException -> 0x036d, TryCatch #0 {JSONException -> 0x036d, blocks: (B:3:0x0020, B:6:0x002d, B:8:0x0038, B:10:0x003e, B:12:0x0049, B:14:0x004d, B:16:0x0059, B:24:0x0071, B:26:0x007f, B:28:0x0091, B:30:0x0096, B:32:0x00a9, B:33:0x00ab, B:34:0x00af, B:57:0x015f, B:59:0x016d, B:61:0x017f, B:63:0x0184, B:65:0x0197, B:66:0x0199, B:68:0x019e, B:35:0x00c1, B:37:0x00cf, B:39:0x00e1, B:41:0x00e5, B:43:0x00f8, B:44:0x00fa, B:45:0x00fe, B:46:0x0110, B:48:0x011e, B:50:0x0130, B:52:0x0135, B:54:0x0148, B:55:0x014a, B:56:0x014d, B:67:0x019b, B:71:0x01b5, B:73:0x01c6, B:75:0x01cc, B:78:0x01e2, B:80:0x01f0, B:82:0x01f5, B:84:0x0201, B:85:0x0203, B:150:0x033c, B:86:0x0205, B:88:0x020f, B:90:0x0214, B:92:0x0220, B:93:0x0222, B:149:0x0332, B:94:0x0224, B:96:0x022e, B:98:0x0233, B:100:0x023f, B:101:0x0241, B:148:0x0328, B:102:0x0243, B:104:0x024d, B:106:0x0252, B:108:0x025e, B:109:0x0260, B:147:0x031e, B:110:0x0262, B:112:0x026e, B:114:0x0273, B:116:0x0281, B:117:0x0283, B:146:0x0312, B:118:0x0285, B:120:0x0291, B:122:0x0296, B:124:0x02a4, B:125:0x02a6, B:145:0x0307, B:126:0x02a8, B:128:0x02b4, B:130:0x02b9, B:132:0x02c7, B:133:0x02c9, B:144:0x02fc, B:134:0x02cb, B:136:0x02d7, B:138:0x02dc, B:140:0x02ea, B:141:0x02ec, B:143:0x02f1, B:142:0x02ee, B:153:0x034b, B:155:0x0356, B:157:0x035c, B:160:0x036a, B:158:0x035f, B:159:0x0362, B:76:0x01cf, B:77:0x01d2, B:13:0x004b, B:11:0x0041), top: B:165:0x0020 }] */
        /* JADX WARN: Removed duplicated region for block: B:88:0x020f A[Catch: JSONException -> 0x036d, TryCatch #0 {JSONException -> 0x036d, blocks: (B:3:0x0020, B:6:0x002d, B:8:0x0038, B:10:0x003e, B:12:0x0049, B:14:0x004d, B:16:0x0059, B:24:0x0071, B:26:0x007f, B:28:0x0091, B:30:0x0096, B:32:0x00a9, B:33:0x00ab, B:34:0x00af, B:57:0x015f, B:59:0x016d, B:61:0x017f, B:63:0x0184, B:65:0x0197, B:66:0x0199, B:68:0x019e, B:35:0x00c1, B:37:0x00cf, B:39:0x00e1, B:41:0x00e5, B:43:0x00f8, B:44:0x00fa, B:45:0x00fe, B:46:0x0110, B:48:0x011e, B:50:0x0130, B:52:0x0135, B:54:0x0148, B:55:0x014a, B:56:0x014d, B:67:0x019b, B:71:0x01b5, B:73:0x01c6, B:75:0x01cc, B:78:0x01e2, B:80:0x01f0, B:82:0x01f5, B:84:0x0201, B:85:0x0203, B:150:0x033c, B:86:0x0205, B:88:0x020f, B:90:0x0214, B:92:0x0220, B:93:0x0222, B:149:0x0332, B:94:0x0224, B:96:0x022e, B:98:0x0233, B:100:0x023f, B:101:0x0241, B:148:0x0328, B:102:0x0243, B:104:0x024d, B:106:0x0252, B:108:0x025e, B:109:0x0260, B:147:0x031e, B:110:0x0262, B:112:0x026e, B:114:0x0273, B:116:0x0281, B:117:0x0283, B:146:0x0312, B:118:0x0285, B:120:0x0291, B:122:0x0296, B:124:0x02a4, B:125:0x02a6, B:145:0x0307, B:126:0x02a8, B:128:0x02b4, B:130:0x02b9, B:132:0x02c7, B:133:0x02c9, B:144:0x02fc, B:134:0x02cb, B:136:0x02d7, B:138:0x02dc, B:140:0x02ea, B:141:0x02ec, B:143:0x02f1, B:142:0x02ee, B:153:0x034b, B:155:0x0356, B:157:0x035c, B:160:0x036a, B:158:0x035f, B:159:0x0362, B:76:0x01cf, B:77:0x01d2, B:13:0x004b, B:11:0x0041), top: B:165:0x0020 }] */
        /* JADX WARN: Removed duplicated region for block: B:96:0x022e A[Catch: JSONException -> 0x036d, TryCatch #0 {JSONException -> 0x036d, blocks: (B:3:0x0020, B:6:0x002d, B:8:0x0038, B:10:0x003e, B:12:0x0049, B:14:0x004d, B:16:0x0059, B:24:0x0071, B:26:0x007f, B:28:0x0091, B:30:0x0096, B:32:0x00a9, B:33:0x00ab, B:34:0x00af, B:57:0x015f, B:59:0x016d, B:61:0x017f, B:63:0x0184, B:65:0x0197, B:66:0x0199, B:68:0x019e, B:35:0x00c1, B:37:0x00cf, B:39:0x00e1, B:41:0x00e5, B:43:0x00f8, B:44:0x00fa, B:45:0x00fe, B:46:0x0110, B:48:0x011e, B:50:0x0130, B:52:0x0135, B:54:0x0148, B:55:0x014a, B:56:0x014d, B:67:0x019b, B:71:0x01b5, B:73:0x01c6, B:75:0x01cc, B:78:0x01e2, B:80:0x01f0, B:82:0x01f5, B:84:0x0201, B:85:0x0203, B:150:0x033c, B:86:0x0205, B:88:0x020f, B:90:0x0214, B:92:0x0220, B:93:0x0222, B:149:0x0332, B:94:0x0224, B:96:0x022e, B:98:0x0233, B:100:0x023f, B:101:0x0241, B:148:0x0328, B:102:0x0243, B:104:0x024d, B:106:0x0252, B:108:0x025e, B:109:0x0260, B:147:0x031e, B:110:0x0262, B:112:0x026e, B:114:0x0273, B:116:0x0281, B:117:0x0283, B:146:0x0312, B:118:0x0285, B:120:0x0291, B:122:0x0296, B:124:0x02a4, B:125:0x02a6, B:145:0x0307, B:126:0x02a8, B:128:0x02b4, B:130:0x02b9, B:132:0x02c7, B:133:0x02c9, B:144:0x02fc, B:134:0x02cb, B:136:0x02d7, B:138:0x02dc, B:140:0x02ea, B:141:0x02ec, B:143:0x02f1, B:142:0x02ee, B:153:0x034b, B:155:0x0356, B:157:0x035c, B:160:0x036a, B:158:0x035f, B:159:0x0362, B:76:0x01cf, B:77:0x01d2, B:13:0x004b, B:11:0x0041), top: B:165:0x0020 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private com.ss.android.vesdk.settings.VEVideoHWEncodeSettings parseJsonToHwCompileSetting(org.json.JSONObject r21) {
            /*
                Method dump skipped, instructions count: 918
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.vesdk.VEVideoEncodeSettings.Builder.parseJsonToHwCompileSetting(org.json.JSONObject):com.ss.android.vesdk.settings.VEVideoHWEncodeSettings");
        }

        public Builder setEnableRemuxVideo(boolean z, boolean z2) {
            VEVideoEncodeSettings vEVideoEncodeSettings = this.exportVideoEncodeSettings;
            vEVideoEncodeSettings.enableRemuxVideo = z;
            vEVideoEncodeSettings.enableRemuxVideoForRotation = z2;
            return this;
        }

        public Builder setEncodeStandardMaxPixelCount(ENCODE_STANDARD encode_standard, int i) {
            this.supportEncodeMaxPixels.put(encode_standard, Integer.valueOf(i));
            return this;
        }

        public Builder setVideoRes(int i, int i2) {
            VESize vESize = this.exportVideoEncodeSettings.outputSize;
            vESize.width = i;
            vESize.height = i2;
            return this;
        }

        public Builder setWatermarkVideoRes(int i, int i2) {
            VESize vESize = this.exportVideoEncodeSettings.watermarkSize;
            vESize.width = i;
            vESize.height = i2;
            return this;
        }

        public Builder setFps(int i, int i2) {
            if (i2 > 0 && i2 < i) {
                VEVideoEncodeSettings vEVideoEncodeSettings = this.exportVideoEncodeSettings;
                vEVideoEncodeSettings.fps = i;
                vEVideoEncodeSettings.publishFps = i2;
                return this;
            }
            VEVideoEncodeSettings vEVideoEncodeSettings2 = this.exportVideoEncodeSettings;
            vEVideoEncodeSettings2.fps = i;
            vEVideoEncodeSettings2.publishFps = -1;
            return this;
        }

        public Builder(int i, VEVideoEncodeSettings vEVideoEncodeSettings) {
            this.supportEncodeMaxPixels = new HashMap();
            this.mUsage = i;
            this.exportVideoEncodeSettings = vEVideoEncodeSettings;
            initBuilderFromVEConfigCenter();
        }

        public Builder setVideoBitrate(ENCODE_BITRATE_MODE encode_bitrate_mode, int i) {
            this.exportVideoEncodeSettings.bitrateMode = encode_bitrate_mode;
            int i2 = C1766740vy1.LIZ[encode_bitrate_mode.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            this.exportVideoEncodeSettings.bps = i;
                            return this;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("CompileTime BUG. Unhandled enum value ");
                        sb.append(encode_bitrate_mode.toString());
                        throw new IllegalStateException(StringBuilderCache.release(sb));
                    }
                    this.exportVideoEncodeSettings.swQP = i;
                    return this;
                }
                this.exportVideoEncodeSettings.swCRF = i;
                return this;
            }
            this.exportVideoEncodeSettings.bps = i;
            return this;
        }
    }

    public VEVideoEncodeSettings() {
        this.mFitMode = VEVideoEncodeFitMode.CENTER_CROP;
        this.mMirrorMode = VEVideoEncodeMirrorMode.NO_MIRROR;
        this.resizeMode = 2;
        this.speed = 1.0f;
        this.outputSize = new VESize(576, 1024);
        this.watermarkSize = new VESize(-1, -1);
        this.externalSettingsJsonStr = null;
        this.bitrateMode = ENCODE_BITRATE_MODE.ENCODE_BITRATE_ABR;
        this.bps = 4194304;
        this.ignoreJsonBitrate = false;
        this.HwBps = -1;
        this.useSoftwareDecode = false;
        this.frameRate = 30;
        this.iFrameInterval = 1;
        this.swCRF = 19;
        this.swQPOffset = -1.0d;
        this.swHFpsOffset = 1.0d;
        this.swByteVC1Crf = 22;
        this.swSDCrfRatio = 1.0d;
        this.swFHDCrfRatio = 1.0d;
        this.swQP = 15;
        this.fps = -1;
        this.publishFps = -1;
        this.mvStillFramesPublishFps = -1;
        this.mvStillFramesWatermarkFps = -1;
        this.gopSize = 60;
        this.keyFrameDuration = -1;
        this.maxCacheDuration = -1;
        this.swPreset = ENCODE_PRESET.ENCODE_LEVEL_ULTRAFAST.ordinal();
        this.encodeStandard = ENCODE_STANDARD.ENCODE_STANDARD_H264.ordinal();
        this.encodeProfile = ENCODE_PROFILE.ENCODE_PROFILE_UNKNOWN.ordinal();
        this.swMaxrate = 15000000L;
        this.enableRemuxVideoRes = -1;
        this.enableRemuxVideoFPS = -1;
        this.enableRemuxVideoBitrate = -1;
        this.uploadingWithSynthesisCancelWritefile = false;
        this.enableUploadDirectly = false;
        this.enableCopyWithMetadata = false;
        this.hasBFrame = false;
        this.mEnableInvisibleWatermark = false;
        this.mVideoInvisibleWatermarkSettings = null;
        this.mRecordingMp4 = false;
        this.mTransitionKeyframeEnable = false;
        this.mTransitionKeyFrameVersion = -1;
        this.mTransitionFrameCount = 1;
        this.mTransitionKeyFrameMode = 0;
        this.mReEncodeOpt = false;
        this.mResolutionAlign = 16;
        this.mKeyFramePoints = null;
        this.banExtraDataLoop = false;
        this.image_compile_quality = 100.0f;
        this.encodeRotate = 0;
        this.qualityScoreType = VEQualityScoreType.VQScoreNone;
        this.qualityScoreSequenceId = "";
        VESize vESize = this.outputSize;
        vESize.width = 576;
        vESize.height = 1024;
        VESize vESize2 = this.watermarkSize;
        vESize2.width = -1;
        vESize2.height = -1;
        this.fps = -1;
        this.bps = 4194304;
        this.isSupportHWEncoder = true;
        this.compileType = COMPILE_TYPE.COMPILE_TYPE_MP4;
        initFromVEConfigCenter();
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void initFromVEConfigCenter() {
        /*
            r6 = this;
            boolean r0 = r6.enableHwBufferEncode
            r5 = 1
            if (r0 != 0) goto L17
            com.ss.android.vesdk.VEConfigCenter r2 = com.ss.android.vesdk.VEConfigCenter.getInstance()
            java.lang.String r0 = "ve_enable_compile_buffer_hw_encode"
            r1 = 0
            java.lang.Boolean r0 = r2.getValue(r0, r1)
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L18
        L17:
            r1 = 1
        L18:
            r6.enableHwBufferEncode = r1
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r4 = "KEY_ENABLE_BUFFER_HW_COMPILE: "
            r1.append(r4)
            boolean r0 = r6.enableHwBufferEncode
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r3 = "VEVideoEncodeSettings"
            X.C1765120vvP.LJI(r3, r0)
            r6.banExtraDataLoop = r5
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "AB isBanExtraDataLoop: "
            r1.append(r0)
            boolean r0 = r6.banExtraDataLoop
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1765120vvP.LJI(r3, r0)
            com.ss.android.vesdk.VEConfigCenter r1 = com.ss.android.vesdk.VEConfigCenter.getInstance()
            java.lang.String r0 = "remux_video_res"
            com.ss.android.vesdk.VEConfigCenter$ValuePkt r1 = r1.getValue(r0)
            if (r1 == 0) goto L95
            java.lang.Object r0 = r1.getValue()
            if (r0 == 0) goto L95
            java.lang.Object r0 = r1.getValue()
            boolean r0 = r0 instanceof java.lang.Integer
            if (r0 == 0) goto L95
            java.lang.Object r0 = r1.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r2 = r0.intValue()
            r6.enableRemuxVideoRes = r2
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "remuxVideoRes = "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1765120vvP.LJI(r3, r0)
        L81:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r4)
            boolean r0 = r6.enableHwBufferEncode
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1765120vvP.LJI(r3, r0)
            return
        L95:
            java.lang.String r0 = "No remux video resolution config"
            X.C1765120vvP.LJI(r3, r0)
            goto L81
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.vesdk.VEVideoEncodeSettings.initFromVEConfigCenter():void");
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEVideoEncodeSettings{compileType=");
        sb.append(this.compileType);
        sb.append(", rotate=");
        sb.append(this.rotate);
        sb.append(", resizeMode=");
        sb.append(this.resizeMode);
        sb.append(", resizeX=");
        sb.append(this.resizeX);
        sb.append(", resizeY=");
        sb.append(this.resizeY);
        sb.append(", speed=");
        sb.append(this.speed);
        sb.append(", outputSize=");
        sb.append(this.outputSize);
        sb.append(", watermarkSize=");
        sb.append(this.watermarkSize);
        sb.append(", bitrateMode=");
        sb.append(this.bitrateMode);
        sb.append(", bps=");
        sb.append(this.bps);
        sb.append(", swCRF=");
        sb.append(this.swCRF);
        sb.append(", swQPOffset=");
        sb.append(this.swQPOffset);
        sb.append(", swHFpsOffset=");
        sb.append(this.swHFpsOffset);
        sb.append(", swByteVC1Crf=");
        sb.append(this.swByteVC1Crf);
        sb.append(", swSDCrfRatio=");
        sb.append(this.swSDCrfRatio);
        sb.append(", swFHDCrfRatio=");
        sb.append(this.swFHDCrfRatio);
        sb.append(", swQP=");
        sb.append(this.swQP);
        sb.append(", fps=");
        sb.append(this.fps);
        sb.append(", publishFps=");
        sb.append(this.publishFps);
        sb.append(", mvStillFramesPublishFps=");
        sb.append(this.mvStillFramesPublishFps);
        sb.append(", mvStillFramesWatermarkFps=");
        sb.append(this.mvStillFramesWatermarkFps);
        sb.append(", gopSize=");
        sb.append(this.gopSize);
        sb.append(", swPreset=");
        sb.append(this.swPreset);
        sb.append(", encodeStandard=");
        sb.append(this.encodeStandard);
        sb.append(", encodeProfile=");
        sb.append(this.encodeProfile);
        sb.append(", swMaxrate=");
        sb.append(this.swMaxrate);
        sb.append(", isSupportHWEncoder=");
        sb.append(this.isSupportHWEncoder);
        sb.append(", enableHwBufferEncode=");
        sb.append(this.enableHwBufferEncode);
        sb.append(", enableRemuxVideo=");
        sb.append(this.enableRemuxVideo);
        sb.append(", enableRemuxVideoForRotation=");
        sb.append(this.enableRemuxVideoForRotation);
        sb.append(", enableRemuxVideoForShoot=");
        sb.append(this.enableRemuxVideoForShoot);
        sb.append(", enableByteVCRemuxVideo=");
        sb.append(this.enableByteVCRemuxVideo);
        sb.append(", enableInterLeave=");
        sb.append(this.enableInterLeave);
        sb.append(", enableAvInterLeave=");
        sb.append(this.enableAvInterLeave);
        sb.append(", enableHdr10BitEncode=");
        sb.append(this.enableHdr10BitEncode);
        sb.append(", hasBFrame=");
        sb.append(this.hasBFrame);
        sb.append(", mWatermarkParam=");
        sb.append(this.mWatermarkParam);
        sb.append(", mVideoWatermarkCompileEncodeSetting=");
        sb.append(this.mVideoWatermarkCompileEncodeSetting);
        sb.append(", mEnableInvisibleWatermark=");
        sb.append(this.mEnableInvisibleWatermark);
        sb.append(", mVideoInvisibleWatermarkSettings=");
        sb.append(this.mVideoInvisibleWatermarkSettings);
        sb.append(", mVideoCompileEncodeSetting=");
        sb.append(this.mVideoCompileEncodeSetting);
        sb.append(", mOptRemuxWithCopy=");
        sb.append(this.mOptRemuxWithCopy);
        sb.append(", mReEncodeOpt=");
        sb.append(this.mReEncodeOpt);
        sb.append(", mDescripiton=");
        sb.append(this.mDescription);
        sb.append(", mComment=");
        sb.append(this.mComment);
        sb.append(", mFitMode=");
        sb.append(this.mFitMode);
        sb.append(", videoTrc=");
        sb.append(this.mVideoTrc);
        sb.append(", encodeRotate=");
        sb.append(this.encodeRotate);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setCompileType(COMPILE_TYPE compile_type) {
        this.compileType = compile_type;
    }

    public void setEnableAvInterLeave(boolean z) {
        this.enableAvInterLeave = z;
    }

    public void setEnableCopyWithMetadata(boolean z) {
        this.enableCopyWithMetadata = z;
    }

    public void setEnableHdr10BitEncode(boolean z) {
        this.enableHdr10BitEncode = z;
    }

    public void setEnableInterLeave(boolean z) {
        this.enableInterLeave = z;
    }

    public void setEnableRemuxVideo(boolean z) {
        this.enableRemuxVideo = z;
    }

    public void setEnableRemuxVideoBitrate(int i) {
        this.enableRemuxVideoBitrate = i;
    }

    public void setEnableRemuxVideoFPS(int i) {
        this.enableRemuxVideoFPS = i;
    }

    public void setEnableRemuxVideoForRotation(boolean z) {
        this.enableRemuxVideoForRotation = z;
    }

    public void setEnableRemuxVideoForShoot(boolean z) {
        this.enableRemuxVideoForShoot = z;
    }

    public void setEnableRemuxVideoRes(int i) {
        this.enableRemuxVideoRes = i;
    }

    public void setEnableUploadDirectly(boolean z) {
        this.enableUploadDirectly = z;
    }

    public void setEncodeRotate(int i) {
        this.encodeRotate = i;
    }

    public void setFitMode(VEVideoEncodeFitMode vEVideoEncodeFitMode) {
        this.mFitMode = vEVideoEncodeFitMode;
    }

    public void setGopSize(int i) {
        this.gopSize = i;
    }

    public void setHwBps(int i) {
        this.HwBps = i;
    }

    public void setIgnoreJsonBitrate(boolean z) {
        this.ignoreJsonBitrate = z;
    }

    public void setImageCompileQuality(float f) {
        this.image_compile_quality = f;
    }

    public void setMVStillFramesPublishFps(int i) {
        this.mvStillFramesPublishFps = i;
    }

    public void setMVStillFramesWatermarkFps(int i) {
        this.mvStillFramesWatermarkFps = i;
    }

    public void setQualityScoreSequenceId(String str) {
        this.qualityScoreSequenceId = str;
    }

    public void setQualityScoreType(VEQualityScoreType vEQualityScoreType) {
        this.qualityScoreType = vEQualityScoreType;
    }

    public void setResizeMode(int i) {
        this.resizeMode = i;
    }

    public void setResizeX(float f) {
        this.resizeX = f;
    }

    public void setResizeY(float f) {
        this.resizeY = f;
    }

    public void setRotate(int i) {
        this.rotate = i;
    }

    public void setSpeed(float f) {
        this.speed = f;
    }

    public void setSupportHwEnc(boolean z) {
        this.isSupportHWEncoder = z;
    }

    public void setUploadingWithSynthesisCancelWritefile(boolean z) {
        this.uploadingWithSynthesisCancelWritefile = z;
    }

    public void setUseSoftwareDecode(boolean z) {
        this.useSoftwareDecode = z;
    }

    public void setVideoTrc(int i) {
        this.mVideoTrc = i;
    }

    public enum ENCODE_BITRATE_MODE implements Parcelable {
        ENCODE_BITRATE_ABR,
        ENCODE_BITRATE_CRF,
        ENCODE_BITRATE_QP,
        ENCODE_BITRATE_VBR;

        public static final ENCODE_BITRATE_MODE[] values = values();
        public static final Parcelable.Creator<ENCODE_BITRATE_MODE> CREATOR = new Parcelable.Creator<ENCODE_BITRATE_MODE>() { // from class: X.0vy3
            @Override // android.os.Parcelable.Creator
            public final VEVideoEncodeSettings.ENCODE_BITRATE_MODE[] newArray(int i) {
                return new VEVideoEncodeSettings.ENCODE_BITRATE_MODE[i];
            }

            @Override // android.os.Parcelable.Creator
            public final VEVideoEncodeSettings.ENCODE_BITRATE_MODE createFromParcel(Parcel parcel) {
                return VEVideoEncodeSettings.ENCODE_BITRATE_MODE.values()[parcel.readInt()];
            }
        };

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public static ENCODE_BITRATE_MODE fromInteger(int i) {
            return values[i];
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(ordinal());
        }
    }

    public void setBps(int i) {
        this.bitrateMode = ENCODE_BITRATE_MODE.ENCODE_BITRATE_VBR;
        this.bps = i;
    }

    public void setEncodeProfile(ENCODE_PROFILE encode_profile) {
        this.encodeProfile = encode_profile.ordinal();
    }

    public void setFps(int i) {
        this.fps = i;
        this.publishFps = -1;
    }

    public void setQP(int i) {
        this.bitrateMode = ENCODE_BITRATE_MODE.ENCODE_BITRATE_QP;
        this.swQP = i;
    }

    public void setSWCRF(int i) {
        this.bitrateMode = ENCODE_BITRATE_MODE.ENCODE_BITRATE_CRF;
        this.swCRF = i;
    }

    public void setSwPreset(ENCODE_PRESET encode_preset) {
        this.swPreset = encode_preset.ordinal();
    }

    public void setVideoSWOptCrf(int i) {
        this.mVideoCompileEncodeSetting.mSWEncodeSetting.mCrf = i;
    }

    public boolean setVideoHwEnc(boolean z) {
        VEVideoCompileEncodeSettings vEVideoCompileEncodeSettings = this.mVideoCompileEncodeSetting;
        if (vEVideoCompileEncodeSettings.isSupportHWEncoder) {
            vEVideoCompileEncodeSettings.useHWEncoder = z;
        } else {
            vEVideoCompileEncodeSettings.useHWEncoder = false;
        }
        return vEVideoCompileEncodeSettings.useHWEncoder;
    }

    public boolean setVideoInvisibleWatermarkSettings(VideoInvisibleWatermarkSettings videoInvisibleWatermarkSettings) {
        boolean z;
        this.mVideoInvisibleWatermarkSettings = videoInvisibleWatermarkSettings;
        if (videoInvisibleWatermarkSettings != null) {
            z = true;
        } else {
            z = false;
        }
        this.mEnableInvisibleWatermark = z;
        return true;
    }

    public boolean setWatermark(VEWatermarkParam vEWatermarkParam) {
        if (vEWatermarkParam != null) {
            if (vEWatermarkParam.getEntities() != null) {
                this.mWatermarkParam = vEWatermarkParam;
                return true;
            }
            return false;
        }
        this.mWatermarkParam = null;
        return true;
    }

    public void adjustVideoCompileEncodeSetting(int i) {
        if (i != 1) {
            if (i == 2) {
                VEVideoCompileEncodeSettings vEVideoCompileEncodeSettings = this.mVideoCompileEncodeSetting;
                if (vEVideoCompileEncodeSettings != null) {
                    this.mVideoWatermarkCompileEncodeSetting = vEVideoCompileEncodeSettings;
                }
                if (this.outputSize.isValid()) {
                    VESize vESize = this.watermarkSize;
                    VESize vESize2 = this.outputSize;
                    vESize.width = vESize2.width;
                    vESize.height = vESize2.height;
                    return;
                }
                return;
            }
            return;
        }
        VEVideoCompileEncodeSettings vEVideoCompileEncodeSettings2 = this.mVideoWatermarkCompileEncodeSetting;
        if (vEVideoCompileEncodeSettings2 != null) {
            this.mVideoCompileEncodeSetting = vEVideoCompileEncodeSettings2;
        }
        if (!this.watermarkSize.isValid()) {
            return;
        }
        VESize vESize3 = this.outputSize;
        VESize vESize4 = this.watermarkSize;
        vESize3.width = vESize4.width;
        vESize3.height = vESize4.height;
    }

    public VEVideoEncodeSettings(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        this.mFitMode = VEVideoEncodeFitMode.CENTER_CROP;
        this.mMirrorMode = VEVideoEncodeMirrorMode.NO_MIRROR;
        this.resizeMode = 2;
        this.speed = 1.0f;
        this.outputSize = new VESize(576, 1024);
        this.watermarkSize = new VESize(-1, -1);
        this.externalSettingsJsonStr = null;
        this.bitrateMode = ENCODE_BITRATE_MODE.ENCODE_BITRATE_ABR;
        this.bps = 4194304;
        this.ignoreJsonBitrate = false;
        this.HwBps = -1;
        this.useSoftwareDecode = false;
        this.frameRate = 30;
        this.iFrameInterval = 1;
        this.swCRF = 19;
        this.swQPOffset = -1.0d;
        this.swHFpsOffset = 1.0d;
        this.swByteVC1Crf = 22;
        this.swSDCrfRatio = 1.0d;
        this.swFHDCrfRatio = 1.0d;
        this.swQP = 15;
        this.fps = -1;
        this.publishFps = -1;
        this.mvStillFramesPublishFps = -1;
        this.mvStillFramesWatermarkFps = -1;
        this.gopSize = 60;
        this.keyFrameDuration = -1;
        this.maxCacheDuration = -1;
        this.swPreset = ENCODE_PRESET.ENCODE_LEVEL_ULTRAFAST.ordinal();
        this.encodeStandard = ENCODE_STANDARD.ENCODE_STANDARD_H264.ordinal();
        this.encodeProfile = ENCODE_PROFILE.ENCODE_PROFILE_UNKNOWN.ordinal();
        this.swMaxrate = 15000000L;
        this.enableRemuxVideoRes = -1;
        this.enableRemuxVideoFPS = -1;
        this.enableRemuxVideoBitrate = -1;
        this.uploadingWithSynthesisCancelWritefile = false;
        this.enableUploadDirectly = false;
        this.enableCopyWithMetadata = false;
        this.hasBFrame = false;
        this.mEnableInvisibleWatermark = false;
        this.mVideoInvisibleWatermarkSettings = null;
        this.mRecordingMp4 = false;
        this.mTransitionKeyframeEnable = false;
        this.mTransitionKeyFrameVersion = -1;
        this.mTransitionFrameCount = 1;
        this.mTransitionKeyFrameMode = 0;
        this.mReEncodeOpt = false;
        this.mResolutionAlign = 16;
        this.mKeyFramePoints = null;
        this.banExtraDataLoop = false;
        this.image_compile_quality = 100.0f;
        this.encodeRotate = 0;
        this.qualityScoreType = VEQualityScoreType.VQScoreNone;
        this.qualityScoreSequenceId = "";
        this.compileType = (COMPILE_TYPE) parcel.readParcelable(COMPILE_TYPE.class.getClassLoader());
        this.rotate = parcel.readInt();
        this.resizeMode = parcel.readInt();
        this.resizeX = parcel.readFloat();
        this.resizeY = parcel.readFloat();
        this.speed = parcel.readFloat();
        this.outputSize = (VESize) parcel.readParcelable(VESize.class.getClassLoader());
        this.watermarkSize = (VESize) parcel.readParcelable(VESize.class.getClassLoader());
        this.bitrateMode = (ENCODE_BITRATE_MODE) parcel.readParcelable(ENCODE_BITRATE_MODE.class.getClassLoader());
        this.bps = parcel.readInt();
        this.fps = parcel.readInt();
        this.publishFps = parcel.readInt();
        this.mvStillFramesPublishFps = parcel.readInt();
        this.mvStillFramesWatermarkFps = parcel.readInt();
        this.swCRF = parcel.readInt();
        this.swQPOffset = parcel.readDouble();
        this.swHFpsOffset = parcel.readDouble();
        this.swByteVC1Crf = parcel.readInt();
        this.swSDCrfRatio = parcel.readDouble();
        this.swFHDCrfRatio = parcel.readDouble();
        this.swQP = parcel.readInt();
        this.gopSize = parcel.readInt();
        this.swPreset = parcel.readInt();
        this.encodeStandard = parcel.readInt();
        this.encodeProfile = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isSupportHWEncoder = z;
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.enableRemuxVideo = z2;
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.enableRemuxVideoForRotation = z3;
        if (parcel.readByte() != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.enableRemuxVideoForShoot = z4;
        if (parcel.readByte() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.enableInterLeave = z5;
        if (parcel.readByte() != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.enableAvInterLeave = z6;
        if (parcel.readByte() != 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        this.enableHdr10BitEncode = z7;
        if (parcel.readByte() != 0) {
            z8 = true;
        } else {
            z8 = false;
        }
        this.hasBFrame = z8;
        this.swMaxrate = parcel.readLong();
        this.mWatermarkParam = (VEWatermarkParam) parcel.readParcelable(VEWatermarkParam.class.getClassLoader());
        this.mVideoWatermarkCompileEncodeSetting = (VEVideoCompileEncodeSettings) parcel.readParcelable(VEVideoCompileEncodeSettings.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.mEnableInvisibleWatermark = z9;
        this.mVideoInvisibleWatermarkSettings = (VideoInvisibleWatermarkSettings) parcel.readParcelable(VideoInvisibleWatermarkSettings.class.getClassLoader());
        this.mVideoCompileEncodeSetting = (VEVideoCompileEncodeSettings) parcel.readParcelable(VEVideoCompileEncodeSettings.class.getClassLoader());
        this.externalSettingsJsonStr = parcel.readString();
        if (parcel.readByte() != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.mOptRemuxWithCopy = z10;
        this.mDescription = parcel.readString();
        this.mComment = parcel.readString();
        if (parcel.readByte() != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.mCompileSoftInfo = z11;
        if (parcel.readByte() != 0) {
            z12 = true;
        } else {
            z12 = false;
        }
        this.mRecordingMp4 = z12;
        if (parcel.readByte() != 0) {
            z13 = true;
        } else {
            z13 = false;
        }
        this.enableHwBufferEncode = z13;
        if (parcel.readByte() != 0) {
            z14 = true;
        } else {
            z14 = false;
        }
        this.mReEncodeOpt = z14;
        this.mResolutionAlign = parcel.readInt();
        this.banExtraDataLoop = parcel.readByte() != 0;
        this.mFitMode = (VEVideoEncodeFitMode) parcel.readParcelable(VEVideoEncodeFitMode.class.getClassLoader());
        this.mMirrorMode = (VEVideoEncodeMirrorMode) parcel.readParcelable(VEVideoEncodeMirrorMode.class.getClassLoader());
        this.frameRate = parcel.readInt();
        this.iFrameInterval = parcel.readInt();
        this.mVideoTrc = parcel.readInt();
        this.encodeRotate = parcel.readInt();
    }

    public enum COMPILE_TYPE implements Parcelable {
        COMPILE_TYPE_MP4,
        COMPILE_TYPE_GIF,
        COMPILE_TYPE_HIGH_GIF,
        COMPILE_TYPE_TRANSPARENT_GIF,
        COMPILE_TYPE_JPEG,
        COMPILE_TYPE_PNG,
        COMPILE_TYPE_WEBP,
        COMPILE_TYPE_HEIF;

        public static final Parcelable.Creator<COMPILE_TYPE> CREATOR = new Parcelable.Creator<COMPILE_TYPE>() { // from class: X.0vgq
            @Override // android.os.Parcelable.Creator
            public final VEVideoEncodeSettings.COMPILE_TYPE[] newArray(int i) {
                return new VEVideoEncodeSettings.COMPILE_TYPE[i];
            }

            @Override // android.os.Parcelable.Creator
            public final VEVideoEncodeSettings.COMPILE_TYPE createFromParcel(Parcel parcel) {
                return VEVideoEncodeSettings.COMPILE_TYPE.values()[parcel.readInt()];
            }
        };

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(ordinal());
        }
    }

    /* loaded from: classes49.dex */
    public enum ENCODE_PRESET implements Parcelable {
        ENCODE_LEVEL_ULTRAFAST,
        ENCODE_LEVEL_SUPERFAST,
        ENCODE_LEVEL_VERYFAST,
        ENCODE_LEVEL_FASTER,
        ENCODE_LEVEL_FAST,
        ENCODE_LEVEL_MEDIUM,
        ENCODE_LEVEL_SLOW,
        ENCODE_LEVEL_SLOWER,
        ENCODE_LEVEL_VERYSLOW,
        ENCODE_LEVEL_PLACEBO;

        public static final Parcelable.Creator<ENCODE_PRESET> CREATOR = new Parcelable.Creator<ENCODE_PRESET>() { // from class: X.1IAI
            @Override // android.os.Parcelable.Creator
            public final VEVideoEncodeSettings.ENCODE_PRESET[] newArray(int i) {
                return new VEVideoEncodeSettings.ENCODE_PRESET[i];
            }

            @Override // android.os.Parcelable.Creator
            public final VEVideoEncodeSettings.ENCODE_PRESET createFromParcel(Parcel parcel) {
                return VEVideoEncodeSettings.ENCODE_PRESET.values()[parcel.readInt()];
            }
        };

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(ordinal());
        }
    }

    /* loaded from: classes49.dex */
    public enum ENCODE_PROFILE implements Parcelable {
        ENCODE_PROFILE_UNKNOWN,
        ENCODE_PROFILE_BASELINE,
        ENCODE_PROFILE_MAIN,
        ENCODE_PROFILE_HIGH;

        public static final Parcelable.Creator<ENCODE_PROFILE> CREATOR = new Parcelable.Creator<ENCODE_PROFILE>() { // from class: X.1IAd
            @Override // android.os.Parcelable.Creator
            public final VEVideoEncodeSettings.ENCODE_PROFILE[] newArray(int i) {
                return new VEVideoEncodeSettings.ENCODE_PROFILE[i];
            }

            @Override // android.os.Parcelable.Creator
            public final VEVideoEncodeSettings.ENCODE_PROFILE createFromParcel(Parcel parcel) {
                return VEVideoEncodeSettings.ENCODE_PROFILE.values()[parcel.readInt()];
            }
        };

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(ordinal());
        }
    }

    public enum ENCODE_STANDARD implements Parcelable {
        ENCODE_STANDARD_H264,
        ENCODE_STANDARD_ByteVC1,
        ENCODE_STANDARD_MPEG4;

        public static final Parcelable.Creator<ENCODE_STANDARD> CREATOR = new Parcelable.Creator<ENCODE_STANDARD>() { // from class: X.0vnI
            @Override // android.os.Parcelable.Creator
            public final VEVideoEncodeSettings.ENCODE_STANDARD[] newArray(int i) {
                return new VEVideoEncodeSettings.ENCODE_STANDARD[i];
            }

            @Override // android.os.Parcelable.Creator
            public final VEVideoEncodeSettings.ENCODE_STANDARD createFromParcel(Parcel parcel) {
                return VEVideoEncodeSettings.ENCODE_STANDARD.values()[parcel.readInt()];
            }
        };

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(ordinal());
        }
    }

    public enum VEVideoEncodeFitMode implements Parcelable {
        NONE,
        CENTER_INSIDE,
        CENTER_CROP;

        public static final Parcelable.Creator<VEVideoEncodeFitMode> CREATOR = new Parcelable.Creator<VEVideoEncodeFitMode>() { // from class: X.0vmf
            @Override // android.os.Parcelable.Creator
            public final VEVideoEncodeSettings.VEVideoEncodeFitMode[] newArray(int i) {
                return new VEVideoEncodeSettings.VEVideoEncodeFitMode[i];
            }

            @Override // android.os.Parcelable.Creator
            public final VEVideoEncodeSettings.VEVideoEncodeFitMode createFromParcel(Parcel parcel) {
                return VEVideoEncodeSettings.VEVideoEncodeFitMode.values()[parcel.readInt()];
            }
        };

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(ordinal());
        }
    }

    public enum VEVideoEncodeMirrorMode implements Parcelable {
        NO_MIRROR,
        X_MIRROR,
        Y_MIRROR;

        public static final Parcelable.Creator<VEVideoEncodeMirrorMode> CREATOR = new Parcelable.Creator<VEVideoEncodeMirrorMode>() { // from class: X.0vmg
            @Override // android.os.Parcelable.Creator
            public final VEVideoEncodeSettings.VEVideoEncodeMirrorMode[] newArray(int i) {
                return new VEVideoEncodeSettings.VEVideoEncodeMirrorMode[i];
            }

            @Override // android.os.Parcelable.Creator
            public final VEVideoEncodeSettings.VEVideoEncodeMirrorMode createFromParcel(Parcel parcel) {
                return VEVideoEncodeSettings.VEVideoEncodeMirrorMode.values()[parcel.readInt()];
            }
        };

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(ordinal());
        }
    }

    public void setEnableRemuxVideo(boolean z, boolean z2) {
        this.enableRemuxVideo = z;
        this.enableRemuxVideoForRotation = z2;
    }

    public void setVideoRes(int i, int i2) {
        VESize vESize = this.outputSize;
        vESize.width = i;
        vESize.height = i2;
    }

    public void setWatermarkVideoRes(int i, int i2) {
        VESize vESize = this.watermarkSize;
        vESize.width = i;
        vESize.height = i2;
    }

    public void setFps(int i, int i2) {
        if (i2 > 0 && i2 < i) {
            this.fps = i;
            this.publishFps = i2;
        } else {
            this.fps = i;
            this.publishFps = -1;
        }
    }

    public void setVideoBitrate(ENCODE_BITRATE_MODE encode_bitrate_mode, int i) {
        this.bitrateMode = encode_bitrate_mode;
        int i2 = C1766740vy1.LIZ[encode_bitrate_mode.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 == 4) {
                        this.bps = i;
                        return;
                    }
                    throw new IllegalStateException("CompileTime BUG by sdk. Unhandled bitrateMode");
                }
                this.swQP = i;
                return;
            }
            this.swCRF = i;
            return;
        }
        this.bps = i;
    }

    public VEVideoEncodeSettings(VESize vESize, boolean z) {
        this.mFitMode = VEVideoEncodeFitMode.CENTER_CROP;
        this.mMirrorMode = VEVideoEncodeMirrorMode.NO_MIRROR;
        this.resizeMode = 2;
        this.speed = 1.0f;
        this.outputSize = new VESize(576, 1024);
        this.watermarkSize = new VESize(-1, -1);
        this.externalSettingsJsonStr = null;
        this.bitrateMode = ENCODE_BITRATE_MODE.ENCODE_BITRATE_ABR;
        this.bps = 4194304;
        this.ignoreJsonBitrate = false;
        this.HwBps = -1;
        this.useSoftwareDecode = false;
        this.frameRate = 30;
        this.iFrameInterval = 1;
        this.swCRF = 19;
        this.swQPOffset = -1.0d;
        this.swHFpsOffset = 1.0d;
        this.swByteVC1Crf = 22;
        this.swSDCrfRatio = 1.0d;
        this.swFHDCrfRatio = 1.0d;
        this.swQP = 15;
        this.fps = -1;
        this.publishFps = -1;
        this.mvStillFramesPublishFps = -1;
        this.mvStillFramesWatermarkFps = -1;
        this.gopSize = 60;
        this.keyFrameDuration = -1;
        this.maxCacheDuration = -1;
        this.swPreset = ENCODE_PRESET.ENCODE_LEVEL_ULTRAFAST.ordinal();
        this.encodeStandard = ENCODE_STANDARD.ENCODE_STANDARD_H264.ordinal();
        this.encodeProfile = ENCODE_PROFILE.ENCODE_PROFILE_UNKNOWN.ordinal();
        this.swMaxrate = 15000000L;
        this.enableRemuxVideoRes = -1;
        this.enableRemuxVideoFPS = -1;
        this.enableRemuxVideoBitrate = -1;
        this.uploadingWithSynthesisCancelWritefile = false;
        this.enableUploadDirectly = false;
        this.enableCopyWithMetadata = false;
        this.hasBFrame = false;
        this.mEnableInvisibleWatermark = false;
        this.mVideoInvisibleWatermarkSettings = null;
        this.mRecordingMp4 = false;
        this.mTransitionKeyframeEnable = false;
        this.mTransitionKeyFrameVersion = -1;
        this.mTransitionFrameCount = 1;
        this.mTransitionKeyFrameMode = 0;
        this.mReEncodeOpt = false;
        this.mResolutionAlign = 16;
        this.mKeyFramePoints = null;
        this.banExtraDataLoop = false;
        this.image_compile_quality = 100.0f;
        this.encodeRotate = 0;
        this.qualityScoreType = VEQualityScoreType.VQScoreNone;
        this.qualityScoreSequenceId = "";
        this.outputSize = vESize;
        this.isSupportHWEncoder = z;
        this.compileType = COMPILE_TYPE.COMPILE_TYPE_MP4;
        initFromVEConfigCenter();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.compileType, i);
        parcel.writeInt(this.rotate);
        parcel.writeInt(this.resizeMode);
        parcel.writeFloat(this.resizeX);
        parcel.writeFloat(this.resizeY);
        parcel.writeFloat(this.speed);
        parcel.writeParcelable(this.outputSize, i);
        parcel.writeParcelable(this.watermarkSize, i);
        parcel.writeParcelable(this.bitrateMode, i);
        parcel.writeInt(this.bps);
        parcel.writeInt(this.fps);
        parcel.writeInt(this.publishFps);
        parcel.writeInt(this.mvStillFramesPublishFps);
        parcel.writeInt(this.mvStillFramesWatermarkFps);
        parcel.writeInt(this.swCRF);
        parcel.writeDouble(this.swQPOffset);
        parcel.writeDouble(this.swHFpsOffset);
        parcel.writeInt(this.swByteVC1Crf);
        parcel.writeDouble(this.swSDCrfRatio);
        parcel.writeDouble(this.swFHDCrfRatio);
        parcel.writeInt(this.swQP);
        parcel.writeInt(this.gopSize);
        parcel.writeInt(this.swPreset);
        parcel.writeInt(this.encodeStandard);
        parcel.writeInt(this.encodeProfile);
        parcel.writeByte(this.isSupportHWEncoder ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.enableRemuxVideo ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.enableRemuxVideoForRotation ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.enableRemuxVideoForShoot ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.enableInterLeave ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.enableAvInterLeave ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.enableHdr10BitEncode ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.hasBFrame ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.swMaxrate);
        parcel.writeParcelable(this.mWatermarkParam, i);
        parcel.writeParcelable(this.mVideoWatermarkCompileEncodeSetting, i);
        parcel.writeByte(this.mEnableInvisibleWatermark ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.mVideoInvisibleWatermarkSettings, i);
        parcel.writeParcelable(this.mVideoCompileEncodeSetting, i);
        parcel.writeString(this.externalSettingsJsonStr);
        parcel.writeByte(this.mOptRemuxWithCopy ? (byte) 1 : (byte) 0);
        parcel.writeString(this.mDescription);
        parcel.writeString(this.mComment);
        parcel.writeByte(this.mCompileSoftInfo ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mRecordingMp4 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.enableHwBufferEncode ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mReEncodeOpt ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.mResolutionAlign);
        parcel.writeByte(this.banExtraDataLoop ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.mFitMode, i);
        parcel.writeParcelable(this.mMirrorMode, i);
        parcel.writeInt(this.frameRate);
        parcel.writeInt(this.iFrameInterval);
        parcel.writeInt(this.mVideoTrc);
        parcel.writeInt(this.encodeRotate);
    }

    public float setVideoHWoptBitrate(int i, float f, boolean z) {
        long j;
        float f2;
        float f3 = f;
        float f4 = 0.0f;
        if (f3 < 0.0f) {
            C1765120vvP.LIZJ("VEVideoEncodeSettings", "compileProbe HW setVideoHWoptBitrate optBitrate error");
            return -1.0f;
        }
        VESize vESize = this.outputSize;
        int iMin = Math.min(vESize.width, vESize.height);
        int iAbs = Math.abs(i - iMin);
        if (i > 572 && ((i < 580 || (i > 716 && i < 724)) && iAbs > 8)) {
            C1765120vvP.LIZJ("VEVideoEncodeSettings", "compileProbe 576P || 720P: output resolution is not as expected");
            return -1.0f;
        }
        if (i > 1076 && i < 1089) {
            if (z) {
                if (iAbs > 8) {
                    C1765120vvP.LIZJ("VEVideoEncodeSettings", "compileProbe 1080P_HD: output resolution is not as expected");
                    return -1.0f;
                }
            } else if (iAbs < 8) {
                C1765120vvP.LIZJ("VEVideoEncodeSettings", "compileProbe 1080P: output resolution is not as expected");
                return -1.0f;
            }
        }
        if (iMin > 716) {
            if (iMin < 724) {
                f2 = this.mVideoCompileEncodeSetting.mHWEncodeSetting.mBitrate / 1000;
                f4 = f3 - f2;
                this.mVideoCompileEncodeSetting.mHWEncodeSetting.mBitrate = (long) (f3 * 1000.0f);
                return f4;
            }
        } else {
            if (iMin > 572) {
                if (iMin < 580) {
                    if (!z) {
                        VEVideoHWEncodeSettings vEVideoHWEncodeSettings = this.mVideoCompileEncodeSetting.mHWEncodeSetting;
                        f3 = (float) (f3 / vEVideoHWEncodeSettings.mSd_bitrate_ratio);
                        j = vEVideoHWEncodeSettings.mBitrate;
                    } else {
                        f3 = this.mVideoCompileEncodeSetting.mHWEncodeSetting.mBitrate / 1000.0f;
                        this.mVideoCompileEncodeSetting.mHWEncodeSetting.mBitrate = (long) (f3 * 1000.0f);
                        return f4;
                    }
                }
                f2 = j / 1000.0f;
                f4 = f3 - f2;
                this.mVideoCompileEncodeSetting.mHWEncodeSetting.mBitrate = (long) (f3 * 1000.0f);
                return f4;
            }
            C1765120vvP.LIZJ("VEVideoEncodeSettings", "compileProbe output resolution error");
            return -1.0f;
        }
        if (iMin > 1076 && iMin < 1089) {
            VEVideoHWEncodeSettings vEVideoHWEncodeSettings2 = this.mVideoCompileEncodeSetting.mHWEncodeSetting;
            f3 = (float) (f3 / vEVideoHWEncodeSettings2.mFullHd_bitrate_ratio);
            j = vEVideoHWEncodeSettings2.mBitrate;
            f2 = j / 1000.0f;
            f4 = f3 - f2;
            this.mVideoCompileEncodeSetting.mHWEncodeSetting.mBitrate = (long) (f3 * 1000.0f);
            return f4;
        }
        C1765120vvP.LIZJ("VEVideoEncodeSettings", "compileProbe output resolution error");
        return -1.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e8 A[PHI: r2
      0x00e8: PHI (r2v13 long) = (r2v10 long), (r2v14 long) binds: [B:52:0x0115, B:46:0x00e6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x010a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public X.C1766720vxz setVideoHWoptBitrate(com.ss.android.vesdk.VESize r22, X.C1766710vxy r23, java.lang.String r24) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.vesdk.VEVideoEncodeSettings.setVideoHWoptBitrate(com.ss.android.vesdk.VESize, X.0vxy, java.lang.String):X.0vxz");
    }

    private float[] bitrateRangeSettingsJsonStr(String str, boolean z, float f, int i) {
        JSONArray jSONArray;
        float[] fArr = {0.0f, 0.0f, 0.0f, 0.0f};
        try {
            JSONObject jSONObject = new JSONObject(str);
            jSONArray = new JSONArray();
            if (716 < i && i < 724) {
                jSONArray = z ? jSONObject.optJSONArray("720P_HD") : f == 7000.0f ? jSONObject.optJSONArray("720P_Base_7Mb") : jSONObject.optJSONArray("720P");
            } else if (1076 < i && i < 1089) {
                jSONArray = jSONObject.optJSONArray("1080P");
            } else if (572 < i && i < 580) {
                jSONArray = f == 7000.0f ? jSONObject.optJSONArray("576P_Base_7Mb") : jSONObject.optJSONArray("576P");
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.VEVideoEncodeSettings", "bitrateRangeSettingsJsonStr", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            C1765120vvP.LIZJ("VEVideoEncodeSettings", O.C("bitrateRange json str parse error : ", e.getLocalizedMessage()));
        }
        if (jSONArray == null) {
            C1765120vvP.LIZJ("VEVideoEncodeSettings", "bitrateRange json parse failed");
            return null;
        }
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            fArr[i2] = (float) JSONArrayProtectorUtils.getDouble(jSONArray, i2);
        }
        return fArr;
    }

    public VEVideoEncodeSettings(VESize vESize, boolean z, int i, int i2) {
        this.mFitMode = VEVideoEncodeFitMode.CENTER_CROP;
        this.mMirrorMode = VEVideoEncodeMirrorMode.NO_MIRROR;
        this.resizeMode = 2;
        this.speed = 1.0f;
        this.outputSize = new VESize(576, 1024);
        this.watermarkSize = new VESize(-1, -1);
        this.externalSettingsJsonStr = null;
        this.bitrateMode = ENCODE_BITRATE_MODE.ENCODE_BITRATE_ABR;
        this.bps = 4194304;
        this.ignoreJsonBitrate = false;
        this.HwBps = -1;
        this.useSoftwareDecode = false;
        this.frameRate = 30;
        this.iFrameInterval = 1;
        this.swCRF = 19;
        this.swQPOffset = -1.0d;
        this.swHFpsOffset = 1.0d;
        this.swByteVC1Crf = 22;
        this.swSDCrfRatio = 1.0d;
        this.swFHDCrfRatio = 1.0d;
        this.swQP = 15;
        this.fps = -1;
        this.publishFps = -1;
        this.mvStillFramesPublishFps = -1;
        this.mvStillFramesWatermarkFps = -1;
        this.gopSize = 60;
        this.keyFrameDuration = -1;
        this.maxCacheDuration = -1;
        this.swPreset = ENCODE_PRESET.ENCODE_LEVEL_ULTRAFAST.ordinal();
        this.encodeStandard = ENCODE_STANDARD.ENCODE_STANDARD_H264.ordinal();
        this.encodeProfile = ENCODE_PROFILE.ENCODE_PROFILE_UNKNOWN.ordinal();
        this.swMaxrate = 15000000L;
        this.enableRemuxVideoRes = -1;
        this.enableRemuxVideoFPS = -1;
        this.enableRemuxVideoBitrate = -1;
        this.uploadingWithSynthesisCancelWritefile = false;
        this.enableUploadDirectly = false;
        this.enableCopyWithMetadata = false;
        this.hasBFrame = false;
        this.mEnableInvisibleWatermark = false;
        this.mVideoInvisibleWatermarkSettings = null;
        this.mRecordingMp4 = false;
        this.mTransitionKeyframeEnable = false;
        this.mTransitionKeyFrameVersion = -1;
        this.mTransitionFrameCount = 1;
        this.mTransitionKeyFrameMode = 0;
        this.mReEncodeOpt = false;
        this.mResolutionAlign = 16;
        this.mKeyFramePoints = null;
        this.banExtraDataLoop = false;
        this.image_compile_quality = 100.0f;
        this.encodeRotate = 0;
        this.qualityScoreType = VEQualityScoreType.VQScoreNone;
        this.qualityScoreSequenceId = "";
        this.outputSize = vESize;
        this.isSupportHWEncoder = z;
        this.fps = i;
        this.gopSize = i2;
        this.compileType = COMPILE_TYPE.COMPILE_TYPE_MP4;
        initFromVEConfigCenter();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0vy0] */
    /* JADX WARN: Type inference failed for: r2v5, types: [X.0vy0] */
    public C1766730vy0 getHwAdaptiveBitrate(int i, C1766710vxy c1766710vxy, float f, String str, String str2) {
        int i2;
        int i3;
        float[] fArrBitrateRangeSettingsJsonStr;
        float f2;
        float f3 = f;
        ?? r1 = new Object() { // from class: X.0vy0
        };
        if (f3 < 5000.0f) {
            C1765120vvP.LIZJ("VEVideoEncodeSettings", "compileProbe  bitrate_base is not support!");
            return r1;
        }
        int i4 = i;
        VEVideoEncodeSettings vEVideoEncodeSettings = this;
        if (str2 != null) {
            JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(new JSONObject(str2), "compile");
            int iOptInt = JSONObjectProtectorUtils.getJSONObject(jSONObject, "hw").optInt("bitrate");
            double dOptDouble = JSONObjectProtectorUtils.getJSONObject(jSONObject, "hw").optDouble("full_hd_bitrate_ratio");
            JSONObjectProtectorUtils.getJSONObject(jSONObject, "hw").optDouble("sd_bitrate_ratio");
            int i5 = iOptInt / 1000;
            if (i4 > 572) {
                if (i4 < 580) {
                    i3 = i4;
                    i2 = 1076;
                } else {
                    if (i4 > 1076) {
                        if (i4 < 1084) {
                            f2 = (float) (i5 * dOptDouble);
                            i3 = OpenOptimizeTakePhotoMaxW.OPTION_W;
                            float[] fArrBitrateRangeSettingsJsonStr2 = vEVideoEncodeSettings.bitrateRangeSettingsJsonStr(str, true, f2, i4);
                            i2 = 1076;
                            vEVideoEncodeSettings = vEVideoEncodeSettings;
                            i4 = i4;
                            vEVideoEncodeSettings.get_adaptive_encode_bitrate(i4, i4, c1766710vxy.LIZ, c1766710vxy.LIZIZ, c1766710vxy.LIZJ, c1766710vxy.LIZLLL, c1766710vxy.LJ, fArrBitrateRangeSettingsJsonStr2, f2);
                        }
                    } else {
                        if (i4 > 716 && i4 < 724) {
                            f2 = i5;
                        }
                        i3 = i4;
                        float[] fArrBitrateRangeSettingsJsonStr22 = vEVideoEncodeSettings.bitrateRangeSettingsJsonStr(str, true, f2, i4);
                        i2 = 1076;
                        vEVideoEncodeSettings = vEVideoEncodeSettings;
                        i4 = i4;
                        vEVideoEncodeSettings.get_adaptive_encode_bitrate(i4, i4, c1766710vxy.LIZ, c1766710vxy.LIZIZ, c1766710vxy.LIZJ, c1766710vxy.LIZLLL, c1766710vxy.LJ, fArrBitrateRangeSettingsJsonStr22, f2);
                    }
                    f2 = 0.0f;
                    i3 = i4;
                    float[] fArrBitrateRangeSettingsJsonStr222 = vEVideoEncodeSettings.bitrateRangeSettingsJsonStr(str, true, f2, i4);
                    i2 = 1076;
                    vEVideoEncodeSettings = vEVideoEncodeSettings;
                    i4 = i4;
                    vEVideoEncodeSettings.get_adaptive_encode_bitrate(i4, i4, c1766710vxy.LIZ, c1766710vxy.LIZIZ, c1766710vxy.LIZJ, c1766710vxy.LIZLLL, c1766710vxy.LJ, fArrBitrateRangeSettingsJsonStr222, f2);
                }
            } else {
                f2 = 0.0f;
                i3 = i4;
                float[] fArrBitrateRangeSettingsJsonStr2222 = vEVideoEncodeSettings.bitrateRangeSettingsJsonStr(str, true, f2, i4);
                i2 = 1076;
                vEVideoEncodeSettings = vEVideoEncodeSettings;
                i4 = i4;
                vEVideoEncodeSettings.get_adaptive_encode_bitrate(i4, i4, c1766710vxy.LIZ, c1766710vxy.LIZIZ, c1766710vxy.LIZJ, c1766710vxy.LIZLLL, c1766710vxy.LJ, fArrBitrateRangeSettingsJsonStr2222, f2);
            }
        } else {
            i2 = 1076;
            i3 = i4;
        }
        if (i4 > i2 && i4 < 1084) {
            i3 = OpenOptimizeTakePhotoMaxW.OPTION_W;
        }
        if (i4 > 572 && i4 < 580) {
            if (f3 != 6300.0f && f3 != 5600.0f) {
                fArrBitrateRangeSettingsJsonStr = vEVideoEncodeSettings.bitrateRangeSettingsJsonStr(str, false, f3, i3);
            } else {
                fArrBitrateRangeSettingsJsonStr = vEVideoEncodeSettings.bitrateRangeSettingsJsonStr(str, false, 7000.0f, i3);
            }
        } else {
            fArrBitrateRangeSettingsJsonStr = vEVideoEncodeSettings.bitrateRangeSettingsJsonStr(str, false, f3, i3);
        }
        float f4 = vEVideoEncodeSettings.get_adaptive_encode_bitrate(i4, i3, c1766710vxy.LIZ, c1766710vxy.LIZIZ, c1766710vxy.LIZJ, c1766710vxy.LIZLLL, c1766710vxy.LJ, fArrBitrateRangeSettingsJsonStr, f3);
        int i6 = c1766710vxy.LJFF;
        if (i6 == 1) {
            if (f3 > f4) {
                f4 = f3;
            }
        } else if (i6 == 2 && f3 < f4) {
            f4 = f3;
        }
        if (f4 < f3) {
            f3 = f4;
        }
        ?? r2 = new Object() { // from class: X.0vy0
        };
        StringBuilder sb = StringBuilderCache.get();
        sb.append("compileProbe done! optBitrate :");
        sb.append(f3);
        C1765120vvP.LJI("VEVideoEncodeSettings", StringBuilderCache.release(sb));
        return r2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x012c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private float get_adaptive_encode_bitrate(int r16, int r17, int r18, int r19, int r20, float r21, float r22, float[] r23, float r24) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.vesdk.VEVideoEncodeSettings.get_adaptive_encode_bitrate(int, int, int, int, int, float, float, float[], float):float");
    }
}
