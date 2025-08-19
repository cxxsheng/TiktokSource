package com.bytedance.ies.ugc.aweme.interest.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AlbumUploadAuthResponse extends BaseResponse implements Serializable {

    @SerializedName("can_upload")
    public final Boolean canUpload;

    @SerializedName("image_auth_data")
    public final ImageXAuthData imageAuthData;

    public final AlbumUploadAuthResponse copy(Boolean bool, ImageXAuthData imageXAuthData) {
        return new AlbumUploadAuthResponse(bool, imageXAuthData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AlbumUploadAuthResponse)) {
            return false;
        }
        AlbumUploadAuthResponse albumUploadAuthResponse = (AlbumUploadAuthResponse) obj;
        return Intrinsics.areEqual(this.canUpload, albumUploadAuthResponse.canUpload) && Intrinsics.areEqual(this.imageAuthData, albumUploadAuthResponse.imageAuthData);
    }

    public int hashCode() {
        Boolean bool = this.canUpload;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        ImageXAuthData imageXAuthData = this.imageAuthData;
        return iHashCode + (imageXAuthData != null ? imageXAuthData.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AlbumUploadAuthResponse(canUpload=");
        sb.append(this.canUpload);
        sb.append(", imageAuthData=");
        sb.append(this.imageAuthData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean getCanUpload() {
        return this.canUpload;
    }

    public final ImageXAuthData getImageAuthData() {
        return this.imageAuthData;
    }

    public AlbumUploadAuthResponse() {
        this(null, null);
    }

    public AlbumUploadAuthResponse(Boolean bool, ImageXAuthData imageXAuthData) {
        this.canUpload = bool;
        this.imageAuthData = imageXAuthData;
    }
}
