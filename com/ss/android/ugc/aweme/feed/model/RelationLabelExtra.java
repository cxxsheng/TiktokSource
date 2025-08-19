package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.io.Serializable;

/* loaded from: classes38.dex */
public class RelationLabelExtra implements Serializable, Parcelable {
    public static final Parcelable.Creator<RelationLabelExtra> CREATOR = new C445510HSg(RelationLabelExtra.class);

    @SerializedName("after_text")
    public String afterText;

    @SerializedName("comment_id")
    public String cid;

    @SerializedName("message_content")
    public String content;

    @SerializedName("conv_name")
    public String convName;

    @SerializedName("conv_short_id")
    public long convShortId;

    @SerializedName("conv_type")
    public int convType;

    @SerializedName("conv_id")
    public String conversationID;

    @SerializedName("count")
    public int count;

    @SerializedName("message_id")
    public String messageID;

    @SerializedName(PushMessageHelper.MESSAGE_TYPE)
    public int messageType;

    @SerializedName("moment_visible")
    public String momentVisible;

    @SerializedName("recommend_type")
    public int recommendType;

    @SerializedName("school_id")
    public String schoolId;

    @SerializedName("school_name")
    public String schoolName;

    @SerializedName("server_message_id")
    public long serverMessageId;

    @SerializedName("tab_text")
    public String tabText;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.afterText);
        parcel.writeString(this.cid);
        parcel.writeString(this.tabText);
        parcel.writeString(this.messageID);
        parcel.writeInt(this.messageType);
        parcel.writeString(this.conversationID);
        parcel.writeInt(this.convType);
        parcel.writeString(this.convName);
        parcel.writeLong(this.convShortId);
        parcel.writeInt(this.count);
        parcel.writeString(this.content);
        parcel.writeLong(this.serverMessageId);
        parcel.writeInt(this.recommendType);
        parcel.writeString(this.schoolName);
        parcel.writeString(this.schoolId);
        parcel.writeString(this.momentVisible);
    }

    public String getAfterText() {
        return this.afterText;
    }

    public String getCid() {
        return this.cid;
    }

    public String getContent() {
        return this.content;
    }

    public String getConvName() {
        return this.convName;
    }

    public long getConvShortId() {
        return this.convShortId;
    }

    public int getConvType() {
        return this.convType;
    }

    public String getConversationID() {
        return this.conversationID;
    }

    public int getCount() {
        return this.count;
    }

    public String getMessageID() {
        return this.messageID;
    }

    public int getMessageType() {
        return this.messageType;
    }

    public String getMomentVisible() {
        return this.momentVisible;
    }

    public int getRecommendType() {
        return this.recommendType;
    }

    public String getSchoolId() {
        return this.schoolId;
    }

    public String getSchoolName() {
        return this.schoolName;
    }

    public long getServerMessageId() {
        return this.serverMessageId;
    }

    public String getTabText() {
        return this.tabText;
    }

    public RelationLabelExtra() {
        this.afterText = "";
        this.cid = "";
        this.tabText = "";
        this.messageID = "";
        this.conversationID = "";
        this.convName = "";
        this.content = "";
        this.schoolName = "";
        this.schoolId = "";
        this.momentVisible = "";
    }

    public void setAfterText(String str) {
        this.afterText = str;
    }

    public void setCid(String str) {
        this.cid = str;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setConvName(String str) {
        this.convName = str;
    }

    public void setConvShortId(long j) {
        this.convShortId = j;
    }

    public void setConvType(int i) {
        this.convType = i;
    }

    public void setConversationID(String str) {
        this.conversationID = str;
    }

    public void setCount(int i) {
        this.count = i;
    }

    public void setMessageID(String str) {
        this.messageID = str;
    }

    public void setMessageType(int i) {
        this.messageType = i;
    }

    public void setMomentVisible(String str) {
        this.momentVisible = str;
    }

    public void setRecommendType(int i) {
        this.recommendType = i;
    }

    public void setSchoolId(String str) {
        this.schoolId = str;
    }

    public void setSchoolName(String str) {
        this.schoolName = str;
    }

    public void setServerMessageId(long j) {
        this.serverMessageId = j;
    }

    public void setTabText(String str) {
        this.tabText = str;
    }

    public RelationLabelExtra(Parcel parcel) {
        this.afterText = "";
        this.cid = "";
        this.tabText = "";
        this.messageID = "";
        this.conversationID = "";
        this.convName = "";
        this.content = "";
        this.schoolName = "";
        this.schoolId = "";
        this.momentVisible = "";
        this.afterText = parcel.readString();
        this.cid = parcel.readString();
        this.tabText = parcel.readString();
        this.messageID = parcel.readString();
        this.messageType = parcel.readInt();
        this.conversationID = parcel.readString();
        this.convType = parcel.readInt();
        this.convName = parcel.readString();
        this.convShortId = parcel.readLong();
        this.count = parcel.readInt();
        this.content = parcel.readString();
        this.serverMessageId = parcel.readLong();
        this.recommendType = parcel.readInt();
        this.schoolName = parcel.readString();
        this.schoolId = parcel.readString();
        this.momentVisible = parcel.readString();
    }
}
