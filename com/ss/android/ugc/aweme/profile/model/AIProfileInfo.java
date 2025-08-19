package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes14.dex */
public class AIProfileInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<AIProfileInfo> CREATOR = new C445510HSg(AIProfileInfo.class);

    @SerializedName("ai_clone_brief")
    public String aiCloneBrief;

    @SerializedName("ai_clone_name")
    public String aiCloneName;

    @SerializedName("format_digital_human_id")
    public String formatDigitalHumanId;

    @SerializedName("format_id")
    public String formatId;

    @SerializedName("format_owner_id")
    public String formatOwnerId;

    @SerializedName("im_bot_id")
    public String imBotId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.formatId);
        parcel.writeString(this.aiCloneName);
        parcel.writeString(this.aiCloneBrief);
        parcel.writeString(this.formatOwnerId);
        parcel.writeString(this.formatDigitalHumanId);
        parcel.writeString(this.imBotId);
    }

    public AIProfileInfo() {
    }

    public String getAiCloneBrief() {
        return this.aiCloneBrief;
    }

    public String getAiCloneName() {
        return this.aiCloneName;
    }

    public String getFormatDigitalHumanId() {
        return this.formatDigitalHumanId;
    }

    public String getFormatId() {
        return this.formatId;
    }

    public String getFormatOwnerId() {
        return this.formatOwnerId;
    }

    public String getImBotId() {
        return this.imBotId;
    }

    public void setAiCloneBrief(String str) {
        this.aiCloneBrief = str;
    }

    public void setAiCloneName(String str) {
        this.aiCloneName = str;
    }

    public void setFormatDigitalHumanId(String str) {
        this.formatDigitalHumanId = str;
    }

    public void setFormatId(String str) {
        this.formatId = str;
    }

    public void setFormatOwnerId(String str) {
        this.formatOwnerId = str;
    }

    public void setImBotId(String str) {
        this.imBotId = str;
    }

    public AIProfileInfo(Parcel parcel) {
        this.formatId = parcel.readString();
        this.aiCloneName = parcel.readString();
        this.aiCloneBrief = parcel.readString();
        this.formatOwnerId = parcel.readString();
        this.formatDigitalHumanId = parcel.readString();
        this.imBotId = parcel.readString();
    }
}
