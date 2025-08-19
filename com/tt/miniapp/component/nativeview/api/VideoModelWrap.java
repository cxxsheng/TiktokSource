package com.tt.miniapp.component.nativeview.api;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttvideoengine.Resolution;
import java.io.Serializable;
import java.util.Objects;
import org.json.JSONArray;

/* loaded from: classes43.dex */
public class VideoModelWrap implements Serializable, Cloneable {
    public boolean autoplay;
    public Resolution currentResolution;
    public String data;
    public DefinitionEntity definition;
    public String drmTokenUrlTemplate;
    public String drmType;
    public int durationLimit;
    public boolean enableDarkWaterMark;
    public boolean enablePlayGesture;
    public boolean enablePlayInBackground;
    public boolean enableProgressGesture;
    public boolean enableSuperResolution;
    public boolean fixed;
    public boolean hasAutoPlay;
    public boolean hasControls;
    public boolean hasDefinition;
    public boolean hasDirection;
    public boolean hasDurationLimit;
    public boolean hasEnableDarkWaterMark;
    public boolean hasEnablePlayGesture;
    public boolean hasEnablePlayInBackground;
    public boolean hasEnableProgressGesture;
    public boolean hasEnableSuperResolution;
    public boolean hasFixed;
    public boolean hasHidden;
    public boolean hasInitialTime;
    public boolean hasLive;
    public boolean hasLoop;
    public boolean hasMuted;
    public boolean hasNeedEvent;
    public boolean hasObjectFit;
    public boolean hasPlayBtnPosition;
    public boolean hasPlaybackRateList;
    public boolean hasPosition;
    public boolean hasPostRollUnitId;
    public boolean hasPoster;
    public boolean hasPosterSize;
    public boolean hasPreRenderMode;
    public boolean hasPreRollUnitId;
    public boolean hasShowBottomProgress;
    public boolean hasShowCastingButton;
    public boolean hasShowFullscreenBtn;
    public boolean hasShowMuteBtn;
    public boolean hasShowPlayBtn;
    public boolean hasShowPlaybackRateBtn;
    public boolean hasShowProgress;
    public boolean hasShowScreenLockButton;
    public boolean hasSignature;
    public boolean hasSrc;
    public boolean hasVslideGesture;
    public boolean hasVslideGestureInFullscreen;
    public boolean hasWaitingServiceEventReady;
    public boolean hasXToutiaoApiVersion;
    public boolean hasXToutiaoAuthToken;
    public boolean hasXToutiaoEncryptToken;
    public boolean hasXToutiaoFetcher;
    public boolean hasXToutiaoResolution;
    public boolean hasXToutiaoToken;
    public boolean hasXToutiaoVid;
    public boolean hasXToutiaoVideoModel;
    public boolean hasZIndex;
    public boolean hidden;
    public int initialTime;
    public boolean isAdComponent;
    public boolean live;
    public boolean loop;
    public boolean muted;
    public boolean needEvent;
    public boolean needSkipPosterOnceForLoop;
    public String pageUrl;
    public JSONArray playbackRateList;
    public ComponentPositionEntity position;
    public String postRollUnitId;
    public String poster;
    public boolean preRenderMode;
    public String preRollUnitId;
    public boolean prerender;
    public int prerenderStatus;
    public String routeId;
    public String shareMode;
    public boolean showBottomProgress;
    public boolean showCastingButton;
    public boolean showMuteBtn;
    public boolean showPlaybackRateBtn;
    public boolean showProgress;
    public boolean showScreenLockButton;
    public ComponentSignatureEntity signature;
    public int size;
    public String src;
    public String tagPrefix;
    public boolean usePrerender;
    public int videoComponentId;
    public String videoControlId;
    public String videoId;
    public boolean vslideGesture;
    public boolean waitingServiceEventReady;
    public int webViewId;
    public String xToutiaoAuthToken;
    public String xToutiaoEncryptToken;
    public String xToutiaoFetcher;
    public String xToutiaoResolution;
    public String xToutiaoToken;
    public String xToutiaoVid;
    public String xToutiaoVideoModel;
    public int zIndex;
    public String posterSize = "contain";
    public boolean controls = true;
    public int xToutiaoApiVersion = 2;
    public boolean showFullscreenBtn = true;
    public boolean showPlayBtn = true;
    public String objectFit = "contain";
    public String playBtnPosition = "center";
    public boolean vslideGestureInFullscreen = true;
    public int direction = -90;

    public boolean shouldShowBottomProgress() {
        if (this.hasShowBottomProgress) {
            return this.showBottomProgress;
        }
        return true;
    }

    public boolean shouldShowCastBtn() {
        if (this.controls && this.showCastingButton) {
            return true;
        }
        return false;
    }

    public boolean shouldShowFullScreenBtn() {
        if (this.controls && this.showFullscreenBtn) {
            return true;
        }
        return false;
    }

    public boolean shouldShowMuteBtn() {
        if (this.controls && this.showMuteBtn) {
            return true;
        }
        return false;
    }

    public boolean shouldShowPlayBtn() {
        if (this.controls && this.showPlayBtn) {
            return true;
        }
        return false;
    }

    public boolean shouldShowProgress() {
        if (this.hasShowProgress) {
            return this.showProgress;
        }
        return true;
    }

    public boolean shouldShowScreenLockBtn() {
        if (this.controls && this.showScreenLockButton) {
            return true;
        }
        return false;
    }

    public boolean shouldShowSpeedControlBtn() {
        if (this.controls && this.showPlaybackRateBtn) {
            return true;
        }
        return false;
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.api.VideoModelWrap", "clo1", "java/lang/CloneNotSupportedException", ProfileManager.VERSION);
            return null;
        }
    }

    public String getRealComponentId() {
        if (TextUtils.isEmpty(this.videoId)) {
            return String.valueOf(this.videoComponentId);
        }
        return this.videoId;
    }

    public boolean shouldShowBottomPlayBtn() {
        if (shouldShowPlayBtn() && TextUtils.equals(this.playBtnPosition, "bottom")) {
            return true;
        }
        return false;
    }

    public boolean shouldShowCenterPlayBtn() {
        if (shouldShowPlayBtn() && TextUtils.equals(this.playBtnPosition, "center")) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.xToutiaoApiVersion), this.xToutiaoVid, this.xToutiaoEncryptToken, this.xToutiaoToken, this.xToutiaoAuthToken, this.xToutiaoFetcher, this.src, this.xToutiaoVideoModel, this.definition);
    }

    public boolean isBrightnessAndVolumeGestureEnabled(boolean z) {
        if (z) {
            return this.vslideGestureInFullscreen;
        }
        return this.vslideGesture;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        VideoModelWrap videoModelWrap = (VideoModelWrap) obj;
        if (this.xToutiaoApiVersion == videoModelWrap.xToutiaoApiVersion && Objects.equals(this.xToutiaoVid, videoModelWrap.xToutiaoVid) && Objects.equals(this.xToutiaoEncryptToken, videoModelWrap.xToutiaoEncryptToken) && Objects.equals(this.xToutiaoToken, videoModelWrap.xToutiaoToken) && Objects.equals(this.xToutiaoAuthToken, videoModelWrap.xToutiaoAuthToken) && Objects.equals(this.xToutiaoFetcher, videoModelWrap.xToutiaoFetcher) && Objects.equals(this.src, videoModelWrap.src) && Objects.equals(this.xToutiaoVideoModel, videoModelWrap.xToutiaoVideoModel) && Objects.equals(this.definition, videoModelWrap.definition)) {
            return true;
        }
        return false;
    }
}
