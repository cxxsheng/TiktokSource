package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class CardEntriesInfoV3 implements Serializable, Parcelable {
    public static final Parcelable.Creator<CardEntriesInfoV3> CREATOR = new C445510HSg(CardEntriesInfoV3.class);

    @SerializedName("cards_default_order")
    public List<? extends CardEntry> defaultOrderCards;

    @SerializedName("display_card_id_list")
    public List<Integer> displayCardIdList;

    public final CardEntriesInfoV3 copy(List<? extends CardEntry> list, List<Integer> list2) {
        return new CardEntriesInfoV3(list, list2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CardEntriesInfoV3)) {
            return false;
        }
        CardEntriesInfoV3 cardEntriesInfoV3 = (CardEntriesInfoV3) obj;
        return Intrinsics.areEqual(this.defaultOrderCards, cardEntriesInfoV3.defaultOrderCards) && Intrinsics.areEqual(this.displayCardIdList, cardEntriesInfoV3.displayCardIdList);
    }

    public int hashCode() {
        List<? extends CardEntry> list = this.defaultOrderCards;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<Integer> list2 = this.displayCardIdList;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CardEntriesInfoV3(defaultOrderCards=");
        sb.append(this.defaultOrderCards);
        sb.append(", displayCardIdList=");
        sb.append(this.displayCardIdList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.defaultOrderCards);
        parcel.writeList(this.displayCardIdList);
    }

    public final List<CardEntry> getDefaultOrderCards() {
        return this.defaultOrderCards;
    }

    public final List<Integer> getDisplayCardIdList() {
        return this.displayCardIdList;
    }

    public CardEntriesInfoV3() {
        this(null, null);
    }

    public final void setDefaultOrderCards(List<? extends CardEntry> list) {
        this.defaultOrderCards = list;
    }

    public final void setDisplayCardIdList(List<Integer> list) {
        this.displayCardIdList = list;
    }

    public CardEntriesInfoV3(Parcel parcel) {
        this(null, null);
        this.defaultOrderCards = parcel.createTypedArrayList(CardEntry.CREATOR);
        this.displayCardIdList = parcel.readArrayList(CardEntriesInfoV3.class.getClassLoader());
    }

    public CardEntriesInfoV3(List<? extends CardEntry> list, List<Integer> list2) {
        this.defaultOrderCards = list;
        this.displayCardIdList = list2;
    }
}
