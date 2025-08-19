package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;

/* loaded from: classes33.dex */
public class PoiCardStruct implements Serializable, Parcelable {

    @SerializedName("is_show")
    public int isShow;

    @SerializedName("url")
    public String url;
    public static final Parcelable.Creator<PoiCardStruct> CREATOR = new C445510HSg(PoiCardStruct.class);
    public static final ProtoAdapter<PoiCardStruct> ADAPTER = new ProtobufPoiCardStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.isShow);
        parcel.writeString(this.url);
    }

    public PoiCardStruct() {
    }

    public int getIsShow() {
        return this.isShow;
    }

    public String getUrl() {
        return this.url;
    }

    public com.ss.android.ugc.aweme.sticker.data.PoiCardStruct toStickerPoiCard() {
        com.ss.android.ugc.aweme.sticker.data.PoiCardStruct poiCardStruct = new com.ss.android.ugc.aweme.sticker.data.PoiCardStruct();
        poiCardStruct.setIsShow(Integer.valueOf(this.isShow));
        poiCardStruct.setUrl(this.url);
        return poiCardStruct;
    }

    public void setIsShow(int i) {
        this.isShow = i;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public PoiCardStruct(Parcel parcel) {
        this.isShow = parcel.readInt();
        this.url = parcel.readString();
    }

    public void fromStickerPoiStruct(com.ss.android.ugc.aweme.sticker.data.PoiCardStruct poiCardStruct) {
        int iIntValue;
        if (poiCardStruct == null) {
            return;
        }
        if (poiCardStruct.getIsShow() != null) {
            iIntValue = poiCardStruct.getIsShow().intValue();
        } else {
            iIntValue = 0;
        }
        this.isShow = iIntValue;
        this.url = poiCardStruct.getUrl();
    }
}
