package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DiggAlienationInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<DiggAlienationInfo> CREATOR = new C445510HSg(DiggAlienationInfo.class);

    @SerializedName("activity_end_time")
    public final Long activityEndTime;

    @SerializedName("activity_start_time")
    public final Long activityStartTime;

    @SerializedName("gaiya_token")
    public final String gaiyaToken;

    @SerializedName("lottie_config")
    public final LottieConfigStruct lottieConfig;

    public final DiggAlienationInfo copy(String str, Long l, Long l2, LottieConfigStruct lottieConfigStruct) {
        return new DiggAlienationInfo(str, l, l2, lottieConfigStruct);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DiggAlienationInfo)) {
            return false;
        }
        DiggAlienationInfo diggAlienationInfo = (DiggAlienationInfo) obj;
        return Intrinsics.areEqual(this.gaiyaToken, diggAlienationInfo.gaiyaToken) && Intrinsics.areEqual(this.activityStartTime, diggAlienationInfo.activityStartTime) && Intrinsics.areEqual(this.activityEndTime, diggAlienationInfo.activityEndTime) && Intrinsics.areEqual(this.lottieConfig, diggAlienationInfo.lottieConfig);
    }

    public int hashCode() {
        String str = this.gaiyaToken;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.activityStartTime;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.activityEndTime;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        LottieConfigStruct lottieConfigStruct = this.lottieConfig;
        return iHashCode3 + (lottieConfigStruct != null ? lottieConfigStruct.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DiggAlienationInfo(gaiyaToken=");
        sb.append(this.gaiyaToken);
        sb.append(", activityStartTime=");
        sb.append(this.activityStartTime);
        sb.append(", activityEndTime=");
        sb.append(this.activityEndTime);
        sb.append(", lottieConfig=");
        sb.append(this.lottieConfig);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.gaiyaToken);
        if (this.activityStartTime == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.activityStartTime.longValue());
        }
        if (this.activityEndTime == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.activityEndTime.longValue());
        }
        parcel.writeParcelable(this.lottieConfig, i);
    }

    public final Long getActivityEndTime() {
        return this.activityEndTime;
    }

    public final Long getActivityStartTime() {
        return this.activityStartTime;
    }

    public final String getGaiyaToken() {
        return this.gaiyaToken;
    }

    public final LottieConfigStruct getLottieConfig() {
        return this.lottieConfig;
    }

    public DiggAlienationInfo() {
        this(null, null, null, null);
    }

    public DiggAlienationInfo(Parcel parcel) {
        this(null, null, null, null);
        this.gaiyaToken = parcel.readString();
        if (parcel.readByte() == 0) {
            this.activityStartTime = null;
        } else {
            this.activityStartTime = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.activityEndTime = null;
        } else {
            this.activityEndTime = Long.valueOf(parcel.readLong());
        }
        this.lottieConfig = (LottieConfigStruct) parcel.readParcelable(LottieConfigStruct.class.getClassLoader());
    }

    public DiggAlienationInfo(String str, Long l, Long l2, LottieConfigStruct lottieConfigStruct) {
        this.gaiyaToken = str;
        this.activityStartTime = l;
        this.activityEndTime = l2;
        this.lottieConfig = lottieConfigStruct;
    }
}
