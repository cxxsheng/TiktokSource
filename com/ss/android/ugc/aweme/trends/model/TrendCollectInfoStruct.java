package com.ss.android.ugc.aweme.trends.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.music.model.OriginalMaterial;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TrendCollectInfoStruct {

    @SerializedName("collect_material")
    public final String collectMaterial;

    @SerializedName("collect_valid")
    public final Integer collectMaterialValid;

    @SerializedName("cover")
    public final UrlModel cover;

    @SerializedName("flash_mob")
    public final FlashMobInfoStruct flashMob;

    @SerializedName("flash_mob_id")
    public final String flashMobId;

    @SerializedName("flash_mob_title")
    public final String flashMobTitle;

    @SerializedName("original_item_id")
    public final String itemId;

    @SerializedName("major_ug_id")
    public final Long majorUgId;

    @SerializedName("minor_ug_id")
    public final Long minorUgId;

    @SerializedName("music_id")
    public final String musicId;

    @SerializedName("original_item")
    public final String originalItem;

    @SerializedName("original_material")
    public final List<OriginalMaterial> originalMaterials;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("trends_detail_title")
    public final String trendsDetailTitle;

    @SerializedName("trends_id")
    public final String trendsId;

    @SerializedName("ug_id")
    public final Long ugId;

    @SerializedName("unique_id")
    public final String uniqueId;

    @SerializedName("use_count")
    public final Long useCount;

    public final TrendCollectInfoStruct copy(String str, String str2, String str3, Long l, List<OriginalMaterial> list, String str4, UrlModel urlModel, String str5, Long l2, FlashMobInfoStruct flashMobInfoStruct, String str6, String str7, String str8, String str9, Long l3, Long l4, String str10, Integer num) {
        return new TrendCollectInfoStruct(str, str2, str3, l, list, str4, urlModel, str5, l2, flashMobInfoStruct, str6, str7, str8, str9, l3, l4, str10, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TrendCollectInfoStruct)) {
            return false;
        }
        TrendCollectInfoStruct trendCollectInfoStruct = (TrendCollectInfoStruct) obj;
        return Intrinsics.areEqual(this.trendsId, trendCollectInfoStruct.trendsId) && Intrinsics.areEqual(this.flashMobId, trendCollectInfoStruct.flashMobId) && Intrinsics.areEqual(this.musicId, trendCollectInfoStruct.musicId) && Intrinsics.areEqual(this.ugId, trendCollectInfoStruct.ugId) && Intrinsics.areEqual(this.originalMaterials, trendCollectInfoStruct.originalMaterials) && Intrinsics.areEqual(this.originalItem, trendCollectInfoStruct.originalItem) && Intrinsics.areEqual(this.cover, trendCollectInfoStruct.cover) && Intrinsics.areEqual(this.title, trendCollectInfoStruct.title) && Intrinsics.areEqual(this.useCount, trendCollectInfoStruct.useCount) && Intrinsics.areEqual(this.flashMob, trendCollectInfoStruct.flashMob) && Intrinsics.areEqual(this.uniqueId, trendCollectInfoStruct.uniqueId) && Intrinsics.areEqual(this.flashMobTitle, trendCollectInfoStruct.flashMobTitle) && Intrinsics.areEqual(this.trendsDetailTitle, trendCollectInfoStruct.trendsDetailTitle) && Intrinsics.areEqual(this.itemId, trendCollectInfoStruct.itemId) && Intrinsics.areEqual(this.majorUgId, trendCollectInfoStruct.majorUgId) && Intrinsics.areEqual(this.minorUgId, trendCollectInfoStruct.minorUgId) && Intrinsics.areEqual(this.collectMaterial, trendCollectInfoStruct.collectMaterial) && Intrinsics.areEqual(this.collectMaterialValid, trendCollectInfoStruct.collectMaterialValid);
    }

    public int hashCode() {
        String str = this.trendsId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.flashMobId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.musicId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l = this.ugId;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        List<OriginalMaterial> list = this.originalMaterials;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        String str4 = this.originalItem;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        UrlModel urlModel = this.cover;
        int iHashCode7 = (iHashCode6 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        String str5 = this.title;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Long l2 = this.useCount;
        int iHashCode9 = (iHashCode8 + (l2 == null ? 0 : l2.hashCode())) * 31;
        FlashMobInfoStruct flashMobInfoStruct = this.flashMob;
        int iHashCode10 = (iHashCode9 + (flashMobInfoStruct == null ? 0 : flashMobInfoStruct.hashCode())) * 31;
        String str6 = this.uniqueId;
        int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.flashMobTitle;
        int iHashCode12 = (iHashCode11 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.trendsDetailTitle;
        int iHashCode13 = (iHashCode12 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.itemId;
        int iHashCode14 = (iHashCode13 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Long l3 = this.majorUgId;
        int iHashCode15 = (iHashCode14 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.minorUgId;
        int iHashCode16 = (iHashCode15 + (l4 == null ? 0 : l4.hashCode())) * 31;
        String str10 = this.collectMaterial;
        int iHashCode17 = (iHashCode16 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Integer num = this.collectMaterialValid;
        return iHashCode17 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "TrendCollectInfoStruct(trendsId=" + this.trendsId + ", flashMobId=" + this.flashMobId + ", musicId=" + this.musicId + ", ugId=" + this.ugId + ", originalMaterials=" + this.originalMaterials + ", originalItem=" + this.originalItem + ", cover=" + this.cover + ", title=" + this.title + ", useCount=" + this.useCount + ", flashMob=" + this.flashMob + ", uniqueId=" + this.uniqueId + ", flashMobTitle=" + this.flashMobTitle + ", trendsDetailTitle=" + this.trendsDetailTitle + ", itemId=" + this.itemId + ", majorUgId=" + this.majorUgId + ", minorUgId=" + this.minorUgId + ", collectMaterial=" + this.collectMaterial + ", collectMaterialValid=" + this.collectMaterialValid + ')';
    }

    public final String getCollectMaterial() {
        return this.collectMaterial;
    }

    public final Integer getCollectMaterialValid() {
        return this.collectMaterialValid;
    }

    public final UrlModel getCover() {
        return this.cover;
    }

    public final FlashMobInfoStruct getFlashMob() {
        return this.flashMob;
    }

    public final String getFlashMobId() {
        return this.flashMobId;
    }

    public final String getFlashMobTitle() {
        return this.flashMobTitle;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final Long getMajorUgId() {
        return this.majorUgId;
    }

    public final Long getMinorUgId() {
        return this.minorUgId;
    }

    public final String getMusicId() {
        return this.musicId;
    }

    public final String getOriginalItem() {
        return this.originalItem;
    }

    public final List<OriginalMaterial> getOriginalMaterials() {
        return this.originalMaterials;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTrendsDetailTitle() {
        return this.trendsDetailTitle;
    }

    public final String getTrendsId() {
        return this.trendsId;
    }

    public final Long getUgId() {
        return this.ugId;
    }

    public final String getUniqueId() {
        return this.uniqueId;
    }

    public final Long getUseCount() {
        return this.useCount;
    }

    public TrendCollectInfoStruct() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public TrendCollectInfoStruct(String str, String str2, String str3, Long l, List<OriginalMaterial> list, String str4, UrlModel urlModel, String str5, Long l2, FlashMobInfoStruct flashMobInfoStruct, String str6, String str7, String str8, String str9, Long l3, Long l4, String str10, Integer num) {
        this.trendsId = str;
        this.flashMobId = str2;
        this.musicId = str3;
        this.ugId = l;
        this.originalMaterials = list;
        this.originalItem = str4;
        this.cover = urlModel;
        this.title = str5;
        this.useCount = l2;
        this.flashMob = flashMobInfoStruct;
        this.uniqueId = str6;
        this.flashMobTitle = str7;
        this.trendsDetailTitle = str8;
        this.itemId = str9;
        this.majorUgId = l3;
        this.minorUgId = l4;
        this.collectMaterial = str10;
        this.collectMaterialValid = num;
    }
}
