package com.bytedance.cloudplay.common.model;

/* loaded from: classes35.dex */
public final class MediaTypeEnhancementConfig {
    public boolean enhanceAudio;
    public boolean enhanceScreenAudio;
    public boolean enhanceScreenVideo;
    public boolean enhanceSignaling;
    public boolean enhanceVideo;

    public MediaTypeEnhancementConfig() {
    }

    public final boolean getEnhanceAudio() {
        return this.enhanceAudio;
    }

    public final boolean getEnhanceScreenAudio() {
        return this.enhanceScreenAudio;
    }

    public final boolean getEnhanceScreenVideo() {
        return this.enhanceScreenVideo;
    }

    public final boolean getEnhanceSignaling() {
        return this.enhanceSignaling;
    }

    public final boolean getEnhanceVideo() {
        return this.enhanceVideo;
    }

    public final void setEnhanceAudio(boolean z) {
        this.enhanceAudio = z;
    }

    public final void setEnhanceScreenAudio(boolean z) {
        this.enhanceScreenAudio = z;
    }

    public final void setEnhanceScreenVideo(boolean z) {
        this.enhanceScreenVideo = z;
    }

    public final void setEnhanceSignaling(boolean z) {
        this.enhanceSignaling = z;
    }

    public final void setEnhanceVideo(boolean z) {
        this.enhanceVideo = z;
    }

    public MediaTypeEnhancementConfig(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.enhanceSignaling = z;
        this.enhanceAudio = z2;
        this.enhanceVideo = z3;
        this.enhanceScreenAudio = z4;
        this.enhanceScreenVideo = z5;
    }
}
