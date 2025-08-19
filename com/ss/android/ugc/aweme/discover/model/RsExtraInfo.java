package com.ss.android.ugc.aweme.discover.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes15.dex */
public final class RsExtraInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<RsExtraInfo> CREATOR = new C445510HSg(RsExtraInfo.class);

    @SerializedName("hide_related_words")
    public final List<String> hideRelatedWords;

    @SerializedName("hide_related_words_id")
    public final List<String> hideRelatedWordsId;

    @SerializedName("hide_words")
    public final String hideWords;

    @SerializedName("impr_extra")
    public String imprExtra;

    @SerializedName("mask_type")
    public String maskType;

    @SerializedName("query_id")
    public String queryId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.hideWords);
        parcel.writeStringList(this.hideRelatedWords);
        parcel.writeString(this.maskType);
        parcel.writeString(this.imprExtra);
        parcel.writeStringList(this.hideRelatedWordsId);
        parcel.writeString(this.queryId);
    }

    public RsExtraInfo() {
    }

    public final List<String> getHideRelatedWords() {
        return this.hideRelatedWords;
    }

    public final List<String> getHideRelatedWordsId() {
        return this.hideRelatedWordsId;
    }

    public final String getHideWords() {
        return this.hideWords;
    }

    public final String getImprExtra() {
        return this.imprExtra;
    }

    public final String getMaskType() {
        return this.maskType;
    }

    public final String getQueryId() {
        return this.queryId;
    }

    public final void setImprExtra(String str) {
        this.imprExtra = str;
    }

    public final void setMaskType(String str) {
        this.maskType = str;
    }

    public final void setQueryId(String str) {
        this.queryId = str;
    }

    public RsExtraInfo(Parcel parcel) {
        this.hideWords = parcel.readString();
        this.hideRelatedWords = parcel.createStringArrayList();
        this.maskType = parcel.readString();
        this.imprExtra = parcel.readString();
        this.hideRelatedWordsId = parcel.createStringArrayList();
        this.queryId = parcel.readString();
    }
}
