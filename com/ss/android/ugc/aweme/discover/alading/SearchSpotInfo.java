package com.ss.android.ugc.aweme.discover.alading;

import X.C0YDI;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchSpotInfo implements Serializable {
    public static final C0YDI Companion = new Object() { // from class: X.0YDI
    };

    @SerializedName("badge_header")
    public String badgeHeader;

    @SerializedName("card_style")
    public int cardStyle;

    @SerializedName("digg_count")
    public long diggCount;

    @SerializedName("doc_id")
    public String docId;

    @SerializedName("gray_font_color")
    public boolean grayFontColor;

    @SerializedName("header")
    public String header;

    @SerializedName("hot_value")
    public long hotValue;

    @SerializedName("icon")
    public UrlModel icon;

    @SerializedName("icon_light")
    public UrlModel iconLight;

    @SerializedName("is_commerce")
    public boolean isAd;

    @SerializedName("list_schema")
    public String listSchema;

    @SerializedName("list_title")
    public String listTitle;

    @SerializedName("live_count")
    public long liveCount;

    @SerializedName("rank")
    public int rank;

    @SerializedName("schema")
    public String schema;

    @SerializedName("sentence")
    public String sentence = "";

    @SerializedName("sentence_id")
    public String sentenceId = "";

    @SerializedName("type")
    public int type;

    @SerializedName("update_time")
    public long updateTime;

    @SerializedName("video_count")
    public long videoCount;

    public final String getBadgeHeader() {
        return this.badgeHeader;
    }

    public final int getCardStyle() {
        return this.cardStyle;
    }

    public final long getDiggCount() {
        return this.diggCount;
    }

    public final String getDocId() {
        return this.docId;
    }

    public final boolean getGrayFontColor() {
        return this.grayFontColor;
    }

    public final String getHeader() {
        return this.header;
    }

    public final long getHotValue() {
        return this.hotValue;
    }

    public final UrlModel getIcon() {
        return this.icon;
    }

    public final UrlModel getIconLight() {
        return this.iconLight;
    }

    public final String getListSchema() {
        return this.listSchema;
    }

    public final String getListTitle() {
        return this.listTitle;
    }

    public final long getLiveCount() {
        return this.liveCount;
    }

    public final int getRank() {
        return this.rank;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getSentence() {
        return this.sentence;
    }

    public final String getSentenceId() {
        return this.sentenceId;
    }

    public final int getType() {
        return this.type;
    }

    public final long getUpdateTime() {
        return this.updateTime;
    }

    public final long getVideoCount() {
        return this.videoCount;
    }

    public final boolean isAd() {
        return this.isAd;
    }

    public final boolean inWeakStyle() {
        if (this.cardStyle == 1) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int i;
        String str = this.sentence;
        int iHashCode4 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        long j = this.hotValue;
        int i2 = ((((((((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.rank) * 31) + this.cardStyle) * 31) + this.type) * 31;
        long j2 = this.videoCount;
        int i3 = (i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.diggCount;
        int i4 = (i3 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.updateTime;
        int i5 = (i4 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        String str2 = this.docId;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i6 = (i5 + iHashCode2) * 31;
        String str3 = this.schema;
        if (str3 != null) {
            iHashCode3 = str3.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i7 = (i6 + iHashCode3) * 31;
        if (this.isAd) {
            i = 1231;
        } else {
            i = 1237;
        }
        int i8 = (i7 + i) * 31;
        String str4 = this.header;
        if (str4 != null) {
            iHashCode4 = str4.hashCode();
        }
        return i8 + iHashCode4;
    }

    public final void setAd(boolean z) {
        this.isAd = z;
    }

    public final void setBadgeHeader(String str) {
        this.badgeHeader = str;
    }

    public final void setCardStyle(int i) {
        this.cardStyle = i;
    }

    public final void setDiggCount(long j) {
        this.diggCount = j;
    }

    public final void setDocId(String str) {
        this.docId = str;
    }

    public final void setGrayFontColor(boolean z) {
        this.grayFontColor = z;
    }

    public final void setHeader(String str) {
        this.header = str;
    }

    public final void setHotValue(long j) {
        this.hotValue = j;
    }

    public final void setIcon(UrlModel urlModel) {
        this.icon = urlModel;
    }

    public final void setIconLight(UrlModel urlModel) {
        this.iconLight = urlModel;
    }

    public final void setListSchema(String str) {
        this.listSchema = str;
    }

    public final void setListTitle(String str) {
        this.listTitle = str;
    }

    public final void setLiveCount(long j) {
        this.liveCount = j;
    }

    public final void setRank(int i) {
        this.rank = i;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setSentence(String str) {
        this.sentence = str;
    }

    public final void setSentenceId(String str) {
        this.sentenceId = str;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void setUpdateTime(long j) {
        this.updateTime = j;
    }

    public final void setVideoCount(long j) {
        this.videoCount = j;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(SearchSpotInfo.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.alading.SearchSpotInfo");
        SearchSpotInfo searchSpotInfo = (SearchSpotInfo) obj;
        if (Intrinsics.areEqual(this.sentence, searchSpotInfo.sentence) && this.hotValue == searchSpotInfo.hotValue && this.rank == searchSpotInfo.rank && this.cardStyle == searchSpotInfo.cardStyle && this.type == searchSpotInfo.type && this.videoCount == searchSpotInfo.videoCount && this.diggCount == searchSpotInfo.diggCount && this.updateTime == searchSpotInfo.updateTime && Intrinsics.areEqual(this.docId, searchSpotInfo.docId) && Intrinsics.areEqual(this.schema, searchSpotInfo.schema) && this.isAd == searchSpotInfo.isAd && Intrinsics.areEqual(this.header, searchSpotInfo.header)) {
            return true;
        }
        return false;
    }
}
