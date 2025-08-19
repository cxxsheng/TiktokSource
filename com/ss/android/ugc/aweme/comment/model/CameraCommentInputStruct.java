package com.ss.android.ugc.aweme.comment.model;

import android.content.Intent;
import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.composer.publish.ISilentPublishJob;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CameraCommentInputStruct {
    public Uri cameraCommentCoverImageUri;
    public Intent cameraCommentData;
    public ISilentPublishJob cameraCommentPublishJob;
    public CommentVideoModel commentVideoModel;
    public CameraCommentContentType contentType;

    public CameraCommentInputStruct() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CameraCommentInputStruct)) {
            return false;
        }
        CameraCommentInputStruct cameraCommentInputStruct = (CameraCommentInputStruct) obj;
        return Intrinsics.areEqual(this.cameraCommentData, cameraCommentInputStruct.cameraCommentData) && Intrinsics.areEqual(this.cameraCommentPublishJob, cameraCommentInputStruct.cameraCommentPublishJob) && Intrinsics.areEqual(this.cameraCommentCoverImageUri, cameraCommentInputStruct.cameraCommentCoverImageUri) && this.contentType == cameraCommentInputStruct.contentType && Intrinsics.areEqual(this.commentVideoModel, cameraCommentInputStruct.commentVideoModel);
    }

    public final int hashCode() {
        Intent intent = this.cameraCommentData;
        int iHashCode = (intent == null ? 0 : intent.hashCode()) * 31;
        ISilentPublishJob iSilentPublishJob = this.cameraCommentPublishJob;
        int iHashCode2 = (iHashCode + (iSilentPublishJob == null ? 0 : iSilentPublishJob.hashCode())) * 31;
        Uri uri = this.cameraCommentCoverImageUri;
        int iHashCode3 = (iHashCode2 + (uri == null ? 0 : uri.hashCode())) * 31;
        CameraCommentContentType cameraCommentContentType = this.contentType;
        int iHashCode4 = (iHashCode3 + (cameraCommentContentType == null ? 0 : cameraCommentContentType.hashCode())) * 31;
        CommentVideoModel commentVideoModel = this.commentVideoModel;
        return iHashCode4 + (commentVideoModel != null ? commentVideoModel.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CameraCommentInputStruct(cameraCommentData=");
        sb.append(this.cameraCommentData);
        sb.append(", cameraCommentPublishJob=");
        sb.append(this.cameraCommentPublishJob);
        sb.append(", cameraCommentCoverImageUri=");
        sb.append(this.cameraCommentCoverImageUri);
        sb.append(", contentType=");
        sb.append(this.contentType);
        sb.append(", commentVideoModel=");
        sb.append(this.commentVideoModel);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Uri LIZ() {
        return this.cameraCommentCoverImageUri;
    }

    public final Intent LIZIZ() {
        return this.cameraCommentData;
    }

    public final CommentVideoModel LIZJ() {
        return this.commentVideoModel;
    }

    public final CameraCommentContentType LIZLLL() {
        return this.contentType;
    }

    public final void LJ(Uri uri) {
        this.cameraCommentCoverImageUri = uri;
    }

    public final void LJFF(Intent intent) {
        this.cameraCommentData = intent;
    }

    public final void LJI(CommentVideoModel commentVideoModel) {
        this.commentVideoModel = commentVideoModel;
    }

    public final void LJII(CameraCommentContentType cameraCommentContentType) {
        this.contentType = cameraCommentContentType;
    }

    public CameraCommentInputStruct(int i) {
        this.cameraCommentData = null;
        this.cameraCommentPublishJob = null;
        this.cameraCommentCoverImageUri = null;
        this.contentType = null;
        this.commentVideoModel = null;
    }
}
