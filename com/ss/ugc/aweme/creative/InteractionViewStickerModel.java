package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.InteractionViewStickerModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class InteractionViewStickerModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<InteractionViewStickerModel> CREATOR = new Parcelable.Creator<InteractionViewStickerModel>() { // from class: X.0Fkr
        @Override // android.os.Parcelable.Creator
        public final InteractionViewStickerModel[] newArray(int i) {
            return new InteractionViewStickerModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InteractionViewStickerModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readParcelable(InteractionViewStickerModel.class.getClassLoader()));
            }
            return new InteractionViewStickerModel(arrayList, parcel.readString());
        }
    };

    @SerializedName("main_business_data")
    public String mainBusinessData;

    @SerializedName("sticker_list")
    public List<InteractionStickerInfo> stickerList;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<InteractionStickerInfo> list = this.stickerList;
        dest.writeInt(list.size());
        Iterator<InteractionStickerInfo> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable(it.next(), i);
        }
        dest.writeString(this.mainBusinessData);
    }

    public final String getMainBusinessData() {
        return this.mainBusinessData;
    }

    public final List<InteractionStickerInfo> getStickerList() {
        return this.stickerList;
    }

    public InteractionViewStickerModel() {
        this(new ArrayList(), null);
    }

    public final void setMainBusinessData(String str) {
        this.mainBusinessData = str;
    }

    public final void setStickerList(List<InteractionStickerInfo> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.stickerList = list;
    }

    public InteractionViewStickerModel(List<InteractionStickerInfo> stickerList, String str) {
        Intrinsics.checkNotNullParameter(stickerList, "stickerList");
        this.stickerList = stickerList;
        this.mainBusinessData = str;
    }
}
