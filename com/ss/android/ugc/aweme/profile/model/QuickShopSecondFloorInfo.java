package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;

/* loaded from: classes33.dex */
public class QuickShopSecondFloorInfo implements Serializable, Parcelable {

    @SerializedName("enter_text")
    public String enterText;

    @SerializedName("process_text")
    public String processText;

    @SerializedName("trans_bg_text")
    public String transBgText;
    public static final Parcelable.Creator<QuickShopSecondFloorInfo> CREATOR = new C445510HSg(QuickShopSecondFloorInfo.class);
    public static final ProtoAdapter<QuickShopSecondFloorInfo> ADAPTER = new ProtobufQuickShopSecondFloorV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.processText);
        parcel.writeString(this.enterText);
        parcel.writeString(this.transBgText);
    }

    public QuickShopSecondFloorInfo() {
    }

    public String getEnterText() {
        return this.enterText;
    }

    public String getProcessText() {
        return this.processText;
    }

    public String getTransBgText() {
        return this.transBgText;
    }

    public void setEnterText(String str) {
        this.enterText = str;
    }

    public void setProcessText(String str) {
        this.processText = str;
    }

    public void setTransBgText(String str) {
        this.transBgText = str;
    }

    public QuickShopSecondFloorInfo(Parcel parcel) {
        this.processText = parcel.readString();
        this.enterText = parcel.readString();
        this.transBgText = parcel.readString();
    }
}
