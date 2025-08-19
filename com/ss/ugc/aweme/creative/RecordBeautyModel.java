package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.beauty.BeautifySegmentInfo;
import com.ss.ugc.aweme.creative.BeautyModel;
import com.ss.ugc.aweme.creative.RecordBeautyModel;
import java.io.Serializable;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class RecordBeautyModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<RecordBeautyModel> CREATOR = new Parcelable.Creator<RecordBeautyModel>() { // from class: X.0RXm
        @Override // android.os.Parcelable.Creator
        public final RecordBeautyModel[] newArray(int i) {
            return new RecordBeautyModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final RecordBeautyModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new RecordBeautyModel(parcel.readInt(), (BeautyModel) parcel.readSerializable(), (BeautifySegmentInfo) parcel.readParcelable(RecordBeautyModel.class.getClassLoader()));
        }
    };

    @SerializedName("record_beauty_model_type")
    public int beautyModelType;

    @SerializedName("record_beauty_segment_info")
    public BeautifySegmentInfo beautySegmentInfo;

    @SerializedName("record_beauty_model")
    public BeautyModel oldBeautyModel;

    @Deprecated(message = "这玩意貌似没人用啊")
    public static /* synthetic */ void getBeautyModelType$annotations() {
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.beautyModelType);
        dest.writeSerializable(this.oldBeautyModel);
        dest.writeParcelable(this.beautySegmentInfo, i);
    }

    public final int getBeautyModelType() {
        return this.beautyModelType;
    }

    public final BeautifySegmentInfo getBeautySegmentInfo() {
        return this.beautySegmentInfo;
    }

    public final BeautyModel getOldBeautyModel() {
        return this.oldBeautyModel;
    }

    public RecordBeautyModel() {
        this(0, null, null);
    }

    public final void setBeautyModelType(int i) {
        this.beautyModelType = i;
    }

    public final void setBeautySegmentInfo(BeautifySegmentInfo beautifySegmentInfo) {
        this.beautySegmentInfo = beautifySegmentInfo;
    }

    public final void setOldBeautyModel(BeautyModel beautyModel) {
        this.oldBeautyModel = beautyModel;
    }

    public RecordBeautyModel(int i, BeautyModel beautyModel, BeautifySegmentInfo beautifySegmentInfo) {
        this.beautyModelType = i;
        this.oldBeautyModel = beautyModel;
        this.beautySegmentInfo = beautifySegmentInfo;
    }
}
