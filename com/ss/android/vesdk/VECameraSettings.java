package com.ss.android.vesdk;

import X.C1765120vvP;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttvecamera.TECameraSettings;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.vesdk.VECameraSettings;
import com.ss.android.vesdk.VEConfigCenter;
import java.util.HashMap;

/* loaded from: classes30.dex */
public class VECameraSettings implements Parcelable {
    public int[] CameraHWLevelAndroid2TE;
    public int[] CameraHWLevelTE2Android;
    public boolean mBindSurfaceLifecycleToCamera;
    public int mCamera2RetryCnt;
    public boolean mCameraAntiShake;
    public int mCameraAntiShakeMode;
    public CAMERA_CAPTURE_YUV_STRATEGY mCameraCaptureYuvStrategy;
    public CAMERA_FACING_ID mCameraFacing;
    public CAMERA_FRAMERATE_STRATEGY mCameraFrameRateStrategy;
    public CAMERA_MODE_TYPE mCameraMode;
    public boolean mCameraPreviewIndependent;
    public HashMap<TECameraSettings.TECameraPrivacyCertType, Cert> mCameraPrivacyCertMap;
    public CAMERA_TYPE mCameraType;
    public float mCameraZoomLimitFactor;
    public CAMERA_CAPTURE_FLASH_STRATEGY mCaptureFlashStrategy;
    public boolean mCaptureHdr;
    public VESize mCaptureSize;
    public CAMERA_TYPE mConfigCameraType;
    public CAMERA_TYPE mDefaultCameraTypeInNewCameraStrategy;
    public float mDefaultZoomRatio;
    public boolean mDefaultZoomUsingZoomV2;
    public long mDynamicRangeProfile;
    public boolean mEnableBackGroundStrategy;
    public boolean mEnableFallback;
    public boolean mEnableForceRestartWhenCameraError;
    public int mEnableGcForCameraMetadataThreshold;
    public boolean mEnableGyroFocusAndMeter;
    public boolean mEnableHDR10BitRecord;
    public boolean mEnableManualReleaseCaptureResult;
    public boolean mEnableMonitorRuntimeInfo;
    public boolean mEnableOpenCamera1Crs;
    public boolean mEnableOpenCamera1Opt;
    public boolean mEnablePreviewTemplate;
    public boolean mEnablePreviewingFallback;
    public boolean mEnableRecord60Fps;
    public boolean mEnableRecordStream;
    public boolean mEnableRefactorFocusAndMeter;
    public boolean mEnableStopRepeatingBeforeCapture;
    public boolean mEnableSurfaceSharing;
    public boolean mEnableVBoost;
    public boolean mEnableWideFOV;
    public boolean mEnableZsl;
    public boolean mEnableZslStrategy;
    public Bundle mExtParameters;
    public FACEAE_STRATEGY mFaceAEStrategy;
    public int mFocusTimeoutMS;
    public int mFps;
    public int mFpsMaxLimit;
    public int[] mFpsRange;
    public CAMERA_HW_LEVEL mHwLevel;
    public boolean mIsCameraOpenCloseSync;
    public boolean mIsForceCloseCamera;
    public boolean mIsUseHint;
    public boolean mIsUseNewCameraTypeStrategy;
    public int mMaxWidth;
    public float mMaxWidthTakePictureSizeAccuracy;
    public boolean mOptCameraSceneFps;
    public byte mOptionFlags;
    public CAMERA_OUTPUT_MODE mOutputMode;
    public boolean mPreferOpenCameraByCameraId;
    public VESize mPreviewSize;
    public PREVIEW_SIZE_STRATEGY mPreviewSizeStrategy;
    public String mRecordStreamFolderPath;
    public int mRetryCnt;
    public int mRetryStartPreviewCnt;
    public long mRuntimeInfoMonitorPeriod;
    public String mSceneMode;
    public String mStrCameraHardwareID;
    public boolean mUseMaxWidthTakePicture;
    public boolean mUseSyncModeOnCamera2;
    public int mVBoostTimeoutMS;
    public boolean mVESetCameraTwoOutputMode;
    public boolean mbDontUseVendorCamera;
    public boolean mbDualCameraExpansionScheme;
    public boolean mbEnableCamera2ZSL;
    public boolean mbEnableDynamicSwitch;
    public boolean mbEnablePreviewMetadataCallback;
    public boolean mbEnableTakePicture4VideoMode;
    public static final String TAG = "VECameraSettings";
    public static final String[] sCameraSceneMode = {"auto", "action", "barcode", "beach", "candlelight", "fireworks", "hdr", "landscape", "night", "night-portrait", "party", "portrait", "snow", "sports", "steadyphoto", "sunset", "theatre"};
    public static final Parcelable.Creator<VECameraSettings> CREATOR = new Parcelable.Creator<VECameraSettings>() { // from class: X.0vz0
        @Override // android.os.Parcelable.Creator
        public final VECameraSettings[] newArray(int i) {
            return new VECameraSettings[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VECameraSettings createFromParcel(Parcel parcel) {
            return new VECameraSettings(parcel);
        }
    };

    public enum CAMERA_CAPTURE_YUV_STRATEGY {
        DISABLE,
        ENABLE_FOR_FRONT,
        ENABLE_FOR_REAR,
        ENABLE_FOR_ALL
    }

    public enum CAMERA_FRAMERATE_STRATEGY {
        DYNAMIC_FRAMERATE,
        FIXED_FRAMERATE_FOR_ALL,
        FIXED_FRAMERATE_FOR_REAR,
        DYNAMIC_FRAMERATE_WITHOUT_SELECT
    }

    public enum CAMERA_OUTPUT_AND_UPDATE_STRATEGY {
        STRATEGY_DEFAULT,
        STRATEGY_ONETHREAD_ONEOUT,
        STRATEGY_ONETHREAD_TWOOUT,
        STRATEGY_TWOTHREAD_ONEOUT,
        STRATEGY_TWOTHREAD_TWOOUT
    }

    public enum FACEAE_STRATEGY {
        DISABLE_FACEAE,
        ENABLE_FACEAE_FOR_FRONT,
        ENABLE_FACEAE_FOR_REAR,
        ENABLE_FACEAE_FOR_ALL
    }

    /* loaded from: classes9.dex */
    public enum PREVIEW_SIZE_STRATEGY {
        DEFAULT,
        MATCH_BY_PIXELS
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public static class Builder {
        public VECameraSettings mExportCameraSettings;

        public Builder overrideWithCloudConfig() {
            return this;
        }

        public VECameraSettings build() {
            return this.mExportCameraSettings;
        }

        public Builder() {
            VECameraSettings vECameraSettings = new VECameraSettings();
            this.mExportCameraSettings = vECameraSettings;
            vECameraSettings.setEnableStopRepeatingBeforeCapture(true);
        }

        public Builder(VECameraSettings vECameraSettings) {
            this.mExportCameraSettings = vECameraSettings;
        }

        public Builder bindSurfaceLifecycleToCamera(boolean z) {
            this.mExportCameraSettings.mBindSurfaceLifecycleToCamera = z;
            return this;
        }

        public Builder enableCameraPreviewIndependent(boolean z) {
            this.mExportCameraSettings.mCameraPreviewIndependent = z;
            return this;
        }

        public Builder enableForceRestartWhenCameraError(boolean z) {
            this.mExportCameraSettings.mEnableForceRestartWhenCameraError = z;
            return this;
        }

        public Builder enableGyroFocusAndMeter(boolean z) {
            this.mExportCameraSettings.mEnableGyroFocusAndMeter = z;
            return this;
        }

        public Builder enableHDR10BitRecord(boolean z) {
            this.mExportCameraSettings.mEnableHDR10BitRecord = z;
            return this;
        }

        public Builder enablePreviewingFallback(boolean z) {
            this.mExportCameraSettings.mEnablePreviewingFallback = z;
            return this;
        }

        public Builder enableRecord60Fps(boolean z) {
            this.mExportCameraSettings.mEnableRecord60Fps = z;
            return this;
        }

        public Builder enableRecordStream(boolean z) {
            this.mExportCameraSettings.mEnableRecordStream = z;
            return this;
        }

        public Builder enableRefactorFocusAndMeter(boolean z) {
            this.mExportCameraSettings.mEnableRefactorFocusAndMeter = z;
            return this;
        }

        public Builder setCamera2RetryCnt(int i) {
            this.mExportCameraSettings.mCamera2RetryCnt = i;
            return this;
        }

        public Builder setCameraAntiShake(boolean z) {
            this.mExportCameraSettings.mCameraAntiShake = z;
            return this;
        }

        public Builder setCameraAntiShakeMode(int i) {
            this.mExportCameraSettings.mCameraAntiShakeMode = i;
            return this;
        }

        public Builder setCameraModeType(CAMERA_MODE_TYPE camera_mode_type) {
            this.mExportCameraSettings.mCameraMode = camera_mode_type;
            return this;
        }

        public Builder setCameraPrivacyCertMap(HashMap<TECameraSettings.TECameraPrivacyCertType, Cert> map) {
            this.mExportCameraSettings.mCameraPrivacyCertMap = map;
            return this;
        }

        public Builder setCameraType(CAMERA_TYPE camera_type) {
            VECameraSettings vECameraSettings = this.mExportCameraSettings;
            vECameraSettings.mCameraType = camera_type;
            vECameraSettings.mIsUseNewCameraTypeStrategy = false;
            return this;
        }

        public Builder setCaptureFlashStrategy(CAMERA_CAPTURE_FLASH_STRATEGY camera_capture_flash_strategy) {
            this.mExportCameraSettings.mCaptureFlashStrategy = camera_capture_flash_strategy;
            return this;
        }

        public Builder setDefaultCameraTypeInNewCameraTypeStrategy(CAMERA_TYPE camera_type) {
            this.mExportCameraSettings.mDefaultCameraTypeInNewCameraStrategy = camera_type;
            return this;
        }

        public Builder setDefaultZoomRatio(float f) {
            this.mExportCameraSettings.mDefaultZoomRatio = f;
            return this;
        }

        public Builder setDefaultZoomUsingZoomV2(boolean z) {
            this.mExportCameraSettings.mDefaultZoomUsingZoomV2 = z;
            return this;
        }

        public Builder setDontUseVendorCameraType(boolean z) {
            this.mExportCameraSettings.mbDontUseVendorCamera = z;
            return this;
        }

        public Builder setDualCameraExtensionScheme(boolean z) {
            this.mExportCameraSettings.mbDualCameraExpansionScheme = z;
            return this;
        }

        public Builder setDynamicRangeProfile(long j) {
            this.mExportCameraSettings.mDynamicRangeProfile = j;
            return this;
        }

        public Builder setEnableCamera2Zsl(boolean z) {
            this.mExportCameraSettings.mbEnableCamera2ZSL = z;
            return this;
        }

        public Builder setEnableFallback(boolean z) {
            this.mExportCameraSettings.mEnableFallback = z;
            return this;
        }

        public Builder setEnableMonitorRuntimeInfo(boolean z) {
            this.mExportCameraSettings.mEnableMonitorRuntimeInfo = z;
            return this;
        }

        public Builder setEnablePreviewMetadataCallback(boolean z) {
            this.mExportCameraSettings.mbEnablePreviewMetadataCallback = z;
            return this;
        }

        public Builder setEnableSurfaceSharing(boolean z) {
            this.mExportCameraSettings.mEnableSurfaceSharing = z;
            return this;
        }

        public Builder setEnableZsl(boolean z) {
            this.mExportCameraSettings.mEnableZsl = z;
            return this;
        }

        public Builder setEnableZslStrategy(boolean z) {
            this.mExportCameraSettings.mEnableZslStrategy = z;
            return this;
        }

        public Builder setExtParameters(Bundle bundle) {
            this.mExportCameraSettings.mExtParameters = bundle;
            return this;
        }

        public Builder setFps(int i) {
            this.mExportCameraSettings.mFps = i;
            return this;
        }

        public Builder setHwLevel(CAMERA_HW_LEVEL camera_hw_level) {
            this.mExportCameraSettings.mHwLevel = camera_hw_level;
            return this;
        }

        public Builder setIsUseNewCameraTypeStrategy(boolean z) {
            this.mExportCameraSettings.mIsUseNewCameraTypeStrategy = z;
            return this;
        }

        public Builder setMaxWidth(int i) {
            this.mExportCameraSettings.mMaxWidth = i;
            return this;
        }

        public Builder setMaxWidthTakePictureSizeAccuracy(float f) {
            this.mExportCameraSettings.mMaxWidthTakePictureSizeAccuracy = f;
            return this;
        }

        public Builder setMonitorRuntimeInfoPeriod(long j) {
            this.mExportCameraSettings.mRuntimeInfoMonitorPeriod = j;
            return this;
        }

        public Builder setOptionFlag(byte b) {
            this.mExportCameraSettings.mOptionFlags = b;
            return this;
        }

        public Builder setPreferOpenCameraByCameraId(boolean z) {
            this.mExportCameraSettings.mPreferOpenCameraByCameraId = z;
            return this;
        }

        public Builder setPreviewSizeStrategy(PREVIEW_SIZE_STRATEGY preview_size_strategy) {
            this.mExportCameraSettings.mPreviewSizeStrategy = preview_size_strategy;
            return this;
        }

        public Builder setRecordStreamFolderPath(String str) {
            this.mExportCameraSettings.mRecordStreamFolderPath = str;
            return this;
        }

        public Builder setRetryCnt(int i) {
            this.mExportCameraSettings.mRetryCnt = i;
            return this;
        }

        public Builder setRetryStartPreviewCnt(int i) {
            this.mExportCameraSettings.mRetryStartPreviewCnt = i;
            return this;
        }

        public Builder setSceneMode(String str) {
            this.mExportCameraSettings.mSceneMode = str;
            return this;
        }

        public Builder setUseMaxWidthTakePicture(boolean z) {
            this.mExportCameraSettings.mUseMaxWidthTakePicture = z;
            return this;
        }

        public Builder setUseSyncModeOnCamera2(boolean z) {
            this.mExportCameraSettings.mUseSyncModeOnCamera2 = z;
            return this;
        }

        public Builder enableFrontFacingVideoContinueFocus(boolean z) {
            this.mExportCameraSettings.mExtParameters.putBoolean("enableFrontFacingVideoContinueFocus", z);
            return this;
        }

        public Builder enableRetryOpenCamera(boolean z) {
            int i;
            VECameraSettings vECameraSettings = this.mExportCameraSettings;
            if (z) {
                i = 2;
            } else {
                i = 0;
            }
            vECameraSettings.mRetryCnt = i;
            return this;
        }

        public Builder enableShutterSound(boolean z) {
            this.mExportCameraSettings.mExtParameters.putBoolean("enableShutterSound", z);
            return this;
        }

        public Builder enableSwitchFlashSleepToTakeEffect(boolean z) {
            this.mExportCameraSettings.mExtParameters.putBoolean("enableSwitchFlashSleepToTakeEffect", z);
            return this;
        }

        public Builder forceRunUpdateTexImg(boolean z) {
            this.mExportCameraSettings.mExtParameters.putBoolean("forceRunUpdateTexImg", z);
            return this;
        }

        public Builder setCameraAiNightVideo(boolean z) {
            this.mExportCameraSettings.mExtParameters.putBoolean("enable_ai_night_video", z);
            return this;
        }

        public Builder setCameraSuperAntiShake(boolean z) {
            this.mExportCameraSettings.mExtParameters.putBoolean("enable_super_Stabilization", z);
            return this;
        }

        public Builder setCameraVideoAntiShake(boolean z) {
            this.mExportCameraSettings.mExtParameters.putBoolean("enable_video_stabilization", z);
            return this;
        }

        public Builder setCameraVideoHDR(boolean z) {
            this.mExportCameraSettings.mExtParameters.putBoolean("enable_video_hdr", z);
            return this;
        }

        public Builder setEnableTakePicture4VideoMode(boolean z) {
            setEnableTakePicture4VideoMode(z, false);
            return this;
        }

        public Builder setFpsMaxLimit(int i) {
            if (i < 30) {
                i = 30;
            }
            this.mExportCameraSettings.mFpsMaxLimit = i;
            return this;
        }

        public Builder setFpsRange(int[] iArr) {
            VECameraSettings vECameraSettings = this.mExportCameraSettings;
            vECameraSettings.mFpsRange = iArr;
            vECameraSettings.mCameraFrameRateStrategy = CAMERA_FRAMERATE_STRATEGY.DYNAMIC_FRAMERATE_WITHOUT_SELECT;
            return this;
        }

        public Builder setCameraCaptureYuvStrategy(CAMERA_CAPTURE_YUV_STRATEGY camera_capture_yuv_strategy) {
            if (camera_capture_yuv_strategy == null) {
                camera_capture_yuv_strategy = CAMERA_CAPTURE_YUV_STRATEGY.DISABLE;
            }
            String str = VECameraSettings.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setCameraCaptureYuvStrategy last=");
            sb.append(camera_capture_yuv_strategy);
            C1765120vvP.LJI(str, StringBuilderCache.release(sb));
            this.mExportCameraSettings.mCameraCaptureYuvStrategy = camera_capture_yuv_strategy;
            return this;
        }

        public Builder setCameraFaceDetect(boolean z) {
            FACEAE_STRATEGY faceae_strategy;
            VEConfigCenter vEConfigCenter = VEConfigCenter.getInstance();
            if (z) {
                faceae_strategy = FACEAE_STRATEGY.ENABLE_FACEAE_FOR_ALL;
            } else {
                faceae_strategy = FACEAE_STRATEGY.DISABLE_FACEAE;
            }
            vEConfigCenter.updateValue("ve_enable_face_detection", Integer.valueOf(faceae_strategy.ordinal()));
            return this;
        }

        public Builder setCameraFacing(CAMERA_FACING_ID camera_facing_id) {
            this.mExportCameraSettings.mStrCameraHardwareID = VEConfigCenter.getInstance().getValue("wide_camera_id", GeckoXAdapter.INVALID_BUCKET_ID);
            this.mExportCameraSettings.mCameraFacing = camera_facing_id;
            return this;
        }

        public Builder setCameraZoomLimitFactor(float f) {
            if (f < 0.0f) {
                f = 0.0f;
            } else if (f > 1.0f) {
                f = 1.0f;
            }
            this.mExportCameraSettings.mCameraZoomLimitFactor = f;
            return this;
        }

        public Builder setOutPutMode(CAMERA_OUTPUT_MODE camera_output_mode) {
            this.mExportCameraSettings.mOutputMode = camera_output_mode;
            if (VEConfigCenter.getInstance().getValue("ve_enable_titan_nv21_buffer_render_chain", false).booleanValue()) {
                this.mExportCameraSettings.mOutputMode = CAMERA_OUTPUT_MODE.FRAME;
            }
            return this;
        }

        public Builder setCameraFacing(CAMERA_FACING_ID camera_facing_id, String str) {
            VECameraSettings vECameraSettings = this.mExportCameraSettings;
            vECameraSettings.mCameraFacing = camera_facing_id;
            vECameraSettings.mStrCameraHardwareID = str;
            return this;
        }

        public Builder setEnableTakePicture4VideoMode(boolean z, boolean z2) {
            VECameraSettings vECameraSettings = this.mExportCameraSettings;
            vECameraSettings.mbEnableTakePicture4VideoMode = z;
            vECameraSettings.mbEnableDynamicSwitch = z2;
            return this;
        }

        public Builder setCaptureSize(int i, int i2) {
            this.mExportCameraSettings.mCaptureSize = new VESize(i, i2);
            return this;
        }

        public Builder setPreviewSize(int i, int i2) {
            this.mExportCameraSettings.mPreviewSize = new VESize(i, i2);
            return this;
        }
    }

    public CAMERA_MODE_TYPE getCamera2OutputMode() {
        return this.mCameraMode;
    }

    public int getCamera2RetryCnt() {
        return this.mCamera2RetryCnt;
    }

    public CAMERA_FACING_ID getCameraFacing() {
        return this.mCameraFacing;
    }

    public String getCameraHardwareID() {
        return this.mStrCameraHardwareID;
    }

    public HashMap<TECameraSettings.TECameraPrivacyCertType, Cert> getCameraPrivacyCertMap() {
        return this.mCameraPrivacyCertMap;
    }

    public float getCameraZoomLimitFactor() {
        return this.mCameraZoomLimitFactor;
    }

    public CAMERA_CAPTURE_FLASH_STRATEGY getCaptureFlashStrategy() {
        return this.mCaptureFlashStrategy;
    }

    public VESize getCaptureSize() {
        return this.mCaptureSize;
    }

    public float getDefaultZoomRatio() {
        return this.mDefaultZoomRatio;
    }

    public boolean getDefaultZoomUsingZoomV2() {
        return this.mDefaultZoomUsingZoomV2;
    }

    public boolean getDontUseVendorCamera() {
        return this.mbDontUseVendorCamera;
    }

    public long getDynamicRangeProfile() {
        return this.mDynamicRangeProfile;
    }

    public boolean getEnableCameraZsl() {
        return this.mbEnableCamera2ZSL;
    }

    public boolean getEnableFallback() {
        return this.mEnableFallback;
    }

    public boolean getEnableHDR10BitRecord() {
        return this.mEnableHDR10BitRecord;
    }

    public boolean getEnableManualReleaseCaptureResult() {
        return this.mEnableManualReleaseCaptureResult;
    }

    public boolean getEnableRecord60Fps() {
        return this.mEnableRecord60Fps;
    }

    public boolean getEnableRecordStream() {
        return this.mEnableRecordStream;
    }

    public Bundle getExtParameters() {
        return this.mExtParameters;
    }

    public int getFps() {
        return this.mFps;
    }

    public CAMERA_HW_LEVEL getHwLevel() {
        return this.mHwLevel;
    }

    public boolean getIsUseNewCameraTypeStrategy() {
        return this.mIsUseNewCameraTypeStrategy;
    }

    public int getMaxWidth() {
        return this.mMaxWidth;
    }

    public float getMaxWidthTakePictureSizeAccuracy() {
        return this.mMaxWidthTakePictureSizeAccuracy;
    }

    public long getMonitorRuntimeInfoPeriod() {
        return this.mRuntimeInfoMonitorPeriod;
    }

    public byte getOptionFlag() {
        return this.mOptionFlags;
    }

    public CAMERA_OUTPUT_MODE getOutputMode() {
        return this.mOutputMode;
    }

    public VESize getPreviewSize() {
        return this.mPreviewSize;
    }

    public PREVIEW_SIZE_STRATEGY getPreviewSizeStrategy() {
        return this.mPreviewSizeStrategy;
    }

    public String getRecordStreamFolderPath() {
        return this.mRecordStreamFolderPath;
    }

    public String getSceneMode() {
        return this.mSceneMode;
    }

    public boolean isBindSurfaceLifecycleToCamera() {
        return this.mBindSurfaceLifecycleToCamera;
    }

    public boolean isCameraPreviewIndependent() {
        return this.mCameraPreviewIndependent;
    }

    public boolean isEnableBackGroundStrategy() {
        return this.mEnableBackGroundStrategy;
    }

    public boolean isEnableDynamicSwitch() {
        return this.mbEnableDynamicSwitch;
    }

    public boolean isEnableForceRestartWhenCameraError() {
        return this.mEnableForceRestartWhenCameraError;
    }

    public boolean isEnableMonitorRuntimeInfo() {
        return this.mEnableMonitorRuntimeInfo;
    }

    public boolean isEnableOpenCamera1Crs() {
        return this.mEnableOpenCamera1Crs;
    }

    public boolean isEnableOpenCamera1Opt() {
        return this.mEnableOpenCamera1Opt;
    }

    public boolean isEnablePreviewMetadataCallback() {
        return this.mbEnablePreviewMetadataCallback;
    }

    public boolean isEnablePreviewingFallback() {
        return this.mEnablePreviewingFallback;
    }

    public boolean isEnableStopRepeatingBeforeCapture() {
        return this.mEnableStopRepeatingBeforeCapture;
    }

    public boolean isEnableTakePicture4VideoMode() {
        return this.mbEnableTakePicture4VideoMode;
    }

    public boolean isPreferOpenCameraByCameraId() {
        return this.mPreferOpenCameraByCameraId;
    }

    public boolean isSyncModeOnCamera2() {
        return this.mUseSyncModeOnCamera2;
    }

    public enum CAMERA_FACING_ID implements Parcelable {
        FACING_BACK,
        FACING_FRONT,
        FACING_WIDE_ANGLE,
        FACING_TELEPHOTO,
        FACING_3RD,
        FACING_REAR_MAIN_REAR_WIDE,
        FACING_REAR_MAIN_REAR_TELE,
        FACING_REAR_MAIN_FRONT_MAIN;

        public static final Parcelable.Creator<CAMERA_FACING_ID> CREATOR = new Parcelable.Creator<CAMERA_FACING_ID>() { // from class: X.0vuj
            @Override // android.os.Parcelable.Creator
            public final VECameraSettings.CAMERA_FACING_ID[] newArray(int i) {
                return new VECameraSettings.CAMERA_FACING_ID[i];
            }

            @Override // android.os.Parcelable.Creator
            public final VECameraSettings.CAMERA_FACING_ID createFromParcel(Parcel parcel) {
                return VECameraSettings.CAMERA_FACING_ID.values()[parcel.readInt()];
            }
        };

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean isBidirectional() {
            if (this == FACING_REAR_MAIN_FRONT_MAIN) {
                return true;
            }
            return false;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(ordinal());
        }
    }

    public int getEnableGcForCameraMetadataThreshold() {
        int value = VEConfigCenter.getInstance().getValue("ve_enable_gc_for_camera_metadata", 0);
        this.mEnableGcForCameraMetadataThreshold = value;
        return value;
    }

    public int getFocusTimeout() {
        int value = VEConfigCenter.getInstance().getValue("ve_camera_focus_timeout", 2500);
        this.mFocusTimeoutMS = value;
        return value;
    }

    public int getVBoostTimeout() {
        int value = VEConfigCenter.getInstance().getValue("ve_vboost_timeout", LivePhotoEditExperiments.DEFAULT);
        this.mVBoostTimeoutMS = value;
        return value;
    }

    public boolean getCameraAntiShake() {
        if (!this.mCameraAntiShake && VEConfigCenter.getInstance().getValue("ve_camera_stabilization_mode", -1) != -1) {
            this.mCameraAntiShake = true;
        }
        return this.mCameraAntiShake;
    }

    public int getCameraAntiShakeMode() {
        if (this.mCameraAntiShakeMode == -1) {
            this.mCameraAntiShakeMode = VEConfigCenter.getInstance().getValue("ve_camera_stabilization_mode", -1);
        }
        return this.mCameraAntiShakeMode;
    }

    public CAMERA_TYPE getCameraType() {
        if (!this.mIsUseNewCameraTypeStrategy) {
            return this.mCameraType;
        }
        if (this.mConfigCameraType == CAMERA_TYPE.NULL) {
            this.mConfigCameraType = getCameraTypeFromConfigCenter(this.mDefaultCameraTypeInNewCameraStrategy, this.mbDontUseVendorCamera);
        }
        return this.mConfigCameraType;
    }

    public boolean getCameraVideoModeTemplate() {
        boolean zBooleanValue = VEConfigCenter.getInstance().getValue("ve_enable_camera_preview_template", this.mEnablePreviewTemplate).booleanValue();
        this.mEnablePreviewTemplate = zBooleanValue;
        this.mExtParameters.putBoolean("enablePreviewTemplate", zBooleanValue);
        return this.mEnablePreviewTemplate;
    }

    public boolean getDualCameraExtensionScheme() {
        if (!this.mbDualCameraExpansionScheme) {
            this.mbDualCameraExpansionScheme = VEConfigCenter.getInstance().getValue("ve_dual_camera_expansion_scheme", false).booleanValue();
        }
        return this.mbDualCameraExpansionScheme;
    }

    public boolean getEnableSurfaceSharing() {
        boolean zBooleanValue = VEConfigCenter.getInstance().getValue("ve_camera_enable_surface_sharing", this.mEnableSurfaceSharing).booleanValue();
        this.mEnableSurfaceSharing = zBooleanValue;
        return zBooleanValue;
    }

    public boolean getEnableZsl() {
        boolean z = this.mEnableZsl;
        if (!z) {
            return VEConfigCenter.getInstance().getValue("ve_enable_camera1_zsl_capture", false).booleanValue();
        }
        return z;
    }

    public boolean getIsCameraOpenCloseSync() {
        boolean zBooleanValue = VEConfigCenter.getInstance().getValue("ve_camera_open_close_sync", this.mIsCameraOpenCloseSync).booleanValue();
        this.mIsCameraOpenCloseSync = zBooleanValue;
        return zBooleanValue;
    }

    public boolean getIsForceCloseCamera() {
        boolean zBooleanValue = VEConfigCenter.getInstance().getValue("ve_force_close_camera_when_timeout", this.mIsForceCloseCamera).booleanValue();
        this.mIsForceCloseCamera = zBooleanValue;
        return zBooleanValue;
    }

    public boolean getIsUseHint() {
        boolean zBooleanValue = VEConfigCenter.getInstance().getValue("is_use_setrecordinghint", this.mIsUseHint).booleanValue();
        this.mIsUseHint = zBooleanValue;
        return zBooleanValue;
    }

    public int getRetryCnt() {
        int value = VEConfigCenter.getInstance().getValue("ve_retry_count", 0);
        if (value != 0) {
            this.mRetryCnt = value;
        }
        return this.mRetryCnt;
    }

    public int getmRetryStartPreviewCnt() {
        int value = VEConfigCenter.getInstance().getValue("ve_retry_start_preview_count", 0);
        if (value != 0) {
            this.mRetryStartPreviewCnt = value;
        }
        return this.mRetryStartPreviewCnt;
    }

    public boolean isEnableCameraFpsDoubleCheckInImageMode() {
        return VEConfigCenter.getInstance().getValue("ve_enable_camera_fps_double_check_in_image_mode", true).booleanValue();
    }

    public boolean isEnableGyroFocusAndMeter() {
        if (!this.mEnableGyroFocusAndMeter && !VEConfigCenter.getInstance().getValue("ve_enable_camera2_monitor_gyroscope", false).booleanValue()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean isEnableRefactorFocusAndMeter() {
        /*
            r3 = this;
            boolean r0 = r3.mEnableRefactorFocusAndMeter
            if (r0 != 0) goto L16
            com.ss.android.vesdk.VEConfigCenter r2 = com.ss.android.vesdk.VEConfigCenter.getInstance()
            java.lang.String r0 = "ve_enable_refactor_camera_focus"
            r1 = 0
            java.lang.Boolean r0 = r2.getValue(r0, r1)
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L17
        L16:
            r1 = 1
        L17:
            r3.mEnableRefactorFocusAndMeter = r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.vesdk.VECameraSettings.isEnableRefactorFocusAndMeter():boolean");
    }

    public boolean isOptCameraSceneFps() {
        if (!this.mOptCameraSceneFps && !VEConfigCenter.getInstance().getValue("ve_camera_scene_diff_fps_opt", false).booleanValue()) {
            return false;
        }
        return true;
    }

    public boolean isUseMaxWidthTakePicture() {
        if (VEConfigCenter.getInstance().getValue("ve_enable_yuv_buffer_capture_compat_mode", false).booleanValue()) {
            this.mUseMaxWidthTakePicture = true;
            this.mMaxWidth = 4096;
        }
        return this.mUseMaxWidthTakePicture;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    private int getSupportedTakePictureZslModes() {
        boolean zBooleanValue = VEConfigCenter.getInstance().getValue("ve_support_camera1_zsl", false).booleanValue();
        boolean zBooleanValue2 = VEConfigCenter.getInstance().getValue("ve_support_camera2_zsl", false).booleanValue();
        boolean zBooleanValue3 = VEConfigCenter.getInstance().getValue("ve_support_camera2_zsl_v2", false).booleanValue();
        ?? r3 = zBooleanValue;
        if (zBooleanValue2) {
            r3 = (zBooleanValue ? 1 : 0) | 2;
        }
        if (zBooleanValue3) {
            return r3 | 4;
        }
        return r3;
    }

    public boolean getCameraCaptureHdrFromCenter() {
        VEConfigCenter.ValuePkt value = VEConfigCenter.getInstance().getValue("ve_camera_capture_hdr");
        if (value != null && value.getValue() != null && (value.getValue() instanceof Boolean)) {
            return ((Boolean) value.getValue()).booleanValue();
        }
        return false;
    }

    public int getCameraCaptureMFNRFromCenter() {
        VEConfigCenter.ValuePkt value = VEConfigCenter.getInstance().getValue("key_camera_capture_mfnr");
        if (value != null && value.getValue() != null && (value.getValue() instanceof Integer)) {
            return ((Integer) value.getValue()).intValue();
        }
        return 0;
    }

    public CAMERA_FRAMERATE_STRATEGY getCameraFrameRateStrategy() {
        CAMERA_FRAMERATE_STRATEGY camera_framerate_strategy = this.mCameraFrameRateStrategy;
        CAMERA_FRAMERATE_STRATEGY camera_framerate_strategy2 = CAMERA_FRAMERATE_STRATEGY.DYNAMIC_FRAMERATE;
        if (camera_framerate_strategy == camera_framerate_strategy2) {
            Integer numValueOf = Integer.valueOf(VEConfigCenter.getInstance().getValue("frame_rate_strategy", 0));
            if (numValueOf.intValue() == 1) {
                this.mCameraFrameRateStrategy = CAMERA_FRAMERATE_STRATEGY.FIXED_FRAMERATE_FOR_ALL;
            } else if (numValueOf.intValue() == 2) {
                this.mCameraFrameRateStrategy = CAMERA_FRAMERATE_STRATEGY.FIXED_FRAMERATE_FOR_REAR;
            } else if (numValueOf.intValue() == 3) {
                this.mCameraFrameRateStrategy = CAMERA_FRAMERATE_STRATEGY.DYNAMIC_FRAMERATE_WITHOUT_SELECT;
            } else {
                this.mCameraFrameRateStrategy = camera_framerate_strategy2;
            }
        }
        return this.mCameraFrameRateStrategy;
    }

    public boolean getCameraHdrDisableFromCenter() {
        VEConfigCenter.ValuePkt value = VEConfigCenter.getInstance().getValue("ve_disable_camera_hdr");
        if (value != null && value.getValue() != null && (value.getValue() instanceof Boolean)) {
            return ((Boolean) value.getValue()).booleanValue();
        }
        return false;
    }

    public boolean getCameraNoiseReduceFromCenter() {
        VEConfigCenter.ValuePkt value = VEConfigCenter.getInstance().getValue("ve_enable_camera_noise_reduce");
        if (value != null && value.getValue() != null && (value.getValue() instanceof Boolean)) {
            return ((Boolean) value.getValue()).booleanValue();
        }
        return false;
    }

    public boolean getCameraRDHWRecordDisableFromCenter() {
        VEConfigCenter.ValuePkt value = VEConfigCenter.getInstance().getValue("ve_camera_disable_rdhw_record");
        if (value != null && value.getValue() != null && (value.getValue() instanceof Boolean)) {
            return ((Boolean) value.getValue()).booleanValue();
        }
        return false;
    }

    public boolean getEnableVBoost() {
        boolean z;
        boolean zBooleanValue = VEConfigCenter.getInstance().getValue("ve_enable_vboost_v2", this.mEnableVBoost).booleanValue();
        if (!VEConfigCenter.getInstance().getValue("ve_enable_vboost", this.mEnableVBoost).booleanValue() && !zBooleanValue) {
            z = false;
        } else {
            z = true;
        }
        this.mEnableVBoost = z;
        return z;
    }

    public int getFpsMaxLimit() {
        VEConfigCenter.ValuePkt value;
        if (this.mFpsMaxLimit == 30 && (value = VEConfigCenter.getInstance().getValue("ve_camera_fps_max")) != null && (value.getValue() instanceof Integer)) {
            this.mFpsMaxLimit = ((Integer) value.getValue()).intValue();
        }
        return this.mFpsMaxLimit;
    }

    public boolean getMetadataConfig() {
        VEConfigCenter.ValuePkt value = VEConfigCenter.getInstance().getValue("ve_enable_camera_metadata");
        if (value != null && value.getValue() != null && (value.getValue() instanceof Boolean)) {
            return ((Boolean) value.getValue()).booleanValue();
        }
        return false;
    }

    public boolean getWideFOV() {
        this.mEnableWideFOV = VEConfigCenter.getInstance().getValue("ve_enable_wide_fov_for_samsung", this.mEnableWideFOV).booleanValue();
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getWideFOV: ");
        sb.append(this.mEnableWideFOV);
        C1765120vvP.LIZ(str, StringBuilderCache.release(sb));
        return this.mEnableWideFOV;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean isVESetCameraTwoOutputMode() {
        /*
            r3 = this;
            com.ss.android.vesdk.VECameraSettings$CAMERA_OUTPUT_AND_UPDATE_STRATEGY r1 = getCameraOutputAndUpdateStrategy()
            com.ss.android.vesdk.VECameraSettings$CAMERA_OUTPUT_AND_UPDATE_STRATEGY r0 = com.ss.android.vesdk.VECameraSettings.CAMERA_OUTPUT_AND_UPDATE_STRATEGY.STRATEGY_ONETHREAD_TWOOUT
            if (r1 == r0) goto L1e
            com.ss.android.vesdk.VECameraSettings$CAMERA_OUTPUT_AND_UPDATE_STRATEGY r0 = com.ss.android.vesdk.VECameraSettings.CAMERA_OUTPUT_AND_UPDATE_STRATEGY.STRATEGY_TWOTHREAD_TWOOUT
            if (r1 == r0) goto L1e
            com.ss.android.vesdk.VEConfigCenter r2 = com.ss.android.vesdk.VEConfigCenter.getInstance()
            java.lang.String r0 = "ve_set_camera_two_output"
            r1 = 0
            java.lang.Boolean r0 = r2.getValue(r0, r1)
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L1f
        L1e:
            r1 = 1
        L1f:
            r3.mVESetCameraTwoOutputMode = r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.vesdk.VECameraSettings.isVESetCameraTwoOutputMode():boolean");
    }

    public static CAMERA_OUTPUT_AND_UPDATE_STRATEGY getCameraOutputAndUpdateStrategy() {
        CAMERA_OUTPUT_AND_UPDATE_STRATEGY camera_output_and_update_strategy = CAMERA_OUTPUT_AND_UPDATE_STRATEGY.STRATEGY_DEFAULT;
        int value = VEConfigCenter.getInstance().getValue("ve_camera_output_and_update_strategy", 0);
        if (value == 1) {
            camera_output_and_update_strategy = CAMERA_OUTPUT_AND_UPDATE_STRATEGY.STRATEGY_ONETHREAD_ONEOUT;
        } else if (value == 2) {
            camera_output_and_update_strategy = CAMERA_OUTPUT_AND_UPDATE_STRATEGY.STRATEGY_ONETHREAD_TWOOUT;
        } else if (value == 3) {
            camera_output_and_update_strategy = CAMERA_OUTPUT_AND_UPDATE_STRATEGY.STRATEGY_TWOTHREAD_ONEOUT;
        } else if (value == 4) {
            camera_output_and_update_strategy = CAMERA_OUTPUT_AND_UPDATE_STRATEGY.STRATEGY_TWOTHREAD_TWOOUT;
        }
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ve_camera_output_and_update_strategy: ");
        sb.append(value);
        sb.append(", enum:");
        sb.append(camera_output_and_update_strategy);
        C1765120vvP.LJI(str, StringBuilderCache.release(sb));
        return camera_output_and_update_strategy;
    }

    public CAMERA_CAPTURE_YUV_STRATEGY getCameraCaptureYuvStrategy() {
        CAMERA_CAPTURE_YUV_STRATEGY camera_capture_yuv_strategy = this.mCameraCaptureYuvStrategy;
        CAMERA_CAPTURE_YUV_STRATEGY camera_capture_yuv_strategy2 = CAMERA_CAPTURE_YUV_STRATEGY.DISABLE;
        boolean z = false;
        if (camera_capture_yuv_strategy == camera_capture_yuv_strategy2) {
            boolean zBooleanValue = VEConfigCenter.getInstance().getValue("ve_enable_yuv_buffer_capture_block", false).booleanValue();
            int value = VEConfigCenter.getInstance().getValue("ve_enable_yuv_buffer_capture_v2", 0);
            if (value == 1) {
                this.mCameraCaptureYuvStrategy = CAMERA_CAPTURE_YUV_STRATEGY.ENABLE_FOR_FRONT;
            } else if (value == 2) {
                this.mCameraCaptureYuvStrategy = CAMERA_CAPTURE_YUV_STRATEGY.ENABLE_FOR_REAR;
            } else if (value == 3) {
                this.mCameraCaptureYuvStrategy = CAMERA_CAPTURE_YUV_STRATEGY.ENABLE_FOR_ALL;
            } else {
                this.mCameraCaptureYuvStrategy = camera_capture_yuv_strategy2;
            }
            if (this.mCameraMode == CAMERA_MODE_TYPE.VIDEO_MODE && zBooleanValue) {
                this.mCameraCaptureYuvStrategy = camera_capture_yuv_strategy2;
            }
            z = zBooleanValue;
        }
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCameraCaptureYuvStrategy last=");
        sb.append(camera_capture_yuv_strategy);
        sb.append(", new=");
        sb.append(this.mCameraCaptureYuvStrategy);
        sb.append(", isBlock=");
        sb.append(z);
        C1765120vvP.LJI(str, StringBuilderCache.release(sb));
        return this.mCameraCaptureYuvStrategy;
    }

    public FACEAE_STRATEGY getCameraFaceDetect() {
        int value = VEConfigCenter.getInstance().getValue("ve_enable_face_detection", 0);
        if (value == 1) {
            this.mFaceAEStrategy = FACEAE_STRATEGY.ENABLE_FACEAE_FOR_FRONT;
        } else if (value == 2) {
            this.mFaceAEStrategy = FACEAE_STRATEGY.ENABLE_FACEAE_FOR_REAR;
        } else if (value == 3) {
            this.mFaceAEStrategy = FACEAE_STRATEGY.ENABLE_FACEAE_FOR_ALL;
        }
        this.mExtParameters.putInt("useCameraFaceDetect", this.mFaceAEStrategy.ordinal());
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("faceae strategy: ");
        sb.append(value);
        sb.append(", enum:");
        sb.append(this.mFaceAEStrategy);
        C1765120vvP.LJI(str, StringBuilderCache.release(sb));
        return this.mFaceAEStrategy;
    }

    public int getCameraZslStrategy() {
        if (!this.mEnableZslStrategy) {
            return 0;
        }
        if (this.mCameraMode == CAMERA_MODE_TYPE.VIDEO_MODE || VEConfigCenter.getInstance().getValue("ve_enable_camera2_single_picture_stream", false).booleanValue()) {
            return 8;
        }
        int supportedTakePictureZslModes = getSupportedTakePictureZslModes();
        boolean zBooleanValue = VEConfigCenter.getInstance().getValue("ve_enable_camera2_zsl_capture", false).booleanValue();
        if (VEConfigCenter.getInstance().getValue("ve_enable_camera2_zsl_capture_v2", false).booleanValue() && (supportedTakePictureZslModes & 4) == 4) {
            return 4;
        }
        if (zBooleanValue && (supportedTakePictureZslModes & 2) == 2) {
            return 2;
        }
        if (!VEConfigCenter.getInstance().getValue("ve_enable_camera1_zsl_capture", false).booleanValue() || (supportedTakePictureZslModes & 1) != 1) {
            return 0;
        }
        return 1;
    }

    public int[] getFpsRange() {
        int value;
        if (this.mCameraFrameRateStrategy != CAMERA_FRAMERATE_STRATEGY.DYNAMIC_FRAMERATE_WITHOUT_SELECT && this.mFpsRange[0] == 7 && (value = VEConfigCenter.getInstance().getValue("ve_camera_fps_range", 7)) != 0) {
            this.mFpsRange[0] = value;
        }
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Camera FpsRange:[");
        sb.append(this.mFpsRange[0]);
        sb.append(", ");
        sb.append(this.mFpsRange[1]);
        sb.append("]");
        C1765120vvP.LJI(str, StringBuilderCache.release(sb));
        return this.mFpsRange;
    }

    public VECameraSettings() {
        this.CameraHWLevelTE2Android = new int[]{2, 0, 1, 3};
        this.CameraHWLevelAndroid2TE = new int[]{1, 2, 0, 3};
        this.mFps = 30;
        this.mPreviewSize = new VESize(OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H);
        this.mFpsRange = new int[]{7, 30};
        this.mHwLevel = CAMERA_HW_LEVEL.CAMERA_HW_LEVEL_LEGACY;
        CAMERA_TYPE camera_type = CAMERA_TYPE.TYPE1;
        this.mCameraType = camera_type;
        this.mConfigCameraType = CAMERA_TYPE.NULL;
        this.mIsUseNewCameraTypeStrategy = false;
        this.mDefaultCameraTypeInNewCameraStrategy = CAMERA_TYPE.TYPE2;
        this.mbDontUseVendorCamera = false;
        CAMERA_FACING_ID camera_facing_id = CAMERA_FACING_ID.FACING_FRONT;
        this.mCameraFacing = camera_facing_id;
        this.mStrCameraHardwareID = GeckoXAdapter.INVALID_BUCKET_ID;
        this.mSceneMode = "auto";
        this.mCameraAntiShake = false;
        this.mCameraAntiShakeMode = 0;
        this.mbDualCameraExpansionScheme = false;
        this.mbEnablePreviewMetadataCallback = false;
        this.mCameraFrameRateStrategy = CAMERA_FRAMERATE_STRATEGY.DYNAMIC_FRAMERATE;
        this.mFaceAEStrategy = FACEAE_STRATEGY.DISABLE_FACEAE;
        this.mEnableWideFOV = false;
        this.mIsUseHint = false;
        this.mEnableSurfaceSharing = false;
        this.mIsCameraOpenCloseSync = true;
        this.mIsForceCloseCamera = false;
        this.mEnableVBoost = false;
        this.mVBoostTimeoutMS = 50;
        this.mFocusTimeoutMS = 2500;
        this.mEnableGcForCameraMetadataThreshold = 0;
        this.mFpsMaxLimit = 30;
        this.mOptCameraSceneFps = false;
        this.mCameraCaptureYuvStrategy = CAMERA_CAPTURE_YUV_STRATEGY.DISABLE;
        this.mUseMaxWidthTakePicture = false;
        this.mEnableStopRepeatingBeforeCapture = false;
        this.mMaxWidthTakePictureSizeAccuracy = 0.0f;
        this.mMaxWidth = 0;
        this.mEnablePreviewTemplate = false;
        this.mOptionFlags = (byte) 1;
        this.mCaptureSize = new VESize(-1, -1);
        this.mOutputMode = CAMERA_OUTPUT_MODE.SURFACE;
        this.mEnableFallback = true;
        this.mCameraMode = CAMERA_MODE_TYPE.VIDEO_MODE;
        this.mUseSyncModeOnCamera2 = false;
        this.mCameraZoomLimitFactor = -1.0f;
        this.mEnableZsl = false;
        this.mEnableManualReleaseCaptureResult = true;
        this.mRetryCnt = 0;
        this.mRetryStartPreviewCnt = 0;
        this.mEnableRecordStream = false;
        this.mEnableRecord60Fps = false;
        this.mRecordStreamFolderPath = "";
        this.mCamera2RetryCnt = 1;
        this.mEnableHDR10BitRecord = false;
        this.mDynamicRangeProfile = 1L;
        this.mCaptureFlashStrategy = CAMERA_CAPTURE_FLASH_STRATEGY.FlashOnSimulatedStrategy;
        this.mCameraPreviewIndependent = false;
        this.mPreferOpenCameraByCameraId = false;
        this.mEnablePreviewingFallback = false;
        this.mEnableBackGroundStrategy = false;
        this.mEnableOpenCamera1Opt = false;
        this.mEnableOpenCamera1Crs = false;
        this.mEnableRefactorFocusAndMeter = false;
        this.mEnableGyroFocusAndMeter = false;
        this.mEnableForceRestartWhenCameraError = false;
        this.mBindSurfaceLifecycleToCamera = false;
        this.mEnableMonitorRuntimeInfo = false;
        this.mRuntimeInfoMonitorPeriod = 5000L;
        this.mEnableZslStrategy = false;
        this.mbEnableCamera2ZSL = false;
        this.mbEnableTakePicture4VideoMode = false;
        this.mbEnableDynamicSwitch = false;
        this.mCameraPrivacyCertMap = null;
        this.mPreviewSizeStrategy = PREVIEW_SIZE_STRATEGY.DEFAULT;
        this.mVESetCameraTwoOutputMode = false;
        this.mDefaultZoomRatio = 1.0f;
        this.mDefaultZoomUsingZoomV2 = true;
        this.mCameraType = camera_type;
        this.mCameraFacing = camera_facing_id;
        this.mFps = 30;
        VESize vESize = this.mPreviewSize;
        vESize.width = OpenOptimizeTakePhotoMaxW.OPTION_W;
        vESize.height = OpenOptimizeTakePhotoMaxH.OPTION_H;
        this.mExtParameters = new Bundle();
        setEnableStopRepeatingBeforeCapture(true);
    }

    public void enableManualReleaseCaptureResult(boolean z) {
        this.mEnableManualReleaseCaptureResult = z;
    }

    public void setCameraAntiShake(boolean z) {
        this.mCameraAntiShake = z;
    }

    public void setCameraAntiShakeMode(int i) {
        this.mCameraAntiShakeMode = i;
    }

    public void setCameraFacing(CAMERA_FACING_ID camera_facing_id) {
        this.mCameraFacing = camera_facing_id;
    }

    public void setCameraType(CAMERA_TYPE camera_type) {
        this.mCameraType = camera_type;
    }

    public void setConfigCameraType(CAMERA_TYPE camera_type) {
        this.mConfigCameraType = camera_type;
    }

    public void setEnableFallback(boolean z) {
        this.mEnableFallback = z;
    }

    public void setEnableRecord60Fps(boolean z) {
        this.mEnableRecord60Fps = z;
    }

    public void setEnableRecordStream(boolean z) {
        this.mEnableRecordStream = z;
    }

    public void setEnableZsl(boolean z) {
        this.mEnableZsl = z;
    }

    public void setFps(int i) {
        this.mFps = i;
    }

    public void setFpsRange(int[] iArr) {
        this.mFpsRange = iArr;
    }

    public void setHwLevel(CAMERA_HW_LEVEL camera_hw_level) {
        this.mHwLevel = camera_hw_level;
    }

    public void setOptionFlag(byte b) {
        this.mOptionFlags = b;
    }

    public void setOutPutMode(CAMERA_OUTPUT_MODE camera_output_mode) {
        this.mOutputMode = camera_output_mode;
    }

    public void setRecordStreamFolderPath(String str) {
        this.mRecordStreamFolderPath = str;
    }

    public void setSceneMode(String str) {
        this.mSceneMode = str;
    }

    public static CAMERA_TYPE cameraTypeConverter(int i) {
        if (i != 9) {
            return CAMERA_TYPE.TYPE2;
        }
        return CAMERA_TYPE.TYPE_OGXM_V2;
    }

    public void setEnableStopRepeatingBeforeCapture(boolean z) {
        if (z) {
            this.mEnableStopRepeatingBeforeCapture = VEConfigCenter.getInstance().getValue("ve_enable_stop_cam_repeating_before_capture", false).booleanValue();
        } else {
            this.mEnableStopRepeatingBeforeCapture = false;
        }
    }

    public VECameraSettings(Parcel parcel) {
        CAMERA_HW_LEVEL camera_hw_level;
        CAMERA_TYPE camera_type;
        CAMERA_TYPE camera_type2;
        boolean z;
        boolean z2;
        CAMERA_FACING_ID camera_facing_id;
        boolean z3;
        CAMERA_FRAMERATE_STRATEGY camera_framerate_strategy;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        CAMERA_OUTPUT_MODE camera_output_mode;
        boolean z11;
        CAMERA_MODE_TYPE camera_mode_type;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        boolean z22;
        boolean z23;
        boolean z24;
        this.CameraHWLevelTE2Android = new int[]{2, 0, 1, 3};
        this.CameraHWLevelAndroid2TE = new int[]{1, 2, 0, 3};
        this.mFps = 30;
        this.mPreviewSize = new VESize(OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H);
        this.mFpsRange = new int[]{7, 30};
        this.mHwLevel = CAMERA_HW_LEVEL.CAMERA_HW_LEVEL_LEGACY;
        this.mCameraType = CAMERA_TYPE.TYPE1;
        this.mConfigCameraType = CAMERA_TYPE.NULL;
        this.mIsUseNewCameraTypeStrategy = false;
        this.mDefaultCameraTypeInNewCameraStrategy = CAMERA_TYPE.TYPE2;
        this.mbDontUseVendorCamera = false;
        this.mCameraFacing = CAMERA_FACING_ID.FACING_FRONT;
        this.mStrCameraHardwareID = GeckoXAdapter.INVALID_BUCKET_ID;
        this.mSceneMode = "auto";
        this.mCameraAntiShake = false;
        this.mCameraAntiShakeMode = 0;
        this.mbDualCameraExpansionScheme = false;
        this.mbEnablePreviewMetadataCallback = false;
        this.mCameraFrameRateStrategy = CAMERA_FRAMERATE_STRATEGY.DYNAMIC_FRAMERATE;
        this.mFaceAEStrategy = FACEAE_STRATEGY.DISABLE_FACEAE;
        this.mEnableWideFOV = false;
        this.mIsUseHint = false;
        this.mEnableSurfaceSharing = false;
        this.mIsCameraOpenCloseSync = true;
        this.mIsForceCloseCamera = false;
        this.mEnableVBoost = false;
        this.mVBoostTimeoutMS = 50;
        this.mFocusTimeoutMS = 2500;
        this.mEnableGcForCameraMetadataThreshold = 0;
        this.mFpsMaxLimit = 30;
        this.mOptCameraSceneFps = false;
        this.mCameraCaptureYuvStrategy = CAMERA_CAPTURE_YUV_STRATEGY.DISABLE;
        this.mUseMaxWidthTakePicture = false;
        this.mEnableStopRepeatingBeforeCapture = false;
        this.mMaxWidthTakePictureSizeAccuracy = 0.0f;
        this.mMaxWidth = 0;
        this.mEnablePreviewTemplate = false;
        this.mOptionFlags = (byte) 1;
        this.mCaptureSize = new VESize(-1, -1);
        this.mOutputMode = CAMERA_OUTPUT_MODE.SURFACE;
        this.mEnableFallback = true;
        this.mCameraMode = CAMERA_MODE_TYPE.VIDEO_MODE;
        this.mUseSyncModeOnCamera2 = false;
        this.mCameraZoomLimitFactor = -1.0f;
        this.mEnableZsl = false;
        this.mEnableManualReleaseCaptureResult = true;
        this.mRetryCnt = 0;
        this.mRetryStartPreviewCnt = 0;
        this.mEnableRecordStream = false;
        this.mEnableRecord60Fps = false;
        this.mRecordStreamFolderPath = "";
        this.mCamera2RetryCnt = 1;
        this.mEnableHDR10BitRecord = false;
        this.mDynamicRangeProfile = 1L;
        this.mCaptureFlashStrategy = CAMERA_CAPTURE_FLASH_STRATEGY.FlashOnSimulatedStrategy;
        this.mCameraPreviewIndependent = false;
        this.mPreferOpenCameraByCameraId = false;
        this.mEnablePreviewingFallback = false;
        this.mEnableBackGroundStrategy = false;
        this.mEnableOpenCamera1Opt = false;
        this.mEnableOpenCamera1Crs = false;
        this.mEnableRefactorFocusAndMeter = false;
        this.mEnableGyroFocusAndMeter = false;
        this.mEnableForceRestartWhenCameraError = false;
        this.mBindSurfaceLifecycleToCamera = false;
        this.mEnableMonitorRuntimeInfo = false;
        this.mRuntimeInfoMonitorPeriod = 5000L;
        this.mEnableZslStrategy = false;
        this.mbEnableCamera2ZSL = false;
        this.mbEnableTakePicture4VideoMode = false;
        this.mbEnableDynamicSwitch = false;
        this.mCameraPrivacyCertMap = null;
        this.mPreviewSizeStrategy = PREVIEW_SIZE_STRATEGY.DEFAULT;
        this.mVESetCameraTwoOutputMode = false;
        this.mDefaultZoomRatio = 1.0f;
        this.mDefaultZoomUsingZoomV2 = true;
        this.CameraHWLevelTE2Android = parcel.createIntArray();
        this.CameraHWLevelAndroid2TE = parcel.createIntArray();
        this.mFps = parcel.readInt();
        this.mPreviewSize = (VESize) parcel.readParcelable(VESize.class.getClassLoader());
        this.mFpsRange = parcel.createIntArray();
        int i = parcel.readInt();
        if (i == -1) {
            camera_hw_level = null;
        } else {
            camera_hw_level = CAMERA_HW_LEVEL.values()[i];
        }
        this.mHwLevel = camera_hw_level;
        int i2 = parcel.readInt();
        if (i2 == -1) {
            camera_type = null;
        } else {
            camera_type = CAMERA_TYPE.values()[i2];
        }
        this.mCameraType = camera_type;
        int i3 = parcel.readInt();
        if (i3 == -1) {
            camera_type2 = null;
        } else {
            camera_type2 = CAMERA_TYPE.values()[i3];
        }
        this.mConfigCameraType = camera_type2;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.mIsUseNewCameraTypeStrategy = z;
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.mbDontUseVendorCamera = z2;
        int i4 = parcel.readInt();
        if (i4 == -1) {
            camera_facing_id = null;
        } else {
            camera_facing_id = CAMERA_FACING_ID.values()[i4];
        }
        this.mCameraFacing = camera_facing_id;
        this.mStrCameraHardwareID = parcel.readString();
        this.mSceneMode = parcel.readString();
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.mCameraAntiShake = z3;
        int i5 = parcel.readInt();
        if (i5 == -1) {
            camera_framerate_strategy = null;
        } else {
            camera_framerate_strategy = CAMERA_FRAMERATE_STRATEGY.values()[i5];
        }
        this.mCameraFrameRateStrategy = camera_framerate_strategy;
        if (parcel.readByte() != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.mEnableWideFOV = z4;
        if (parcel.readByte() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.mIsUseHint = z5;
        if (parcel.readByte() != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.mEnableSurfaceSharing = z6;
        if (parcel.readByte() != 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        this.mIsCameraOpenCloseSync = z7;
        if (parcel.readByte() != 0) {
            z8 = true;
        } else {
            z8 = false;
        }
        this.mIsForceCloseCamera = z8;
        if (parcel.readByte() != 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.mEnableVBoost = z9;
        this.mVBoostTimeoutMS = parcel.readInt();
        this.mFocusTimeoutMS = parcel.readInt();
        if (parcel.readByte() != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.mUseMaxWidthTakePicture = z10;
        this.mMaxWidth = parcel.readInt();
        this.mOptionFlags = parcel.readByte();
        this.mCaptureSize = (VESize) parcel.readParcelable(VESize.class.getClassLoader());
        int i6 = parcel.readInt();
        if (i6 == -1) {
            camera_output_mode = null;
        } else {
            camera_output_mode = CAMERA_OUTPUT_MODE.values()[i6];
        }
        this.mOutputMode = camera_output_mode;
        if (parcel.readByte() != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.mEnableFallback = z11;
        int i7 = parcel.readInt();
        if (i7 == -1) {
            camera_mode_type = null;
        } else {
            camera_mode_type = CAMERA_MODE_TYPE.values()[i7];
        }
        this.mCameraMode = camera_mode_type;
        if (parcel.readByte() != 0) {
            z12 = true;
        } else {
            z12 = false;
        }
        this.mUseSyncModeOnCamera2 = z12;
        this.mCameraZoomLimitFactor = parcel.readFloat();
        if (parcel.readByte() != 0) {
            z13 = true;
        } else {
            z13 = false;
        }
        this.mEnableZsl = z13;
        if (parcel.readByte() != 0) {
            z14 = true;
        } else {
            z14 = false;
        }
        this.mEnableManualReleaseCaptureResult = z14;
        this.mRetryCnt = parcel.readInt();
        this.mRetryStartPreviewCnt = parcel.readInt();
        if (parcel.readByte() != 0) {
            z15 = true;
        } else {
            z15 = false;
        }
        this.mEnableRecordStream = z15;
        if (parcel.readByte() != 0) {
            z16 = true;
        } else {
            z16 = false;
        }
        this.mEnableRecord60Fps = z16;
        this.mRecordStreamFolderPath = parcel.readString();
        this.mCamera2RetryCnt = parcel.readInt();
        if (parcel.readByte() != 0) {
            z17 = true;
        } else {
            z17 = false;
        }
        this.mEnableHDR10BitRecord = z17;
        this.mDynamicRangeProfile = parcel.readLong();
        this.mExtParameters = parcel.readBundle();
        int i8 = parcel.readInt();
        this.mCaptureFlashStrategy = i8 != -1 ? CAMERA_CAPTURE_FLASH_STRATEGY.values()[i8] : null;
        if (parcel.readByte() != 0) {
            z18 = true;
        } else {
            z18 = false;
        }
        this.mCameraPreviewIndependent = z18;
        if (parcel.readByte() != 0) {
            z19 = true;
        } else {
            z19 = false;
        }
        this.mEnablePreviewingFallback = z19;
        if (parcel.readByte() != 0) {
            z20 = true;
        } else {
            z20 = false;
        }
        this.mEnableRefactorFocusAndMeter = z20;
        if (parcel.readByte() != 0) {
            z21 = true;
        } else {
            z21 = false;
        }
        this.mEnableGyroFocusAndMeter = z21;
        if (parcel.readByte() != 0) {
            z22 = true;
        } else {
            z22 = false;
        }
        this.mbEnableCamera2ZSL = z22;
        if (parcel.readByte() != 0) {
            z23 = true;
        } else {
            z23 = false;
        }
        this.mPreferOpenCameraByCameraId = z23;
        if (parcel.readByte() != 0) {
            z24 = true;
        } else {
            z24 = false;
        }
        this.mEnableForceRestartWhenCameraError = z24;
        this.mBindSurfaceLifecycleToCamera = parcel.readByte() != 0;
        this.mCameraCaptureYuvStrategy = CAMERA_CAPTURE_YUV_STRATEGY.values()[parcel.readInt()];
        this.mMaxWidthTakePictureSizeAccuracy = parcel.readFloat();
        this.mDefaultZoomRatio = parcel.readFloat();
        this.mDefaultZoomUsingZoomV2 = parcel.readBoolean();
        this.mPreviewSizeStrategy = PREVIEW_SIZE_STRATEGY.values()[parcel.readInt()];
        this.mCameraAntiShakeMode = parcel.readInt();
    }

    public enum CAMERA_CAPTURE_FLASH_STRATEGY implements Parcelable {
        PreAndMainStrategy,
        TorchFakeStrategy,
        FlashOnRealStrategy,
        FlashOnSimulatedStrategy;

        public static final Parcelable.Creator<CAMERA_CAPTURE_FLASH_STRATEGY> CREATOR = new Parcelable.Creator<CAMERA_CAPTURE_FLASH_STRATEGY>() { // from class: X.0vyw
            @Override // android.os.Parcelable.Creator
            public final VECameraSettings.CAMERA_CAPTURE_FLASH_STRATEGY[] newArray(int i) {
                return new VECameraSettings.CAMERA_CAPTURE_FLASH_STRATEGY[i];
            }

            @Override // android.os.Parcelable.Creator
            public final VECameraSettings.CAMERA_CAPTURE_FLASH_STRATEGY createFromParcel(Parcel parcel) {
                return VECameraSettings.CAMERA_CAPTURE_FLASH_STRATEGY.values()[parcel.readInt()];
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

    public enum CAMERA_FLASH_MODE implements Parcelable {
        CAMERA_FLASH_OFF,
        CAMERA_FLASH_ON,
        CAMERA_FLASH_TORCH,
        CAMERA_FLASH_AUTO,
        CAMERA_FLASH_RED_EYE;

        public static final Parcelable.Creator<CAMERA_FLASH_MODE> CREATOR = new Parcelable.Creator<CAMERA_FLASH_MODE>() { // from class: X.0vyZ
            @Override // android.os.Parcelable.Creator
            public final VECameraSettings.CAMERA_FLASH_MODE[] newArray(int i) {
                return new VECameraSettings.CAMERA_FLASH_MODE[i];
            }

            @Override // android.os.Parcelable.Creator
            public final VECameraSettings.CAMERA_FLASH_MODE createFromParcel(Parcel parcel) {
                return VECameraSettings.CAMERA_FLASH_MODE.values()[parcel.readInt()];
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

    public enum CAMERA_HW_LEVEL implements Parcelable {
        CAMERA_HW_LEVEL_LEGACY,
        CAMERA_HW_LEVEL_LIMITED,
        CAMERA_HW_LEVEL_FULL,
        CAMERA_HW_LEVEL_LEVEL_3;

        public static final Parcelable.Creator<CAMERA_HW_LEVEL> CREATOR = new Parcelable.Creator<CAMERA_HW_LEVEL>() { // from class: X.0vyx
            @Override // android.os.Parcelable.Creator
            public final VECameraSettings.CAMERA_HW_LEVEL[] newArray(int i) {
                return new VECameraSettings.CAMERA_HW_LEVEL[i];
            }

            @Override // android.os.Parcelable.Creator
            public final VECameraSettings.CAMERA_HW_LEVEL createFromParcel(Parcel parcel) {
                return VECameraSettings.CAMERA_HW_LEVEL.values()[parcel.readInt()];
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

    public enum CAMERA_MODE_TYPE implements Parcelable {
        VIDEO_MODE,
        IMAGE_MODE,
        AR_MODE;

        public static final Parcelable.Creator<CAMERA_MODE_TYPE> CREATOR = new Parcelable.Creator<CAMERA_MODE_TYPE>() { // from class: X.0vzE
            @Override // android.os.Parcelable.Creator
            public final VECameraSettings.CAMERA_MODE_TYPE[] newArray(int i) {
                return new VECameraSettings.CAMERA_MODE_TYPE[i];
            }

            @Override // android.os.Parcelable.Creator
            public final VECameraSettings.CAMERA_MODE_TYPE createFromParcel(Parcel parcel) {
                return VECameraSettings.CAMERA_MODE_TYPE.values()[parcel.readInt()];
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

    public enum CAMERA_OUTPUT_MODE implements Parcelable {
        SURFACE,
        FRAME,
        SURFACE_FRAME,
        TWO_SURFACES;

        public static final Parcelable.Creator<CAMERA_OUTPUT_MODE> CREATOR = new Parcelable.Creator<CAMERA_OUTPUT_MODE>() { // from class: X.0vwY
            @Override // android.os.Parcelable.Creator
            public final VECameraSettings.CAMERA_OUTPUT_MODE[] newArray(int i) {
                return new VECameraSettings.CAMERA_OUTPUT_MODE[i];
            }

            @Override // android.os.Parcelable.Creator
            public final VECameraSettings.CAMERA_OUTPUT_MODE createFromParcel(Parcel parcel) {
                return VECameraSettings.CAMERA_OUTPUT_MODE.values()[parcel.readInt()];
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

    public enum CAMERA_TYPE implements Parcelable {
        NULL(0),
        TYPE1(1),
        TYPE2(2),
        TYPE_OGXM_V2(8);

        public static final Parcelable.Creator<CAMERA_TYPE> CREATOR = new Parcelable.Creator<CAMERA_TYPE>() { // from class: X.0vyy
            @Override // android.os.Parcelable.Creator
            public final VECameraSettings.CAMERA_TYPE[] newArray(int i) {
                return new VECameraSettings.CAMERA_TYPE[i];
            }

            @Override // android.os.Parcelable.Creator
            public final VECameraSettings.CAMERA_TYPE createFromParcel(Parcel parcel) {
                return VECameraSettings.CAMERA_TYPE.values()[parcel.readInt()];
            }
        };
        public final int value;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(ordinal());
        }

        CAMERA_TYPE(int i) {
            this.value = i;
        }
    }

    public void setPreviewSize(int i, int i2) {
        this.mPreviewSize = new VESize(i, i2);
    }

    public static CAMERA_TYPE getCameraTypeFromConfigCenter(CAMERA_TYPE camera_type, boolean z) {
        int iIntValue;
        VEConfigCenter.ValuePkt value = VEConfigCenter.getInstance().getValue("ve_camera_type");
        if (value != null && value.getValue() != null && (value.getValue() instanceof Integer)) {
            iIntValue = ((Integer) value.getValue()).intValue();
            if (iIntValue != 0 && !z) {
                camera_type = cameraTypeConverter(iIntValue);
            } else {
                VEConfigCenter.ValuePkt value2 = VEConfigCenter.getInstance().getValue("ve_is_in_camera2_blocklist");
                if (value2 != null && value2.getValue() != null && (value2.getValue() instanceof Boolean)) {
                    if (((Boolean) value2.getValue()).booleanValue()) {
                        camera_type = CAMERA_TYPE.TYPE1;
                    } else {
                        camera_type = CAMERA_TYPE.TYPE2;
                    }
                }
            }
        } else {
            iIntValue = -1;
        }
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCameraTypeFromConfigCenter, cameraType = ");
        sb.append(iIntValue);
        sb.append(", realCameraType = ");
        sb.append(camera_type);
        C1765120vvP.LJI(str, StringBuilderCache.release(sb));
        return camera_type;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iOrdinal;
        int iOrdinal2;
        int iOrdinal3;
        int iOrdinal4;
        int iOrdinal5;
        int iOrdinal6;
        int iOrdinal7;
        parcel.writeIntArray(this.CameraHWLevelTE2Android);
        parcel.writeIntArray(this.CameraHWLevelAndroid2TE);
        parcel.writeInt(this.mFps);
        parcel.writeParcelable(this.mPreviewSize, i);
        parcel.writeIntArray(this.mFpsRange);
        CAMERA_HW_LEVEL camera_hw_level = this.mHwLevel;
        int iOrdinal8 = -1;
        if (camera_hw_level == null) {
            iOrdinal = -1;
        } else {
            iOrdinal = camera_hw_level.ordinal();
        }
        parcel.writeInt(iOrdinal);
        CAMERA_TYPE camera_type = this.mCameraType;
        if (camera_type == null) {
            iOrdinal2 = -1;
        } else {
            iOrdinal2 = camera_type.ordinal();
        }
        parcel.writeInt(iOrdinal2);
        CAMERA_TYPE camera_type2 = this.mConfigCameraType;
        if (camera_type2 == null) {
            iOrdinal3 = -1;
        } else {
            iOrdinal3 = camera_type2.ordinal();
        }
        parcel.writeInt(iOrdinal3);
        parcel.writeByte(this.mIsUseNewCameraTypeStrategy ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mbDontUseVendorCamera ? (byte) 1 : (byte) 0);
        CAMERA_FACING_ID camera_facing_id = this.mCameraFacing;
        if (camera_facing_id == null) {
            iOrdinal4 = -1;
        } else {
            iOrdinal4 = camera_facing_id.ordinal();
        }
        parcel.writeInt(iOrdinal4);
        parcel.writeString(this.mStrCameraHardwareID);
        parcel.writeString(this.mSceneMode);
        parcel.writeByte(this.mCameraAntiShake ? (byte) 1 : (byte) 0);
        CAMERA_FRAMERATE_STRATEGY camera_framerate_strategy = this.mCameraFrameRateStrategy;
        if (camera_framerate_strategy == null) {
            iOrdinal5 = -1;
        } else {
            iOrdinal5 = camera_framerate_strategy.ordinal();
        }
        parcel.writeInt(iOrdinal5);
        parcel.writeByte(this.mEnableWideFOV ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mIsUseHint ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mEnableSurfaceSharing ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mIsCameraOpenCloseSync ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mIsForceCloseCamera ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mEnableVBoost ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.mVBoostTimeoutMS);
        parcel.writeInt(this.mFocusTimeoutMS);
        parcel.writeByte(this.mUseMaxWidthTakePicture ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.mMaxWidth);
        parcel.writeByte(this.mOptionFlags);
        parcel.writeParcelable(this.mCaptureSize, i);
        CAMERA_OUTPUT_MODE camera_output_mode = this.mOutputMode;
        if (camera_output_mode == null) {
            iOrdinal6 = -1;
        } else {
            iOrdinal6 = camera_output_mode.ordinal();
        }
        parcel.writeInt(iOrdinal6);
        parcel.writeByte(this.mEnableFallback ? (byte) 1 : (byte) 0);
        CAMERA_MODE_TYPE camera_mode_type = this.mCameraMode;
        if (camera_mode_type == null) {
            iOrdinal7 = -1;
        } else {
            iOrdinal7 = camera_mode_type.ordinal();
        }
        parcel.writeInt(iOrdinal7);
        parcel.writeByte(this.mUseSyncModeOnCamera2 ? (byte) 1 : (byte) 0);
        parcel.writeFloat(this.mCameraZoomLimitFactor);
        parcel.writeByte(this.mEnableZsl ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mEnableManualReleaseCaptureResult ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.mRetryCnt);
        parcel.writeInt(this.mRetryStartPreviewCnt);
        parcel.writeByte(this.mEnableRecordStream ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mEnableRecord60Fps ? (byte) 1 : (byte) 0);
        parcel.writeString(this.mRecordStreamFolderPath);
        parcel.writeInt(this.mCamera2RetryCnt);
        parcel.writeByte(this.mEnableHDR10BitRecord ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.mDynamicRangeProfile);
        parcel.writeBundle(this.mExtParameters);
        CAMERA_CAPTURE_FLASH_STRATEGY camera_capture_flash_strategy = this.mCaptureFlashStrategy;
        if (camera_capture_flash_strategy != null) {
            iOrdinal8 = camera_capture_flash_strategy.ordinal();
        }
        parcel.writeInt(iOrdinal8);
        parcel.writeByte(this.mCameraPreviewIndependent ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mEnablePreviewingFallback ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mEnableRefactorFocusAndMeter ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mEnableGyroFocusAndMeter ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mbEnableCamera2ZSL ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mPreferOpenCameraByCameraId ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mEnableForceRestartWhenCameraError ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mBindSurfaceLifecycleToCamera ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.mCameraCaptureYuvStrategy.ordinal());
        parcel.writeFloat(this.mMaxWidthTakePictureSizeAccuracy);
        parcel.writeFloat(this.mDefaultZoomRatio);
        parcel.writeBoolean(this.mDefaultZoomUsingZoomV2);
        parcel.writeInt(this.mPreviewSizeStrategy.ordinal());
        parcel.writeInt(this.mCameraAntiShakeMode);
    }
}
