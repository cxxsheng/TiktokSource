package com.ss.android.ugc.aweme.poi.model.feed;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class PoiAvatarFrameStruct implements Serializable {

    @SerializedName("activity_id")
    public final String activityId;

    @SerializedName("avatar_frame_id")
    public final String avatarFrameId;

    @SerializedName("avatar_frame_thumb")
    public final UrlModel avatarFrameThumb;

    public final PoiAvatarFrameStruct copy(UrlModel urlModel, String str, String str2) {
        return new PoiAvatarFrameStruct(urlModel, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiAvatarFrameStruct)) {
            return false;
        }
        PoiAvatarFrameStruct poiAvatarFrameStruct = (PoiAvatarFrameStruct) obj;
        return Intrinsics.areEqual(this.avatarFrameThumb, poiAvatarFrameStruct.avatarFrameThumb) && Intrinsics.areEqual(this.avatarFrameId, poiAvatarFrameStruct.avatarFrameId) && Intrinsics.areEqual(this.activityId, poiAvatarFrameStruct.activityId);
    }

    public int hashCode() {
        UrlModel urlModel = this.avatarFrameThumb;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        String str = this.avatarFrameId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.activityId;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiAvatarFrameStruct(avatarFrameThumb=");
        sb.append(this.avatarFrameThumb);
        sb.append(", avatarFrameId=");
        sb.append(this.avatarFrameId);
        sb.append(", activityId=");
        sb.append(this.activityId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getActivityId() {
        return this.activityId;
    }

    public final String getAvatarFrameId() {
        return this.avatarFrameId;
    }

    public final UrlModel getAvatarFrameThumb() {
        return this.avatarFrameThumb;
    }

    public PoiAvatarFrameStruct() {
        this(null, null, null);
    }

    public PoiAvatarFrameStruct(UrlModel urlModel, String str, String str2) {
        this.avatarFrameThumb = urlModel;
        this.avatarFrameId = str;
        this.activityId = str2;
    }
}
