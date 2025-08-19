package com.ss.android.ugc.aweme.feed.model.playable;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class RewardInfoModel implements Serializable, Parcelable {
    public static final Parcelable.Creator<RewardInfoModel> CREATOR = new C445510HSg(RewardInfoModel.class);

    @SerializedName("after")
    public final AfterModel afterModel;

    @SerializedName("before")
    public final BeforeModel beforeModel;

    @SerializedName("reward_type")
    public final Integer rewardType;

    public final RewardInfoModel copy(Integer num, BeforeModel beforeModel, AfterModel afterModel) {
        return new RewardInfoModel(num, beforeModel, afterModel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RewardInfoModel)) {
            return false;
        }
        RewardInfoModel rewardInfoModel = (RewardInfoModel) obj;
        return Intrinsics.areEqual(this.rewardType, rewardInfoModel.rewardType) && Intrinsics.areEqual(this.beforeModel, rewardInfoModel.beforeModel) && Intrinsics.areEqual(this.afterModel, rewardInfoModel.afterModel);
    }

    public int hashCode() {
        Integer num = this.rewardType;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        BeforeModel beforeModel = this.beforeModel;
        int iHashCode2 = (iHashCode + (beforeModel == null ? 0 : beforeModel.hashCode())) * 31;
        AfterModel afterModel = this.afterModel;
        return iHashCode2 + (afterModel != null ? afterModel.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RewardInfoModel(rewardType=");
        sb.append(this.rewardType);
        sb.append(", beforeModel=");
        sb.append(this.beforeModel);
        sb.append(", afterModel=");
        sb.append(this.afterModel);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.rewardType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.rewardType.intValue());
        }
        parcel.writeParcelable(this.beforeModel, i);
        parcel.writeParcelable(this.afterModel, i);
    }

    public final AfterModel getAfterModel() {
        return this.afterModel;
    }

    public final BeforeModel getBeforeModel() {
        return this.beforeModel;
    }

    public final Integer getRewardType() {
        return this.rewardType;
    }

    public RewardInfoModel() {
        this(null, null, null);
    }

    public RewardInfoModel(Parcel parcel) {
        Integer numValueOf;
        this(null, null, null);
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.rewardType = numValueOf;
        this.beforeModel = (BeforeModel) parcel.readParcelable(BeforeModel.class.getClassLoader());
        this.afterModel = (AfterModel) parcel.readParcelable(AfterModel.class.getClassLoader());
    }

    public RewardInfoModel(Integer num, BeforeModel beforeModel, AfterModel afterModel) {
        this.rewardType = num;
        this.beforeModel = beforeModel;
        this.afterModel = afterModel;
    }
}
