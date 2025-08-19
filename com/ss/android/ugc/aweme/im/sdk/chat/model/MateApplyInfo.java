package com.ss.android.ugc.aweme.im.sdk.chat.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class MateApplyInfo implements Serializable, Parcelable {
    public static final CREATOR CREATOR = new CREATOR();

    @SerializedName("apply_messages")
    public List<String> applyMessages;

    @SerializedName("apply_name")
    public String applyName;

    @SerializedName("apply_uid")
    public Long applyUid;

    @SerializedName("receiver_mention")
    public String receiverMention;

    @SerializedName("ref_title")
    public String refTitle;

    @SerializedName("sender_mention")
    public String senderMention;

    @SerializedName("share_merge_mention")
    public String shareMergeMention;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MateApplyInfo() {
    }

    public final List<String> getApplyMessages() {
        return this.applyMessages;
    }

    public final String getApplyName() {
        return this.applyName;
    }

    public final Long getApplyUid() {
        return this.applyUid;
    }

    public final String getReceiverMention() {
        return this.receiverMention;
    }

    public final String getRefTitle() {
        return this.refTitle;
    }

    public final String getSenderMention() {
        return this.senderMention;
    }

    public final String getShareMergeMention() {
        return this.shareMergeMention;
    }

    public static final class CREATOR implements Parcelable.Creator<MateApplyInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MateApplyInfo[] newArray(int i) {
            return new MateApplyInfo[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MateApplyInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new MateApplyInfo(parcel);
        }
    }

    public final void setApplyMessages(List<String> list) {
        this.applyMessages = list;
    }

    public final void setApplyName(String str) {
        this.applyName = str;
    }

    public final void setApplyUid(Long l) {
        this.applyUid = l;
    }

    public final void setReceiverMention(String str) {
        this.receiverMention = str;
    }

    public final void setRefTitle(String str) {
        this.refTitle = str;
    }

    public final void setSenderMention(String str) {
        this.senderMention = str;
    }

    public final void setShareMergeMention(String str) {
        this.shareMergeMention = str;
    }

    public MateApplyInfo(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.applyUid = Long.valueOf(parcel.readLong());
        this.applyName = parcel.readString();
        this.applyMessages = parcel.createStringArrayList();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        Long l = this.applyUid;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        parcel.writeLong(jLongValue);
        parcel.writeString(this.applyName);
        parcel.writeStringList(this.applyMessages);
    }
}
