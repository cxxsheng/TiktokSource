package com.ss.ugc.aweme.creation.album;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.album.AlbumSearchTagType;
import com.ss.ugc.aweme.creation.album.SearchTagConfig;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class SearchTagConfig implements Parcelable, Serializable {
    public static final Parcelable.Creator<SearchTagConfig> CREATOR = new Parcelable.Creator<SearchTagConfig>() { // from class: X.0GeR
        @Override // android.os.Parcelable.Creator
        public final SearchTagConfig[] newArray(int i) {
            return new SearchTagConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SearchTagConfig createFromParcel(Parcel parcel) {
            Integer numValueOf;
            boolean z;
            Boolean boolValueOf;
            boolean z2;
            Boolean boolValueOf2;
            boolean z3;
            Boolean boolValueOf3;
            Integer numValueOf2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            AlbumSearchTagType albumSearchTagTypeValueOf = AlbumSearchTagType.valueOf(parcel.readString());
            String string = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            Boolean boolValueOf4 = null;
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            String string2 = parcel.readString();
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
            String string3 = parcel.readString();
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
                numValueOf2 = null;
            } else {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            if (parcel.readInt() != 0) {
                if (parcel.readInt() == 0) {
                    z4 = false;
                }
                boolValueOf4 = Boolean.valueOf(z4);
            }
            return new SearchTagConfig(i, albumSearchTagTypeValueOf, string, arrayListCreateStringArrayList, numValueOf, string2, boolValueOf, boolValueOf2, string3, boolValueOf3, numValueOf2, string4, string5, boolValueOf4, parcel.readString());
        }
    };

    @SerializedName("album_page_show_tag")
    public Boolean albumPageShowTag;

    @SerializedName("entirety_category_name")
    public String entiretyCategoryName;

    @SerializedName("fetch_vid_features")
    public Boolean fetchVidFeatures;

    @SerializedName("item_id")
    public String itemId;

    @SerializedName("max_tag_category")
    public Integer maxTagCategory;

    @SerializedName("result_page_hide_tag")
    public Boolean resultPageHideTag;

    @SerializedName(Scene.SCENE_SERVICE)
    public int scene;

    @SerializedName("search_bar_hint")
    public String searchBarHint;

    @SerializedName("search_bar_scan_limit")
    public Integer searchBarScanLimit;

    @SerializedName("search_page_show_tag")
    public Boolean searchPageShowTag;

    @SerializedName("search_page_show_tag_title")
    public String searchPageShowTagTitle;

    @SerializedName("tag_json")
    public String tagJson;

    @SerializedName("tag_key_words")
    public List<String> tagKeyWords;

    @SerializedName("tag_text")
    public String tagText;

    @SerializedName("tag_type")
    public AlbumSearchTagType tagType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.scene);
        dest.writeString(this.tagType.name());
        dest.writeString(this.tagText);
        dest.writeStringList(this.tagKeyWords);
        Integer num = this.searchBarScanLimit;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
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
        Boolean bool3 = this.resultPageHideTag;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        Integer num2 = this.maxTagCategory;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        dest.writeString(this.entiretyCategoryName);
        dest.writeString(this.tagJson);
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

    public final String getItemId() {
        return this.itemId;
    }

    public final Integer getMaxTagCategory() {
        return this.maxTagCategory;
    }

    public final Boolean getResultPageHideTag() {
        return this.resultPageHideTag;
    }

    public final int getScene() {
        return this.scene;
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

    public final String getTagJson() {
        return this.tagJson;
    }

    public final List<String> getTagKeyWords() {
        return this.tagKeyWords;
    }

    public final String getTagText() {
        return this.tagText;
    }

    public final AlbumSearchTagType getTagType() {
        return this.tagType;
    }

    public SearchTagConfig() {
        this(0, AlbumSearchTagType.TEXT, "", new ArrayList(), null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void setAlbumPageShowTag(Boolean bool) {
        this.albumPageShowTag = bool;
    }

    public final void setEntiretyCategoryName(String str) {
        this.entiretyCategoryName = str;
    }

    public final void setFetchVidFeatures(Boolean bool) {
        this.fetchVidFeatures = bool;
    }

    public final void setItemId(String str) {
        this.itemId = str;
    }

    public final void setMaxTagCategory(Integer num) {
        this.maxTagCategory = num;
    }

    public final void setResultPageHideTag(Boolean bool) {
        this.resultPageHideTag = bool;
    }

    public final void setScene(int i) {
        this.scene = i;
    }

    public final void setSearchBarHint(String str) {
        this.searchBarHint = str;
    }

    public final void setSearchBarScanLimit(Integer num) {
        this.searchBarScanLimit = num;
    }

    public final void setSearchPageShowTag(Boolean bool) {
        this.searchPageShowTag = bool;
    }

    public final void setSearchPageShowTagTitle(String str) {
        this.searchPageShowTagTitle = str;
    }

    public final void setTagJson(String str) {
        this.tagJson = str;
    }

    public final void setTagKeyWords(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.tagKeyWords = list;
    }

    public final void setTagText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tagText = str;
    }

    public final void setTagType(AlbumSearchTagType albumSearchTagType) {
        Intrinsics.checkNotNullParameter(albumSearchTagType, "<set-?>");
        this.tagType = albumSearchTagType;
    }

    public SearchTagConfig(int i, AlbumSearchTagType tagType, String tagText, List<String> tagKeyWords, Integer num, String str, Boolean bool, Boolean bool2, String str2, Boolean bool3, Integer num2, String str3, String str4, Boolean bool4, String str5) {
        Intrinsics.checkNotNullParameter(tagType, "tagType");
        Intrinsics.checkNotNullParameter(tagText, "tagText");
        Intrinsics.checkNotNullParameter(tagKeyWords, "tagKeyWords");
        this.scene = i;
        this.tagType = tagType;
        this.tagText = tagText;
        this.tagKeyWords = tagKeyWords;
        this.searchBarScanLimit = num;
        this.searchBarHint = str;
        this.albumPageShowTag = bool;
        this.searchPageShowTag = bool2;
        this.searchPageShowTagTitle = str2;
        this.resultPageHideTag = bool3;
        this.maxTagCategory = num2;
        this.entiretyCategoryName = str3;
        this.tagJson = str4;
        this.fetchVidFeatures = bool4;
        this.itemId = str5;
    }
}
