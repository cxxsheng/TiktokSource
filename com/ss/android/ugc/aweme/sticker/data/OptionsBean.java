package com.ss.android.ugc.aweme.sticker.data;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;

/* loaded from: classes28.dex */
public class OptionsBean implements Serializable, Parcelable {

    @SerializedName("option_id")
    public long optionId;

    @SerializedName("option_text")
    public String optionText;

    @SerializedName("option")
    public String postOption;

    @SerializedName("vote_count")
    public long voteCount;
    public static final Parcelable.Creator<OptionsBean> CREATOR = new C445510HSg(OptionsBean.class);
    public static final ProtoAdapter<OptionsBean> ADAPTER = new ProtobufVoteOptionStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.optionText);
        parcel.writeLong(this.optionId);
        parcel.writeLong(this.voteCount);
        parcel.writeString(this.postOption);
    }

    public OptionsBean() {
    }

    public long getOptionId() {
        return this.optionId;
    }

    public String getOptionText() {
        return this.optionText;
    }

    public String getPostOption() {
        return this.postOption;
    }

    public long getVoteCount() {
        return this.voteCount;
    }

    public int hashCode() {
        return ((int) this.optionId) * 31;
    }

    public void setOptionId(long j) {
        this.optionId = j;
    }

    public void setOptionText(String str) {
        this.optionText = str;
    }

    public void setPostOption(String str) {
        this.postOption = str;
    }

    public void setVoteCount(long j) {
        this.voteCount = j;
    }

    public OptionsBean(Parcel parcel) {
        this.optionText = parcel.readString();
        this.optionId = parcel.readLong();
        this.voteCount = parcel.readLong();
        this.postOption = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        OptionsBean optionsBean = (OptionsBean) obj;
        String str = this.optionText;
        if (str != null) {
            if (!str.equals(optionsBean.optionText)) {
                return false;
            }
        } else if (optionsBean.optionText != null) {
            return false;
        }
        if (this.optionId != optionsBean.optionId || this.voteCount != optionsBean.voteCount) {
            return false;
        }
        String str2 = this.postOption;
        String str3 = optionsBean.postOption;
        if (str2 != null) {
            return str2.equals(str3);
        }
        if (str3 == null) {
            return true;
        }
        return false;
    }
}
