package com.ss.android.ugc.aweme.services.composer.editor;

import com.ss.android.ugc.aweme.services.composer.common.Slab;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public class LivePhotoComposer implements Slab, Serializable {
    public static final Companion Companion = new Companion();
    public Long coverPresentTimestampUS;
    public String effectId;
    public String effectPath;
    public int mode;
    public String originPath;
    public int photoHeight;
    public int photoRotation;
    public int photoWidth;
    public int version;
    public long videoDuration;
    public int videoHeight;
    public int videoRotation;
    public int videoWidth;
    public String videoPath = "";
    public String photoPath = "";

    public static final class Companion {
    }

    public final Long getCoverPresentTimestampUS() {
        return this.coverPresentTimestampUS;
    }

    public final String getEffectId() {
        return this.effectId;
    }

    public final String getEffectPath() {
        return this.effectPath;
    }

    public final int getMode() {
        return this.mode;
    }

    public final String getOriginPath() {
        return this.originPath;
    }

    public final int getPhotoHeight() {
        return this.photoHeight;
    }

    public final String getPhotoPath() {
        return this.photoPath;
    }

    public final int getPhotoRotation() {
        return this.photoRotation;
    }

    public final int getPhotoWidth() {
        return this.photoWidth;
    }

    public final int getVersion() {
        return this.version;
    }

    public final long getVideoDuration() {
        return this.videoDuration;
    }

    public final int getVideoHeight() {
        return this.videoHeight;
    }

    public final String getVideoPath() {
        return this.videoPath;
    }

    public final int getVideoRotation() {
        return this.videoRotation;
    }

    public final int getVideoWidth() {
        return this.videoWidth;
    }

    public final void setCoverPresentTimestampUS(Long l) {
        this.coverPresentTimestampUS = l;
    }

    public final void setEffectId(String str) {
        this.effectId = str;
    }

    public final void setEffectPath(String str) {
        this.effectPath = str;
    }

    public final void setMode(int i) {
        this.mode = i;
    }

    public final void setOriginPath(String str) {
        this.originPath = str;
    }

    public final void setPhotoHeight(int i) {
        this.photoHeight = i;
    }

    public final void setPhotoRotation(int i) {
        this.photoRotation = i;
    }

    public final void setPhotoWidth(int i) {
        this.photoWidth = i;
    }

    public final void setVersion(int i) {
        this.version = i;
    }

    public final void setVideoDuration(long j) {
        this.videoDuration = j;
    }

    public final void setVideoHeight(int i) {
        this.videoHeight = i;
    }

    public final void setVideoRotation(int i) {
        this.videoRotation = i;
    }

    public final void setVideoWidth(int i) {
        this.videoWidth = i;
    }

    public final void setPhotoPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.photoPath = str;
    }

    public final void setVideoPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.videoPath = str;
    }
}
