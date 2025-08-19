package com.ss.android.ugc.aweme.shortvideo.model;

import java.io.Serializable;

/* loaded from: classes11.dex */
public final class CreationParamsConfig implements Serializable {
    public boolean forceNotDisplayHashSticker;
    public boolean newMention;
    public String photoExtractOriginFramePath;
    public String photoExtractOriginSubFramePath;
    public boolean shouldDisplayHashSticker;

    public final boolean getForceNotDisplayHashSticker() {
        return this.forceNotDisplayHashSticker;
    }

    public final boolean getNewMention() {
        return this.newMention;
    }

    public final String getPhotoExtractOriginFramePath() {
        return this.photoExtractOriginFramePath;
    }

    public final String getPhotoExtractOriginSubFramePath() {
        return this.photoExtractOriginSubFramePath;
    }

    public final boolean getShouldDisplayHashSticker() {
        return this.shouldDisplayHashSticker;
    }

    public final void setForceNotDisplayHashSticker(boolean z) {
        this.forceNotDisplayHashSticker = z;
    }

    public final void setNewMention(boolean z) {
        this.newMention = z;
    }

    public final void setPhotoExtractOriginFramePath(String str) {
        this.photoExtractOriginFramePath = str;
    }

    public final void setPhotoExtractOriginSubFramePath(String str) {
        this.photoExtractOriginSubFramePath = str;
    }

    public final void setShouldDisplayHashSticker(boolean z) {
        this.shouldDisplayHashSticker = z;
    }
}
