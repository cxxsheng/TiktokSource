package com.ss.android.ugc.aweme.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import java.io.Serializable;
import java.util.HashMap;

/* loaded from: classes18.dex */
public class TextExtraStruct implements Parcelable, Serializable, Cloneable {
    public static final int TYPE_MUSIC = 6;

    @SerializedName("at_user_type")
    public String atUserType;

    @SerializedName("aweme_id")
    public String awemeId;

    @SerializedName("baike_float_page_schema")
    public String baikeFloatPageSchema;

    @SerializedName("baike_search_extra_param")
    public String baikeSearchExtraParam;

    @SerializedName("baike_search_text")
    public String baikeSearchText;
    public boolean boldText;

    @SerializedName("brand_status")
    public int brandStatus;

    @SerializedName("caption_end")
    public int captionEnd;

    @SerializedName("caption_start")
    public int captionStart;

    @SerializedName("hashtag_id")
    public String cid;

    @SerializedName("color")
    public int color;

    @SerializedName("conv_ticket")
    public String convTicket;

    @SerializedName("conversation_id")
    public String conversationId;
    public Object customSpan;

    @SerializedName("custom_span_size")
    public int customSpanSize;

    @SerializedName("is_hide_icon")
    public boolean customizeCanHideIcon;

    @SerializedName("icon_horizontal_position")
    public int customizeIconHorizontalPosition;

    @SerializedName("icon_length")
    public int customizeIconLength;

    @SerializedName("icon_url_dark")
    public String customizeIconUrlDark;

    @SerializedName("icon_url_light")
    public String customizeIconUrlLight;

    @SerializedName("icon_vertical_position")
    public int customizeIconVerticalPosition;

    @SerializedName("customize_rich_text")
    public String customizeRichText;

    @SerializedName("text_color_dark")
    public String customizeTextColorDark;

    @SerializedName("text_color_light")
    public String customizeTextColorLight;

    @SerializedName("end")
    public int end;
    public HashMap<String, Object> extraParams;

    @SerializedName("hashtag_name")
    public String hashTagName;

    @SerializedName("hashTagName")
    public String hashtagname;

    @SerializedName("hotspot_text")
    public String hotspotText;
    public boolean indexModified;
    public boolean insertedLocally;

    @SerializedName("inspire_id")
    public String inspireId;
    public boolean isClickable = true;

    @SerializedName("is_commerce")
    public boolean isCommerce;

    @SerializedName("link")
    public String link;

    @SerializedName("live_data")
    public String liveData;

    @SerializedName("fans_lucky_draw_id")
    public String lotteryId;

    @SerializedName("sec_uid")
    public String mSecUid;
    public String mentionMethod;

    @SerializedName("music_id")
    public long musicId;

    @SerializedName("open_url")
    public String openUrl;

    @SerializedName("related_sentence")
    public String relatedSentence;
    public String schema;

    @SerializedName("search_entity_id")
    public String searchEntityId;

    @SerializedName("search_extra")
    public String searchExtra;

    @SerializedName("search_hide_words")
    public int searchHideWords;

    @SerializedName("search_query_id")
    public String searchQueryId;

    @SerializedName("search_rank")
    public int searchRank;

    @SerializedName("search_text")
    public String searchText;

    @SerializedName("sentence_id")
    public String sentenceId;

    @SerializedName("star_atlas_tag")
    public boolean starAtlasTag;

    @SerializedName("start")
    public int start;

    @SerializedName("sticker_id")
    public String stickerId;

    @SerializedName("sticker_source")
    public int stickerSource;

    @SerializedName("sticker_url")
    public UrlModel stickerUrl;

    @SerializedName("sub_type")
    public int subType;

    @SerializedName("tag_mention_need_fold")
    public int tagMentionNeedFold;

    @SerializedName("type")
    public int type;

    @SerializedName("user_follow_status")
    public int userFollowStatus;

    @SerializedName("user_id")
    public String userId;
    public static final Parcelable.Creator<TextExtraStruct> CREATOR = new Parcelable.Creator<TextExtraStruct>() { // from class: X.0drw
        @Override // android.os.Parcelable.Creator
        public final TextExtraStruct[] newArray(int i) {
            return new TextExtraStruct[i];
        }

        @Override // android.os.Parcelable.Creator
        public final TextExtraStruct createFromParcel(Parcel parcel) {
            return new TextExtraStruct(parcel);
        }
    };
    public static final ProtoAdapter<TextExtraStruct> ADAPTER = new ProtobufTextExtraStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAtUserType() {
        return this.atUserType;
    }

    public String getAwemeId() {
        return this.awemeId;
    }

    public String getBaikeFloatPageSchema() {
        return this.baikeFloatPageSchema;
    }

    public String getBaikeSearchExtraParam() {
        return this.baikeSearchExtraParam;
    }

    public String getBaikeSearchText() {
        return this.baikeSearchText;
    }

    public int getCaptionEnd() {
        return this.captionEnd;
    }

    public int getCaptionStart() {
        return this.captionStart;
    }

    public String getCid() {
        return this.cid;
    }

    public int getColor() {
        return this.color;
    }

    public String getConvTicket() {
        return this.convTicket;
    }

    public String getConversationId() {
        return this.conversationId;
    }

    public Object getCustomSpan() {
        return this.customSpan;
    }

    public int getCustomSpanSize() {
        return this.customSpanSize;
    }

    @SerializedName("")
    public boolean getCustomizeCanHideIcon() {
        return this.customizeCanHideIcon;
    }

    public int getCustomizeIconHorizontalPosition() {
        return this.customizeIconHorizontalPosition;
    }

    public int getCustomizeIconLength() {
        return this.customizeIconLength;
    }

    public String getCustomizeIconUrlDark() {
        return this.customizeIconUrlDark;
    }

    public String getCustomizeIconUrlLight() {
        return this.customizeIconUrlLight;
    }

    public int getCustomizeIconVerticalPosition() {
        return this.customizeIconVerticalPosition;
    }

    public String getCustomizeRichText() {
        return this.customizeRichText;
    }

    public String getCustomizeTextColorDark() {
        return this.customizeTextColorDark;
    }

    public String getCustomizeTextColorLight() {
        return this.customizeTextColorLight;
    }

    public int getEnd() {
        return this.end;
    }

    public String getHashTagName() {
        return this.hashTagName;
    }

    public String getLink() {
        return this.link;
    }

    public String getLiveData() {
        return this.liveData;
    }

    public String getLotteryId() {
        return this.lotteryId;
    }

    public String getMentionMethod() {
        return this.mentionMethod;
    }

    public long getMusicId() {
        return this.musicId;
    }

    public String getSchema() {
        return this.schema;
    }

    public String getSearchEntityId() {
        return this.searchEntityId;
    }

    public String getSearchExtra() {
        return this.searchExtra;
    }

    public int getSearchHideWords() {
        return this.searchHideWords;
    }

    public String getSearchQueryId() {
        return this.searchQueryId;
    }

    public int getSearchRank() {
        return this.searchRank;
    }

    public String getSearchText() {
        return this.searchText;
    }

    public String getSecUid() {
        return this.mSecUid;
    }

    public int getStart() {
        return this.start;
    }

    public String getStickerId() {
        return this.stickerId;
    }

    public int getStickerSource() {
        return this.stickerSource;
    }

    public UrlModel getStickerUrl() {
        return this.stickerUrl;
    }

    public int getSubtype() {
        return this.subType;
    }

    public int getType() {
        return this.type;
    }

    public int getUserFollowStatus() {
        return this.userFollowStatus;
    }

    public String getUserId() {
        return this.userId;
    }

    public boolean isBoldText() {
        return this.boldText;
    }

    public boolean isClickable() {
        return this.isClickable;
    }

    public boolean isCommerce() {
        return this.isCommerce;
    }

    public boolean isIndexModified() {
        return this.indexModified;
    }

    public boolean isInsertedLocally() {
        return this.insertedLocally;
    }

    public boolean isStarAtlasTag() {
        return this.starAtlasTag;
    }

    public TextExtraStruct() {
    }

    public boolean isHideSearchWords() {
        if (getSearchHideWords() == 1) {
            return true;
        }
        return false;
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public TextExtraStruct m943clone() {
        try {
            return (TextExtraStruct) super.clone();
        } catch (CloneNotSupportedException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mo.tex49", "clo1", "java/lang/CloneNotSupportedException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        String str = this.userId;
        int iHashCode3 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = ((iHashCode * 31) + this.type + this.subType) * 31;
        String str2 = this.atUserType;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        String str3 = this.hashTagName;
        if (str3 != null) {
            iHashCode3 = str3.hashCode();
        }
        return i2 + iHashCode3;
    }

    public void setAtUserType(String str) {
        this.atUserType = str;
    }

    public void setAwemeId(String str) {
        this.awemeId = str;
    }

    public void setBaikeSearchText(String str) {
        this.baikeSearchText = str;
    }

    public void setBoldText(boolean z) {
        this.boldText = z;
    }

    public void setCaptionEnd(int i) {
        this.captionEnd = i;
    }

    public void setCaptionStart(int i) {
        this.captionStart = i;
    }

    public void setCid(String str) {
        this.cid = str;
    }

    public void setClickable(boolean z) {
        this.isClickable = z;
    }

    public void setColor(int i) {
        this.color = i;
    }

    public void setCommerce(boolean z) {
        this.isCommerce = z;
    }

    public void setConvTicket(String str) {
        this.convTicket = str;
    }

    public void setConversationId(String str) {
        this.conversationId = str;
    }

    public void setCustomSpan(Object obj) {
        this.customSpan = obj;
    }

    public void setCustomSpanSize(int i) {
        this.customSpanSize = i;
    }

    public void setCustomizeCanHideIcon(boolean z) {
        this.customizeCanHideIcon = z;
    }

    public void setCustomizeIconHorizontalPosition(int i) {
        this.customizeIconHorizontalPosition = i;
    }

    public void setCustomizeIconLength(int i) {
        this.customizeIconLength = i;
    }

    public void setCustomizeIconUrlDark(String str) {
        this.customizeIconUrlDark = str;
    }

    public void setCustomizeIconVerticalPosition(int i) {
        this.customizeIconVerticalPosition = i;
    }

    public void setCustomizeRichText(String str) {
        this.customizeRichText = str;
    }

    public void setCustomizeTextColorDark(String str) {
        this.customizeTextColorDark = str;
    }

    public void setCustomizeTextColorLight(String str) {
        this.customizeTextColorLight = str;
    }

    public void setEnd(int i) {
        this.end = i;
    }

    public void setHashTagName(String str) {
        this.hashTagName = str;
    }

    public void setIndexModified(boolean z) {
        this.indexModified = z;
    }

    public void setInsertedLocally(boolean z) {
        this.insertedLocally = z;
    }

    public void setLink(String str) {
        this.link = str;
    }

    public void setLotteryId(String str) {
        this.lotteryId = str;
    }

    public void setMentionMethod(String str) {
        this.mentionMethod = str;
    }

    public void setMusicId(long j) {
        this.musicId = j;
    }

    public void setSchema(String str) {
        this.schema = str;
    }

    public void setSearchExtra(String str) {
        this.searchExtra = str;
    }

    public void setSearchHideWords(int i) {
        this.searchHideWords = i;
    }

    public void setSearchQueryId(String str) {
        this.searchQueryId = str;
    }

    public void setSearchRank(int i) {
        this.searchRank = i;
    }

    public void setSearchText(String str) {
        this.searchText = str;
    }

    public void setSecUid(String str) {
        this.mSecUid = str;
    }

    public void setStarAtlasTag(boolean z) {
        this.starAtlasTag = z;
    }

    public void setStart(int i) {
        this.start = i;
    }

    public void setStickerId(String str) {
        this.stickerId = str;
    }

    public void setStickerSource(int i) {
        this.stickerSource = i;
    }

    public void setStickerUrl(UrlModel urlModel) {
        this.stickerUrl = urlModel;
    }

    public void setSubType(int i) {
        this.subType = i;
    }

    public void setType(int i) {
        this.type = i;
    }

    public void setTypeCustomizeRichText(String str) {
        this.customizeIconUrlLight = str;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public void setUserUserFollowStatus(int i) {
        this.userFollowStatus = i;
    }

    public TextExtraStruct(Parcel parcel) {
        this.start = parcel.readInt();
        this.end = parcel.readInt();
        this.userId = parcel.readString();
        this.mSecUid = parcel.readString();
        this.type = parcel.readInt();
        this.atUserType = parcel.readString();
        this.hashTagName = parcel.readString();
        this.awemeId = parcel.readString();
        this.schema = parcel.readString();
        this.subType = parcel.readInt();
        this.musicId = parcel.readLong();
        this.userFollowStatus = parcel.readInt();
        this.searchText = parcel.readString();
        this.searchQueryId = parcel.readString();
        this.searchHideWords = parcel.readInt();
        this.searchExtra = parcel.readString();
        this.hotspotText = parcel.readString();
        this.sentenceId = parcel.readString();
        this.conversationId = parcel.readString();
        this.convTicket = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextExtraStruct)) {
            return false;
        }
        TextExtraStruct textExtraStruct = (TextExtraStruct) obj;
        if (this.type != textExtraStruct.type || this.subType != textExtraStruct.subType) {
            return false;
        }
        String str = this.userId;
        if (str != null) {
            if (!str.equals(textExtraStruct.userId)) {
                return false;
            }
        } else if (textExtraStruct.userId != null) {
            return false;
        }
        if (!TextUtils.equals(this.hashTagName, textExtraStruct.hashTagName)) {
            return false;
        }
        String str2 = this.searchQueryId;
        if (str2 != null && str2.equals(textExtraStruct.searchQueryId)) {
            return false;
        }
        String str3 = this.atUserType;
        String str4 = textExtraStruct.atUserType;
        if (str3 != null) {
            return str3.equals(str4);
        }
        if (str4 == null) {
            return true;
        }
        return false;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.start);
        parcel.writeInt(this.end);
        parcel.writeString(this.userId);
        parcel.writeString(this.mSecUid);
        parcel.writeInt(this.type);
        parcel.writeString(this.atUserType);
        parcel.writeString(this.hashTagName);
        parcel.writeString(this.awemeId);
        parcel.writeString(this.schema);
        parcel.writeInt(this.subType);
        parcel.writeLong(this.musicId);
        parcel.writeInt(this.userFollowStatus);
        parcel.writeString(this.searchText);
        parcel.writeString(this.searchQueryId);
        parcel.writeInt(this.searchHideWords);
        parcel.writeString(this.searchExtra);
        parcel.writeString(this.hotspotText);
        parcel.writeString(this.sentenceId);
        parcel.writeString(this.conversationId);
        parcel.writeString(this.convTicket);
    }
}
