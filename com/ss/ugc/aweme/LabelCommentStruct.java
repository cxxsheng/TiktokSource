package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;

/* loaded from: classes37.dex */
public final class LabelCommentStruct implements Serializable, Parcelable {
    public static final long serialVersionUID = 0;

    @SerializedName("cid")
    public String cid;

    @SerializedName("digg_count")
    public int diggCount;

    @SerializedName("reply_id")
    public String replyId;

    @SerializedName("reply_to_reply_id")
    public String replyToReplyId;

    @SerializedName("reply_to_username")
    public String replyToUserName;

    @SerializedName("text")
    public String text;

    @SerializedName("user_buried")
    public boolean userBuried;

    @SerializedName("user_digged")
    public boolean userDigged;
    public static final Parcelable.Creator<LabelCommentStruct> CREATOR = new C445510HSg(LabelCommentStruct.class);
    public static final ProtoAdapter<LabelCommentStruct> ADAPTER = new ProtobufLabelCommentStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.cid);
        parcel.writeString(this.text);
        parcel.writeInt(this.diggCount);
        parcel.writeByte(this.userDigged ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.userBuried ? (byte) 1 : (byte) 0);
        parcel.writeString(this.replyToUserName);
        parcel.writeString(this.replyId);
        parcel.writeString(this.replyToReplyId);
    }

    public LabelCommentStruct() {
    }

    public LabelCommentStruct(Parcel parcel) {
        boolean z;
        this.cid = parcel.readString();
        this.text = parcel.readString();
        this.diggCount = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.userDigged = z;
        this.userBuried = parcel.readByte() != 0;
        this.replyToUserName = parcel.readString();
        this.replyId = parcel.readString();
        this.replyToReplyId = parcel.readString();
    }
}
