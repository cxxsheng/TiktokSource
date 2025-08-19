package com.ss.android.ugc.aweme.commerce.service.models;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes51.dex */
public final class MallSkinInfoConfig implements Serializable, Parcelable {
    public static final Parcelable.Creator<MallSkinInfoConfig> CREATOR = new C445510HSg(MallSkinInfoConfig.class);

    @SerializedName("background_url")
    public String backgroundUrl;

    @SerializedName("skin_info")
    public Map<String, ? extends Object> skinInfo;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.backgroundUrl);
        parcel.writeMap(this.skinInfo);
    }

    public MallSkinInfoConfig() {
    }

    public final String getBackgroundUrl() {
        return this.backgroundUrl;
    }

    public final Map<String, Object> getSkinInfo() {
        return this.skinInfo;
    }

    public final void setBackgroundUrl(String str) {
        this.backgroundUrl = str;
    }

    public final void setSkinInfo(Map<String, ? extends Object> map) {
        this.skinInfo = map;
    }

    public MallSkinInfoConfig(Parcel parcel) {
        this.backgroundUrl = parcel.readString();
        this.skinInfo = parcel.readHashMap(MallSkinInfoConfig.class.getClassLoader());
    }
}
