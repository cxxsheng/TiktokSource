package com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose;

import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes44.dex */
public final class CoverQualityParams implements Serializable {
    public String coverUri = "";
    public String frameUri = "";
    public List<Double> cropBox = CollectionsKt__CollectionsKt.emptyList();
    public Long frameImageWidth = 0L;
    public Long frameImageHeight = 0L;
    public Long videoTagId = 0L;
    public String videoTagName = "";

    public final String getCoverUri() {
        return this.coverUri;
    }

    public final List<Double> getCropBox() {
        return this.cropBox;
    }

    public final Long getFrameImageHeight() {
        return this.frameImageHeight;
    }

    public final Long getFrameImageWidth() {
        return this.frameImageWidth;
    }

    public final String getFrameUri() {
        return this.frameUri;
    }

    public final Long getVideoTagId() {
        return this.videoTagId;
    }

    public final String getVideoTagName() {
        return this.videoTagName;
    }

    public final void setCoverUri(String str) {
        this.coverUri = str;
    }

    public final void setCropBox(List<Double> list) {
        this.cropBox = list;
    }

    public final void setFrameImageHeight(Long l) {
        this.frameImageHeight = l;
    }

    public final void setFrameImageWidth(Long l) {
        this.frameImageWidth = l;
    }

    public final void setFrameUri(String str) {
        this.frameUri = str;
    }

    public final void setVideoTagId(Long l) {
        this.videoTagId = l;
    }

    public final void setVideoTagName(String str) {
        this.videoTagName = str;
    }
}
