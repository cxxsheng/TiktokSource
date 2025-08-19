package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class HangoutCardStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<HangoutCardStruct> CREATOR = new C445510HSg(HangoutCardStruct.class);
    public HangoutCard card;

    @SerializedName("common_lynx_card")
    public final HangoutCommonLynxCard commonLynxCard;

    @SerializedName("insert_item_card")
    public final InsertAwemeCard insertItemCard;

    @SerializedName("type")
    public final int type;

    public final HangoutCardStruct copy(int i, HangoutCommonLynxCard hangoutCommonLynxCard, InsertAwemeCard insertAwemeCard) {
        return new HangoutCardStruct(i, hangoutCommonLynxCard, insertAwemeCard);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HangoutCardStruct)) {
            return false;
        }
        HangoutCardStruct hangoutCardStruct = (HangoutCardStruct) obj;
        return this.type == hangoutCardStruct.type && Intrinsics.areEqual(this.commonLynxCard, hangoutCardStruct.commonLynxCard) && Intrinsics.areEqual(this.insertItemCard, hangoutCardStruct.insertItemCard);
    }

    public int hashCode() {
        int i = this.type * 31;
        HangoutCommonLynxCard hangoutCommonLynxCard = this.commonLynxCard;
        int iHashCode = (i + (hangoutCommonLynxCard == null ? 0 : hangoutCommonLynxCard.hashCode())) * 31;
        InsertAwemeCard insertAwemeCard = this.insertItemCard;
        return iHashCode + (insertAwemeCard != null ? insertAwemeCard.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HangoutCardStruct(type=");
        sb.append(this.type);
        sb.append(", commonLynxCard=");
        sb.append(this.commonLynxCard);
        sb.append(", insertItemCard=");
        sb.append(this.insertItemCard);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.type);
        parcel.writeParcelable(this.commonLynxCard, i);
        parcel.writeParcelable(this.insertItemCard, i);
    }

    public final HangoutCommonLynxCard getCommonLynxCard() {
        return this.commonLynxCard;
    }

    public final InsertAwemeCard getInsertItemCard() {
        return this.insertItemCard;
    }

    public final int getType() {
        return this.type;
    }

    public HangoutCardStruct() {
        this(0, null, null);
    }

    public final HangoutCard getCard() {
        HangoutCard hangoutCard;
        if (this.card == null) {
            int i = this.type;
            if (i != 8) {
                if (i != 1000) {
                    hangoutCard = null;
                } else {
                    hangoutCard = this.commonLynxCard;
                }
            } else {
                hangoutCard = this.insertItemCard;
            }
            this.card = hangoutCard;
        }
        return this.card;
    }

    public HangoutCardStruct(Parcel parcel) {
        this(0, null, null);
        this.type = parcel.readInt();
        this.commonLynxCard = (HangoutCommonLynxCard) parcel.readParcelable(HangoutCommonLynxCard.class.getClassLoader());
        this.insertItemCard = (InsertAwemeCard) parcel.readParcelable(InsertAwemeCard.class.getClassLoader());
    }

    public HangoutCardStruct(int i, HangoutCommonLynxCard hangoutCommonLynxCard, InsertAwemeCard insertAwemeCard) {
        this.type = i;
        this.commonLynxCard = hangoutCommonLynxCard;
        this.insertItemCard = insertAwemeCard;
    }
}
