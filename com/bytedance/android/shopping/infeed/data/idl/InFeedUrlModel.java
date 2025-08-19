package com.bytedance.android.shopping.infeed.data.idl;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.shopping.infeed.data.idl.InFeedUrlModel;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class InFeedUrlModel extends ECUrlModel {
    public static final Parcelable.Creator<InFeedUrlModel> CREATOR = new Parcelable.Creator<InFeedUrlModel>() { // from class: X.15q6
        @Override // android.os.Parcelable.Creator
        public final InFeedUrlModel[] newArray(int i) {
            return new InFeedUrlModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InFeedUrlModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new InFeedUrlModel();
        }
    };

    @SerializedName("url_type")
    public Integer urlType;

    @Override // com.bytedance.android.ec.model.ECUrlModel, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final Integer getUrlType() {
        return this.urlType;
    }

    public final void setUrlType(Integer num) {
        this.urlType = num;
    }
}
