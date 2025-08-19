package com.ss.android.ugc.aweme.poi.model.feed;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class HighQualityTag implements Serializable {

    @SerializedName("high_quality_tag_id")
    public String id;

    @SerializedName("image_url")
    public final UrlModel imgUrl;

    public final HighQualityTag copy(String str, UrlModel urlModel) {
        return new HighQualityTag(str, urlModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HighQualityTag)) {
            return false;
        }
        HighQualityTag highQualityTag = (HighQualityTag) obj;
        return Intrinsics.areEqual(this.id, highQualityTag.id) && Intrinsics.areEqual(this.imgUrl, highQualityTag.imgUrl);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        UrlModel urlModel = this.imgUrl;
        return iHashCode + (urlModel != null ? urlModel.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HighQualityTag(id=");
        sb.append(this.id);
        sb.append(", imgUrl=");
        sb.append(this.imgUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getId() {
        return this.id;
    }

    public final UrlModel getImgUrl() {
        return this.imgUrl;
    }

    public HighQualityTag() {
        this(null, null);
    }

    public final void setId(String str) {
        this.id = str;
    }

    public HighQualityTag(String str, UrlModel urlModel) {
        this.id = str;
        this.imgUrl = urlModel;
    }
}
