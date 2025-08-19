package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes33.dex */
public class PoiTagRateGradeStruct implements Serializable, Parcelable {

    @SerializedName("rate_tags")
    public List<PoiTagRateTagStruct> rateTags;

    @SerializedName("selected_uri")
    public UrlModel selectedUri;

    @SerializedName("text")
    public String text;

    @SerializedName("type")
    public int type;

    @SerializedName("ui_params")
    public String uiParams;

    @SerializedName("unselected_uri")
    public UrlModel unSelectUri;
    public static final Parcelable.Creator<PoiTagRateGradeStruct> CREATOR = new C445510HSg(PoiTagRateGradeStruct.class);
    public static final ProtoAdapter<PoiTagRateGradeStruct> ADAPTER = new ProtobufPoiTagRateGradeStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.type);
        parcel.writeString(this.text);
        parcel.writeParcelable(this.selectedUri, i);
        parcel.writeParcelable(this.unSelectUri, i);
        parcel.writeTypedList(this.rateTags);
        parcel.writeString(this.uiParams);
    }

    public PoiTagRateGradeStruct() {
    }

    public PoiTagRateGradeStruct(Parcel parcel) {
        this.type = parcel.readInt();
        this.text = parcel.readString();
        this.selectedUri = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.unSelectUri = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.rateTags = parcel.createTypedArrayList(PoiTagRateTagStruct.CREATOR);
        this.uiParams = parcel.readString();
    }
}
