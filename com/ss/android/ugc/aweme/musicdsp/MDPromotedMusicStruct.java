package com.ss.android.ugc.aweme.musicdsp;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MDPromotedMusicStruct {

    @SerializedName("dark_image_url")
    public final UrlModel darkImageUrl;

    @SerializedName("desc")
    public final String description;

    @SerializedName("image_url")
    public final UrlModel imageUrl;

    @SerializedName("schema_url")
    public final String schemaUrl;

    public final MDPromotedMusicStruct copy(String str, UrlModel urlModel, String str2, UrlModel urlModel2) {
        return new MDPromotedMusicStruct(str, urlModel, str2, urlModel2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MDPromotedMusicStruct)) {
            return false;
        }
        MDPromotedMusicStruct mDPromotedMusicStruct = (MDPromotedMusicStruct) obj;
        return Intrinsics.areEqual(this.description, mDPromotedMusicStruct.description) && Intrinsics.areEqual(this.imageUrl, mDPromotedMusicStruct.imageUrl) && Intrinsics.areEqual(this.schemaUrl, mDPromotedMusicStruct.schemaUrl) && Intrinsics.areEqual(this.darkImageUrl, mDPromotedMusicStruct.darkImageUrl);
    }

    public int hashCode() {
        String str = this.description;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        UrlModel urlModel = this.imageUrl;
        int iHashCode2 = (iHashCode + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        String str2 = this.schemaUrl;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        UrlModel urlModel2 = this.darkImageUrl;
        return iHashCode3 + (urlModel2 != null ? urlModel2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MDPromotedMusicStruct(description=");
        sb.append(this.description);
        sb.append(", imageUrl=");
        sb.append(this.imageUrl);
        sb.append(", schemaUrl=");
        sb.append(this.schemaUrl);
        sb.append(", darkImageUrl=");
        sb.append(this.darkImageUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel getDarkImageUrl() {
        return this.darkImageUrl;
    }

    public final String getDescription() {
        return this.description;
    }

    public final UrlModel getImageUrl() {
        return this.imageUrl;
    }

    public final String getSchemaUrl() {
        return this.schemaUrl;
    }

    public MDPromotedMusicStruct(String str, UrlModel urlModel, String str2, UrlModel urlModel2) {
        this.description = str;
        this.imageUrl = urlModel;
        this.schemaUrl = str2;
        this.darkImageUrl = urlModel2;
    }
}
