package com.ss.android.ugc.aweme.shortvideo.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class AlbumSearchTagModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<AlbumSearchTagModel> CREATOR = new Creator();

    @SerializedName("album_page_show_tag")
    public final Boolean albumPageShowTag;

    @SerializedName("entirety_category_name")
    public String entiretyCategoryName;

    @SerializedName("fetch_vid_features")
    public final Boolean fetchVidFeatures;

    @SerializedName("has_tag_recommend")
    public volatile Boolean hasTagRecommend;

    @SerializedName("item_id")
    public final String itemId;

    @SerializedName("max_tag_category")
    public Integer maxTagCategory;

    @SerializedName("no_recommend_reason")
    public String noRecommendReason;

    @SerializedName("result_page_hide_tag")
    public Boolean resultPageHideTag;

    @SerializedName("search_bar_hint")
    public String searchBarHint;

    @SerializedName("search_bar_scan_limit")
    public final Integer searchBarScanLimit;

    @SerializedName("search_page_show_tag")
    public final Boolean searchPageShowTag;

    @SerializedName("search_page_show_tag_title")
    public final String searchPageShowTagTitle;

    @SerializedName("search_scene")
    public final Integer searchScene;

    @SerializedName("tag_json")
    public String tagJson;

    @SerializedName("tag_key_words")
    public final List<String> tagKeyWords;

    @SerializedName("tag_num")
    public Integer tagNum;

    @SerializedName("tag_text")
    public String tagText;

    @SerializedName("tag_type")
    public Integer tagType;

    public final AlbumSearchTagModel copy(Integer num, String str, List<String> list, String str2, Integer num2, String str3, Boolean bool, Boolean bool2, String str4, Integer num3, Boolean bool3, Integer num4, String str5, Boolean bool4, String str6) {
        return new AlbumSearchTagModel(num, str, list, str2, num2, str3, bool, bool2, str4, num3, bool3, num4, str5, bool4, str6);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AlbumSearchTagModel)) {
            return false;
        }
        AlbumSearchTagModel albumSearchTagModel = (AlbumSearchTagModel) obj;
        return Intrinsics.areEqual(this.tagType, albumSearchTagModel.tagType) && Intrinsics.areEqual(this.tagText, albumSearchTagModel.tagText) && Intrinsics.areEqual(this.tagKeyWords, albumSearchTagModel.tagKeyWords) && Intrinsics.areEqual(this.tagJson, albumSearchTagModel.tagJson) && Intrinsics.areEqual(this.searchBarScanLimit, albumSearchTagModel.searchBarScanLimit) && Intrinsics.areEqual(this.searchBarHint, albumSearchTagModel.searchBarHint) && Intrinsics.areEqual(this.albumPageShowTag, albumSearchTagModel.albumPageShowTag) && Intrinsics.areEqual(this.searchPageShowTag, albumSearchTagModel.searchPageShowTag) && Intrinsics.areEqual(this.searchPageShowTagTitle, albumSearchTagModel.searchPageShowTagTitle) && Intrinsics.areEqual(this.searchScene, albumSearchTagModel.searchScene) && Intrinsics.areEqual(this.resultPageHideTag, albumSearchTagModel.resultPageHideTag) && Intrinsics.areEqual(this.maxTagCategory, albumSearchTagModel.maxTagCategory) && Intrinsics.areEqual(this.entiretyCategoryName, albumSearchTagModel.entiretyCategoryName) && Intrinsics.areEqual(this.fetchVidFeatures, albumSearchTagModel.fetchVidFeatures) && Intrinsics.areEqual(this.itemId, albumSearchTagModel.itemId);
    }

    public int hashCode() {
        Integer num = this.tagType;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.tagText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.tagKeyWords;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.tagJson;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.searchBarScanLimit;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.searchBarHint;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.albumPageShowTag;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.searchPageShowTag;
        int iHashCode8 = (iHashCode7 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str4 = this.searchPageShowTagTitle;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num3 = this.searchScene;
        int iHashCode10 = (iHashCode9 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Boolean bool3 = this.resultPageHideTag;
        int iHashCode11 = (iHashCode10 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Integer num4 = this.maxTagCategory;
        int iHashCode12 = (iHashCode11 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str5 = this.entiretyCategoryName;
        int iHashCode13 = (iHashCode12 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool4 = this.fetchVidFeatures;
        int iHashCode14 = (iHashCode13 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        String str6 = this.itemId;
        return iHashCode14 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        return "AlbumSearchTagModel(tagType=" + this.tagType + ", tagText=" + this.tagText + ", tagKeyWords=" + this.tagKeyWords + ", tagJson=" + this.tagJson + ", searchBarScanLimit=" + this.searchBarScanLimit + ", searchBarHint=" + this.searchBarHint + ", albumPageShowTag=" + this.albumPageShowTag + ", searchPageShowTag=" + this.searchPageShowTag + ", searchPageShowTagTitle=" + this.searchPageShowTagTitle + ", searchScene=" + this.searchScene + ", resultPageHideTag=" + this.resultPageHideTag + ", maxTagCategory=" + this.maxTagCategory + ", entiretyCategoryName=" + this.entiretyCategoryName + ", fetchVidFeatures=" + this.fetchVidFeatures + ", itemId=" + this.itemId + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Integer num = this.tagType;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeString(this.tagText);
        dest.writeStringList(this.tagKeyWords);
        dest.writeString(this.tagJson);
        Integer num2 = this.searchBarScanLimit;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        dest.writeString(this.searchBarHint);
        Boolean bool = this.albumPageShowTag;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.searchPageShowTag;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.searchPageShowTagTitle);
        Integer num3 = this.searchScene;
        if (num3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num3.intValue());
        }
        Boolean bool3 = this.resultPageHideTag;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        Integer num4 = this.maxTagCategory;
        if (num4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num4.intValue());
        }
        dest.writeString(this.entiretyCategoryName);
        Boolean bool4 = this.fetchVidFeatures;
        if (bool4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool4.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.itemId);
    }

    public final Boolean getAlbumPageShowTag() {
        return this.albumPageShowTag;
    }

    public final String getEntiretyCategoryName() {
        return this.entiretyCategoryName;
    }

    public final Boolean getFetchVidFeatures() {
        return this.fetchVidFeatures;
    }

    public final Boolean getHasTagRecommend() {
        return this.hasTagRecommend;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final Integer getMaxTagCategory() {
        return this.maxTagCategory;
    }

    public final String getNoRecommendReason() {
        return this.noRecommendReason;
    }

    public final Boolean getResultPageHideTag() {
        return this.resultPageHideTag;
    }

    public final String getSearchBarHint() {
        return this.searchBarHint;
    }

    public final Integer getSearchBarScanLimit() {
        return this.searchBarScanLimit;
    }

    public final Boolean getSearchPageShowTag() {
        return this.searchPageShowTag;
    }

    public final String getSearchPageShowTagTitle() {
        return this.searchPageShowTagTitle;
    }

    public final Integer getSearchScene() {
        return this.searchScene;
    }

    public final String getTagJson() {
        return this.tagJson;
    }

    public final List<String> getTagKeyWords() {
        return this.tagKeyWords;
    }

    public final Integer getTagNum() {
        return this.tagNum;
    }

    public final String getTagText() {
        return this.tagText;
    }

    public final Integer getTagType() {
        return this.tagType;
    }

    public AlbumSearchTagModel() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    /* loaded from: classes2.dex */
    public static final class Creator implements Parcelable.Creator<AlbumSearchTagModel> {
        @Override // android.os.Parcelable.Creator
        public final AlbumSearchTagModel[] newArray(int i) {
            return new AlbumSearchTagModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AlbumSearchTagModel createFromParcel(Parcel parcel) {
            Integer numValueOf;
            Integer numValueOf2;
            boolean z;
            Boolean boolValueOf;
            boolean z2;
            Boolean boolValueOf2;
            Integer numValueOf3;
            boolean z3;
            Boolean boolValueOf3;
            Integer numValueOf4;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Boolean boolValueOf4 = null;
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            String string = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf2 = null;
            } else {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            String string3 = parcel.readString();
            boolean z4 = true;
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolValueOf2 = Boolean.valueOf(z2);
            }
            String string4 = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf3 = null;
            } else {
                numValueOf3 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                boolValueOf3 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolValueOf3 = Boolean.valueOf(z3);
            }
            if (parcel.readInt() == 0) {
                numValueOf4 = null;
            } else {
                numValueOf4 = Integer.valueOf(parcel.readInt());
            }
            String string5 = parcel.readString();
            if (parcel.readInt() != 0) {
                if (parcel.readInt() == 0) {
                    z4 = false;
                }
                boolValueOf4 = Boolean.valueOf(z4);
            }
            return new AlbumSearchTagModel(numValueOf, string, arrayListCreateStringArrayList, string2, numValueOf2, string3, boolValueOf, boolValueOf2, string4, numValueOf3, boolValueOf3, numValueOf4, string5, boolValueOf4, parcel.readString());
        }
    }

    public final void setEntiretyCategoryName(String str) {
        this.entiretyCategoryName = str;
    }

    public final void setHasTagRecommend(Boolean bool) {
        this.hasTagRecommend = bool;
    }

    public final void setMaxTagCategory(Integer num) {
        this.maxTagCategory = num;
    }

    public final void setNoRecommendReason(String str) {
        this.noRecommendReason = str;
    }

    public final void setResultPageHideTag(Boolean bool) {
        this.resultPageHideTag = bool;
    }

    public final void setSearchBarHint(String str) {
        this.searchBarHint = str;
    }

    public final void setTagJson(String str) {
        this.tagJson = str;
    }

    public final void setTagNum(Integer num) {
        this.tagNum = num;
    }

    public final void setTagText(String str) {
        this.tagText = str;
    }

    public final void setTagType(Integer num) {
        this.tagType = num;
    }

    public AlbumSearchTagModel(Integer num, String str, List<String> list, String str2, Integer num2, String str3, Boolean bool, Boolean bool2, String str4, Integer num3, Boolean bool3, Integer num4, String str5, Boolean bool4, String str6) {
        this.tagType = num;
        this.tagText = str;
        this.tagKeyWords = list;
        this.tagJson = str2;
        this.searchBarScanLimit = num2;
        this.searchBarHint = str3;
        this.albumPageShowTag = bool;
        this.searchPageShowTag = bool2;
        this.searchPageShowTagTitle = str4;
        this.searchScene = num3;
        this.resultPageHideTag = bool3;
        this.maxTagCategory = num4;
        this.entiretyCategoryName = str5;
        this.fetchVidFeatures = bool4;
        this.itemId = str6;
    }
}
