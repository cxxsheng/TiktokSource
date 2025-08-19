package com.ss.ugc.aweme;

import X.C445510HSg;
import X.C972680bJH;
import X.C972690bJI;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes17.dex */
public final class InsertAwemeCard implements Serializable, HangoutCard, Parcelable {
    public static final Parcelable.Creator<InsertAwemeCard> CREATOR = new C445510HSg(InsertAwemeCard.class);
    public static final C972690bJI Companion = new Object() { // from class: X.0bJI
    };
    public static final IntRange INNER_PULL_TYPE_RANGE = RangesKt___RangesKt.until(0, 100);
    public static final IntRange OUTER_PULL_TYPE_RANGE = RangesKt___RangesKt.until(100, CameraPositionSearchWaitTime.DEFAULT);

    @SerializedName("card_type")
    public final int cardType;

    @SerializedName("end_time")
    public final long endTime;

    @SerializedName("id")
    public final String id;

    @SerializedName("index")
    public final int index;

    @SerializedName("pull_type")
    public int pullType;
    public int realIndex;

    @SerializedName("start_time")
    public final long startTime;

    public final InsertAwemeCard copy(String str, int i, long j, long j2, int i2, int i3, int i4) {
        return new InsertAwemeCard(str, i, j, j2, i2, i3, i4);
    }

    @Override // com.ss.ugc.aweme.HangoutCard
    public String coverUrl(boolean z) {
        return null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InsertAwemeCard)) {
            return false;
        }
        InsertAwemeCard insertAwemeCard = (InsertAwemeCard) obj;
        return Intrinsics.areEqual(this.id, insertAwemeCard.id) && this.index == insertAwemeCard.index && this.startTime == insertAwemeCard.startTime && this.endTime == insertAwemeCard.endTime && this.cardType == insertAwemeCard.cardType && this.realIndex == insertAwemeCard.realIndex && this.pullType == insertAwemeCard.pullType;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.index) * 31;
        long j = this.startTime;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.endTime;
        return ((((((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.cardType) * 31) + this.realIndex) * 31) + this.pullType;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InsertAwemeCard(id=");
        sb.append(this.id);
        sb.append(", index=");
        sb.append(this.index);
        sb.append(", startTime=");
        sb.append(this.startTime);
        sb.append(", endTime=");
        sb.append(this.endTime);
        sb.append(", cardType=");
        sb.append(this.cardType);
        sb.append(", realIndex=");
        sb.append(this.realIndex);
        sb.append(", pullType=");
        sb.append(this.pullType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.id);
        parcel.writeInt(this.index);
        parcel.writeLong(this.startTime);
        parcel.writeLong(this.endTime);
        parcel.writeInt(this.cardType);
        parcel.writeInt(this.realIndex);
        parcel.writeInt(this.pullType);
    }

    @Override // com.ss.ugc.aweme.HangoutCard
    public int getCardType() {
        return this.cardType;
    }

    @Override // com.ss.ugc.aweme.HangoutCard
    public long getEndTime() {
        return this.endTime;
    }

    @Override // com.ss.ugc.aweme.HangoutCard
    public String getId() {
        return this.id;
    }

    @Override // com.ss.ugc.aweme.HangoutCard
    public int getIndex() {
        return this.index;
    }

    public final int getPullType() {
        return this.pullType;
    }

    @Override // com.ss.ugc.aweme.HangoutCard
    public int getRealIndex() {
        return this.realIndex;
    }

    @Override // com.ss.ugc.aweme.HangoutCard
    public long getStartTime() {
        return this.startTime;
    }

    @Override // com.ss.ugc.aweme.HangoutCard
    public String getKey() {
        return C972680bJH.LIZ(this);
    }

    public InsertAwemeCard() {
        this("", -1, -1L, -1L, 0, -1, -1);
    }

    public final boolean isInnerCard() {
        IntRange intRange = INNER_PULL_TYPE_RANGE;
        int first = intRange.getFirst();
        int last = intRange.getLast();
        int i = this.pullType;
        if (first > i || i > last) {
            return false;
        }
        return true;
    }

    public final boolean isOuterCard() {
        IntRange intRange = OUTER_PULL_TYPE_RANGE;
        int first = intRange.getFirst();
        int last = intRange.getLast();
        int i = this.pullType;
        if (first > i || i > last) {
            return false;
        }
        return true;
    }

    public final void setPullType(int i) {
        this.pullType = i;
    }

    @Override // com.ss.ugc.aweme.HangoutCard
    public void setRealIndex(int i) {
        this.realIndex = i;
    }

    public InsertAwemeCard(Parcel parcel) {
        this("", -1, -1L, -1L, 0, -1, -1);
        this.id = parcel.readString();
        this.index = parcel.readInt();
        this.startTime = parcel.readLong();
        this.endTime = parcel.readLong();
        this.cardType = parcel.readInt();
        this.realIndex = parcel.readInt();
        this.pullType = parcel.readInt();
    }

    public InsertAwemeCard(String str, int i, long j, long j2, int i2, int i3, int i4) {
        this.id = str;
        this.index = i;
        this.startTime = j;
        this.endTime = j2;
        this.cardType = i2;
        this.realIndex = i3;
        this.pullType = i4;
    }
}
