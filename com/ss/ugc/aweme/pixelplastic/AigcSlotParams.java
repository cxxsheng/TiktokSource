package com.ss.ugc.aweme.pixelplastic;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.pixelplastic.AigcItem;
import com.ss.ugc.aweme.pixelplastic.AigcSlotParams;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AigcSlotParams implements Parcelable, Serializable {
    public static final Parcelable.Creator<AigcSlotParams> CREATOR = new Parcelable.Creator<AigcSlotParams>() { // from class: X.0GbS
        @Override // android.os.Parcelable.Creator
        public final AigcSlotParams[] newArray(int i) {
            return new AigcSlotParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AigcSlotParams createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i3 = parcel.readInt();
                arrayList = new ArrayList(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    arrayList.add(AigcItem.CREATOR.createFromParcel(parcel));
                }
            }
            return new AigcSlotParams(i, i2, arrayListCreateStringArrayList, string, arrayList);
        }
    };

    @SerializedName("item_list")
    public List<AigcItem> aigcItems;

    @SerializedName("detect_type")
    public final int detectType;

    @SerializedName("origin_file_list")
    public List<String> originPathList;

    @SerializedName("recommend_material_id")
    public String recommendMaterialId;

    @SerializedName("slot_index")
    public final int slotIndex;

    public final AigcSlotParams copy(int i, int i2, List<String> list, String str, List<AigcItem> list2) {
        return new AigcSlotParams(i, i2, list, str, list2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AigcSlotParams)) {
            return false;
        }
        AigcSlotParams aigcSlotParams = (AigcSlotParams) obj;
        return this.slotIndex == aigcSlotParams.slotIndex && this.detectType == aigcSlotParams.detectType && Intrinsics.areEqual(this.originPathList, aigcSlotParams.originPathList) && Intrinsics.areEqual(this.recommendMaterialId, aigcSlotParams.recommendMaterialId) && Intrinsics.areEqual(this.aigcItems, aigcSlotParams.aigcItems);
    }

    public int hashCode() {
        int i = ((this.slotIndex * 31) + this.detectType) * 31;
        List<String> list = this.originPathList;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.recommendMaterialId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<AigcItem> list2 = this.aigcItems;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AigcSlotParams(slotIndex=");
        sb.append(this.slotIndex);
        sb.append(", detectType=");
        sb.append(this.detectType);
        sb.append(", originPathList=");
        sb.append(this.originPathList);
        sb.append(", recommendMaterialId=");
        sb.append(this.recommendMaterialId);
        sb.append(", aigcItems=");
        sb.append(this.aigcItems);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.slotIndex);
        dest.writeInt(this.detectType);
        dest.writeStringList(this.originPathList);
        dest.writeString(this.recommendMaterialId);
        List<AigcItem> list = this.aigcItems;
        if (list == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list.size());
        Iterator<AigcItem> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, i);
        }
    }

    public final List<AigcItem> getAigcItems() {
        return this.aigcItems;
    }

    public final int getDetectType() {
        return this.detectType;
    }

    public final List<String> getOriginPathList() {
        return this.originPathList;
    }

    public final String getRecommendMaterialId() {
        return this.recommendMaterialId;
    }

    public final int getSlotIndex() {
        return this.slotIndex;
    }

    public AigcSlotParams() {
        this(0, 0, null, null, null);
    }

    public final void setAigcItems(List<AigcItem> list) {
        this.aigcItems = list;
    }

    public final void setOriginPathList(List<String> list) {
        this.originPathList = list;
    }

    public final void setRecommendMaterialId(String str) {
        this.recommendMaterialId = str;
    }

    public AigcSlotParams(int i, int i2, List<String> list, String str, List<AigcItem> list2) {
        this.slotIndex = i;
        this.detectType = i2;
        this.originPathList = list;
        this.recommendMaterialId = str;
        this.aigcItems = list2;
    }
}
