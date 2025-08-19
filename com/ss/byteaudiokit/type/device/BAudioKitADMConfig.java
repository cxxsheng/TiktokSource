package com.ss.byteaudiokit.type.device;

import android.content.Context;

/* loaded from: classes49.dex */
public class BAudioKitADMConfig {
    public BAudioKitCaptureConfig captureConfig;
    public Context context;
    public BAudioKitPlaybackConfig playbackConfig;
    public BAudioKitScreenConfig screenConfig;
    public BAudioKitAudioDeviceType deviceType = BAudioKitAudioDeviceType.PLAYBACK_AND_CAPTURE;
    public BAudioKitDeviceSharingMode sharingMode = BAudioKitDeviceSharingMode.SHARED;
    public BAudioKitAudioScenarioType scenario = BAudioKitAudioScenarioType.MEDIA;
    public BAudioKitAudioRouteType route = BAudioKitAudioRouteType.DEFAULT;

    public static class BAudioKitPlaybackConfig {
        public boolean mute;
        public BAudioKitAudioDeviceRenderType renderType = BAudioKitAudioDeviceRenderType.BUILD_IN;
        public int volume = 100;
    }

    public BAudioKitScreenConfig getScreenConfig() {
        return this.screenConfig;
    }

    public int getBAudioKitAudioDeviceType() {
        return this.deviceType.value();
    }

    public int getBAudioKitAudioRouteType() {
        return this.route.value();
    }

    public int getBAudioKitAudioScenarioType() {
        return this.scenario.value();
    }

    public int getBAudioKitDeviceSharingMode() {
        return this.sharingMode.value();
    }

    public boolean getCaptureMuteOpt() {
        return this.captureConfig.mute;
    }

    public int getCaptureVolume() {
        return this.captureConfig.volume;
    }

    public boolean getPlaybackMuteOpt() {
        return this.playbackConfig.mute;
    }

    public int getPlaybackVolume() {
        return this.playbackConfig.volume;
    }

    public int getCaptureSourceType() {
        return this.captureConfig.sourceType.value();
    }

    public int getPlaybackRenderType() {
        return this.playbackConfig.renderType.value();
    }

    public static class BAudioKitCaptureConfig {
        public boolean mute;
        public BAudioKitAudioDeviceSourceType sourceType = BAudioKitAudioDeviceSourceType.BUILD_IN;
        public int volume = 100;

        public static class Builder {
            public boolean mute;
            public BAudioKitAudioDeviceSourceType sourceType;
            public int volume;

            public BAudioKitCaptureConfig builder() {
                BAudioKitCaptureConfig bAudioKitCaptureConfig = new BAudioKitCaptureConfig();
                bAudioKitCaptureConfig.sourceType = this.sourceType;
                bAudioKitCaptureConfig.mute = this.mute;
                bAudioKitCaptureConfig.volume = this.volume;
                return bAudioKitCaptureConfig;
            }

            public Builder mute(boolean z) {
                this.mute = z;
                return this;
            }

            public Builder sourceType(BAudioKitAudioDeviceSourceType bAudioKitAudioDeviceSourceType) {
                this.sourceType = bAudioKitAudioDeviceSourceType;
                return this;
            }

            public Builder volume(int i) {
                this.volume = i;
                return this;
            }
        }
    }

    public void setCaptureConfig(BAudioKitCaptureConfig bAudioKitCaptureConfig) {
        this.captureConfig = bAudioKitCaptureConfig;
    }

    public void setPlaybackConfig(BAudioKitPlaybackConfig bAudioKitPlaybackConfig) {
        this.playbackConfig = bAudioKitPlaybackConfig;
    }

    public void setScreenConfig(BAudioKitScreenConfig bAudioKitScreenConfig) {
        this.screenConfig = bAudioKitScreenConfig;
    }
}
