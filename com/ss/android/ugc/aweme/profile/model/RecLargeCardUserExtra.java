package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class RecLargeCardUserExtra implements Serializable, Parcelable {
    public static final Parcelable.Creator<RecLargeCardUserExtra> CREATOR = new C445510HSg(RecLargeCardUserExtra.class);
    public String cardBackground;
    public final boolean isNextCard;
    public final int order;

    public RecLargeCardUserExtra(Parcel parcel) {
        this.order = parcel.readInt();
        this.isNextCard = parcel.readByte() != 0;
        this.cardBackground = parcel.readString();
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.order), Boolean.valueOf(this.isNextCard), this.cardBackground};
    }

    public final RecLargeCardUserExtra copy(int i, boolean z, String cardBackground) {
        Intrinsics.checkNotNullParameter(cardBackground, "cardBackground");
        return new RecLargeCardUserExtra(i, z, cardBackground);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RecLargeCardUserExtra) {
            return CheckNpe.checkEqual(((RecLargeCardUserExtra) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("RecLargeCardUserExtra:%s,%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.order);
        parcel.writeByte(this.isNextCard ? (byte) 1 : (byte) 0);
        parcel.writeString(this.cardBackground);
    }

    public final String getCardBackground() {
        return this.cardBackground;
    }

    public final int getOrder() {
        return this.order;
    }

    public final boolean isNextCard() {
        return this.isNextCard;
    }

    public final void setCardBackground(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.cardBackground = str;
    }

    public RecLargeCardUserExtra(int i, boolean z, String cardBackground) {
        Intrinsics.checkNotNullParameter(cardBackground, "cardBackground");
        this.order = i;
        this.isNextCard = z;
        this.cardBackground = cardBackground;
    }
}
