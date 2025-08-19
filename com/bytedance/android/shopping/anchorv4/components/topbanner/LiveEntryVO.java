package com.bytedance.android.shopping.anchorv4.components.topbanner;

import com.bytedance.android.shopping.anchorv4.dto.base.ImageModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class LiveEntryVO implements Serializable {

    @SerializedName("author_avatar")
    public final ImageModel authorAvatar;

    @SerializedName("author_name")
    public final String authorName;

    @SerializedName("living_schema")
    public final String livingSchema;

    public final LiveEntryVO copy(ImageModel imageModel, String str, String str2) {
        return new LiveEntryVO(imageModel, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveEntryVO)) {
            return false;
        }
        LiveEntryVO liveEntryVO = (LiveEntryVO) obj;
        return Intrinsics.areEqual(this.authorAvatar, liveEntryVO.authorAvatar) && Intrinsics.areEqual(this.authorName, liveEntryVO.authorName) && Intrinsics.areEqual(this.livingSchema, liveEntryVO.livingSchema);
    }

    public int hashCode() {
        ImageModel imageModel = this.authorAvatar;
        int iHashCode = (imageModel == null ? 0 : imageModel.hashCode()) * 31;
        String str = this.authorName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.livingSchema;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveEntryVO(authorAvatar=");
        sb.append(this.authorAvatar);
        sb.append(", authorName=");
        sb.append(this.authorName);
        sb.append(", livingSchema=");
        sb.append(this.livingSchema);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ImageModel getAuthorAvatar() {
        return this.authorAvatar;
    }

    public final String getAuthorName() {
        return this.authorName;
    }

    public final String getLivingSchema() {
        return this.livingSchema;
    }

    public LiveEntryVO() {
        this(null, null, null);
    }

    public LiveEntryVO(ImageModel imageModel, String str, String str2) {
        this.authorAvatar = imageModel;
        this.authorName = str;
        this.livingSchema = str2;
    }
}
