package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.FusionCoverImgModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class FusionCoverImgModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<FusionCoverImgModel> CREATOR = new Parcelable.Creator<FusionCoverImgModel>() { // from class: X.0FtN
        @Override // android.os.Parcelable.Creator
        public final FusionCoverImgModel[] newArray(int i) {
            return new FusionCoverImgModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final FusionCoverImgModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(Float.valueOf(parcel.readFloat()));
            }
            int i3 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                arrayList2.add(Float.valueOf(parcel.readFloat()));
            }
            int i5 = parcel.readInt();
            ArrayList arrayList3 = new ArrayList(i5);
            for (int i6 = 0; i6 != i5; i6++) {
                arrayList3.add(Integer.valueOf(parcel.readInt()));
            }
            return new FusionCoverImgModel(arrayList, arrayList2, arrayList3);
        }
    };

    @SerializedName("fusion_cover_base_img_decor_info")
    public List<Float> fusionCoverBaseImgDecorInfo;

    @SerializedName("fusion_cover_preview_info")
    public List<Float> fusionCoverPreviewInfo;

    @SerializedName("fusion_cover_surface_size_info")
    public List<Integer> fusionCoverSurfaceSizeInfo;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<Float> list = this.fusionCoverPreviewInfo;
        dest.writeInt(list.size());
        Iterator<Float> it = list.iterator();
        while (it.hasNext()) {
            dest.writeFloat(it.next().floatValue());
        }
        List<Float> list2 = this.fusionCoverBaseImgDecorInfo;
        dest.writeInt(list2.size());
        Iterator<Float> it2 = list2.iterator();
        while (it2.hasNext()) {
            dest.writeFloat(it2.next().floatValue());
        }
        List<Integer> list3 = this.fusionCoverSurfaceSizeInfo;
        dest.writeInt(list3.size());
        Iterator<Integer> it3 = list3.iterator();
        while (it3.hasNext()) {
            dest.writeInt(it3.next().intValue());
        }
    }

    public final List<Float> getFusionCoverBaseImgDecorInfo() {
        return this.fusionCoverBaseImgDecorInfo;
    }

    public final List<Float> getFusionCoverPreviewInfo() {
        return this.fusionCoverPreviewInfo;
    }

    public final List<Integer> getFusionCoverSurfaceSizeInfo() {
        return this.fusionCoverSurfaceSizeInfo;
    }

    public FusionCoverImgModel() {
        this(new ArrayList(), new ArrayList(), new ArrayList());
    }

    public final void setFusionCoverBaseImgDecorInfo(List<Float> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.fusionCoverBaseImgDecorInfo = list;
    }

    public final void setFusionCoverPreviewInfo(List<Float> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.fusionCoverPreviewInfo = list;
    }

    public final void setFusionCoverSurfaceSizeInfo(List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.fusionCoverSurfaceSizeInfo = list;
    }

    public FusionCoverImgModel(List<Float> fusionCoverPreviewInfo, List<Float> fusionCoverBaseImgDecorInfo, List<Integer> fusionCoverSurfaceSizeInfo) {
        Intrinsics.checkNotNullParameter(fusionCoverPreviewInfo, "fusionCoverPreviewInfo");
        Intrinsics.checkNotNullParameter(fusionCoverBaseImgDecorInfo, "fusionCoverBaseImgDecorInfo");
        Intrinsics.checkNotNullParameter(fusionCoverSurfaceSizeInfo, "fusionCoverSurfaceSizeInfo");
        this.fusionCoverPreviewInfo = fusionCoverPreviewInfo;
        this.fusionCoverBaseImgDecorInfo = fusionCoverBaseImgDecorInfo;
        this.fusionCoverSurfaceSizeInfo = fusionCoverSurfaceSizeInfo;
    }
}
