package com.ss.android.ugc.aweme.services.external.ui;

/* loaded from: classes2.dex */
public final class SlidesConfig {
    public final int clipType;
    public final String imagePath;
    public final String targetAudioPath;
    public final String targetVideoPath;
    public final String videoPath;

    public final int getClipType() {
        return this.clipType;
    }

    public final String getImagePath() {
        return this.imagePath;
    }

    public final String getTargetAudioPath() {
        return this.targetAudioPath;
    }

    public final String getTargetVideoPath() {
        return this.targetVideoPath;
    }

    public final String getVideoPath() {
        return this.videoPath;
    }

    public SlidesConfig(int i, String str, String str2, String str3, String str4) {
        this.clipType = i;
        this.imagePath = str;
        this.videoPath = str2;
        this.targetVideoPath = str3;
        this.targetAudioPath = str4;
    }
}
