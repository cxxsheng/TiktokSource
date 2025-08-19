package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes2.dex */
public class CardEntiesInfo implements Serializable, Cloneable, Parcelable {
    public static final Parcelable.Creator<CardEntiesInfo> CREATOR = new C445510HSg(CardEntiesInfo.class);

    @SerializedName("cards_default_order")
    public List<CardEntry> cardEntries;

    @SerializedName("display_card_ids")
    public List<Integer> displayCardIds;

    @SerializedName("report_auto_sort_data")
    public int reportData;

    @SerializedName("show_auto_sort_ui")
    public int showAutoSortUi;

    @SerializedName("diamond_show_type")
    public int showType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.cardEntries);
        parcel.writeList(this.displayCardIds);
        parcel.writeInt(this.showType);
        parcel.writeInt(this.reportData);
        parcel.writeInt(this.showAutoSortUi);
    }

    public CardEntiesInfo() {
    }

    public CardEntiesInfo(Parcel parcel) {
        this.cardEntries = parcel.createTypedArrayList(CardEntry.CREATOR);
        this.displayCardIds = parcel.readArrayList(CardEntiesInfo.class.getClassLoader());
        this.showType = parcel.readInt();
        this.reportData = parcel.readInt();
        this.showAutoSortUi = parcel.readInt();
    }
}
