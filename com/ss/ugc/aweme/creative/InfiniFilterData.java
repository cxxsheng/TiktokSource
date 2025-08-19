package com.ss.ugc.aweme.creative;

import X.InterfaceC760420TlV;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.aweme.creative.FilterModel;
import com.ss.ugc.aweme.creative.InfiniFilterData;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniFilterData implements InterfaceC760420TlV, Parcelable, Serializable {
    public static final Parcelable.Creator<InfiniFilterData> CREATOR = new Parcelable.Creator<InfiniFilterData>() { // from class: X.0TlO
        @Override // android.os.Parcelable.Creator
        public final InfiniFilterData[] newArray(int i) {
            return new InfiniFilterData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InfiniFilterData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(FilterModel.CREATOR.createFromParcel(parcel));
            }
            return new InfiniFilterData(arrayList);
        }
    };

    @SerializedName("filters")
    public final List<FilterModel> filters;

    public static /* synthetic */ void getFilters$annotations() {
    }

    public final InfiniFilterData copy(List<FilterModel> filters) {
        Intrinsics.checkNotNullParameter(filters, "filters");
        return new InfiniFilterData(filters);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<FilterModel> list = this.filters;
        dest.writeInt(list.size());
        Iterator<FilterModel> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, i);
        }
    }

    public final List<FilterModel> getFilters() {
        return this.filters;
    }

    public InfiniFilterData() {
        this(CollectionsKt__CollectionsKt.emptyList());
    }

    public int hashCode() {
        return Objects.hash(this.filters);
    }

    public String toString() {
        return CheckNpe.toStringFormat("InfiniFilterData:%s", this.filters);
    }

    public InfiniFilterData(List<FilterModel> filters) {
        Intrinsics.checkNotNullParameter(filters, "filters");
        this.filters = filters;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InfiniFilterData)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((InfiniFilterData) obj).filters}, new Object[]{this.filters});
    }
}
