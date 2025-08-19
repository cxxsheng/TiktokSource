package com.ss.android.ugc.aweme.services.external.ui;

import com.ss.android.ugc.aweme.shortvideo.model.SwitchMain;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class DuetConfig {
    public final Serializable author;
    public String chorusMethod;
    public String duetChallenge;
    public final String duetFrom;
    public Integer duetGameScore;
    public String duetGroupId;
    public String duetOrigin;
    public String duetOriginalGroupId;
    public Integer duetVideoDuration;
    public int duetVideoHeight;
    public int duetVideoWidth;
    public Boolean isDuetSing;
    public StickerDownloadConfig mStickerDownloadConfig;
    public final int materialMediaType;
    public final int minDuration;
    public final String mp4Path;
    public String originDuetResourceUri;
    public final String originVideo;
    public String outputDir;
    public SwitchMain switchMain;
    public final String wavPath;

    public final Serializable getAuthor() {
        return this.author;
    }

    public final String getChorusMethod() {
        return this.chorusMethod;
    }

    public final String getDuetChallenge() {
        return this.duetChallenge;
    }

    public final String getDuetFrom() {
        return this.duetFrom;
    }

    public final Integer getDuetGameScore() {
        return this.duetGameScore;
    }

    public final String getDuetGroupId() {
        return this.duetGroupId;
    }

    public final String getDuetOrigin() {
        return this.duetOrigin;
    }

    public final String getDuetOriginalGroupId() {
        return this.duetOriginalGroupId;
    }

    public final Integer getDuetVideoDuration() {
        return this.duetVideoDuration;
    }

    public final int getDuetVideoHeight() {
        return this.duetVideoHeight;
    }

    public final int getDuetVideoWidth() {
        return this.duetVideoWidth;
    }

    public final StickerDownloadConfig getMStickerDownloadConfig() {
        return this.mStickerDownloadConfig;
    }

    public final int getMaterialMediaType() {
        return this.materialMediaType;
    }

    public final int getMinDuration() {
        return this.minDuration;
    }

    public final String getMp4Path() {
        return this.mp4Path;
    }

    public final String getOriginDuetResourceUri() {
        return this.originDuetResourceUri;
    }

    public final String getOriginVideo() {
        return this.originVideo;
    }

    public final SwitchMain getSwitchMain() {
        return this.switchMain;
    }

    public final String getWavPath() {
        return this.wavPath;
    }

    public final Boolean isDuetSing() {
        return this.isDuetSing;
    }

    public final String getOutputDir() {
        String str = this.outputDir;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("outputDir");
        return null;
    }

    public final void setChorusMethod(String str) {
        this.chorusMethod = str;
    }

    public final void setDuetChallenge(String str) {
        this.duetChallenge = str;
    }

    public final void setDuetGameScore(Integer num) {
        this.duetGameScore = num;
    }

    public final void setDuetGroupId(String str) {
        this.duetGroupId = str;
    }

    public final void setDuetOriginalGroupId(String str) {
        this.duetOriginalGroupId = str;
    }

    public final void setDuetSing(Boolean bool) {
        this.isDuetSing = bool;
    }

    public final void setDuetVideoDuration(Integer num) {
        this.duetVideoDuration = num;
    }

    public final void setDuetVideoHeight(int i) {
        this.duetVideoHeight = i;
    }

    public final void setDuetVideoWidth(int i) {
        this.duetVideoWidth = i;
    }

    public final void setMStickerDownloadConfig(StickerDownloadConfig stickerDownloadConfig) {
        this.mStickerDownloadConfig = stickerDownloadConfig;
    }

    public final void setOriginDuetResourceUri(String str) {
        this.originDuetResourceUri = str;
    }

    public final void setSwitchMain(SwitchMain switchMain) {
        this.switchMain = switchMain;
    }

    public final void setDuetOrigin(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.duetOrigin = str;
    }

    public final void setOutputDir(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.outputDir = str;
    }

    public DuetConfig(int i, String originVideo, String mp4Path, String wavPath, Serializable author, String duetFrom, int i2) {
        Intrinsics.checkNotNullParameter(originVideo, "originVideo");
        Intrinsics.checkNotNullParameter(mp4Path, "mp4Path");
        Intrinsics.checkNotNullParameter(wavPath, "wavPath");
        Intrinsics.checkNotNullParameter(author, "author");
        Intrinsics.checkNotNullParameter(duetFrom, "duetFrom");
        this.materialMediaType = i;
        this.originVideo = originVideo;
        this.mp4Path = mp4Path;
        this.wavPath = wavPath;
        this.author = author;
        this.duetFrom = duetFrom;
        this.minDuration = i2;
        this.duetGameScore = 0;
        this.duetOrigin = "";
        this.duetVideoDuration = 0;
    }
}
