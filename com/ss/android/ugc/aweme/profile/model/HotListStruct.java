package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.utils.StringJsonAdapterFactory;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.HashMap;

/* loaded from: classes22.dex */
public class HotListStruct implements Serializable, Parcelable {
    public boolean canShowHotSpotLabel;

    @SerializedName("disable_display")
    public int disableDisplay;

    @SerializedName("disable_display_inner")
    public int disableDisplayInner;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    @JsonAdapter(StringJsonAdapterFactory.class)
    public HashMap<String, String> extra;

    @SerializedName("footer")
    public String footer;

    @SerializedName("group_id")
    public String groupId;

    @SerializedName("header")
    public String header;

    @SerializedName("hot_score")
    public int hotScore;

    @SerializedName("i18n_title")
    public String i18nTitle;

    @SerializedName("icon")
    public UrlModel icon;

    @SerializedName("image_url")
    public String imageUrl;
    public String keyword;

    @SerializedName("label")
    public int label;

    @SerializedName("pattern_type")
    public int patternType;

    @SerializedName("rank")
    public int rank;

    @SerializedName("schema")
    public String schema;

    @SerializedName("sentence")
    public String sentence;

    @SerializedName("sentence_group_id")
    public String sentenceGroupId;

    @SerializedName("sentence_id")
    public long sentenceId;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("type")
    public int type;

    @SerializedName("view_count")
    public int viewCount;
    public static final Parcelable.Creator<HotListStruct> CREATOR = new C445510HSg(HotListStruct.class);
    public static final ProtoAdapter<HotListStruct> ADAPTER = new ProtobufHotListStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.title);
        parcel.writeString(this.imageUrl);
        parcel.writeString(this.schema);
        parcel.writeInt(this.type);
        parcel.writeString(this.header);
        parcel.writeString(this.footer);
        parcel.writeInt(this.patternType);
        parcel.writeInt(this.rank);
        parcel.writeString(this.keyword);
        parcel.writeInt(this.viewCount);
        parcel.writeInt(this.hotScore);
        parcel.writeString(this.sentenceGroupId);
        parcel.writeString(this.sentence);
        parcel.writeLong(this.sentenceId);
        parcel.writeInt(this.label);
        parcel.writeMap(this.extra);
        parcel.writeString(this.i18nTitle);
        parcel.writeByte(this.canShowHotSpotLabel ? (byte) 1 : (byte) 0);
        parcel.writeString(this.groupId);
        parcel.writeParcelable(this.icon, i);
        parcel.writeInt(this.disableDisplay);
        parcel.writeInt(this.disableDisplayInner);
    }

    public HotListStruct() {
    }

    public HashMap<String, String> getExtra() {
        return this.extra;
    }

    public String getFooter() {
        return this.footer;
    }

    public String getHeader() {
        return this.header;
    }

    public int getHotScore() {
        return this.hotScore;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public String getKeyword() {
        return this.keyword;
    }

    public int getLabel() {
        return this.label;
    }

    public int getPatternType() {
        return this.patternType;
    }

    public int getRank() {
        return this.rank;
    }

    public String getSchema() {
        return this.schema;
    }

    public String getSentence() {
        return this.sentence;
    }

    public String getSentenceGroupId() {
        return this.sentenceGroupId;
    }

    public String getTitile() {
        return this.title;
    }

    public int getType() {
        return this.type;
    }

    public int getViewCount() {
        return this.viewCount;
    }

    public boolean isCanShowHotSpotLabel() {
        return this.canShowHotSpotLabel;
    }

    public Long getSentenceId() {
        return Long.valueOf(this.sentenceId);
    }

    public boolean useSimplePattern() {
        if (this.patternType == 1) {
            return true;
        }
        return false;
    }

    public boolean isLocalHot() {
        if (this.type == 9) {
            return true;
        }
        return false;
    }

    public String getHotSpotWord() {
        if (!TextUtils.isEmpty(this.keyword)) {
            return this.keyword;
        }
        if (this.type == 12) {
            String queryParameter = Uri.parse(this.schema).getQueryParameter("keyword");
            this.keyword = queryParameter;
            return queryParameter;
        }
        return this.title;
    }

    public void setCanShowHotSpotLabel(boolean z) {
        this.canShowHotSpotLabel = z;
    }

    public void setExtra(HashMap<String, String> map) {
        this.extra = map;
    }

    public void setFooter(String str) {
        this.footer = str;
    }

    public void setHeader(String str) {
        this.header = str;
    }

    public void setHotScore(int i) {
        this.hotScore = i;
    }

    public void setImageUrl(String str) {
        this.imageUrl = str;
    }

    public void setKeyword(String str) {
        this.keyword = str;
    }

    public void setLabel(int i) {
        this.label = i;
    }

    public void setPatternType(int i) {
        this.patternType = i;
    }

    public void setRank(int i) {
        this.rank = i;
    }

    public void setSchema(String str) {
        this.schema = str;
    }

    public void setSentence(String str) {
        this.sentence = str;
    }

    public void setSentenceGroupId(String str) {
        this.sentenceGroupId = str;
    }

    public void setTitile(String str) {
        this.title = str;
    }

    public void setType(int i) {
        this.type = i;
    }

    public void setViewCount(int i) {
        this.viewCount = i;
    }

    public void setSentenceId(Long l) {
        this.sentenceId = l.longValue();
    }

    public HotListStruct(Parcel parcel) {
        boolean z;
        this.title = parcel.readString();
        this.imageUrl = parcel.readString();
        this.schema = parcel.readString();
        this.type = parcel.readInt();
        this.header = parcel.readString();
        this.footer = parcel.readString();
        this.patternType = parcel.readInt();
        this.rank = parcel.readInt();
        this.keyword = parcel.readString();
        this.viewCount = parcel.readInt();
        this.hotScore = parcel.readInt();
        this.sentenceGroupId = parcel.readString();
        this.sentence = parcel.readString();
        this.sentenceId = parcel.readLong();
        this.label = parcel.readInt();
        this.extra = parcel.readHashMap(HotListStruct.class.getClassLoader());
        this.i18nTitle = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.canShowHotSpotLabel = z;
        this.groupId = parcel.readString();
        this.icon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.disableDisplay = parcel.readInt();
        this.disableDisplayInner = parcel.readInt();
    }
}
