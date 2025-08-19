package com.ss.android.ugc.aweme.feed.model.search;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes15.dex */
public final class CardBtm implements Serializable, Parcelable {
    public static final Parcelable.Creator<CardBtm> CREATOR = new C445510HSg(CardBtm.class);

    @SerializedName("area_btm")
    public Map<String, String> areaBtm;

    @SerializedName("bcm")
    public Map<String, String> bcm;

    @SerializedName("btm")
    public String btm;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.btm);
        parcel.writeMap(this.bcm);
        parcel.writeMap(this.areaBtm);
    }

    public CardBtm() {
    }

    public final Map<String, String> getAreaBtm() {
        return this.areaBtm;
    }

    public final Map<String, String> getBcm() {
        return this.bcm;
    }

    public final String getBtm() {
        return this.btm;
    }

    public final void setAreaBtm(Map<String, String> map) {
        this.areaBtm = map;
    }

    public final void setBcm(Map<String, String> map) {
        this.bcm = map;
    }

    public final void setBtm(String str) {
        this.btm = str;
    }

    public CardBtm(Parcel parcel) {
        this.btm = parcel.readString();
        this.bcm = parcel.readHashMap(CardBtm.class.getClassLoader());
        this.areaBtm = parcel.readHashMap(CardBtm.class.getClassLoader());
    }
}
