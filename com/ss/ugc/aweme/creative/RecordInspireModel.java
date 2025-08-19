package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.RecordInspireModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class RecordInspireModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<RecordInspireModel> CREATOR = new Parcelable.Creator<RecordInspireModel>() { // from class: X.0RWg
        @Override // android.os.Parcelable.Creator
        public final RecordInspireModel[] newArray(int i) {
            return new RecordInspireModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final RecordInspireModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new RecordInspireModel(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("category_name")
    public String categoryName;

    @SerializedName("click_position")
    public String clickPosition;

    @SerializedName("material_id")
    public String materialId;

    @SerializedName("material_req_id")
    public String materialReqId;

    @SerializedName("material_type")
    public String materialType;

    @SerializedName("search_tab_name")
    public String searchTabName;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.materialReqId);
        dest.writeString(this.materialType);
        dest.writeString(this.materialId);
        dest.writeString(this.categoryName);
        dest.writeString(this.clickPosition);
        dest.writeString(this.searchTabName);
    }

    public final String getCategoryName() {
        return this.categoryName;
    }

    public final String getClickPosition() {
        return this.clickPosition;
    }

    public final String getMaterialId() {
        return this.materialId;
    }

    public final String getMaterialReqId() {
        return this.materialReqId;
    }

    public final String getMaterialType() {
        return this.materialType;
    }

    public final String getSearchTabName() {
        return this.searchTabName;
    }

    public RecordInspireModel() {
        this(null, null, null, null, null, null);
    }

    public final void setCategoryName(String str) {
        this.categoryName = str;
    }

    public final void setClickPosition(String str) {
        this.clickPosition = str;
    }

    public final void setMaterialId(String str) {
        this.materialId = str;
    }

    public final void setMaterialReqId(String str) {
        this.materialReqId = str;
    }

    public final void setMaterialType(String str) {
        this.materialType = str;
    }

    public final void setSearchTabName(String str) {
        this.searchTabName = str;
    }

    public RecordInspireModel(String str, String str2, String str3, String str4, String str5, String str6) {
        this.materialReqId = str;
        this.materialType = str2;
        this.materialId = str3;
        this.categoryName = str4;
        this.clickPosition = str5;
        this.searchTabName = str6;
    }
}
