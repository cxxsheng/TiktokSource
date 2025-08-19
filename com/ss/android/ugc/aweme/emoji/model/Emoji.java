package com.ss.android.ugc.aweme.emoji.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes29.dex */
public class Emoji implements Serializable, Parcelable {
    public static final Parcelable.Creator<Emoji> CREATOR = new C445510HSg(Emoji.class);

    @SerializedName("activity_scene")
    public String activityScene;

    @SerializedName("animate_type")
    public String animateType;

    @SerializedName("animate_url")
    public UrlModel animateUrl;

    @SerializedName("author")
    public Author author;

    @SerializedName("origin_author_id")
    public String authorId;

    @SerializedName("author_sec_uid")
    public String authorSecUid;

    @SerializedName("danmaku_id")
    public String danmakuId;

    @SerializedName("danmaku_text")
    public String danmakuText;

    @SerializedName("display_name")
    public String displayName;

    @SerializedName("display_name_lang")
    public HashMap<String, String> displayNameLangs;

    @SerializedName("status")
    public int elfEmojiStatus;
    public String emojiFromTab;
    public int emojiType;

    @SerializedName("height")
    public int height;

    @SerializedName("hide")
    public Boolean hide;

    @SerializedName("hint_content")
    public String hintContent;

    @SerializedName("id")
    public long id;

    @SerializedName("id_str")
    public String idStr;

    @SerializedName("static_url_list")
    public List<IDUrlModel> idUrlModelList;

    @SerializedName("joker_sticker_id")
    public String jokerId;

    @SerializedName("log_pb")
    public LogPbBean mLogPb;

    @SerializedName("hash")
    public String md5;

    @SerializedName("resource_type")
    public int resourceType;

    @SerializedName("origin_package_id")
    public long resourcesId;
    public String searchKeyword;

    @SerializedName("single_hey_can_id")
    public String singleHeyCanId;

    @SerializedName("source_desc")
    public String sourceDesc;

    @SerializedName("source_schema")
    public String sourceSchema;

    @SerializedName("static_type")
    public String staticType;

    @SerializedName("static_url")
    public UrlModel staticUrl;

    @SerializedName("sticker_info_source")
    public String stickerInfoSource;

    @SerializedName("sticker_quick_reply")
    public List<StickerQuickReply> stickerQuickReplyList;

    @SerializedName("sticker_type")
    public int stickerType;

    @SerializedName("version")
    public String version;

    @SerializedName("video_id")
    public String videoId;

    @SerializedName("width")
    public int width;

    public static boolean isDanmuEmoji(int i) {
        return i == 22;
    }

    public static boolean isInteractiveEmojiType(int i) {
        return i == 2;
    }

    public static boolean isPermanentSpecialEmojiType(int i) {
        return i == 4 || i == 5;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        byte b;
        parcel.writeString(this.videoId);
        parcel.writeLong(this.id);
        parcel.writeString(this.idStr);
        parcel.writeParcelable(this.animateUrl, i);
        parcel.writeParcelable(this.staticUrl, i);
        parcel.writeTypedList(this.idUrlModelList);
        parcel.writeString(this.animateType);
        parcel.writeString(this.staticType);
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
        parcel.writeString(this.displayName);
        parcel.writeLong(this.resourcesId);
        parcel.writeString(this.jokerId);
        parcel.writeInt(this.stickerType);
        parcel.writeString(this.version);
        parcel.writeInt(this.elfEmojiStatus);
        parcel.writeMap(this.displayNameLangs);
        parcel.writeParcelable(this.mLogPb, i);
        parcel.writeString(this.md5);
        parcel.writeString(this.stickerInfoSource);
        parcel.writeInt(this.resourceType);
        parcel.writeString(this.authorId);
        parcel.writeString(this.authorSecUid);
        parcel.writeParcelable(this.author, i);
        if (this.hide == null) {
            b = 0;
        } else {
            parcel.writeByte((byte) 1);
            b = this.hide.booleanValue() ? (byte) 1 : (byte) 0;
        }
        parcel.writeByte(b);
        parcel.writeString(this.singleHeyCanId);
        parcel.writeString(this.sourceDesc);
        parcel.writeString(this.sourceSchema);
        parcel.writeString(this.activityScene);
        parcel.writeString(this.hintContent);
        parcel.writeString(this.danmakuText);
        parcel.writeString(this.danmakuId);
        parcel.writeString(this.searchKeyword);
        parcel.writeTypedList(this.stickerQuickReplyList);
        parcel.writeInt(this.emojiType);
        parcel.writeString(this.emojiFromTab);
    }

    public String getActivityScene() {
        return this.activityScene;
    }

    public String getAnimateType() {
        return this.animateType;
    }

    public UrlModel getAnimateUrl() {
        return this.animateUrl;
    }

    public Author getAuthor() {
        return this.author;
    }

    public String getAuthorId() {
        return this.authorId;
    }

    public String getAuthorSecUid() {
        return this.authorSecUid;
    }

    public String getDanmakuId() {
        return this.danmakuId;
    }

    public String getDanmakuText() {
        return this.danmakuText;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public HashMap<String, String> getDisplayNameLangs() {
        return this.displayNameLangs;
    }

    public int getElfEmojiStatus() {
        return this.elfEmojiStatus;
    }

    public String getEmojiFromTab() {
        return this.emojiFromTab;
    }

    public int getEmojiType() {
        return this.emojiType;
    }

    public int getHeight() {
        return this.height;
    }

    public String getHintContent() {
        return this.hintContent;
    }

    public long getId() {
        return this.id;
    }

    public String getIdStr() {
        return this.idStr;
    }

    public String getJokerId() {
        return this.jokerId;
    }

    public LogPbBean getLogPb() {
        return this.mLogPb;
    }

    public String getMd5() {
        return this.md5;
    }

    public int getResourceType() {
        return this.resourceType;
    }

    public long getResourcesId() {
        return this.resourcesId;
    }

    public String getSearchKeyword() {
        return this.searchKeyword;
    }

    public String getSingleHeyCanId() {
        return this.singleHeyCanId;
    }

    public String getSourceDesc() {
        return this.sourceDesc;
    }

    public String getSourceSchema() {
        return this.sourceSchema;
    }

    public String getStaticType() {
        return this.staticType;
    }

    public UrlModel getStaticUrl() {
        return this.staticUrl;
    }

    public List<IDUrlModel> getStaticUrlList() {
        return this.idUrlModelList;
    }

    public String getStickerInfoSource() {
        return this.stickerInfoSource;
    }

    public List<StickerQuickReply> getStickerQuickReplyList() {
        return this.stickerQuickReplyList;
    }

    public int getStickerType() {
        return this.stickerType;
    }

    public String getVersion() {
        return this.version;
    }

    public String getVideoId() {
        return this.videoId;
    }

    public int getWidth() {
        return this.width;
    }

    public Boolean isHide() {
        return this.hide;
    }

    public boolean isInteractiveEmojiType() {
        return isInteractiveEmojiType(this.resourceType);
    }

    public boolean isPermanentSpecialEmojiType() {
        return isPermanentSpecialEmojiType(this.resourceType);
    }

    public boolean isSpecialEmojiType() {
        return isSpecialEmojiType(this.resourceType);
    }

    public Emoji() {
        this.sourceSchema = "";
        this.activityScene = "";
        this.hintContent = "";
        this.danmakuText = "";
        this.danmakuId = "";
    }

    public boolean isInteractiveEmoji() {
        if (this.stickerType == 12) {
            return true;
        }
        return false;
    }

    public boolean isPackEmoji() {
        if (this.resourceType == 3) {
            return true;
        }
        return false;
    }

    public boolean isRandomResultEmojiType() {
        if (this.resourceType == 5) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.id), this.displayName});
    }

    public void setActivityScene(String str) {
        this.activityScene = str;
    }

    public void setAnimateType(String str) {
        this.animateType = str;
    }

    public void setAnimateUrl(UrlModel urlModel) {
        this.animateUrl = urlModel;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    public void setAuthorId(String str) {
        this.authorId = str;
    }

    public void setAuthorSecUid(String str) {
        this.authorSecUid = str;
    }

    public void setDanmakuId(String str) {
        this.danmakuId = str;
    }

    public void setDanmakuText(String str) {
        this.danmakuText = str;
    }

    public void setDisplayName(String str) {
        this.displayName = str;
    }

    public void setDisplayNameLangs(HashMap<String, String> map) {
        this.displayNameLangs = map;
    }

    public void setElfEmojiStatus(int i) {
        this.elfEmojiStatus = i;
    }

    public void setEmojiFromTab(String str) {
        this.emojiFromTab = str;
    }

    public void setEmojiType(int i) {
        this.emojiType = i;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public void setHide(Boolean bool) {
        this.hide = bool;
    }

    public void setHintContent(String str) {
        this.hintContent = str;
    }

    public void setId(long j) {
        this.id = j;
    }

    public void setJokerId(String str) {
        this.jokerId = str;
    }

    public void setLogPb(LogPbBean logPbBean) {
        this.mLogPb = logPbBean;
    }

    public void setMd5(String str) {
        this.md5 = str;
    }

    public void setResourceType(int i) {
        this.resourceType = i;
    }

    public void setResourcesId(long j) {
        this.resourcesId = j;
    }

    public void setSearchKeyword(String str) {
        this.searchKeyword = str;
    }

    public void setSingleHeyCanId(String str) {
        this.singleHeyCanId = str;
    }

    public void setSourceDesc(String str) {
        this.sourceDesc = str;
    }

    public void setSourceSchema(String str) {
        this.sourceSchema = str;
    }

    public void setStaticType(String str) {
        this.staticType = str;
    }

    public void setStaticUrl(UrlModel urlModel) {
        this.staticUrl = urlModel;
    }

    public void setStaticUrlList(List<IDUrlModel> list) {
        this.idUrlModelList = list;
    }

    public void setStickerInfoSource(String str) {
        this.stickerInfoSource = str;
    }

    public void setStickerQuickReplyList(List<StickerQuickReply> list) {
        this.stickerQuickReplyList = list;
    }

    public void setStickerType(int i) {
        this.stickerType = i;
    }

    public void setVersion(String str) {
        this.version = str;
    }

    public void setVideoId(String str) {
        this.videoId = str;
    }

    public void setWidth(int i) {
        this.width = i;
    }

    public boolean isSameContent(Emoji emoji) {
        return equals(emoji);
    }

    public static boolean isSpecialEmojiType(int i) {
        if (!isInteractiveEmojiType(i) && !isPermanentSpecialEmojiType(i)) {
            return false;
        }
        return true;
    }

    public boolean isSameItem(Emoji emoji) {
        if (emoji == null || this.id != emoji.id) {
            return false;
        }
        return true;
    }

    public boolean sameByMd5(String str) {
        String str2 = this.md5;
        if (str2 != null && !str2.isEmpty()) {
            return this.md5.equals(str);
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Emoji)) {
            return false;
        }
        Emoji emoji = (Emoji) obj;
        long j = emoji.id;
        if ((j <= 0 || j != this.id) && (emoji.getAnimateUrl() == null || getAnimateUrl() == null || !TextUtils.equals(emoji.getAnimateUrl().getUri(), this.animateUrl.getUri()))) {
            return false;
        }
        return true;
    }

    public Emoji(Parcel parcel) {
        boolean z;
        Boolean boolValueOf;
        this.sourceSchema = "";
        this.activityScene = "";
        this.hintContent = "";
        this.danmakuText = "";
        this.danmakuId = "";
        this.videoId = parcel.readString();
        this.id = parcel.readLong();
        this.idStr = parcel.readString();
        this.animateUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.staticUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.idUrlModelList = parcel.createTypedArrayList(IDUrlModel.f31CREATOR);
        this.animateType = parcel.readString();
        this.staticType = parcel.readString();
        this.width = parcel.readInt();
        this.height = parcel.readInt();
        this.displayName = parcel.readString();
        this.resourcesId = parcel.readLong();
        this.jokerId = parcel.readString();
        this.stickerType = parcel.readInt();
        this.version = parcel.readString();
        this.elfEmojiStatus = parcel.readInt();
        this.displayNameLangs = parcel.readHashMap(Emoji.class.getClassLoader());
        this.mLogPb = (LogPbBean) parcel.readParcelable(LogPbBean.class.getClassLoader());
        this.md5 = parcel.readString();
        this.stickerInfoSource = parcel.readString();
        this.resourceType = parcel.readInt();
        this.authorId = parcel.readString();
        this.authorSecUid = parcel.readString();
        this.author = (Author) parcel.readParcelable(Author.class.getClassLoader());
        if (parcel.readByte() == 0) {
            boolValueOf = null;
        } else {
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            boolValueOf = Boolean.valueOf(z);
        }
        this.hide = boolValueOf;
        this.singleHeyCanId = parcel.readString();
        this.sourceDesc = parcel.readString();
        this.sourceSchema = parcel.readString();
        this.activityScene = parcel.readString();
        this.hintContent = parcel.readString();
        this.danmakuText = parcel.readString();
        this.danmakuId = parcel.readString();
        this.searchKeyword = parcel.readString();
        this.stickerQuickReplyList = parcel.createTypedArrayList(StickerQuickReply.f33CREATOR);
        this.emojiType = parcel.readInt();
        this.emojiFromTab = parcel.readString();
    }
}
