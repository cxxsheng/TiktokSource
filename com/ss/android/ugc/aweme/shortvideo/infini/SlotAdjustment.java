package com.ss.android.ugc.aweme.shortvideo.infini;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.shortvideo.infini.AdjustmentData;
import com.ss.android.ugc.aweme.shortvideo.infini.SlotAdjustment;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.CCG;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class SlotAdjustment implements Parcelable, Serializable {
    public static final Parcelable.Creator<SlotAdjustment> CREATOR = new Parcelable.Creator<SlotAdjustment>() { // from class: X.0lb9
        @Override // android.os.Parcelable.Creator
        public final SlotAdjustment[] newArray(int i) {
            return new SlotAdjustment[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SlotAdjustment createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(AdjustmentData.CREATOR.createFromParcel(parcel));
            }
            return new SlotAdjustment(string, arrayList);
        }
    };

    @CCG(draftName = "adjustmentData", owner = "fanxiafei")
    public List<AdjustmentData> adjustmentDataList;

    @CCG(draftName = "slotId", owner = "fanxiafei")
    public String slotId;

    public final Object[] LIZ() {
        return new Object[]{this.slotId, this.adjustmentDataList};
    }

    public final SlotAdjustment copy(String slotId, List<AdjustmentData> adjustmentDataList) {
        Intrinsics.checkNotNullParameter(slotId, "slotId");
        Intrinsics.checkNotNullParameter(adjustmentDataList, "adjustmentDataList");
        return new SlotAdjustment(slotId, adjustmentDataList);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SlotAdjustment) {
            return CheckNpe.checkEqual(((SlotAdjustment) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SlotAdjustment:%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.slotId);
        List<AdjustmentData> list = this.adjustmentDataList;
        dest.writeInt(list.size());
        Iterator<AdjustmentData> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, i);
        }
    }

    public final List<AdjustmentData> getAdjustmentDataList() {
        return this.adjustmentDataList;
    }

    public final String getSlotId() {
        return this.slotId;
    }

    public SlotAdjustment() {
        this("", new ArrayList());
    }

    public final SlotAdjustment copy() {
        String str = this.slotId;
        List<AdjustmentData> list = this.adjustmentDataList;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (AdjustmentData adjustmentData : list) {
            arrayList.add(adjustmentData.copy(adjustmentData.filterBean, adjustmentData.intensity, adjustmentData.f68default, adjustmentData.slideTypeDoubleDirection, adjustmentData.state, adjustmentData.cancel));
        }
        return new SlotAdjustment(str, CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList));
    }

    public final void setAdjustmentDataList(List<AdjustmentData> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.adjustmentDataList = list;
    }

    public final void setSlotId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.slotId = str;
    }

    public SlotAdjustment(String slotId, List<AdjustmentData> adjustmentDataList) {
        Intrinsics.checkNotNullParameter(slotId, "slotId");
        Intrinsics.checkNotNullParameter(adjustmentDataList, "adjustmentDataList");
        this.slotId = slotId;
        this.adjustmentDataList = adjustmentDataList;
    }
}
