package com.ss.android.ugc.aweme.services.external.ui;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ChangeBanMusicConfig {
    public final String creationId;
    public String enterMethod;
    public Boolean goToMainAfterChange;
    public final List<String> imagePaths;
    public final String mp4Path;
    public final String originVideo;
    public String outputDir;
    public final List<SlidesConfig> slidesMaterials;
    public int videoHeight;
    public int videoWidth;
    public final String voicePath;
    public final String wavPath;

    public final String getCreationId() {
        return this.creationId;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final Boolean getGoToMainAfterChange() {
        return this.goToMainAfterChange;
    }

    public final List<String> getImagePaths() {
        return this.imagePaths;
    }

    public final String getMp4Path() {
        return this.mp4Path;
    }

    public final String getOriginVideo() {
        return this.originVideo;
    }

    public final List<SlidesConfig> getSlidesMaterials() {
        return this.slidesMaterials;
    }

    public final int getVideoHeight() {
        return this.videoHeight;
    }

    public final int getVideoWidth() {
        return this.videoWidth;
    }

    public final String getVoicePath() {
        return this.voicePath;
    }

    public final String getWavPath() {
        return this.wavPath;
    }

    public final String getOutputDir() {
        String str = this.outputDir;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("outputDir");
        return null;
    }

    public final void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    public final void setGoToMainAfterChange(Boolean bool) {
        this.goToMainAfterChange = bool;
    }

    public final void setVideoHeight(int i) {
        this.videoHeight = i;
    }

    public final void setVideoWidth(int i) {
        this.videoWidth = i;
    }

    public final void setOutputDir(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.outputDir = str;
    }

    public ChangeBanMusicConfig(String str, String str2, String str3, String str4, List<String> list, List<SlidesConfig> list2, String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        this.originVideo = str;
        this.mp4Path = str2;
        this.wavPath = str3;
        this.voicePath = str4;
        this.imagePaths = list;
        this.slidesMaterials = list2;
        this.creationId = creationId;
    }
}
