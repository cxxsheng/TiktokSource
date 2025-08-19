package com.ss.android.ugc.aweme.poi.coi;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.poi.model.PoiImageUrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class LiveInfo implements Serializable {

    @SerializedName("jump_url")
    public final String jumpUrl;

    @SerializedName("room_id")
    public final String roomId;

    @SerializedName("top_tag_image")
    public final PoiImageUrlModel tagImage;

    @SerializedName("top_tag_text")
    public final String tagText;

    public final LiveInfo copy(String str, String str2, PoiImageUrlModel poiImageUrlModel, String str3) {
        return new LiveInfo(str, str2, poiImageUrlModel, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveInfo)) {
            return false;
        }
        LiveInfo liveInfo = (LiveInfo) obj;
        return Intrinsics.areEqual(this.roomId, liveInfo.roomId) && Intrinsics.areEqual(this.jumpUrl, liveInfo.jumpUrl) && Intrinsics.areEqual(this.tagImage, liveInfo.tagImage) && Intrinsics.areEqual(this.tagText, liveInfo.tagText);
    }

    public int hashCode() {
        String str = this.roomId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.jumpUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        PoiImageUrlModel poiImageUrlModel = this.tagImage;
        int iHashCode3 = (iHashCode2 + (poiImageUrlModel == null ? 0 : poiImageUrlModel.hashCode())) * 31;
        String str3 = this.tagText;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveInfo(roomId=");
        sb.append(this.roomId);
        sb.append(", jumpUrl=");
        sb.append(this.jumpUrl);
        sb.append(", tagImage=");
        sb.append(this.tagImage);
        sb.append(", tagText=");
        sb.append(this.tagText);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public final PoiImageUrlModel getTagImage() {
        return this.tagImage;
    }

    public final String getTagText() {
        return this.tagText;
    }

    public LiveInfo() {
        this(null, null, null, null);
    }

    public LiveInfo(String str, String str2, PoiImageUrlModel poiImageUrlModel, String str3) {
        this.roomId = str;
        this.jumpUrl = str2;
        this.tagImage = poiImageUrlModel;
        this.tagText = str3;
    }
}
