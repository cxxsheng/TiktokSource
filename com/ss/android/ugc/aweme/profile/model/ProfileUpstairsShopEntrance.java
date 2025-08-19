package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes2.dex */
public final class ProfileUpstairsShopEntrance implements Serializable, Parcelable {
    public static final Parcelable.Creator<ProfileUpstairsShopEntrance> CREATOR = new C445510HSg(ProfileUpstairsShopEntrance.class);

    @SerializedName("ecom_extra_datas")
    public Map<String, ? extends Object> ecomExtraDatas;

    @SerializedName("goto_url")
    public String gotoUrl;

    @SerializedName("guide_wording_normal")
    public String guideWordingNormal;

    @SerializedName("guide_wording_pulling_effect")
    public String guideWordingPullingEffect;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.gotoUrl);
        parcel.writeString(this.guideWordingNormal);
        parcel.writeString(this.guideWordingPullingEffect);
        parcel.writeMap(this.ecomExtraDatas);
    }

    public ProfileUpstairsShopEntrance() {
    }

    public final Map<String, Object> getEcomExtraDatas() {
        return this.ecomExtraDatas;
    }

    public final String getGotoUrl() {
        return this.gotoUrl;
    }

    public final String getGuideWordingNormal() {
        return this.guideWordingNormal;
    }

    public final String getGuideWordingPullingEffect() {
        return this.guideWordingPullingEffect;
    }

    public final void setEcomExtraDatas(Map<String, ? extends Object> map) {
        this.ecomExtraDatas = map;
    }

    public final void setGotoUrl(String str) {
        this.gotoUrl = str;
    }

    public final void setGuideWordingNormal(String str) {
        this.guideWordingNormal = str;
    }

    public final void setGuideWordingPullingEffect(String str) {
        this.guideWordingPullingEffect = str;
    }

    public ProfileUpstairsShopEntrance(Parcel parcel) {
        this.gotoUrl = parcel.readString();
        this.guideWordingNormal = parcel.readString();
        this.guideWordingPullingEffect = parcel.readString();
        this.ecomExtraDatas = parcel.readHashMap(ProfileUpstairsShopEntrance.class.getClassLoader());
    }
}
