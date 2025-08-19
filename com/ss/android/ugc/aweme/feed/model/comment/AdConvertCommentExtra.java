package com.ss.android.ugc.aweme.feed.model.comment;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes51.dex */
public final class AdConvertCommentExtra implements Serializable, Parcelable {
    public static final Parcelable.Creator<AdConvertCommentExtra> CREATOR = new C445510HSg(AdConvertCommentExtra.class);

    @SerializedName("creative_id")
    public String creativeId;

    @SerializedName("log_extra")
    public String logExtra;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.creativeId);
        parcel.writeString(this.logExtra);
    }

    public AdConvertCommentExtra() {
    }

    public final String getCreativeId() {
        return this.creativeId;
    }

    public final String getLogExtra() {
        return this.logExtra;
    }

    public final void setCreativeId(String str) {
        this.creativeId = str;
    }

    public final void setLogExtra(String str) {
        this.logExtra = str;
    }

    public AdConvertCommentExtra(Parcel parcel) {
        this.creativeId = parcel.readString();
        this.logExtra = parcel.readString();
    }
}
