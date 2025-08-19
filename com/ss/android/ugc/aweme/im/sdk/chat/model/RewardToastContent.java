package com.ss.android.ugc.aweme.im.sdk.chat.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class RewardToastContent implements Parcelable {
    public static final CREATOR CREATOR = new CREATOR();

    @SerializedName("reward_account")
    public final String account;

    @SerializedName("reward_icon")
    public final String icon;

    @SerializedName("reward_type")
    public final Integer rewardType;

    @SerializedName("reward_text")
    public final String text;

    public final RewardToastContent copy(String str, String str2, String str3, Integer num) {
        return new RewardToastContent(str, str2, str3, num);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RewardToastContent)) {
            return false;
        }
        RewardToastContent rewardToastContent = (RewardToastContent) obj;
        return Intrinsics.areEqual(this.icon, rewardToastContent.icon) && Intrinsics.areEqual(this.account, rewardToastContent.account) && Intrinsics.areEqual(this.text, rewardToastContent.text) && Intrinsics.areEqual(this.rewardType, rewardToastContent.rewardType);
    }

    public int hashCode() {
        String str = this.icon;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.account;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.text;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.rewardType;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RewardToastContent(icon=");
        sb.append(this.icon);
        sb.append(", account=");
        sb.append(this.account);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", rewardType=");
        sb.append(this.rewardType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAccount() {
        return this.account;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final Integer getRewardType() {
        return this.rewardType;
    }

    public final String getText() {
        return this.text;
    }

    public RewardToastContent() {
        this(null, null, null, null);
    }

    public final String getRewardTypeStr() {
        Integer num = this.rewardType;
        if (num != null) {
            if (num.intValue() == 1) {
                return "red_pocket";
            }
            if (num.intValue() == 2) {
                return "coupon";
            }
            return "";
        }
        return "";
    }

    public static final class CREATOR implements Parcelable.Creator<RewardToastContent> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RewardToastContent[] newArray(int i) {
            return new RewardToastContent[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RewardToastContent createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new RewardToastContent(parcel);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public RewardToastContent(Parcel parcel) {
        Integer num;
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        Object value = parcel.readValue(Integer.TYPE.getClassLoader());
        if (value instanceof Integer) {
            num = (Integer) value;
        } else {
            num = null;
        }
        this(string, string2, string3, num);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.icon);
        dest.writeString(this.account);
        dest.writeString(this.text);
        dest.writeValue(this.rewardType);
    }

    public RewardToastContent(String str, String str2, String str3, Integer num) {
        this.icon = str;
        this.account = str2;
        this.text = str3;
        this.rewardType = num;
    }
}
