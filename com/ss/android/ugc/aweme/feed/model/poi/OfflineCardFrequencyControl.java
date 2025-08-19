package com.ss.android.ugc.aweme.feed.model.poi;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class OfflineCardFrequencyControl implements Serializable, Parcelable {
    public static final Parcelable.Creator<OfflineCardFrequencyControl> CREATOR = new C445510HSg(OfflineCardFrequencyControl.class);

    @SerializedName("card_show_limit_daily")
    public final Integer dailyShowLimit;

    @SerializedName("card_show_limit_exp_info")
    public final Integer expInfo;

    @SerializedName("card_show_interval")
    public final Integer showInterval;

    public final OfflineCardFrequencyControl copy(Integer num, Integer num2, Integer num3) {
        return new OfflineCardFrequencyControl(num, num2, num3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OfflineCardFrequencyControl)) {
            return false;
        }
        OfflineCardFrequencyControl offlineCardFrequencyControl = (OfflineCardFrequencyControl) obj;
        return Intrinsics.areEqual(this.dailyShowLimit, offlineCardFrequencyControl.dailyShowLimit) && Intrinsics.areEqual(this.showInterval, offlineCardFrequencyControl.showInterval) && Intrinsics.areEqual(this.expInfo, offlineCardFrequencyControl.expInfo);
    }

    public int hashCode() {
        Integer num = this.dailyShowLimit;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.showInterval;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.expInfo;
        return iHashCode2 + (num3 != null ? num3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OfflineCardFrequencyControl(dailyShowLimit=");
        sb.append(this.dailyShowLimit);
        sb.append(", showInterval=");
        sb.append(this.showInterval);
        sb.append(", expInfo=");
        sb.append(this.expInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.dailyShowLimit == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.dailyShowLimit.intValue());
        }
        if (this.showInterval == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.showInterval.intValue());
        }
        if (this.expInfo == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.expInfo.intValue());
        }
    }

    public final Integer getDailyShowLimit() {
        return this.dailyShowLimit;
    }

    public final Integer getExpInfo() {
        return this.expInfo;
    }

    public final Integer getShowInterval() {
        return this.showInterval;
    }

    public OfflineCardFrequencyControl() {
        this(null, null, 0);
    }

    public final Integer getIntervalMill() {
        Integer num = this.showInterval;
        if (num == null) {
            return null;
        }
        return Integer.valueOf(num.intValue() * 60000);
    }

    public OfflineCardFrequencyControl(Parcel parcel) {
        this(null, null, 0);
        if (parcel.readByte() == 0) {
            this.dailyShowLimit = null;
        } else {
            this.dailyShowLimit = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.showInterval = null;
        } else {
            this.showInterval = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.expInfo = null;
        } else {
            this.expInfo = Integer.valueOf(parcel.readInt());
        }
    }

    public OfflineCardFrequencyControl(Integer num, Integer num2, Integer num3) {
        this.dailyShowLimit = num;
        this.showInterval = num2;
        this.expInfo = num3;
    }
}
