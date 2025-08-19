package com.ss.ugc.aweme;

import X.C445510HSg;
import X.C972680bJH;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class HangoutCommonLynxCard implements Serializable, HangoutCard, Parcelable {
    public static final Parcelable.Creator<HangoutCommonLynxCard> CREATOR = new C445510HSg(HangoutCommonLynxCard.class);

    @SerializedName("card_ratio")
    public final float cardRatio;

    @SerializedName("card_type")
    public final int cardType;

    @SerializedName("end_time")
    public final long endTime;

    @SerializedName("id")
    public final String id;

    @SerializedName("index")
    public final int index;
    public int realIndex;

    @SerializedName("schema")
    public final String schema;

    @SerializedName("server_data")
    public final String serverData;

    @SerializedName("start_time")
    public final long startTime;

    public final HangoutCommonLynxCard copy(String str, int i, long j, long j2, int i2, int i3, float f, String str2, String str3) {
        return new HangoutCommonLynxCard(str, i, j, j2, i2, i3, f, str2, str3);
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
        if (!(obj instanceof HangoutCommonLynxCard)) {
            return false;
        }
        HangoutCommonLynxCard hangoutCommonLynxCard = (HangoutCommonLynxCard) obj;
        return Intrinsics.areEqual(this.id, hangoutCommonLynxCard.id) && this.index == hangoutCommonLynxCard.index && this.startTime == hangoutCommonLynxCard.startTime && this.endTime == hangoutCommonLynxCard.endTime && this.cardType == hangoutCommonLynxCard.cardType && this.realIndex == hangoutCommonLynxCard.realIndex && Float.compare(this.cardRatio, hangoutCommonLynxCard.cardRatio) == 0 && Intrinsics.areEqual(this.schema, hangoutCommonLynxCard.schema) && Intrinsics.areEqual(this.serverData, hangoutCommonLynxCard.serverData);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.index) * 31;
        long j = this.startTime;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.endTime;
        int iFloatToIntBits = (((((((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.cardType) * 31) + this.realIndex) * 31) + Float.floatToIntBits(this.cardRatio)) * 31;
        String str2 = this.schema;
        int iHashCode2 = (iFloatToIntBits + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.serverData;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HangoutCommonLynxCard(id=");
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
        sb.append(", cardRatio=");
        sb.append(this.cardRatio);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(", serverData=");
        sb.append(this.serverData);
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
        parcel.writeFloat(this.cardRatio);
        parcel.writeString(this.schema);
        parcel.writeString(this.serverData);
    }

    public final float getCardRatio() {
        return this.cardRatio;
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

    @Override // com.ss.ugc.aweme.HangoutCard
    public int getRealIndex() {
        return this.realIndex;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getServerData() {
        return this.serverData;
    }

    @Override // com.ss.ugc.aweme.HangoutCard
    public long getStartTime() {
        return this.startTime;
    }

    @Override // com.ss.ugc.aweme.HangoutCard
    public String getKey() {
        return C972680bJH.LIZ(this);
    }

    public HangoutCommonLynxCard() {
        this("", -1, -1L, -1L, 0, -1, 0.0f, "", null);
    }

    @Override // com.ss.ugc.aweme.HangoutCard
    public void setRealIndex(int i) {
        this.realIndex = i;
    }

    public HangoutCommonLynxCard(Parcel parcel) {
        this("", -1, -1L, -1L, 0, -1, 0.0f, "", null);
        this.id = parcel.readString();
        this.index = parcel.readInt();
        this.startTime = parcel.readLong();
        this.endTime = parcel.readLong();
        this.cardType = parcel.readInt();
        this.realIndex = parcel.readInt();
        this.cardRatio = parcel.readFloat();
        this.schema = parcel.readString();
        this.serverData = parcel.readString();
    }

    public HangoutCommonLynxCard(String str, int i, long j, long j2, int i2, int i3, float f, String str2, String str3) {
        this.id = str;
        this.index = i;
        this.startTime = j;
        this.endTime = j2;
        this.cardType = i2;
        this.realIndex = i3;
        this.cardRatio = f;
        this.schema = str2;
        this.serverData = str3;
    }
}
