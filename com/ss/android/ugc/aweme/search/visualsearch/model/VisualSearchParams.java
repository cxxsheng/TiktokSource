package com.ss.android.ugc.aweme.search.visualsearch.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.search.visualsearch.model.VisualSearchParams;
import com.ss.android.ugc.aweme.search.visualsearch.searchvtag.SearchVTagInfo;
import com.ss.android.ugc.aweme.services.external.ScanHistory;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class VisualSearchParams implements Parcelable {
    public static final Parcelable.Creator<VisualSearchParams> CREATOR = new Parcelable.Creator<VisualSearchParams>() { // from class: X.0FtU
        @Override // android.os.Parcelable.Creator
        public final VisualSearchParams[] newArray(int i) {
            return new VisualSearchParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VisualSearchParams createFromParcel(Parcel parcel) {
            Integer numValueOf;
            Float fValueOf;
            Integer numValueOf2;
            Integer numValueOf3;
            boolean z;
            Boolean boolValueOf;
            Integer numValueOf4;
            Long lValueOf;
            Boolean boolValueOf2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            HashMap map = null;
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                fValueOf = null;
            } else {
                fValueOf = Float.valueOf(parcel.readFloat());
            }
            ScanHistory scanHistory = (ScanHistory) parcel.readParcelable(VisualSearchParams.class.getClassLoader());
            String string9 = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf2 = null;
            } else {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                numValueOf3 = null;
            } else {
                numValueOf3 = Integer.valueOf(parcel.readInt());
            }
            boolean z2 = true;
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
            SearchVTagInfo searchVTagInfo = (SearchVTagInfo) parcel.readSerializable();
            String string10 = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf4 = null;
            } else {
                numValueOf4 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(parcel.readLong());
            }
            String string11 = parcel.readString();
            String string12 = parcel.readString();
            String string13 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                if (parcel.readInt() == 0) {
                    z2 = false;
                }
                boolValueOf2 = Boolean.valueOf(z2);
            }
            String string14 = parcel.readString();
            if (parcel.readInt() != 0) {
                int i = parcel.readInt();
                map = new HashMap(i);
                for (int i2 = 0; i2 != i; i2++) {
                    map.put(parcel.readString(), parcel.readString());
                }
            }
            return new VisualSearchParams(string, string2, string3, string4, string5, string6, string7, string8, numValueOf, fValueOf, scanHistory, string9, numValueOf2, numValueOf3, boolValueOf, searchVTagInfo, string10, numValueOf4, lValueOf, string11, string12, string13, boolValueOf2, string14, map, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("author_id")
    public String authorId;

    @SerializedName("click_search_at")
    public Long clickSearchAt;

    @SerializedName("enter_from")
    public String enterFrom;

    @SerializedName("enter_from_second")
    public String enterFromSecond;

    @SerializedName("enter_from_third")
    public String enterFromThird;

    @SerializedName("entrance_tag_name")
    public String entranceTagName;

    @SerializedName("federation_info")
    public String federationInfo;

    @SerializedName("group_id")
    public String groupId;

    @SerializedName("guide_type")
    public String guideType;

    @SerializedName("is_shoot")
    public Boolean isPhotoShoot;

    @SerializedName("is_pic_inflow")
    public String isPicInflow;

    @SerializedName("is_suggest_text_mode")
    public int isSuggestMode;

    @SerializedName("item_play_time")
    public Integer itemPlayTime;

    @SerializedName("log_extra")
    public String logExtra;

    @SerializedName("log_map")
    public HashMap<String, String> logMap;

    @SerializedName("mmobject_tag")
    public String mmobjectTag;

    @SerializedName("multi_query_original_url")
    public String multiQueryOriginalUrl;

    @SerializedName("multi_query_thumbnail_url")
    public String multiQueryThumbnailUrl;

    @SerializedName("multi_query_word")
    public String multiQueryWord;

    @SerializedName("no_page_ratio_2")
    public Boolean noPageRatio2;

    @SerializedName("open_search_page")
    public String openSearchPage;

    @SerializedName("outer_btm")
    public String outerBtm;

    @SerializedName("page_ratio")
    public Float pageRatio;

    @SerializedName("page_type")
    public String pageType;

    @SerializedName("reality_tag_name")
    public String pauseTagName;

    @SerializedName("pic_guide_id")
    public String picGuideId;

    @SerializedName("pic_id")
    public String picId;

    @SerializedName("qrcode_enter_method")
    public String qrcodeEnterMethod;

    @SerializedName("scan_balance_status")
    public String scanBalanceStatus;

    @SerializedName("scan_data")
    public ScanHistory scanData;

    @SerializedName("scan_tab_name")
    public String scanTabName;

    @SerializedName("scan_type")
    public String scanType;

    @SerializedName("search_from")
    public String searchFrom;

    @SerializedName("search_id_for_sync")
    public String searchIdForSync;

    @SerializedName("search_keyword")
    public String searchKeyword;

    @SerializedName("search_vtag")
    public SearchVTagInfo searchVTag;

    @SerializedName("second_jump_schema")
    public String secondJumpSchema;

    @SerializedName("show_bg")
    public Integer showBg;

    @SerializedName("show_selector")
    public Integer showSelector;

    @SerializedName("src_image_uri")
    public String srcImageUri;

    @SerializedName("support_publish")
    public Integer supportPublish;

    @SerializedName("tos_uri")
    public String tosUri;

    @SerializedName("vision_suggest_words_extra")
    public String vSearchWordsExtra;

    public final VisualSearchParams copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Integer num, Float f, ScanHistory scanHistory, String str9, Integer num2, Integer num3, Boolean bool, SearchVTagInfo searchVTagInfo, String str10, Integer num4, Long l, String str11, String str12, String str13, Boolean bool2, String str14, HashMap<String, String> map, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, String str26, String str27, String str28, String str29, int i, String str30, String str31) {
        return new VisualSearchParams(str, str2, str3, str4, str5, str6, str7, str8, num, f, scanHistory, str9, num2, num3, bool, searchVTagInfo, str10, num4, l, str11, str12, str13, bool2, str14, map, str15, str16, str17, str18, str19, str20, str21, str22, str23, str24, str25, str26, str27, str28, str29, i, str30, str31);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VisualSearchParams)) {
            return false;
        }
        VisualSearchParams visualSearchParams = (VisualSearchParams) obj;
        return Intrinsics.areEqual(this.enterFrom, visualSearchParams.enterFrom) && Intrinsics.areEqual(this.enterFromSecond, visualSearchParams.enterFromSecond) && Intrinsics.areEqual(this.enterFromThird, visualSearchParams.enterFromThird) && Intrinsics.areEqual(this.searchFrom, visualSearchParams.searchFrom) && Intrinsics.areEqual(this.qrcodeEnterMethod, visualSearchParams.qrcodeEnterMethod) && Intrinsics.areEqual(this.groupId, visualSearchParams.groupId) && Intrinsics.areEqual(this.authorId, visualSearchParams.authorId) && Intrinsics.areEqual(this.pageType, visualSearchParams.pageType) && Intrinsics.areEqual(this.supportPublish, visualSearchParams.supportPublish) && Intrinsics.areEqual((Object) this.pageRatio, (Object) visualSearchParams.pageRatio) && Intrinsics.areEqual(this.scanData, visualSearchParams.scanData) && Intrinsics.areEqual(this.tosUri, visualSearchParams.tosUri) && Intrinsics.areEqual(this.showBg, visualSearchParams.showBg) && Intrinsics.areEqual(this.showSelector, visualSearchParams.showSelector) && Intrinsics.areEqual(this.isPhotoShoot, visualSearchParams.isPhotoShoot) && Intrinsics.areEqual(this.searchVTag, visualSearchParams.searchVTag) && Intrinsics.areEqual(this.openSearchPage, visualSearchParams.openSearchPage) && Intrinsics.areEqual(this.itemPlayTime, visualSearchParams.itemPlayTime) && Intrinsics.areEqual(this.clickSearchAt, visualSearchParams.clickSearchAt) && Intrinsics.areEqual(this.picId, visualSearchParams.picId) && Intrinsics.areEqual(this.picGuideId, visualSearchParams.picGuideId) && Intrinsics.areEqual(this.federationInfo, visualSearchParams.federationInfo) && Intrinsics.areEqual(this.noPageRatio2, visualSearchParams.noPageRatio2) && Intrinsics.areEqual(this.guideType, visualSearchParams.guideType) && Intrinsics.areEqual(this.logMap, visualSearchParams.logMap) && Intrinsics.areEqual(this.logExtra, visualSearchParams.logExtra) && Intrinsics.areEqual(this.scanType, visualSearchParams.scanType) && Intrinsics.areEqual(this.scanBalanceStatus, visualSearchParams.scanBalanceStatus) && Intrinsics.areEqual(this.mmobjectTag, visualSearchParams.mmobjectTag) && Intrinsics.areEqual(this.multiQueryWord, visualSearchParams.multiQueryWord) && Intrinsics.areEqual(this.multiQueryOriginalUrl, visualSearchParams.multiQueryOriginalUrl) && Intrinsics.areEqual(this.multiQueryThumbnailUrl, visualSearchParams.multiQueryThumbnailUrl) && Intrinsics.areEqual(this.scanTabName, visualSearchParams.scanTabName) && Intrinsics.areEqual(this.entranceTagName, visualSearchParams.entranceTagName) && Intrinsics.areEqual(this.pauseTagName, visualSearchParams.pauseTagName) && Intrinsics.areEqual(this.srcImageUri, visualSearchParams.srcImageUri) && Intrinsics.areEqual(this.isPicInflow, visualSearchParams.isPicInflow) && Intrinsics.areEqual(this.secondJumpSchema, visualSearchParams.secondJumpSchema) && Intrinsics.areEqual(this.searchIdForSync, visualSearchParams.searchIdForSync) && Intrinsics.areEqual(this.outerBtm, visualSearchParams.outerBtm) && this.isSuggestMode == visualSearchParams.isSuggestMode && Intrinsics.areEqual(this.vSearchWordsExtra, visualSearchParams.vSearchWordsExtra) && Intrinsics.areEqual(this.searchKeyword, visualSearchParams.searchKeyword);
    }

    public int hashCode() {
        String str = this.enterFrom;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.enterFromSecond;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.enterFromThird;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.searchFrom;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.qrcodeEnterMethod;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.groupId;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.authorId;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.pageType;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Integer num = this.supportPublish;
        int iHashCode9 = (iHashCode8 + (num == null ? 0 : num.hashCode())) * 31;
        Float f = this.pageRatio;
        int iHashCode10 = (iHashCode9 + (f == null ? 0 : f.hashCode())) * 31;
        ScanHistory scanHistory = this.scanData;
        int iHashCode11 = (iHashCode10 + (scanHistory == null ? 0 : scanHistory.hashCode())) * 31;
        String str9 = this.tosUri;
        int iHashCode12 = (iHashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Integer num2 = this.showBg;
        int iHashCode13 = (iHashCode12 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.showSelector;
        int iHashCode14 = (iHashCode13 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Boolean bool = this.isPhotoShoot;
        int iHashCode15 = (iHashCode14 + (bool == null ? 0 : bool.hashCode())) * 31;
        SearchVTagInfo searchVTagInfo = this.searchVTag;
        int iHashCode16 = (iHashCode15 + (searchVTagInfo == null ? 0 : searchVTagInfo.hashCode())) * 31;
        String str10 = this.openSearchPage;
        int iHashCode17 = (iHashCode16 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Integer num4 = this.itemPlayTime;
        int iHashCode18 = (iHashCode17 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Long l = this.clickSearchAt;
        int iHashCode19 = (iHashCode18 + (l == null ? 0 : l.hashCode())) * 31;
        String str11 = this.picId;
        int iHashCode20 = (iHashCode19 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.picGuideId;
        int iHashCode21 = (iHashCode20 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.federationInfo;
        int iHashCode22 = (iHashCode21 + (str13 == null ? 0 : str13.hashCode())) * 31;
        Boolean bool2 = this.noPageRatio2;
        int iHashCode23 = (iHashCode22 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str14 = this.guideType;
        int iHashCode24 = (iHashCode23 + (str14 == null ? 0 : str14.hashCode())) * 31;
        HashMap<String, String> map = this.logMap;
        int iHashCode25 = (iHashCode24 + (map == null ? 0 : map.hashCode())) * 31;
        String str15 = this.logExtra;
        int iHashCode26 = (iHashCode25 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.scanType;
        int iHashCode27 = (iHashCode26 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.scanBalanceStatus;
        int iHashCode28 = (iHashCode27 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.mmobjectTag;
        int iHashCode29 = (iHashCode28 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.multiQueryWord;
        int iHashCode30 = (iHashCode29 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.multiQueryOriginalUrl;
        int iHashCode31 = (iHashCode30 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.multiQueryThumbnailUrl;
        int iHashCode32 = (iHashCode31 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.scanTabName;
        int iHashCode33 = (iHashCode32 + (str22 == null ? 0 : str22.hashCode())) * 31;
        String str23 = this.entranceTagName;
        int iHashCode34 = (iHashCode33 + (str23 == null ? 0 : str23.hashCode())) * 31;
        String str24 = this.pauseTagName;
        int iHashCode35 = (iHashCode34 + (str24 == null ? 0 : str24.hashCode())) * 31;
        String str25 = this.srcImageUri;
        int iHashCode36 = (iHashCode35 + (str25 == null ? 0 : str25.hashCode())) * 31;
        String str26 = this.isPicInflow;
        int iHashCode37 = (iHashCode36 + (str26 == null ? 0 : str26.hashCode())) * 31;
        String str27 = this.secondJumpSchema;
        int iHashCode38 = (iHashCode37 + (str27 == null ? 0 : str27.hashCode())) * 31;
        String str28 = this.searchIdForSync;
        int iHashCode39 = (iHashCode38 + (str28 == null ? 0 : str28.hashCode())) * 31;
        String str29 = this.outerBtm;
        int iHashCode40 = (((iHashCode39 + (str29 == null ? 0 : str29.hashCode())) * 31) + this.isSuggestMode) * 31;
        String str30 = this.vSearchWordsExtra;
        int iHashCode41 = (iHashCode40 + (str30 == null ? 0 : str30.hashCode())) * 31;
        String str31 = this.searchKeyword;
        return iHashCode41 + (str31 != null ? str31.hashCode() : 0);
    }

    public String toString() {
        return "VisualSearchParams(enterFrom=" + this.enterFrom + ", enterFromSecond=" + this.enterFromSecond + ", enterFromThird=" + this.enterFromThird + ", searchFrom=" + this.searchFrom + ", qrcodeEnterMethod=" + this.qrcodeEnterMethod + ", groupId=" + this.groupId + ", authorId=" + this.authorId + ", pageType=" + this.pageType + ", supportPublish=" + this.supportPublish + ", pageRatio=" + this.pageRatio + ", scanData=" + this.scanData + ", tosUri=" + this.tosUri + ", showBg=" + this.showBg + ", showSelector=" + this.showSelector + ", isPhotoShoot=" + this.isPhotoShoot + ", searchVTag=" + this.searchVTag + ", openSearchPage=" + this.openSearchPage + ", itemPlayTime=" + this.itemPlayTime + ", clickSearchAt=" + this.clickSearchAt + ", picId=" + this.picId + ", picGuideId=" + this.picGuideId + ", federationInfo=" + this.federationInfo + ", noPageRatio2=" + this.noPageRatio2 + ", guideType=" + this.guideType + ", logMap=" + this.logMap + ", logExtra=" + this.logExtra + ", scanType=" + this.scanType + ", scanBalanceStatus=" + this.scanBalanceStatus + ", mmobjectTag=" + this.mmobjectTag + ", multiQueryWord=" + this.multiQueryWord + ", multiQueryOriginalUrl=" + this.multiQueryOriginalUrl + ", multiQueryThumbnailUrl=" + this.multiQueryThumbnailUrl + ", scanTabName=" + this.scanTabName + ", entranceTagName=" + this.entranceTagName + ", pauseTagName=" + this.pauseTagName + ", srcImageUri=" + this.srcImageUri + ", isPicInflow=" + this.isPicInflow + ", secondJumpSchema=" + this.secondJumpSchema + ", searchIdForSync=" + this.searchIdForSync + ", outerBtm=" + this.outerBtm + ", isSuggestMode=" + this.isSuggestMode + ", vSearchWordsExtra=" + this.vSearchWordsExtra + ", searchKeyword=" + this.searchKeyword + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.enterFrom);
        dest.writeString(this.enterFromSecond);
        dest.writeString(this.enterFromThird);
        dest.writeString(this.searchFrom);
        dest.writeString(this.qrcodeEnterMethod);
        dest.writeString(this.groupId);
        dest.writeString(this.authorId);
        dest.writeString(this.pageType);
        Integer num = this.supportPublish;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Float f = this.pageRatio;
        if (f == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f.floatValue());
        }
        dest.writeParcelable(this.scanData, i);
        dest.writeString(this.tosUri);
        Integer num2 = this.showBg;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        Integer num3 = this.showSelector;
        if (num3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num3.intValue());
        }
        Boolean bool = this.isPhotoShoot;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeSerializable(this.searchVTag);
        dest.writeString(this.openSearchPage);
        Integer num4 = this.itemPlayTime;
        if (num4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num4.intValue());
        }
        Long l = this.clickSearchAt;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
        dest.writeString(this.picId);
        dest.writeString(this.picGuideId);
        dest.writeString(this.federationInfo);
        Boolean bool2 = this.noPageRatio2;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.guideType);
        HashMap<String, String> map = this.logMap;
        if (map == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(map.size());
            for (Map.Entry<String, String> entry : map.entrySet()) {
                dest.writeString(entry.getKey());
                dest.writeString(entry.getValue());
            }
        }
        dest.writeString(this.logExtra);
        dest.writeString(this.scanType);
        dest.writeString(this.scanBalanceStatus);
        dest.writeString(this.mmobjectTag);
        dest.writeString(this.multiQueryWord);
        dest.writeString(this.multiQueryOriginalUrl);
        dest.writeString(this.multiQueryThumbnailUrl);
        dest.writeString(this.scanTabName);
        dest.writeString(this.entranceTagName);
        dest.writeString(this.pauseTagName);
        dest.writeString(this.srcImageUri);
        dest.writeString(this.isPicInflow);
        dest.writeString(this.secondJumpSchema);
        dest.writeString(this.searchIdForSync);
        dest.writeString(this.outerBtm);
        dest.writeInt(this.isSuggestMode);
        dest.writeString(this.vSearchWordsExtra);
        dest.writeString(this.searchKeyword);
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final Long getClickSearchAt() {
        return this.clickSearchAt;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterFromSecond() {
        return this.enterFromSecond;
    }

    public final String getEnterFromThird() {
        return this.enterFromThird;
    }

    public final String getEntranceTagName() {
        return this.entranceTagName;
    }

    public final String getFederationInfo() {
        return this.federationInfo;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final String getGuideType() {
        return this.guideType;
    }

    public final Integer getItemPlayTime() {
        return this.itemPlayTime;
    }

    public final String getLogExtra() {
        return this.logExtra;
    }

    public final HashMap<String, String> getLogMap() {
        return this.logMap;
    }

    public final String getMmobjectTag() {
        return this.mmobjectTag;
    }

    public final String getMultiQueryOriginalUrl() {
        return this.multiQueryOriginalUrl;
    }

    public final String getMultiQueryThumbnailUrl() {
        return this.multiQueryThumbnailUrl;
    }

    public final String getMultiQueryWord() {
        return this.multiQueryWord;
    }

    public final Boolean getNoPageRatio2() {
        return this.noPageRatio2;
    }

    public final String getOpenSearchPage() {
        return this.openSearchPage;
    }

    public final String getOuterBtm() {
        return this.outerBtm;
    }

    public final Float getPageRatio() {
        return this.pageRatio;
    }

    public final String getPageType() {
        return this.pageType;
    }

    public final String getPauseTagName() {
        return this.pauseTagName;
    }

    public final String getPicGuideId() {
        return this.picGuideId;
    }

    public final String getPicId() {
        return this.picId;
    }

    public final String getQrcodeEnterMethod() {
        return this.qrcodeEnterMethod;
    }

    public final String getScanBalanceStatus() {
        return this.scanBalanceStatus;
    }

    public final ScanHistory getScanData() {
        return this.scanData;
    }

    public final String getScanTabName() {
        return this.scanTabName;
    }

    public final String getScanType() {
        return this.scanType;
    }

    public final String getSearchFrom() {
        return this.searchFrom;
    }

    public final String getSearchIdForSync() {
        return this.searchIdForSync;
    }

    public final String getSearchKeyword() {
        return this.searchKeyword;
    }

    public final SearchVTagInfo getSearchVTag() {
        return this.searchVTag;
    }

    public final String getSecondJumpSchema() {
        return this.secondJumpSchema;
    }

    public final Integer getShowBg() {
        return this.showBg;
    }

    public final Integer getShowSelector() {
        return this.showSelector;
    }

    public final String getSrcImageUri() {
        return this.srcImageUri;
    }

    public final Integer getSupportPublish() {
        return this.supportPublish;
    }

    public final String getTosUri() {
        return this.tosUri;
    }

    public final String getVSearchWordsExtra() {
        return this.vSearchWordsExtra;
    }

    public final Boolean isPhotoShoot() {
        return this.isPhotoShoot;
    }

    public final String isPicInflow() {
        return this.isPicInflow;
    }

    public final int isSuggestMode() {
        return this.isSuggestMode;
    }

    public VisualSearchParams() {
        this(null, null, null, null, null, null, null, "result", 0, Float.valueOf(-1.0f), null, null, 0, 0, Boolean.FALSE, null, null, 0, 0L, null, null, null, Boolean.FALSE, null, null, null, "scan", null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null);
    }

    public final void setAuthorId(String str) {
        this.authorId = str;
    }

    public final void setClickSearchAt(Long l) {
        this.clickSearchAt = l;
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setEnterFromSecond(String str) {
        this.enterFromSecond = str;
    }

    public final void setEnterFromThird(String str) {
        this.enterFromThird = str;
    }

    public final void setEntranceTagName(String str) {
        this.entranceTagName = str;
    }

    public final void setFederationInfo(String str) {
        this.federationInfo = str;
    }

    public final void setGroupId(String str) {
        this.groupId = str;
    }

    public final void setGuideType(String str) {
        this.guideType = str;
    }

    public final void setItemPlayTime(Integer num) {
        this.itemPlayTime = num;
    }

    public final void setLogExtra(String str) {
        this.logExtra = str;
    }

    public final void setLogMap(HashMap<String, String> map) {
        this.logMap = map;
    }

    public final void setMmobjectTag(String str) {
        this.mmobjectTag = str;
    }

    public final void setMultiQueryOriginalUrl(String str) {
        this.multiQueryOriginalUrl = str;
    }

    public final void setMultiQueryThumbnailUrl(String str) {
        this.multiQueryThumbnailUrl = str;
    }

    public final void setMultiQueryWord(String str) {
        this.multiQueryWord = str;
    }

    public final void setNoPageRatio2(Boolean bool) {
        this.noPageRatio2 = bool;
    }

    public final void setOpenSearchPage(String str) {
        this.openSearchPage = str;
    }

    public final void setOuterBtm(String str) {
        this.outerBtm = str;
    }

    public final void setPageRatio(Float f) {
        this.pageRatio = f;
    }

    public final void setPageType(String str) {
        this.pageType = str;
    }

    public final void setPauseTagName(String str) {
        this.pauseTagName = str;
    }

    public final void setPhotoShoot(Boolean bool) {
        this.isPhotoShoot = bool;
    }

    public final void setPicGuideId(String str) {
        this.picGuideId = str;
    }

    public final void setPicId(String str) {
        this.picId = str;
    }

    public final void setPicInflow(String str) {
        this.isPicInflow = str;
    }

    public final void setQrcodeEnterMethod(String str) {
        this.qrcodeEnterMethod = str;
    }

    public final void setScanBalanceStatus(String str) {
        this.scanBalanceStatus = str;
    }

    public final void setScanData(ScanHistory scanHistory) {
        this.scanData = scanHistory;
    }

    public final void setScanTabName(String str) {
        this.scanTabName = str;
    }

    public final void setScanType(String str) {
        this.scanType = str;
    }

    public final void setSearchFrom(String str) {
        this.searchFrom = str;
    }

    public final void setSearchIdForSync(String str) {
        this.searchIdForSync = str;
    }

    public final void setSearchKeyword(String str) {
        this.searchKeyword = str;
    }

    public final void setSearchVTag(SearchVTagInfo searchVTagInfo) {
        this.searchVTag = searchVTagInfo;
    }

    public final void setSecondJumpSchema(String str) {
        this.secondJumpSchema = str;
    }

    public final void setShowBg(Integer num) {
        this.showBg = num;
    }

    public final void setShowSelector(Integer num) {
        this.showSelector = num;
    }

    public final void setSrcImageUri(String str) {
        this.srcImageUri = str;
    }

    public final void setSuggestMode(int i) {
        this.isSuggestMode = i;
    }

    public final void setSupportPublish(Integer num) {
        this.supportPublish = num;
    }

    public final void setTosUri(String str) {
        this.tosUri = str;
    }

    public final void setVSearchWordsExtra(String str) {
        this.vSearchWordsExtra = str;
    }

    public VisualSearchParams(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Integer num, Float f, ScanHistory scanHistory, String str9, Integer num2, Integer num3, Boolean bool, SearchVTagInfo searchVTagInfo, String str10, Integer num4, Long l, String str11, String str12, String str13, Boolean bool2, String str14, HashMap<String, String> map, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, String str26, String str27, String str28, String str29, int i, String str30, String str31) {
        this.enterFrom = str;
        this.enterFromSecond = str2;
        this.enterFromThird = str3;
        this.searchFrom = str4;
        this.qrcodeEnterMethod = str5;
        this.groupId = str6;
        this.authorId = str7;
        this.pageType = str8;
        this.supportPublish = num;
        this.pageRatio = f;
        this.scanData = scanHistory;
        this.tosUri = str9;
        this.showBg = num2;
        this.showSelector = num3;
        this.isPhotoShoot = bool;
        this.searchVTag = searchVTagInfo;
        this.openSearchPage = str10;
        this.itemPlayTime = num4;
        this.clickSearchAt = l;
        this.picId = str11;
        this.picGuideId = str12;
        this.federationInfo = str13;
        this.noPageRatio2 = bool2;
        this.guideType = str14;
        this.logMap = map;
        this.logExtra = str15;
        this.scanType = str16;
        this.scanBalanceStatus = str17;
        this.mmobjectTag = str18;
        this.multiQueryWord = str19;
        this.multiQueryOriginalUrl = str20;
        this.multiQueryThumbnailUrl = str21;
        this.scanTabName = str22;
        this.entranceTagName = str23;
        this.pauseTagName = str24;
        this.srcImageUri = str25;
        this.isPicInflow = str26;
        this.secondJumpSchema = str27;
        this.searchIdForSync = str28;
        this.outerBtm = str29;
        this.isSuggestMode = i;
        this.vSearchWordsExtra = str30;
        this.searchKeyword = str31;
    }
}
