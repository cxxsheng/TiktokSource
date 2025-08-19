package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ServiceCardList implements Serializable, Parcelable {
    public static final Parcelable.Creator<ServiceCardList> CREATOR = new C445510HSg(ServiceCardList.class);

    @SerializedName("card_list")
    public List<? extends CardEntry> cardList;

    @SerializedName("show_id_list")
    public List<Integer> showIdList;

    public final ServiceCardList copy(List<Integer> list, List<? extends CardEntry> list2) {
        return new ServiceCardList(list, list2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ServiceCardList)) {
            return false;
        }
        ServiceCardList serviceCardList = (ServiceCardList) obj;
        return Intrinsics.areEqual(this.showIdList, serviceCardList.showIdList) && Intrinsics.areEqual(this.cardList, serviceCardList.cardList);
    }

    public int hashCode() {
        List<Integer> list = this.showIdList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<? extends CardEntry> list2 = this.cardList;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ServiceCardList(showIdList=");
        sb.append(this.showIdList);
        sb.append(", cardList=");
        sb.append(this.cardList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeList(this.showIdList);
        parcel.writeTypedList(this.cardList);
    }

    public final List<CardEntry> getCardList() {
        return this.cardList;
    }

    public final List<Integer> getShowIdList() {
        return this.showIdList;
    }

    public ServiceCardList() {
        this(null, null);
    }

    public final void setCardList(List<? extends CardEntry> list) {
        this.cardList = list;
    }

    public final void setShowIdList(List<Integer> list) {
        this.showIdList = list;
    }

    public ServiceCardList(Parcel parcel) {
        this(null, null);
        this.showIdList = parcel.readArrayList(ServiceCardList.class.getClassLoader());
        this.cardList = parcel.createTypedArrayList(CardEntry.CREATOR);
    }

    public ServiceCardList(List<Integer> list, List<? extends CardEntry> list2) {
        this.showIdList = list;
        this.cardList = list2;
    }
}
