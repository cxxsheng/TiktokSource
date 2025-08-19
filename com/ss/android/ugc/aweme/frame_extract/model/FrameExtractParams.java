package com.ss.android.ugc.aweme.frame_extract.model;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class FrameExtractParams {
    public String contentSource;
    public String contentType;
    public String creationId;
    public final boolean customStrategy;
    public final int endTime;
    public final ArrayList<MediaInfo> mediaInfoList;
    public final String mediaResource;
    public final ArrayList<String> recordFrames;
    public final boolean reuseRecordFrame;
    public final String scene;
    public final boolean shouldUpload;
    public final int startTime;

    public final FrameExtractParams copy(String str, String contentSource, String contentType, String mediaResource, int i, int i2, ArrayList<MediaInfo> mediaInfoList, boolean z, boolean z2, ArrayList<String> recordFrames, boolean z3, String scene) {
        Intrinsics.checkNotNullParameter(contentSource, "contentSource");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(mediaResource, "mediaResource");
        Intrinsics.checkNotNullParameter(mediaInfoList, "mediaInfoList");
        Intrinsics.checkNotNullParameter(recordFrames, "recordFrames");
        Intrinsics.checkNotNullParameter(scene, "scene");
        return new FrameExtractParams(str, contentSource, contentType, mediaResource, i, i2, mediaInfoList, z, z2, recordFrames, z3, scene);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FrameExtractParams)) {
            return false;
        }
        FrameExtractParams frameExtractParams = (FrameExtractParams) obj;
        return Intrinsics.areEqual(this.creationId, frameExtractParams.creationId) && Intrinsics.areEqual(this.contentSource, frameExtractParams.contentSource) && Intrinsics.areEqual(this.contentType, frameExtractParams.contentType) && Intrinsics.areEqual(this.mediaResource, frameExtractParams.mediaResource) && this.startTime == frameExtractParams.startTime && this.endTime == frameExtractParams.endTime && Intrinsics.areEqual(this.mediaInfoList, frameExtractParams.mediaInfoList) && this.shouldUpload == frameExtractParams.shouldUpload && this.customStrategy == frameExtractParams.customStrategy && Intrinsics.areEqual(this.recordFrames, frameExtractParams.recordFrames) && this.reuseRecordFrame == frameExtractParams.reuseRecordFrame && Intrinsics.areEqual(this.scene, frameExtractParams.scene);
    }

    public int hashCode() {
        String str = this.creationId;
        return ((((((((((((((((((((((str == null ? 0 : str.hashCode()) * 31) + this.contentSource.hashCode()) * 31) + this.contentType.hashCode()) * 31) + this.mediaResource.hashCode()) * 31) + this.startTime) * 31) + this.endTime) * 31) + this.mediaInfoList.hashCode()) * 31) + (this.shouldUpload ? 1231 : 1237)) * 31) + (this.customStrategy ? 1231 : 1237)) * 31) + this.recordFrames.hashCode()) * 31) + (this.reuseRecordFrame ? 1231 : 1237)) * 31) + this.scene.hashCode();
    }

    public String toString() {
        return "FrameExtractParams(creationId=" + this.creationId + ", contentSource=" + this.contentSource + ", contentType=" + this.contentType + ", mediaResource=" + this.mediaResource + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ", mediaInfoList=" + this.mediaInfoList + ", shouldUpload=" + this.shouldUpload + ", customStrategy=" + this.customStrategy + ", recordFrames=" + this.recordFrames + ", reuseRecordFrame=" + this.reuseRecordFrame + ", scene=" + this.scene + ')';
    }

    public final String getContentSource() {
        return this.contentSource;
    }

    public final String getContentType() {
        return this.contentType;
    }

    public final String getCreationId() {
        return this.creationId;
    }

    public final boolean getCustomStrategy() {
        return this.customStrategy;
    }

    public final int getEndTime() {
        return this.endTime;
    }

    public final ArrayList<MediaInfo> getMediaInfoList() {
        return this.mediaInfoList;
    }

    public final String getMediaResource() {
        return this.mediaResource;
    }

    public final ArrayList<String> getRecordFrames() {
        return this.recordFrames;
    }

    public final boolean getReuseRecordFrame() {
        return this.reuseRecordFrame;
    }

    public final String getScene() {
        return this.scene;
    }

    public final boolean getShouldUpload() {
        return this.shouldUpload;
    }

    public final int getStartTime() {
        return this.startTime;
    }

    public FrameExtractParams() {
        this(null, "", "", "", 0, 0, new ArrayList(), false, false, new ArrayList(), false, "");
    }

    public final void setCreationId(String str) {
        this.creationId = str;
    }

    public final void setContentSource(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.contentSource = str;
    }

    public final void setContentType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.contentType = str;
    }

    public FrameExtractParams(String str, String contentSource, String contentType, String mediaResource, int i, int i2, ArrayList<MediaInfo> mediaInfoList, boolean z, boolean z2, ArrayList<String> recordFrames, boolean z3, String scene) {
        Intrinsics.checkNotNullParameter(contentSource, "contentSource");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(mediaResource, "mediaResource");
        Intrinsics.checkNotNullParameter(mediaInfoList, "mediaInfoList");
        Intrinsics.checkNotNullParameter(recordFrames, "recordFrames");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.creationId = str;
        this.contentSource = contentSource;
        this.contentType = contentType;
        this.mediaResource = mediaResource;
        this.startTime = i;
        this.endTime = i2;
        this.mediaInfoList = mediaInfoList;
        this.shouldUpload = z;
        this.customStrategy = z2;
        this.recordFrames = recordFrames;
        this.reuseRecordFrame = z3;
        this.scene = scene;
    }
}
