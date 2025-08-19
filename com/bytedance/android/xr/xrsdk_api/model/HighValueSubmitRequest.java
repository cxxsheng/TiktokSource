package com.bytedance.android.xr.xrsdk_api.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.xr.xrsdk_api.model.HighValueSubmitItem;
import com.bytedance.android.xr.xrsdk_api.model.HighValueSubmitRequest;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class HighValueSubmitRequest implements Parcelable {
    public static final Parcelable.Creator<HighValueSubmitRequest> CREATOR = new Parcelable.Creator<HighValueSubmitRequest>() { // from class: X.0AuF
        @Override // android.os.Parcelable.Creator
        public final HighValueSubmitRequest[] newArray(int i) {
            return new HighValueSubmitRequest[i];
        }

        @Override // android.os.Parcelable.Creator
        public final HighValueSubmitRequest createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(HighValueSubmitItem.CREATOR.createFromParcel(parcel));
            }
            return new HighValueSubmitRequest(arrayList);
        }
    };

    @SerializedName("items")
    public List<HighValueSubmitItem> items;

    private Object[] getObjects() {
        return new Object[]{this.items};
    }

    public final HighValueSubmitRequest copy(List<HighValueSubmitItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        return new HighValueSubmitRequest(items);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof HighValueSubmitRequest) {
            return CheckNpe.checkEqual(((HighValueSubmitRequest) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("HighValueSubmitRequest:%s", getObjects());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<HighValueSubmitItem> list = this.items;
        dest.writeInt(list.size());
        Iterator<HighValueSubmitItem> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, i);
        }
    }

    public final List<HighValueSubmitItem> getItems() {
        return this.items;
    }

    public HighValueSubmitRequest() {
        this(CollectionsKt__CollectionsKt.emptyList());
    }

    public final void setItems(List<HighValueSubmitItem> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.items = list;
    }

    public HighValueSubmitRequest(List<HighValueSubmitItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.items = items;
    }
}
