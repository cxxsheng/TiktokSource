package com.ss.android.videoshop.settings;

import X.C2349651GrY;
import android.animation.TimeInterpolator;
import androidx.core.view.ViewCompat;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.ttvideoengine.Resolution;

/* loaded from: classes48.dex */
public class PlaySettings {
    public static final C2349651GrY DEFAULT_FULLSCREEN_CONFIG = new C2349651GrY();
    public int audioFocusDurationHint;
    public int audioFocusFlags;
    public int backgroundColor;
    public C2349651GrY fullscreenConfig;
    public boolean isPlayNeedSurfaceValid;
    public boolean keepPosition;
    public boolean loop;
    public boolean mute;
    public boolean noAudioFocusWhenMute;
    public boolean portraitAnimationEnable;
    public TimeInterpolator portraitAnimationInterpolator;
    public int portraitAnimationInterval;
    public int progressUpdateFilterInterval;
    public int progressUpdateInterval;
    public int renderMode;
    public Resolution resolution;
    public boolean reuseTexture;
    public boolean surfaceDelay;
    public int textureLayout;

    public int getAudioFocusDurationHint() {
        return this.audioFocusDurationHint;
    }

    public int getAudioFocusFlags() {
        return this.audioFocusFlags;
    }

    public int getBackgroundColor() {
        return this.backgroundColor;
    }

    public C2349651GrY getFullscreenConfig() {
        return this.fullscreenConfig;
    }

    public TimeInterpolator getPortraitAnimationInterpolator() {
        return this.portraitAnimationInterpolator;
    }

    public int getPortraitAnimationInterval() {
        return this.portraitAnimationInterval;
    }

    public int getProgressUpdateFilterInterval() {
        return this.progressUpdateFilterInterval;
    }

    public int getProgressUpdateInterval() {
        return this.progressUpdateInterval;
    }

    public int getRenderMode() {
        return this.renderMode;
    }

    public Resolution getResolution() {
        return this.resolution;
    }

    public int getTextureLayout() {
        return this.textureLayout;
    }

    public boolean isKeepPosition() {
        return this.keepPosition;
    }

    public boolean isLoop() {
        return this.loop;
    }

    public boolean isMute() {
        return this.mute;
    }

    public boolean isNoAudioFocusWhenMute() {
        return this.noAudioFocusWhenMute;
    }

    public boolean isPlayNeedSurfaceValid() {
        return this.isPlayNeedSurfaceValid;
    }

    public boolean isPortraitAnimationEnable() {
        return this.portraitAnimationEnable;
    }

    public boolean isReuseTexture() {
        return this.reuseTexture;
    }

    public boolean isSurfaceDelay() {
        return this.surfaceDelay;
    }

    public static class Builder {
        public C2349651GrY fullscreenConfig;
        public boolean isPlayNeedSurfaceValid;
        public boolean loop;
        public boolean mute;
        public boolean noAudioFocusWhenMute;
        public boolean portraitAnimationEnable;
        public TimeInterpolator portraitAnimationInterpolator;
        public int progressUpdateFilterInterval;
        public Resolution resolution;
        public boolean surfaceDelay;
        public int textureLayout;
        public boolean reuseTexture = true;
        public int renderMode = 1;
        public int portraitAnimationInterval = CameraPositionSearchWaitTime.DEFAULT;
        public boolean keepPosition = true;
        public int progressUpdateInterval = LivePhotoEditExperiments.DEFAULT;
        public int audioFocusDurationHint = 1;
        public int audioFocusFlags = 1;
        public int backgroundColor = ViewCompat.MEASURED_STATE_MASK;

        public PlaySettings build() {
            return new PlaySettings(this);
        }

        public Builder audioFocusDurationHint(int i) {
            this.audioFocusDurationHint = i;
            return this;
        }

        public Builder fullscreenConfig(C2349651GrY c2349651GrY) {
            this.fullscreenConfig = c2349651GrY;
            return this;
        }

        public Builder isSurfaceValid(boolean z) {
            this.isPlayNeedSurfaceValid = z;
            return this;
        }

        public Builder keepPosition(boolean z) {
            this.keepPosition = z;
            return this;
        }

        public Builder loop(boolean z) {
            this.loop = z;
            return this;
        }

        public Builder mute(boolean z) {
            this.mute = z;
            return this;
        }

        public Builder noAudioFocusWhenMute(boolean z) {
            this.noAudioFocusWhenMute = z;
            return this;
        }

        public Builder portraitAnimationEnable(boolean z) {
            this.portraitAnimationEnable = z;
            return this;
        }

        public Builder portraitAnimationInterpolator(TimeInterpolator timeInterpolator) {
            this.portraitAnimationInterpolator = timeInterpolator;
            return this;
        }

        public Builder portraitAnimationInterval(int i) {
            this.portraitAnimationInterval = i;
            return this;
        }

        public Builder progressUpdateInterval(int i) {
            this.progressUpdateInterval = i;
            return this;
        }

        public Builder renderMode(int i) {
            this.renderMode = i;
            return this;
        }

        public Builder reuseTexture(boolean z) {
            this.reuseTexture = z;
            return this;
        }

        public Builder setAudioFocusFlags(int i) {
            this.audioFocusFlags = i;
            return this;
        }

        public Builder setBackgroundColor(int i) {
            this.backgroundColor = i;
            return this;
        }

        public Builder surfaceDelay(boolean z) {
            this.surfaceDelay = z;
            return this;
        }

        public Builder textureLayout(int i) {
            this.textureLayout = i;
            return this;
        }

        public Builder progressUpdateFilterInterval(int i) {
            if (i > 0 && i % 10 == 0) {
                this.progressUpdateFilterInterval = i;
            }
            return this;
        }
    }

    public PlaySettings() {
        this.portraitAnimationInterval = CameraPositionSearchWaitTime.DEFAULT;
        this.audioFocusFlags = 1;
        this.audioFocusDurationHint = 1;
    }

    public static PlaySettings getDefaultSettings() {
        PlaySettings playSettings = new PlaySettings();
        playSettings.reuseTexture = true;
        playSettings.textureLayout = 0;
        playSettings.renderMode = 1;
        playSettings.portraitAnimationEnable = false;
        playSettings.portraitAnimationInterval = CameraPositionSearchWaitTime.DEFAULT;
        playSettings.portraitAnimationInterpolator = null;
        playSettings.audioFocusFlags = 1;
        playSettings.keepPosition = true;
        playSettings.progressUpdateInterval = LivePhotoEditExperiments.DEFAULT;
        playSettings.mute = false;
        playSettings.loop = false;
        playSettings.fullscreenConfig = DEFAULT_FULLSCREEN_CONFIG;
        playSettings.isPlayNeedSurfaceValid = true;
        playSettings.noAudioFocusWhenMute = false;
        playSettings.audioFocusDurationHint = 1;
        playSettings.surfaceDelay = false;
        playSettings.backgroundColor = ViewCompat.MEASURED_STATE_MASK;
        return playSettings;
    }

    public void setAudioFocusDurationHint(int i) {
        this.audioFocusDurationHint = i;
    }

    public void setAudioFocusFlags(int i) {
        this.audioFocusFlags = i;
    }

    public void setBackgroundColor(int i) {
        this.backgroundColor = i;
    }

    public void setFullscreenConfig(C2349651GrY c2349651GrY) {
        this.fullscreenConfig = c2349651GrY;
    }

    public void setKeepPosition(boolean z) {
        this.keepPosition = z;
    }

    public void setLoop(boolean z) {
        this.loop = z;
    }

    public void setMute(boolean z) {
        this.mute = z;
    }

    public void setNoAudioFocusWhenMute(boolean z) {
        this.noAudioFocusWhenMute = z;
    }

    public void setRenderMode(int i) {
        this.renderMode = i;
    }

    public void setResolution(Resolution resolution) {
        this.resolution = resolution;
    }

    public void setSurfaceDelay(boolean z) {
        this.surfaceDelay = z;
    }

    public void setTextureLayout(int i) {
        this.textureLayout = i;
    }

    public PlaySettings(Builder builder) {
        this.portraitAnimationInterval = CameraPositionSearchWaitTime.DEFAULT;
        this.audioFocusFlags = 1;
        this.audioFocusDurationHint = 1;
        this.reuseTexture = builder.reuseTexture;
        this.textureLayout = builder.textureLayout;
        this.renderMode = builder.renderMode;
        this.portraitAnimationEnable = builder.portraitAnimationEnable;
        this.portraitAnimationInterval = builder.portraitAnimationInterval;
        this.portraitAnimationInterpolator = builder.portraitAnimationInterpolator;
        this.keepPosition = builder.keepPosition;
        this.progressUpdateInterval = builder.progressUpdateInterval;
        this.progressUpdateFilterInterval = builder.progressUpdateFilterInterval;
        this.loop = builder.loop;
        this.mute = builder.mute;
        this.audioFocusFlags = builder.audioFocusFlags;
        this.audioFocusDurationHint = builder.audioFocusDurationHint;
        this.resolution = builder.resolution;
        this.fullscreenConfig = builder.fullscreenConfig;
        this.isPlayNeedSurfaceValid = builder.isPlayNeedSurfaceValid;
        this.noAudioFocusWhenMute = builder.noAudioFocusWhenMute;
        this.surfaceDelay = builder.surfaceDelay;
        this.backgroundColor = builder.backgroundColor;
    }
}
