package com.ss.android.ugc.aweme.discover.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ShareReward implements Serializable, Parcelable {
    public static final Parcelable.Creator<ShareReward> CREATOR = new C445510HSg(ShareReward.class);

    @SerializedName("highest_profit")
    public final String highestProfit;

    @SerializedName("participate_user_avatar")
    public final List<String> participateUserAvatar;

    @SerializedName("participate_user_count")
    public final String participateUserChallengeTask;

    @SerializedName("reward_consume_percent")
    public final Integer rewardConsumePercent;

    public final ShareReward copy(Integer num, String str, List<String> list, String str2) {
        return new ShareReward(num, str, list, str2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShareReward)) {
            return false;
        }
        ShareReward shareReward = (ShareReward) obj;
        return Intrinsics.areEqual(this.rewardConsumePercent, shareReward.rewardConsumePercent) && Intrinsics.areEqual(this.highestProfit, shareReward.highestProfit) && Intrinsics.areEqual(this.participateUserAvatar, shareReward.participateUserAvatar) && Intrinsics.areEqual(this.participateUserChallengeTask, shareReward.participateUserChallengeTask);
    }

    public int hashCode() {
        Integer num = this.rewardConsumePercent;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.highestProfit;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.participateUserAvatar;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.participateUserChallengeTask;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareReward(rewardConsumePercent=");
        sb.append(this.rewardConsumePercent);
        sb.append(", highestProfit=");
        sb.append(this.highestProfit);
        sb.append(", participateUserAvatar=");
        sb.append(this.participateUserAvatar);
        sb.append(", participateUserChallengeTask=");
        sb.append(this.participateUserChallengeTask);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.rewardConsumePercent == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.rewardConsumePercent.intValue());
        }
        parcel.writeString(this.highestProfit);
        parcel.writeStringList(this.participateUserAvatar);
        parcel.writeString(this.participateUserChallengeTask);
    }

    public final String getHighestProfit() {
        return this.highestProfit;
    }

    public final List<String> getParticipateUserAvatar() {
        return this.participateUserAvatar;
    }

    public final String getParticipateUserChallengeTask() {
        return this.participateUserChallengeTask;
    }

    public final Integer getRewardConsumePercent() {
        return this.rewardConsumePercent;
    }

    public ShareReward() {
        this(null, null, null, null);
    }

    public ShareReward(Parcel parcel) {
        Integer numValueOf;
        this(null, null, null, null);
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.rewardConsumePercent = numValueOf;
        this.highestProfit = parcel.readString();
        this.participateUserAvatar = parcel.createStringArrayList();
        this.participateUserChallengeTask = parcel.readString();
    }

    public ShareReward(Integer num, String str, List<String> list, String str2) {
        this.rewardConsumePercent = num;
        this.highestProfit = str;
        this.participateUserAvatar = list;
        this.participateUserChallengeTask = str2;
    }
}
