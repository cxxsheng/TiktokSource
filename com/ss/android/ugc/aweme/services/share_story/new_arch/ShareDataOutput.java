package com.ss.android.ugc.aweme.services.share_story.new_arch;

import com.ss.ugc.aweme.sharetostory.ShareVideoToStoryModel;

/* loaded from: classes5.dex */
public final class ShareDataOutput {
    public ComposerContainer composer;
    public Integer coverHeight;
    public String coverPath;
    public String coverTos;
    public Integer coverWidth;
    public ShareVideoToStoryModel storyModel;
    public String validReusedVid;

    public final ComposerContainer getComposer() {
        return this.composer;
    }

    public final Integer getCoverHeight() {
        return this.coverHeight;
    }

    public final String getCoverPath() {
        return this.coverPath;
    }

    public final String getCoverTos() {
        return this.coverTos;
    }

    public final Integer getCoverWidth() {
        return this.coverWidth;
    }

    public final ShareVideoToStoryModel getStoryModel() {
        return this.storyModel;
    }

    public final String getValidReusedVid() {
        return this.validReusedVid;
    }

    public final void setComposer(ComposerContainer composerContainer) {
        this.composer = composerContainer;
    }

    public final void setCoverHeight(Integer num) {
        this.coverHeight = num;
    }

    public final void setCoverPath(String str) {
        this.coverPath = str;
    }

    public final void setCoverTos(String str) {
        this.coverTos = str;
    }

    public final void setCoverWidth(Integer num) {
        this.coverWidth = num;
    }

    public final void setStoryModel(ShareVideoToStoryModel shareVideoToStoryModel) {
        this.storyModel = shareVideoToStoryModel;
    }

    public final void setValidReusedVid(String str) {
        this.validReusedVid = str;
    }
}
