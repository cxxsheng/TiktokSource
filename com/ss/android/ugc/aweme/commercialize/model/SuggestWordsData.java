package com.ss.android.ugc.aweme.commercialize.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.commercialize.model.utils.JsonToStringAdapter;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class SuggestWordsData implements Serializable, Parcelable {
    public static final Parcelable.Creator<SuggestWordsData> CREATOR = new C445510HSg(SuggestWordsData.class);

    @SerializedName("is_new_req")
    public Boolean newReq;

    @SerializedName("suggest_words")
    @JsonAdapter(JsonToStringAdapter.class)
    public final String suggestWords;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        byte b;
        parcel.writeString(this.suggestWords);
        if (this.newReq == null) {
            b = 0;
        } else {
            parcel.writeByte((byte) 1);
            b = this.newReq.booleanValue() ? (byte) 1 : (byte) 0;
        }
        parcel.writeByte(b);
    }

    public SuggestWordsData() {
    }

    public final Boolean getNewReq() {
        return this.newReq;
    }

    public final String getSuggestWords() {
        return this.suggestWords;
    }

    public final void setNewReq(Boolean bool) {
        this.newReq = bool;
    }

    public SuggestWordsData(Parcel parcel) {
        boolean z;
        Boolean boolValueOf;
        this.suggestWords = parcel.readString();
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
        this.newReq = boolValueOf;
    }
}
