package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes40.dex */
public class AwemeRiskModel implements Serializable, Parcelable {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("icon_url")
    public String iconUrl;

    @SerializedName("notice")
    public boolean notice;

    @SerializedName("post_content")
    public String postContent;

    @SerializedName("risk_sink")
    public boolean riskSink;

    @SerializedName("type")
    public int type;

    @SerializedName("url")
    public String url;

    @SerializedName("vote")
    public boolean vote;
    public int voteStatus;

    @SerializedName("warn")
    public boolean warn;

    @SerializedName("warn_level")
    public int warnLevel;
    public static final Parcelable.Creator<AwemeRiskModel> CREATOR = new C445510HSg(AwemeRiskModel.class);
    public static final ProtoAdapter<AwemeRiskModel> ADAPTER = new ProtobufAwemeRiskStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.vote ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.warn ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.riskSink ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.type);
        parcel.writeString(this.content);
        parcel.writeString(this.postContent);
        parcel.writeInt(this.warnLevel);
        parcel.writeString(this.url);
        parcel.writeByte(this.notice ? (byte) 1 : (byte) 0);
        parcel.writeString(this.iconUrl);
        parcel.writeInt(this.voteStatus);
    }

    public String getContent() {
        return this.content;
    }

    public String getIconUrl() {
        return this.iconUrl;
    }

    public String getPostContent() {
        return this.postContent;
    }

    public int getType() {
        return this.type;
    }

    public String getUrl() {
        return this.url;
    }

    public int getVoteStatus() {
        return this.voteStatus;
    }

    public int getWarnLevel() {
        return this.warnLevel;
    }

    public boolean isNotice() {
        return this.notice;
    }

    public boolean isRiskSink() {
        return this.riskSink;
    }

    public boolean isVote() {
        return this.vote;
    }

    public boolean isWarn() {
        return this.warn;
    }

    public AwemeRiskModel() {
        this.voteStatus = -1;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setNotice(boolean z) {
        this.notice = z;
    }

    public void setPostContent(String str) {
        this.postContent = str;
    }

    public void setRiskSink(boolean z) {
        this.riskSink = z;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void setVote(boolean z) {
        this.vote = z;
    }

    public void setVoteStatus(int i) {
        this.voteStatus = i;
    }

    public void setWarn(boolean z) {
        this.warn = z;
    }

    public void setWarnLevel(int i) {
        this.warnLevel = i;
    }

    public AwemeRiskModel(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        this.voteStatus = -1;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.vote = z;
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.warn = z2;
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.riskSink = z3;
        this.type = parcel.readInt();
        this.content = parcel.readString();
        this.postContent = parcel.readString();
        this.warnLevel = parcel.readInt();
        this.url = parcel.readString();
        this.notice = parcel.readByte() != 0;
        this.iconUrl = parcel.readString();
        this.voteStatus = parcel.readInt();
    }
}
