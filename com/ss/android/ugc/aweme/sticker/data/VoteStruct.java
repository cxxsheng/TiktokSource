package com.ss.android.ugc.aweme.sticker.data;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes28.dex */
public class VoteStruct implements Serializable, Parcelable {
    public List<OptionsBean> options;
    public String question;

    @SerializedName("ref_id")
    public long refId;

    @SerializedName("ref_type")
    public int refType;

    @SerializedName("select_option_id")
    public long selectOptionId;

    @SerializedName("vote_id")
    public long voteId;

    @SerializedName("vote_type")
    public long voteType;
    public static final Parcelable.Creator<VoteStruct> CREATOR = new C445510HSg(VoteStruct.class);
    public static final ProtoAdapter<VoteStruct> ADAPTER = new ProtobufVoteStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.question);
        parcel.writeLong(this.voteId);
        parcel.writeLong(this.refId);
        parcel.writeInt(this.refType);
        parcel.writeLong(this.selectOptionId);
        parcel.writeTypedList(this.options);
        parcel.writeLong(this.voteType);
    }

    public VoteStruct() {
    }

    public List<OptionsBean> getOptions() {
        return this.options;
    }

    public String getQuestion() {
        return this.question;
    }

    public long getRefId() {
        return this.refId;
    }

    public int getRefType() {
        return this.refType;
    }

    public long getSelectOptionId() {
        return this.selectOptionId;
    }

    public long getVoteId() {
        return this.voteId;
    }

    public int hashCode() {
        return ((int) this.voteId) * 31;
    }

    public void setOptions(List<OptionsBean> list) {
        this.options = list;
    }

    public void setQuestion(String str) {
        this.question = str;
    }

    public void setRefId(long j) {
        this.refId = j;
    }

    public void setRefType(int i) {
        this.refType = i;
    }

    public void setSelectOptionId(long j) {
        this.selectOptionId = j;
    }

    public void setVoteId(long j) {
        this.voteId = j;
    }

    public VoteStruct(Parcel parcel) {
        this.question = parcel.readString();
        this.voteId = parcel.readLong();
        this.refId = parcel.readLong();
        this.refType = parcel.readInt();
        this.selectOptionId = parcel.readLong();
        this.options = parcel.createTypedArrayList(OptionsBean.CREATOR);
        this.voteType = parcel.readLong();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        VoteStruct voteStruct = (VoteStruct) obj;
        String str = this.question;
        if (str != null) {
            if (!str.equals(voteStruct.question)) {
                return false;
            }
        } else if (voteStruct.question != null) {
            return false;
        }
        if (this.voteId != voteStruct.voteId || this.selectOptionId != voteStruct.selectOptionId) {
            return false;
        }
        List<OptionsBean> list = this.options;
        List<OptionsBean> list2 = voteStruct.options;
        if (list != null) {
            return list.equals(list2);
        }
        if (list2 == null) {
            return true;
        }
        return false;
    }
}
