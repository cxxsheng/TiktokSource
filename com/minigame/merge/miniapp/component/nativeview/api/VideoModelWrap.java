package com.minigame.merge.miniapp.component.nativeview.api;

import X.C2230341CAz;
import android.text.TextUtils;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes43.dex */
public class VideoModelWrap implements Serializable {
    public String auth_token;
    public boolean autoplay;
    public String data;
    public String decrypt_token;
    public String drmTokenUrlTemplate;
    public String drmType;
    public boolean enablePlayGesture;
    public boolean enableProgressGesture;
    public String encrypt_token;
    public String fetcher;
    public String filePath;
    public boolean hasEnablePlayGesture;
    public boolean hasEnableProgressGesture;
    public boolean hasPosition;
    public boolean hasPoster;
    public boolean hasVslideGesture;
    public boolean hasVslideGestureInFullscreen;
    public boolean hide;
    public boolean live;
    public boolean loop;
    public boolean mNeedUpdatePoster;
    public boolean muted;
    public boolean needEvent;
    public boolean needSkipPosterOnceForLoop;
    public C2230341CAz position;
    public String postRollAdUnitId;
    public String poster;
    public String preRollAdUnitId;
    public String resolution;
    public boolean showMuteBtn;
    public boolean showPlaybackRateBtn;
    public int videoPlayerId;
    public String video_id;
    public String video_model;
    public boolean vslideGesture;
    public int webViewId;
    public boolean controls = true;
    public int api_version = 2;
    public boolean showFullscreenBtn = true;
    public boolean showPlayBtn = true;
    public String objectFit = "contain";
    public String playBtnPosition = "center";
    public boolean vslideGestureInFullscreen = true;
    public int direction = -90;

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

    public boolean shouldShowSpeedControlBtn() {
        if (this.controls && this.showPlaybackRateBtn) {
            return true;
        }
        return false;
    }

    public boolean shouldShowBottomPlayBtn() {
        if (this.controls && this.showPlayBtn && TextUtils.equals(this.playBtnPosition, "bottom")) {
            return true;
        }
        return false;
    }

    public boolean shouldShowCenterPlayBtn() {
        if (this.controls && this.showPlayBtn && TextUtils.equals(this.playBtnPosition, "center")) {
            return true;
        }
        return false;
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
        if (this.api_version == videoModelWrap.api_version && Objects.equals(this.video_id, videoModelWrap.video_id) && Objects.equals(this.encrypt_token, videoModelWrap.encrypt_token) && Objects.equals(this.decrypt_token, videoModelWrap.decrypt_token) && Objects.equals(this.auth_token, videoModelWrap.auth_token) && Objects.equals(this.fetcher, videoModelWrap.fetcher) && Objects.equals(this.filePath, videoModelWrap.filePath) && Objects.equals(this.video_model, videoModelWrap.video_model)) {
            return true;
        }
        return false;
    }
}
