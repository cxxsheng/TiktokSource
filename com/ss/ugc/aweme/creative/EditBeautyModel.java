package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.beauty.EditBeautifySegmentInfo;
import com.ss.ugc.aweme.creative.EditBeautyModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class EditBeautyModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<EditBeautyModel> CREATOR = new Parcelable.Creator<EditBeautyModel>() { // from class: X.0RMN
        @Override // android.os.Parcelable.Creator
        public final EditBeautyModel[] newArray(int i) {
            return new EditBeautyModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final EditBeautyModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new EditBeautyModel((EditBeautifySegmentInfo) parcel.readParcelable(EditBeautyModel.class.getClassLoader()));
        }
    };

    @SerializedName("edit_beauty_segment_info")
    public EditBeautifySegmentInfo editBeautySegmentInfo;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.editBeautySegmentInfo, i);
    }

    public final EditBeautifySegmentInfo getEditBeautySegmentInfo() {
        return this.editBeautySegmentInfo;
    }

    public EditBeautyModel() {
        this(null);
    }

    public final void setEditBeautySegmentInfo(EditBeautifySegmentInfo editBeautifySegmentInfo) {
        this.editBeautySegmentInfo = editBeautifySegmentInfo;
    }

    public EditBeautyModel(EditBeautifySegmentInfo editBeautifySegmentInfo) {
        this.editBeautySegmentInfo = editBeautifySegmentInfo;
    }
}
