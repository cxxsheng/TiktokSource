package com.ss.android.ugc.aweme.comment.model;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ImageModel extends UrlModel {
    public ImageEditParams editParams;
    public String fileLocalUriPath;
    public boolean hasBrush;
    public boolean hasCrop;
    public boolean hasEnterEditPage;
    public boolean hasErased;
    public int imageProgress;
    public boolean isEdited;
    public Long liveDuration;
    public String liveOriginContentUrl;
    public Integer liveProgress;
    public UrlModel liveVideo;
    public boolean originIsLive;
    public Long originLiveDuration;
    public Integer originLiveProgress;
    public UrlModel originLiveVideo;
    public String shootPicCmt;
    public String format = "";
    public ImageSource sources = ImageSource.DEFAULT;

    public final ImageEditParams getEditParams() {
        return this.editParams;
    }

    public final String getFileLocalUriPath() {
        return this.fileLocalUriPath;
    }

    public final String getFormat() {
        return this.format;
    }

    public final boolean getHasBrush() {
        return this.hasBrush;
    }

    public final boolean getHasCrop() {
        return this.hasCrop;
    }

    public final boolean getHasEnterEditPage() {
        return this.hasEnterEditPage;
    }

    public final boolean getHasErased() {
        return this.hasErased;
    }

    public final int getImageProgress() {
        return this.imageProgress;
    }

    public final Long getLiveDuration() {
        return this.liveDuration;
    }

    public final String getLiveOriginContentUrl() {
        return this.liveOriginContentUrl;
    }

    public final Integer getLiveProgress() {
        return this.liveProgress;
    }

    public final UrlModel getLiveVideo() {
        return this.liveVideo;
    }

    public final boolean getOriginIsLive() {
        return this.originIsLive;
    }

    public final Long getOriginLiveDuration() {
        return this.originLiveDuration;
    }

    public final Integer getOriginLiveProgress() {
        return this.originLiveProgress;
    }

    public final UrlModel getOriginLiveVideo() {
        return this.originLiveVideo;
    }

    public final String getShootPicCmt() {
        return this.shootPicCmt;
    }

    public final ImageSource getSources() {
        return this.sources;
    }

    public final boolean isEdited() {
        return this.isEdited;
    }

    public final void copyLiveData() {
        UrlModel urlModel;
        if (this.originLiveVideo == null && (urlModel = this.liveVideo) != null) {
            this.originIsLive = true;
            this.originLiveVideo = urlModel;
        }
        if (this.originLiveVideo == null) {
            Integer num = this.liveProgress;
            if (num != null) {
                this.originLiveProgress = num;
            }
            Long l = this.liveDuration;
            if (l != null) {
                this.originLiveDuration = l;
            }
        }
    }

    public final void setEditParams(ImageEditParams imageEditParams) {
        this.editParams = imageEditParams;
    }

    public final void setEdited(boolean z) {
        this.isEdited = z;
    }

    public final void setFileLocalUriPath(String str) {
        this.fileLocalUriPath = str;
    }

    public final void setFormat(String str) {
        this.format = str;
    }

    public final void setHasBrush(boolean z) {
        this.hasBrush = z;
    }

    public final void setHasCrop(boolean z) {
        this.hasCrop = z;
    }

    public final void setHasEnterEditPage(boolean z) {
        this.hasEnterEditPage = z;
    }

    public final void setHasErased(boolean z) {
        this.hasErased = z;
    }

    public final void setImageProgress(int i) {
        this.imageProgress = i;
    }

    public final void setLiveDuration(Long l) {
        this.liveDuration = l;
    }

    public final void setLiveOriginContentUrl(String str) {
        this.liveOriginContentUrl = str;
    }

    public final void setLiveProgress(Integer num) {
        this.liveProgress = num;
    }

    public final void setLiveVideo(UrlModel urlModel) {
        this.liveVideo = urlModel;
    }

    public final void setOriginIsLive(boolean z) {
        this.originIsLive = z;
    }

    public final void setOriginLiveDuration(Long l) {
        this.originLiveDuration = l;
    }

    public final void setOriginLiveProgress(Integer num) {
        this.originLiveProgress = num;
    }

    public final void setOriginLiveVideo(UrlModel urlModel) {
        this.originLiveVideo = urlModel;
    }

    public final void setShootPicCmt(String str) {
        this.shootPicCmt = str;
    }

    public final void setSources(ImageSource imageSource) {
        Intrinsics.checkNotNullParameter(imageSource, "<set-?>");
        this.sources = imageSource;
    }
}
