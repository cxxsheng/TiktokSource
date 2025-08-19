package com.bytedance.android.shopping.api.mall.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class MallCategoryTabGuideIcon {

    @SerializedName("feed_id")
    public final String feedId;

    @SerializedName("feed_type")
    public final Integer feedType;

    @SerializedName("has_force_insert")
    public Boolean hasForceInsert;

    @SerializedName("icon_url")
    public final MallCategoryTaIconUrl iconUrl;

    @SerializedName("wysiwyg_block_name")
    public final String wysiwygBlockName;

    @SerializedName("wysiwyg_items")
    public final String wysiwygItems;

    @SerializedName("wysiwyg_position")
    public final Integer wysiwygPosition;

    @SerializedName("wysiwyg_scene_id")
    public final String wysiwygSceneId;

    public final MallCategoryTabGuideIcon copy(MallCategoryTaIconUrl mallCategoryTaIconUrl, Boolean bool, String str, Integer num, String str2, String str3, Integer num2, String str4) {
        return new MallCategoryTabGuideIcon(mallCategoryTaIconUrl, bool, str, num, str2, str3, num2, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MallCategoryTabGuideIcon)) {
            return false;
        }
        MallCategoryTabGuideIcon mallCategoryTabGuideIcon = (MallCategoryTabGuideIcon) obj;
        return Intrinsics.areEqual(this.iconUrl, mallCategoryTabGuideIcon.iconUrl) && Intrinsics.areEqual(this.hasForceInsert, mallCategoryTabGuideIcon.hasForceInsert) && Intrinsics.areEqual(this.wysiwygItems, mallCategoryTabGuideIcon.wysiwygItems) && Intrinsics.areEqual(this.wysiwygPosition, mallCategoryTabGuideIcon.wysiwygPosition) && Intrinsics.areEqual(this.wysiwygSceneId, mallCategoryTabGuideIcon.wysiwygSceneId) && Intrinsics.areEqual(this.wysiwygBlockName, mallCategoryTabGuideIcon.wysiwygBlockName) && Intrinsics.areEqual(this.feedType, mallCategoryTabGuideIcon.feedType) && Intrinsics.areEqual(this.feedId, mallCategoryTabGuideIcon.feedId);
    }

    public int hashCode() {
        MallCategoryTaIconUrl mallCategoryTaIconUrl = this.iconUrl;
        int iHashCode = (mallCategoryTaIconUrl == null ? 0 : mallCategoryTaIconUrl.hashCode()) * 31;
        Boolean bool = this.hasForceInsert;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.wysiwygItems;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.wysiwygPosition;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.wysiwygSceneId;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.wysiwygBlockName;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num2 = this.feedType;
        int iHashCode7 = (iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str4 = this.feedId;
        return iHashCode7 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallCategoryTabGuideIcon(iconUrl=");
        sb.append(this.iconUrl);
        sb.append(", hasForceInsert=");
        sb.append(this.hasForceInsert);
        sb.append(", wysiwygItems=");
        sb.append(this.wysiwygItems);
        sb.append(", wysiwygPosition=");
        sb.append(this.wysiwygPosition);
        sb.append(", wysiwygSceneId=");
        sb.append(this.wysiwygSceneId);
        sb.append(", wysiwygBlockName=");
        sb.append(this.wysiwygBlockName);
        sb.append(", feedType=");
        sb.append(this.feedType);
        sb.append(", feedId=");
        sb.append(this.feedId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getFeedId() {
        return this.feedId;
    }

    public final Integer getFeedType() {
        return this.feedType;
    }

    public final Boolean getHasForceInsert() {
        return this.hasForceInsert;
    }

    public final MallCategoryTaIconUrl getIconUrl() {
        return this.iconUrl;
    }

    public final String getWysiwygBlockName() {
        return this.wysiwygBlockName;
    }

    public final String getWysiwygItems() {
        return this.wysiwygItems;
    }

    public final Integer getWysiwygPosition() {
        return this.wysiwygPosition;
    }

    public final String getWysiwygSceneId() {
        return this.wysiwygSceneId;
    }

    public MallCategoryTabGuideIcon() {
        this(null, null, null, null, null, null, null, null);
    }

    public final void setHasForceInsert(Boolean bool) {
        this.hasForceInsert = bool;
    }

    public MallCategoryTabGuideIcon(MallCategoryTaIconUrl mallCategoryTaIconUrl, Boolean bool, String str, Integer num, String str2, String str3, Integer num2, String str4) {
        this.iconUrl = mallCategoryTaIconUrl;
        this.hasForceInsert = bool;
        this.wysiwygItems = str;
        this.wysiwygPosition = num;
        this.wysiwygSceneId = str2;
        this.wysiwygBlockName = str3;
        this.feedType = num2;
        this.feedId = str4;
    }
}
