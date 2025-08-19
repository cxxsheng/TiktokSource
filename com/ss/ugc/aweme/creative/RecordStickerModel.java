package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.RecordStickerModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class RecordStickerModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<RecordStickerModel> CREATOR = new Parcelable.Creator<RecordStickerModel>() { // from class: X.0GMC
        @Override // android.os.Parcelable.Creator
        public final RecordStickerModel[] newArray(int i) {
            return new RecordStickerModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final RecordStickerModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readParcelable(RecordStickerModel.class.getClassLoader()));
            }
            return new RecordStickerModel(arrayList);
        }
    };

    @SerializedName("segment_sticker_models")
    public List<RecordSegmentStickerModel> segmentStickerModels;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<RecordSegmentStickerModel> list = this.segmentStickerModels;
        dest.writeInt(list.size());
        Iterator<RecordSegmentStickerModel> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable(it.next(), i);
        }
    }

    public final List<RecordSegmentStickerModel> getSegmentStickerModels() {
        return this.segmentStickerModels;
    }

    public RecordStickerModel() {
        this(new ArrayList());
    }

    public final void setSegmentStickerModels(List<RecordSegmentStickerModel> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.segmentStickerModels = list;
    }

    public RecordStickerModel(List<RecordSegmentStickerModel> segmentStickerModels) {
        Intrinsics.checkNotNullParameter(segmentStickerModels, "segmentStickerModels");
        this.segmentStickerModels = segmentStickerModels;
    }
}
