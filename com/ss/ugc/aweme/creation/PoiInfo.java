package com.ss.ugc.aweme.creation;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.PoiInfo;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class PoiInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator<PoiInfo> CREATOR = new Parcelable.Creator<PoiInfo>() { // from class: X.0L8X
        @Override // android.os.Parcelable.Creator
        public final PoiInfo[] newArray(int i) {
            return new PoiInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PoiInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PoiInfo(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("album_with_camera")
    public String albumWithCamera;

    @SerializedName("combo_poi_list")
    public String comboPoiList;

    @SerializedName("life_anchor_params")
    public String lifeAnchorParams;

    @SerializedName("poi_id")
    public String poiId;

    @SerializedName("poi_name")
    public String poiName;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.poiId);
        dest.writeString(this.poiName);
        dest.writeString(this.comboPoiList);
        dest.writeString(this.lifeAnchorParams);
        dest.writeString(this.albumWithCamera);
    }

    public final String getAlbumWithCamera() {
        return this.albumWithCamera;
    }

    public final String getComboPoiList() {
        return this.comboPoiList;
    }

    public final String getLifeAnchorParams() {
        return this.lifeAnchorParams;
    }

    public final String getPoiId() {
        return this.poiId;
    }

    public final String getPoiName() {
        return this.poiName;
    }

    public PoiInfo() {
        this(null, null, null, null, null);
    }

    public final void setAlbumWithCamera(String str) {
        this.albumWithCamera = str;
    }

    public final void setComboPoiList(String str) {
        this.comboPoiList = str;
    }

    public final void setLifeAnchorParams(String str) {
        this.lifeAnchorParams = str;
    }

    public final void setPoiId(String str) {
        this.poiId = str;
    }

    public final void setPoiName(String str) {
        this.poiName = str;
    }

    public PoiInfo(String str, String str2, String str3, String str4, String str5) {
        this.poiId = str;
        this.poiName = str2;
        this.comboPoiList = str3;
        this.lifeAnchorParams = str4;
        this.albumWithCamera = str5;
    }
}
