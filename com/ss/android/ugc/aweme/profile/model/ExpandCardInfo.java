package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ExpandCardInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<ExpandCardInfo> CREATOR = new C445510HSg(ExpandCardInfo.class);

    @SerializedName("forbid_edit")
    public final Integer forbidEdit;

    @SerializedName("card_entries_info")
    public final CardEntriesInfoV3 functionInfo;

    @SerializedName("service_widget")
    public final CardEntriesInfoV3 serviceInfo;

    @SerializedName("show_more_card")
    public final CardEntry showMoreCard;

    public final ExpandCardInfo copy(CardEntriesInfoV3 cardEntriesInfoV3, CardEntriesInfoV3 cardEntriesInfoV32, CardEntry cardEntry, Integer num) {
        return new ExpandCardInfo(cardEntriesInfoV3, cardEntriesInfoV32, cardEntry, num);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExpandCardInfo)) {
            return false;
        }
        ExpandCardInfo expandCardInfo = (ExpandCardInfo) obj;
        return Intrinsics.areEqual(this.functionInfo, expandCardInfo.functionInfo) && Intrinsics.areEqual(this.serviceInfo, expandCardInfo.serviceInfo) && Intrinsics.areEqual(this.showMoreCard, expandCardInfo.showMoreCard) && Intrinsics.areEqual(this.forbidEdit, expandCardInfo.forbidEdit);
    }

    public int hashCode() {
        CardEntriesInfoV3 cardEntriesInfoV3 = this.functionInfo;
        int iHashCode = (cardEntriesInfoV3 == null ? 0 : cardEntriesInfoV3.hashCode()) * 31;
        CardEntriesInfoV3 cardEntriesInfoV32 = this.serviceInfo;
        int iHashCode2 = (iHashCode + (cardEntriesInfoV32 == null ? 0 : cardEntriesInfoV32.hashCode())) * 31;
        CardEntry cardEntry = this.showMoreCard;
        int iHashCode3 = (iHashCode2 + (cardEntry == null ? 0 : cardEntry.hashCode())) * 31;
        Integer num = this.forbidEdit;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExpandCardInfo(functionInfo=");
        sb.append(this.functionInfo);
        sb.append(", serviceInfo=");
        sb.append(this.serviceInfo);
        sb.append(", showMoreCard=");
        sb.append(this.showMoreCard);
        sb.append(", forbidEdit=");
        sb.append(this.forbidEdit);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.functionInfo, i);
        parcel.writeParcelable(this.serviceInfo, i);
        parcel.writeParcelable(this.showMoreCard, i);
        if (this.forbidEdit == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.forbidEdit.intValue());
        }
    }

    public final Integer getForbidEdit() {
        return this.forbidEdit;
    }

    public final CardEntriesInfoV3 getFunctionInfo() {
        return this.functionInfo;
    }

    public final CardEntriesInfoV3 getServiceInfo() {
        return this.serviceInfo;
    }

    public final CardEntry getShowMoreCard() {
        return this.showMoreCard;
    }

    public ExpandCardInfo() {
        this(null, null, null, null);
    }

    public ExpandCardInfo(Parcel parcel) {
        Integer numValueOf;
        this(null, null, null, null);
        this.functionInfo = (CardEntriesInfoV3) parcel.readParcelable(CardEntriesInfoV3.class.getClassLoader());
        this.serviceInfo = (CardEntriesInfoV3) parcel.readParcelable(CardEntriesInfoV3.class.getClassLoader());
        this.showMoreCard = (CardEntry) parcel.readParcelable(CardEntry.class.getClassLoader());
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.forbidEdit = numValueOf;
    }

    public ExpandCardInfo(CardEntriesInfoV3 cardEntriesInfoV3, CardEntriesInfoV3 cardEntriesInfoV32, CardEntry cardEntry, Integer num) {
        this.functionInfo = cardEntriesInfoV3;
        this.serviceInfo = cardEntriesInfoV32;
        this.showMoreCard = cardEntry;
        this.forbidEdit = num;
    }
}
